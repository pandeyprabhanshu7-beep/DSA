import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-22 Kahn topological sorting. */
public final class GraphTopologicalKahnContracts {
    /**
     * One Kahn pass: the FIFO removal prefix and the vertices still blocked when
     * the queue empties. Residual vertices are cycle-affected, not necessarily
     * members of a directed cycle themselves.
     */
    record KahnAnalysis(int[] partialOrder, int[] residualBlocked) {
        KahnAnalysis {
            partialOrder = Arrays.copyOf(partialOrder, partialOrder.length);
            residualBlocked = Arrays.copyOf(residualBlocked, residualBlocked.length);
        }

        @Override public int[] partialOrder() {
            return Arrays.copyOf(partialOrder, partialOrder.length);
        }

        @Override public int[] residualBlocked() {
            return Arrays.copyOf(residualBlocked, residualBlocked.length);
        }

        boolean hasCycle() {
            return residualBlocked.length != 0;
        }

        int[] orderOrEmpty() {
            return hasCycle() ? new int[0] : partialOrder();
        }
    }

    /** Returns Kahn's removal prefix plus the ascending residual blocked set. */
    static KahnAnalysis analyze(int[][] graph) {
        validate(graph);
        int[] indegree = new int[graph.length];
        for (int[] row : graph) {
            for (int neighbor : row) indegree[neighbor]++;
        }

        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] == 0) ready.addLast(vertex);
        }

        int[] order = new int[graph.length];
        int written = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.removeFirst();
            order[written++] = vertex;
            for (int neighbor : graph[vertex]) {
                if (--indegree[neighbor] == 0) ready.addLast(neighbor);
            }
        }

        int residualSize = graph.length - written;
        int[] residual = new int[residualSize];
        int residualIndex = 0;
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] > 0) residual[residualIndex++] = vertex;
        }
        if (residualIndex != residualSize) {
            throw new AssertionError("Kahn partition invariant violated");
        }
        return new KahnAnalysis(Arrays.copyOf(order, written), residual);
    }

    /** Returns one topological order, or an empty array when a directed cycle exists. */
    static int[] topologicalOrder(int[][] graph) {
        return analyze(graph).orderOrEmpty();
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

    private static boolean isValidOrder(int[][] graph, int[] order) {
        if (order.length != graph.length) return false;
        int[] position = new int[graph.length];
        Arrays.fill(position, -1);
        for (int index = 0; index < order.length; index++) {
            int vertex = order[index];
            if (vertex < 0 || vertex >= graph.length || position[vertex] != -1) return false;
            position[vertex] = index;
        }
        for (int vertex = 0; vertex < graph.length; vertex++) {
            for (int neighbor : graph[vertex]) {
                if (position[vertex] >= position[neighbor]) return false;
            }
        }
        return true;
    }

    /** Independent oracle: three-state DFS finds an edge to the active path. */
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

    /** Independent small-graph oracle: a cycle exists iff some vertex reaches itself. */
    private static boolean closureCycleOracle(int[][] graph) {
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

    /** Slow independent oracle: repeatedly rescan all surviving arcs. */
    private static int[] residualByRepeatedScanning(int[][] graph) {
        boolean[] removed = new boolean[graph.length];
        int removedCount = 0;
        while (true) {
            boolean[] ready = new boolean[graph.length];
            int readyCount = 0;
            for (int vertex = 0; vertex < graph.length; vertex++) {
                if (removed[vertex]) continue;
                int incoming = 0;
                for (int from = 0; from < graph.length; from++) {
                    if (removed[from]) continue;
                    for (int neighbor : graph[from]) {
                        if (neighbor == vertex) incoming++;
                    }
                }
                if (incoming == 0) {
                    ready[vertex] = true;
                    readyCount++;
                }
            }
            if (readyCount == 0) break;
            for (int vertex = 0; vertex < graph.length; vertex++) {
                if (ready[vertex]) {
                    removed[vertex] = true;
                    removedCount++;
                }
            }
        }
        int[] residual = new int[graph.length - removedCount];
        int index = 0;
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (!removed[vertex]) residual[index++] = vertex;
        }
        return residual;
    }

    private static boolean isPartition(int vertices, KahnAnalysis analysis) {
        boolean[] seen = new boolean[vertices];
        for (int vertex : analysis.partialOrder()) {
            if (vertex < 0 || vertex >= vertices || seen[vertex]) return false;
            seen[vertex] = true;
        }
        for (int vertex : analysis.residualBlocked()) {
            if (vertex < 0 || vertex >= vertices || seen[vertex]) return false;
            seen[vertex] = true;
        }
        for (boolean present : seen) if (!present) return false;
        return true;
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

    private static void assertExact(int[] expected, int[][] graph, String label) {
        int[] actual = topologicalOrder(graph);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
        if (!isValidOrder(graph, actual)) throw new AssertionError(label + " invalid order");
    }

    private static void assertDag(int[][] graph, String label) {
        int[] actual = topologicalOrder(graph);
        if (!isValidOrder(graph, actual)) {
            throw new AssertionError(label + " invalid=" + Arrays.toString(actual));
        }
    }

    private static void assertCycle(int[][] graph, String label) {
        if (topologicalOrder(graph).length != 0) {
            throw new AssertionError(label + " should reject cycle");
        }
    }

    private static void expectFailure(int[][] graph, String label) {
        try {
            topologicalOrder(graph);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertExact(new int[0], new int[0][], "empty extension"); groups++;
        assertExact(new int[]{0}, new int[][]{{}}, "singleton"); groups++;
        assertCycle(new int[][]{{0}}, "self loop"); groups++;
        assertExact(new int[]{0, 1}, new int[][]{{1}, {}}, "one arc"); groups++;
        assertExact(new int[]{1, 0}, new int[][]{{}, {0}}, "reverse arc"); groups++;
        assertExact(new int[]{0, 1, 2, 3},
                graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}),
                "diamond DAG"); groups++;
        assertExact(new int[]{4, 5, 0, 2, 3, 1},
                new int[][]{{}, {}, {3}, {1}, {0, 1}, {0, 2}}, "official six"); groups++;
        assertExact(new int[]{0, 1, 2, 3}, new int[][]{{}, {}, {}, {}},
                "isolated vertices"); groups++;
        assertCycle(graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "directed triangle"); groups++;
        assertCycle(graph(6, new int[][]{{0, 1}, {3, 4}, {4, 5}, {5, 3}}),
                "disconnected cycle"); groups++;
        assertExact(new int[]{0, 1}, new int[][]{{1, 1}, {}},
                "parallel arcs counted consistently"); groups++;
        assertDag(new int[][]{{1, 2}, {3}, {1}, {}}, "cross edge DAG"); groups++;
        assertDag(graph(6, new int[][]{{0, 1}, {1, 2}, {3, 4}, {4, 5}}),
                "two independent chains"); groups++;

        int[][] longPath = new int[50_000][];
        for (int vertex = 0; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex + 1};
        }
        longPath[longPath.length - 1] = new int[0];
        int[] natural = new int[longPath.length];
        for (int vertex = 0; vertex < natural.length; vertex++) natural[vertex] = vertex;
        assertExact(natural, longPath, "long path"); groups++;

        int[][] longCycle = deepCopy(longPath);
        longCycle[longCycle.length - 1] = new int[]{25_000};
        assertCycle(longCycle, "long back edge"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}}, "endpoint above range"); groups++;
        expectFailure(new int[][]{{-1}}, "negative endpoint"); groups++;

        int[][] ownership = graph(5, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}});
        int[][] before = deepCopy(ownership);
        int[] first = topologicalOrder(ownership);
        int[] second = topologicalOrder(ownership);
        if (!Arrays.equals(first, second) || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;

        KahnAnalysis triangle = analyze(graph(3,
                new int[][]{{0, 1}, {1, 2}, {2, 0}}));
        if (!Arrays.equals(new int[0], triangle.partialOrder())
                || !Arrays.equals(new int[]{0, 1, 2}, triangle.residualBlocked())
                || !triangle.hasCycle()) throw new AssertionError("triangle analysis");
        groups++;

        KahnAnalysis blockedTail = analyze(graph(4,
                new int[][]{{0, 1}, {1, 2}, {2, 1}, {2, 3}}));
        if (!Arrays.equals(new int[]{0}, blockedTail.partialOrder())
                || !Arrays.equals(new int[]{1, 2, 3}, blockedTail.residualBlocked())) {
            throw new AssertionError("cycle-blocked tail analysis");
        }
        groups++;

        KahnAnalysis disconnected = analyze(graph(5,
                new int[][]{{0, 1}, {2, 3}, {3, 2}, {3, 4}}));
        if (!Arrays.equals(new int[]{0, 1}, disconnected.partialOrder())
                || !Arrays.equals(new int[]{2, 3, 4}, disconnected.residualBlocked())) {
            throw new AssertionError("disconnected residual analysis");
        }
        groups++;

        int[] leakedPrefix = disconnected.partialOrder();
        int[] leakedResidual = disconnected.residualBlocked();
        leakedPrefix[0] = 99;
        leakedResidual[0] = 99;
        if (!Arrays.equals(new int[]{0, 1}, disconnected.partialOrder())
                || !Arrays.equals(new int[]{2, 3, 4}, disconnected.residualBlocked())) {
            throw new AssertionError("analysis ownership");
        }
        groups++;
        if (groups != 24) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0x70F022L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int[][] candidate = randomGraph(random.nextInt(9), random);
            int[][] before = deepCopy(candidate);
            KahnAnalysis analysis = analyze(candidate);
            int[] actual = topologicalOrder(candidate);
            boolean cyclic = dfsCycleOracle(candidate);
            boolean producedAll = actual.length == candidate.length;
            if (cyclic == producedAll || (!cyclic && !isValidOrder(candidate, actual))) {
                throw new AssertionError("DFS/order trial=" + trial);
            }
            checks++;
            if (cyclic != closureCycleOracle(candidate)) {
                throw new AssertionError("closure trial=" + trial);
            }
            checks++;
            if (analysis.hasCycle() != cyclic
                    || !Arrays.equals(analysis.residualBlocked(),
                            residualByRepeatedScanning(candidate))) {
                throw new AssertionError("residual oracle trial=" + trial);
            }
            checks++;
            if (!isPartition(candidate.length, analysis)
                    || (!cyclic && !Arrays.equals(actual, analysis.partialOrder()))) {
                throw new AssertionError("analysis partition trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, candidate)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            int[] newLabel = permutation(candidate.length, random);
            int[][] relabeled = relabel(candidate, newLabel);
            int[] relabeledOrder = topologicalOrder(relabeled);
            boolean relabeledAll = relabeledOrder.length == relabeled.length;
            if (cyclic == relabeledAll
                    || (!cyclic && !isValidOrder(relabeled, relabeledOrder))) {
                throw new AssertionError("relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphTopologicalKahnContracts groups=24 trials=20000 checks="
                + checks);
    }
}
