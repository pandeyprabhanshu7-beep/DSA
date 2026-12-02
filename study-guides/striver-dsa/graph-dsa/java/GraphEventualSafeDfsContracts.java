import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-20 eventual-safe DFS state. */
public final class GraphEventualSafeDfsContracts {
    private static final byte UNSEEN = 0;
    private static final byte ACTIVE = 1;
    private static final byte SAFE = 2;
    private static final byte UNSAFE = 3;

    private static final class Frame {
        final int vertex;
        int nextNeighbor;

        Frame(int vertex) {
            this.vertex = vertex;
        }
    }

    /** Returns every safe vertex in ascending order for a validated directed graph. */
    static int[] eventualSafeNodes(int[][] graph) {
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
                    state[frame.vertex] = SAFE;
                    stack.pop();
                    continue;
                }

                int neighbor = graph[frame.vertex][frame.nextNeighbor++];
                if (state[neighbor] == SAFE) continue;
                if (state[neighbor] == UNSEEN) {
                    state[neighbor] = ACTIVE;
                    stack.push(new Frame(neighbor));
                    continue;
                }

                // The active path reaches a cycle or an already-proved unsafe suffix.
                while (!stack.isEmpty()) state[stack.pop().vertex] = UNSAFE;
            }
        }

        int count = 0;
        for (byte value : state) if (value == SAFE) count++;
        int[] answer = new int[count];
        int next = 0;
        for (int vertex = 0; vertex < state.length; vertex++) {
            if (state[vertex] == SAFE) answer[next++] = vertex;
        }
        return answer;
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

    /** Independent oracle: reverse Kahn elimination removes exactly the safe vertices. */
    private static int[] reverseKahnOracle(int[][] graph) {
        List<List<Integer>> reverse = new ArrayList<>(graph.length);
        for (int vertex = 0; vertex < graph.length; vertex++) reverse.add(new ArrayList<>());
        int[] outdegree = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            outdegree[vertex] = graph[vertex].length;
            for (int neighbor : graph[vertex]) reverse.get(neighbor).add(vertex);
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (outdegree[vertex] == 0) queue.addLast(vertex);
        }
        boolean[] safe = new boolean[graph.length];
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            safe[vertex] = true;
            for (int predecessor : reverse.get(vertex)) {
                if (--outdegree[predecessor] == 0) queue.addLast(predecessor);
            }
        }
        return listed(safe);
    }

    /** Independent small-graph oracle: unsafe means reaching any self-reachable vertex. */
    private static int[] closureOracle(int[][] graph) {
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
        boolean[] safe = new boolean[graph.length];
        Arrays.fill(safe, true);
        for (int from = 0; from < graph.length; from++) {
            for (int cycle = 0; cycle < graph.length; cycle++) {
                if (reaches[cycle][cycle] && (from == cycle || reaches[from][cycle])) {
                    safe[from] = false;
                    break;
                }
            }
        }
        return listed(safe);
    }

    private static int[] listed(boolean[] included) {
        int count = 0;
        for (boolean value : included) if (value) count++;
        int[] answer = new int[count];
        int next = 0;
        for (int vertex = 0; vertex < included.length; vertex++) {
            if (included[vertex]) answer[next++] = vertex;
        }
        return answer;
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

    private static int[] permutation(int length, Random random) {
        int[] newLabel = new int[length];
        for (int vertex = 0; vertex < length; vertex++) newLabel[vertex] = vertex;
        for (int index = length - 1; index > 0; index--) {
            int swapWith = random.nextInt(index + 1);
            int temporary = newLabel[index];
            newLabel[index] = newLabel[swapWith];
            newLabel[swapWith] = temporary;
        }
        return newLabel;
    }

    private static int[][] relabel(int[][] graph, int[] newLabel) {
        int[][] relabeled = new int[graph.length][];
        for (int oldVertex = 0; oldVertex < graph.length; oldVertex++) {
            int newVertex = newLabel[oldVertex];
            relabeled[newVertex] = new int[graph[oldVertex].length];
            for (int index = 0; index < graph[oldVertex].length; index++) {
                relabeled[newVertex][index] = newLabel[graph[oldVertex][index]];
            }
        }
        return relabeled;
    }

    private static boolean[] membership(int length, int[] vertices) {
        boolean[] included = new boolean[length];
        for (int vertex : vertices) included[vertex] = true;
        return included;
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

    private static void assertResult(int[] expected, int[][] graph, String label) {
        int[] actual = eventualSafeNodes(graph);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
    }

    private static void expectFailure(int[][] graph, String label) {
        try {
            eventualSafeNodes(graph);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertResult(new int[0], new int[0][], "empty extension"); groups++;
        assertResult(new int[]{0}, new int[][]{{}}, "terminal singleton"); groups++;
        assertResult(new int[0], new int[][]{{0}}, "self loop"); groups++;
        assertResult(new int[]{0, 1}, new int[][]{{1}, {}}, "simple edge"); groups++;
        assertResult(new int[]{2, 4, 5, 6},
                new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}, "sample one"); groups++;
        assertResult(new int[]{0, 1, 2, 3},
                graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}), "DAG"); groups++;
        assertResult(new int[0], graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "directed triangle"); groups++;
        assertResult(new int[]{2}, graph(3, new int[][]{{0, 1}, {1, 0}, {1, 2}}),
                "cycle with terminal exit"); groups++;
        assertResult(new int[]{1}, new int[][]{{1, 2}, {}, {2}},
                "one safe and one unsafe branch"); groups++;
        assertResult(new int[]{0, 1, 5},
                graph(6, new int[][]{{0, 1}, {2, 3}, {3, 4}, {4, 2}}),
                "disconnected cycle"); groups++;
        assertResult(new int[]{0, 1}, new int[][]{{1, 1}, {}}, "parallel safe arcs"); groups++;
        assertResult(new int[0], new int[][]{{0, 0}}, "parallel self loops"); groups++;
        assertResult(new int[]{0, 1, 2, 3}, new int[][]{{1, 2}, {3}, {1}, {}},
                "cross edge into safe work"); groups++;
        assertResult(new int[]{4}, new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}},
                "sample two"); groups++;

        int[][] longPath = new int[50_000][];
        for (int vertex = 0; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex + 1};
        }
        longPath[longPath.length - 1] = new int[0];
        int[] all = new int[longPath.length];
        for (int vertex = 0; vertex < all.length; vertex++) all[vertex] = vertex;
        assertResult(all, longPath, "explicit-stack long path"); groups++;

        int[][] longCycle = deepCopy(longPath);
        longCycle[longCycle.length - 1] = new int[]{25_000};
        assertResult(new int[0], longCycle, "long reachable cycle"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}}, "endpoint above range"); groups++;
        expectFailure(new int[][]{{-1}}, "negative endpoint"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0x5AFE20L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int[][] candidate = randomGraph(random.nextInt(9), random);
            int[][] before = deepCopy(candidate);
            int[] actual = eventualSafeNodes(candidate);
            if (!Arrays.equals(actual, reverseKahnOracle(candidate))) {
                throw new AssertionError("reverse-Kahn trial=" + trial);
            }
            checks++;
            if (!Arrays.equals(actual, closureOracle(candidate))) {
                throw new AssertionError("closure trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, candidate)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            int[] newLabel = permutation(candidate.length, random);
            boolean[] oldSafe = membership(candidate.length, actual);
            boolean[] newSafe = membership(candidate.length,
                    eventualSafeNodes(relabel(candidate, newLabel)));
            for (int oldVertex = 0; oldVertex < candidate.length; oldVertex++) {
                if (oldSafe[oldVertex] != newSafe[newLabel[oldVertex]]) {
                    throw new AssertionError("relabel trial=" + trial);
                }
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphEventualSafeDfsContracts groups=20 trials=20000 checks="
                + checks);
    }
}
