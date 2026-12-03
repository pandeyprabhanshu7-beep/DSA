import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-25 reverse-Kahn safe states. */
public final class GraphEventualSafeKahnContracts {
    /** Returns every eventual safe vertex in ascending order. */
    static int[] eventualSafeNodes(int[][] graph) {
        validate(graph);
        List<List<Integer>> reverse = new ArrayList<>(graph.length);
        for (int vertex = 0; vertex < graph.length; vertex++) reverse.add(new ArrayList<>());

        int[] remaining = new int[graph.length];
        for (int from = 0; from < graph.length; from++) {
            remaining[from] = graph[from].length;
            for (int to : graph[from]) reverse.get(to).add(from);
        }

        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (remaining[vertex] == 0) ready.addLast(vertex);
        }

        boolean[] safe = new boolean[graph.length];
        while (!ready.isEmpty()) {
            int removed = ready.removeFirst();
            safe[removed] = true;
            for (int predecessor : reverse.get(removed)) {
                if (--remaining[predecessor] == 0) ready.addLast(predecessor);
            }
        }
        return listed(safe);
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

    /** Independent oracle: four-state DFS classifies each start by cycle reachability. */
    private static int[] dfsOracle(int[][] graph) {
        byte[] state = new byte[graph.length]; // 0 unseen, 1 active, 2 safe, 3 unsafe
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (state[vertex] == 0) dfsSafe(vertex, graph, state);
        }
        boolean[] safe = new boolean[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) safe[vertex] = state[vertex] == 2;
        return listed(safe);
    }

    private static boolean dfsSafe(int vertex, int[][] graph, byte[] state) {
        if (state[vertex] == 1 || state[vertex] == 3) return false;
        if (state[vertex] == 2) return true;
        state[vertex] = 1;
        for (int neighbor : graph[vertex]) {
            if (!dfsSafe(neighbor, graph, state)) {
                state[vertex] = 3;
                return false;
            }
        }
        state[vertex] = 2;
        return true;
    }

    /** Independent small-graph oracle: unsafe means reaching a self-reachable vertex. */
    private static int[] closureOracle(int[][] graph) {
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
        assertResult(new int[]{4},
                new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}, "sample two"); groups++;
        assertResult(new int[]{3}, new int[][]{{1}, {2}, {0, 3}, {}}, "cycle with exit"); groups++;
        assertResult(new int[]{0, 1, 2, 3},
                new int[][]{{1, 2}, {3}, {3}, {}}, "diamond DAG"); groups++;
        assertResult(new int[]{0, 1}, new int[][]{{1, 1}, {}}, "parallel safe arcs"); groups++;
        assertResult(new int[]{0, 1}, new int[][]{{1, 1}, {}, {2}, {1, 2}},
                "parallel and self-loop components"); groups++;
        assertResult(new int[0], graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "directed triangle"); groups++;
        assertResult(new int[]{0, 1, 5},
                graph(6, new int[][]{{0, 1}, {2, 3}, {3, 4}, {4, 2}}),
                "disconnected cycle"); groups++;

        int[][] longPath = new int[50_000][];
        for (int vertex = 0; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex + 1};
        }
        longPath[longPath.length - 1] = new int[0];
        int[] all = new int[longPath.length];
        for (int vertex = 0; vertex < all.length; vertex++) all[vertex] = vertex;
        assertResult(all, longPath, "long safe path"); groups++;

        int[][] longCycle = deepCopy(longPath);
        longCycle[longCycle.length - 1] = new int[]{25_000};
        assertResult(new int[0], longCycle, "long closing cycle"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}}, "endpoint above range"); groups++;
        expectFailure(new int[][]{{-1}}, "negative endpoint"); groups++;

        int[][] ownership = {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        int[][] before = deepCopy(ownership);
        int[] first = eventualSafeNodes(ownership);
        int[] second = eventualSafeNodes(ownership);
        if (!Arrays.equals(first, second) || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;
        assertResult(new int[]{1}, new int[][]{{1, 2}, {}, {2}},
                "one safe and one unsafe branch"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0x5AFE25L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int[][] candidate = randomGraph(random.nextInt(9), random);
            int[][] before = deepCopy(candidate);
            int[] actual = eventualSafeNodes(candidate);
            if (!Arrays.equals(actual, dfsOracle(candidate))) {
                throw new AssertionError("DFS trial=" + trial);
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
        System.out.println("PASS GraphEventualSafeKahnContracts groups=20 trials=20000 checks="
                + checks);
    }
}
