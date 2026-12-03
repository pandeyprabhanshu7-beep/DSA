import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-23 directed-cycle detection via Kahn. */
public final class GraphDirectedCycleKahnContracts {
    static boolean hasDirectedCycle(int[][] graph) {
        validate(graph);
        int[] indegree = new int[graph.length];
        for (int[] row : graph) {
            for (int neighbor : row) indegree[neighbor]++;
        }

        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] == 0) ready.addLast(vertex);
        }

        int processed = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.removeFirst();
            processed++;
            for (int neighbor : graph[vertex]) {
                if (--indegree[neighbor] == 0) ready.addLast(neighbor);
            }
        }
        return processed != graph.length;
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

    private static boolean dfsCycleOracle(int[][] graph) {
        byte[] state = new byte[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (state[vertex] == 0 && dfsCycleFrom(vertex, graph, state)) return true;
        }
        return false;
    }

    private static boolean dfsCycleFrom(int vertex, int[][] graph, byte[] state) {
        state[vertex] = 1;
        for (int neighbor : graph[vertex]) {
            if (state[neighbor] == 1) return true;
            if (state[neighbor] == 0 && dfsCycleFrom(neighbor, graph, state)) return true;
        }
        state[vertex] = 2;
        return false;
    }

    private static boolean closureCycleOracle(int[][] graph) {
        boolean[][] reaches = new boolean[graph.length][graph.length];
        for (int from = 0; from < graph.length; from++) {
            for (int to : graph[from]) reaches[from][to] = true;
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
        boolean actual = hasDirectedCycle(graph);
        if (actual != expected) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(int[][] graph, String label) {
        try {
            hasDirectedCycle(graph);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertResult(false, new int[0][], "empty graph"); groups++;
        assertResult(false, new int[][]{{}}, "singleton"); groups++;
        assertResult(true, new int[][]{{0}}, "self loop"); groups++;
        assertResult(false, new int[][]{{1}, {}}, "one arc"); groups++;
        assertResult(false, new int[][]{{}, {0}}, "reverse arc"); groups++;
        assertResult(false, graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}),
                "diamond DAG"); groups++;
        assertResult(false, new int[][]{{}, {}, {3}, {1}, {0, 1}, {0, 2}},
                "official six DAG"); groups++;
        assertResult(false, new int[][]{{}, {}, {}, {}}, "isolated vertices"); groups++;
        assertResult(true, graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "directed triangle"); groups++;
        assertResult(true, graph(6, new int[][]{{0, 1}, {3, 4}, {4, 5}, {5, 3}}),
                "disconnected cycle"); groups++;
        assertResult(false, new int[][]{{1, 1}, {}}, "parallel arcs"); groups++;
        assertResult(false, new int[][]{{1, 2}, {3}, {1}, {}}, "cross-edge DAG"); groups++;
        assertResult(false, graph(6, new int[][]{{0, 1}, {1, 2}, {3, 4}, {4, 5}}),
                "two chains"); groups++;

        int[][] longPath = new int[50_000][];
        for (int vertex = 0; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex + 1};
        }
        longPath[longPath.length - 1] = new int[0];
        assertResult(false, longPath, "long path"); groups++;

        int[][] longCycle = deepCopy(longPath);
        longCycle[longCycle.length - 1] = new int[]{25_000};
        assertResult(true, longCycle, "long back edge"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}}, "endpoint above range"); groups++;
        expectFailure(new int[][]{{-1}}, "negative endpoint"); groups++;

        int[][] ownership = graph(5, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}});
        int[][] before = deepCopy(ownership);
        boolean first = hasDirectedCycle(ownership);
        boolean second = hasDirectedCycle(ownership);
        if (first || second || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xD1EC7C23L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int[][] candidate = randomGraph(random.nextInt(9), random);
            int[][] before = deepCopy(candidate);
            boolean actual = hasDirectedCycle(candidate);
            if (actual != dfsCycleOracle(candidate)) {
                throw new AssertionError("DFS oracle trial=" + trial);
            }
            checks++;
            if (actual != closureCycleOracle(candidate)) {
                throw new AssertionError("closure oracle trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, candidate)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            int[][] relabeled = relabel(candidate, permutation(candidate.length, random));
            if (actual != hasDirectedCycle(relabeled)) {
                throw new AssertionError("relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphDirectedCycleKahnContracts groups=20 trials=20000 checks="
                + checks);
    }
}
