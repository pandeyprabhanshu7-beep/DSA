import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-19 directed-cycle DFS state. */
public final class GraphDirectedCycleDfsContracts {
    private static final byte UNSEEN = 0;
    private static final byte ACTIVE = 1;
    private static final byte FINISHED = 2;

    private static final class Frame {
        final int vertex;
        int nextNeighbor;

        Frame(int vertex) {
            this.vertex = vertex;
        }
    }

    /** Returns whether a validated directed adjacency list contains a directed cycle. */
    static boolean hasCycle(int[][] graph) {
        validate(graph);
        byte[] state = new byte[graph.length];
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < graph.length; start++) {
            if (state[start] != UNSEEN) continue;
            state[start] = ACTIVE;
            stack.push(new Frame(start));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                if (frame.nextNeighbor == graph[frame.vertex].length) {
                    state[frame.vertex] = FINISHED;
                    stack.pop();
                    continue;
                }

                int neighbor = graph[frame.vertex][frame.nextNeighbor++];
                if (state[neighbor] == ACTIVE) return true;
                if (state[neighbor] == UNSEEN) {
                    state[neighbor] = ACTIVE;
                    stack.push(new Frame(neighbor));
                }
            }
        }
        return false;
    }

    private static void validate(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("graph must be non-null");
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (graph[vertex] == null) {
                throw new IllegalArgumentException("adjacency rows must be non-null");
            }
            for (int neighbor : graph[vertex]) {
                if (neighbor < 0 || neighbor >= graph.length) {
                    throw new IllegalArgumentException("neighbor outside 0..V-1");
                }
            }
        }
    }

    /** Independent oracle: Kahn processing succeeds exactly for a DAG. */
    private static boolean kahnCycleOracle(int[][] graph) {
        int[] indegree = new int[graph.length];
        for (int[] row : graph) {
            for (int neighbor : row) indegree[neighbor]++;
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] == 0) queue.addLast(vertex);
        }
        int processed = 0;
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            processed++;
            for (int neighbor : graph[vertex]) {
                if (--indegree[neighbor] == 0) queue.addLast(neighbor);
            }
        }
        return processed != graph.length;
    }

    /** Independent small-graph oracle: a cycle exists iff some vertex reaches itself. */
    private static boolean transitiveClosureOracle(int[][] graph) {
        boolean[][] reaches = new boolean[graph.length][graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            for (int neighbor : graph[vertex]) reaches[vertex][neighbor] = true;
        }
        for (int through = 0; through < graph.length; through++) {
            for (int from = 0; from < graph.length; from++) {
                if (!reaches[from][through]) continue;
                for (int to = 0; to < graph.length; to++) {
                    reaches[from][to] |= reaches[through][to];
                }
            }
        }
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (reaches[vertex][vertex]) return true;
        }
        return false;
    }

    private static int[][] graph(int vertices, int[][] arcs) {
        List<List<Integer>> lists = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) lists.add(new ArrayList<>());
        for (int[] arc : arcs) lists.get(arc[0]).add(arc[1]);
        int[][] answer = new int[vertices][];
        for (int vertex = 0; vertex < vertices; vertex++) {
            answer[vertex] = lists.get(vertex).stream().mapToInt(Integer::intValue).toArray();
        }
        return answer;
    }

    private static int[][] randomGraph(int vertices, Random random) {
        List<int[]> arcs = new ArrayList<>();
        for (int from = 0; from < vertices; from++) {
            for (int to = 0; to < vertices; to++) {
                if (random.nextInt(100) < 24) {
                    arcs.add(new int[]{from, to});
                    if (random.nextInt(100) < 8) arcs.add(new int[]{from, to});
                }
            }
        }
        return graph(vertices, arcs.toArray(int[][]::new));
    }

    private static int[][] relabel(int[][] graph, Random random) {
        int[] newLabel = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) newLabel[vertex] = vertex;
        for (int index = graph.length - 1; index > 0; index--) {
            int swapWith = random.nextInt(index + 1);
            int temporary = newLabel[index];
            newLabel[index] = newLabel[swapWith];
            newLabel[swapWith] = temporary;
        }
        int[] degree = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            degree[newLabel[vertex]] = graph[vertex].length;
        }
        int[][] relabeled = new int[graph.length][];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            relabeled[vertex] = new int[degree[vertex]];
        }
        int[] next = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            int newVertex = newLabel[vertex];
            for (int neighbor : graph[vertex]) {
                relabeled[newVertex][next[newVertex]++] = newLabel[neighbor];
            }
        }
        return relabeled;
    }

    private static int[][] deepCopy(int[][] graph) {
        if (graph == null) return null;
        int[][] copy = new int[graph.length][];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            copy[vertex] = graph[vertex] == null ? null
                    : Arrays.copyOf(graph[vertex], graph[vertex].length);
        }
        return copy;
    }

    private static void assertResult(boolean expected, int[][] graph, String label) {
        boolean actual = hasCycle(graph);
        if (expected != actual) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(int[][] graph, String label) {
        try {
            hasCycle(graph);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertResult(false, new int[0][], "empty extension"); groups++;
        assertResult(false, graph(1, new int[0][]), "singleton"); groups++;
        assertResult(true, new int[][]{{0}}, "self loop"); groups++;
        assertResult(false, graph(2, new int[][]{{0, 1}}), "one arc"); groups++;
        assertResult(true, graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "directed triangle"); groups++;
        assertResult(false, graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}),
                "diamond DAG"); groups++;
        assertResult(false, graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 1}}),
                "edge to finished branch"); groups++;
        assertResult(true, graph(6, new int[][]{{0, 1}, {3, 4}, {4, 5}, {5, 3}}),
                "disconnected cycle"); groups++;
        assertResult(false, graph(6, new int[][]{{0, 1}, {2, 3}, {2, 4}, {4, 5}}),
                "disconnected DAG"); groups++;
        assertResult(false, graph(2, new int[][]{{0, 1}, {0, 1}}),
                "parallel acyclic arcs"); groups++;
        assertResult(true, graph(2, new int[][]{{0, 1}, {1, 0}}),
                "two vertex cycle"); groups++;

        int[][] longPath = new int[50_000][];
        for (int vertex = 0; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex + 1};
        }
        longPath[longPath.length - 1] = new int[0];
        assertResult(false, longPath, "explicit-stack long path"); groups++;

        int[][] longCycle = deepCopy(longPath);
        longCycle[longCycle.length - 1] = new int[]{0};
        assertResult(true, longCycle, "long back edge"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}}, "endpoint above range"); groups++;
        expectFailure(new int[][]{{-1}}, "negative endpoint"); groups++;

        int[][] ownership = graph(5, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}});
        int[][] before = deepCopy(ownership);
        if (hasCycle(ownership) || hasCycle(ownership) || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;
        int[][] cycle = graph(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 1}});
        assertResult(true, relabel(cycle, new Random(19)), "relabeling"); groups++;
        assertResult(false, new int[][]{{1}, {}, {1}}, "finished-state reuse"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xD1EC7EDL);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int[][] candidate = randomGraph(random.nextInt(9), random);
            int[][] before = deepCopy(candidate);
            boolean actual = hasCycle(candidate);
            if (actual != kahnCycleOracle(candidate)) {
                throw new AssertionError("Kahn trial=" + trial);
            }
            checks++;
            if (actual != transitiveClosureOracle(candidate)) {
                throw new AssertionError("closure trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, candidate)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            if (actual != hasCycle(relabel(candidate, random))) {
                throw new AssertionError("relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphDirectedCycleDfsContracts groups=20 trials=20000 checks="
                + checks);
    }
}
