import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable multigraph bridge contract and independent edge-deletion oracle for G-55. */
public final class GraphBridgesContracts {
    private GraphBridgesContracts() {}

    public record Pair(int first, int second) {}
    private record Edge(int to, int id) {}
    private record Analysis(List<Pair> bridges, int[] discovery, int[] low,
            int roots, int adjacencyScans, int treeEdges, int parentSkips,
            int visitedEntries) {}

    private static final class Frame {
        private final int vertex;
        private final int parent;
        private final int parentEdge;
        private int nextIndex;

        private Frame(int vertex, int parent, int parentEdge) {
            this.vertex = vertex;
            this.parent = parent;
            this.parentEdge = parentEdge;
        }
    }

    public static List<Pair> findBridges(int vertexCount, int[][] edges) {
        return analyze(vertexCount, edges).bridges();
    }

    private static Analysis analyze(int vertexCount, int[][] edges) {
        validate(vertexCount, edges);
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (int id = 0; id < edges.length; id++) {
            int first = edges[id][0];
            int second = edges[id][1];
            graph.get(first).add(new Edge(second, id));
            graph.get(second).add(new Edge(first, id));
        }

        int[] discovery = new int[vertexCount];
        int[] low = new int[vertexCount];
        Arrays.fill(discovery, -1);
        int timer = 0;
        int roots = 0;
        int adjacencyScans = 0;
        int treeEdges = 0;
        int parentSkips = 0;
        int visitedEntries = 0;
        List<Pair> bridges = new ArrayList<>();
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < vertexCount; start++) {
            if (discovery[start] != -1) continue;
            roots++;
            discovery[start] = low[start] = timer++;
            stack.push(new Frame(start, -1, -1));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                List<Edge> neighbors = graph.get(frame.vertex);
                if (frame.nextIndex < neighbors.size()) {
                    Edge edge = neighbors.get(frame.nextIndex++);
                    adjacencyScans++;
                    if (edge.id() == frame.parentEdge) {
                        parentSkips++;
                        continue;
                    }

                    int next = edge.to();
                    if (discovery[next] == -1) {
                        treeEdges++;
                        discovery[next] = low[next] = timer++;
                        stack.push(new Frame(next, frame.vertex, edge.id()));
                    } else {
                        visitedEntries++;
                        low[frame.vertex] = Math.min(low[frame.vertex], discovery[next]);
                    }
                    continue;
                }

                stack.pop();
                if (frame.parent != -1) {
                    low[frame.parent] = Math.min(low[frame.parent], low[frame.vertex]);
                    if (low[frame.vertex] > discovery[frame.parent]) {
                        bridges.add(normalized(frame.parent, frame.vertex));
                    }
                }
            }
        }

        bridges.sort(Comparator.comparingInt(Pair::first).thenComparingInt(Pair::second));
        return new Analysis(List.copyOf(bridges), discovery, low, roots, adjacencyScans,
                treeEdges, parentSkips, visitedEntries);
    }

    private static Pair normalized(int first, int second) {
        return first <= second ? new Pair(first, second) : new Pair(second, first);
    }

    private static void validate(int vertexCount, int[][] edges) {
        if (vertexCount < 1 || vertexCount > 100_000) {
            throw new IllegalArgumentException("vertex count must be inside 1..100000");
        }
        if (edges == null || edges.length > 200_000) {
            throw new IllegalArgumentException("edge table must be non-null with at most 200000 rows");
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge must contain two endpoints");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("endpoints must be inside 0..V-1");
            }
        }
    }

    /** Independent oracle: recount components after deleting each exact edge occurrence. */
    private static List<Pair> deletionOracle(int vertexCount, int[][] edges) {
        int baseline = components(vertexCount, edges, -1);
        List<Pair> answer = new ArrayList<>();
        for (int skipped = 0; skipped < edges.length; skipped++) {
            if (components(vertexCount, edges, skipped) > baseline) {
                answer.add(normalized(edges[skipped][0], edges[skipped][1]));
            }
        }
        answer.sort(Comparator.comparingInt(Pair::first).thenComparingInt(Pair::second));
        return List.copyOf(answer);
    }

    private static int components(int vertexCount, int[][] edges, int skippedEdge) {
        List<List<Integer>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (int id = 0; id < edges.length; id++) {
            if (id == skippedEdge) continue;
            int first = edges[id][0];
            int second = edges[id][1];
            graph.get(first).add(second);
            graph.get(second).add(first);
        }
        boolean[] seen = new boolean[vertexCount];
        Deque<Integer> queue = new ArrayDeque<>();
        int count = 0;
        for (int start = 0; start < vertexCount; start++) {
            if (seen[start]) continue;
            count++;
            seen[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int next : graph.get(current)) {
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.addLast(next);
                    }
                }
            }
        }
        return count;
    }

    private static int[][] copy(int[][] edges) {
        if (edges == null) return null;
        int[][] result = new int[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            result[index] = edges[index] == null ? null : edges[index].clone();
        }
        return result;
    }

    private static int[][] shuffled(int[][] edges, Random random) {
        int[][] result = copy(edges);
        for (int index = result.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = result[index];
            result[index] = result[other];
            result[other] = temporary;
        }
        return result;
    }

    private static int[][] reversedOrientations(int[][] edges) {
        int[][] result = copy(edges);
        for (int[] edge : result) {
            int temporary = edge[0];
            edge[0] = edge[1];
            edge[1] = temporary;
        }
        return result;
    }

    private static int[][] withSelfLoop(int[][] edges, int vertex) {
        int[][] result = Arrays.copyOf(copy(edges), edges.length + 1);
        result[result.length - 1] = new int[]{vertex, vertex};
        return result;
    }

    private static int[][] relabel(int[][] edges, int[] labels) {
        int[][] result = new int[edges.length][2];
        for (int index = 0; index < edges.length; index++) {
            result[index][0] = labels[edges[index][0]];
            result[index][1] = labels[edges[index][1]];
        }
        return result;
    }

    private static int[] randomPermutation(int size, Random random) {
        int[] result = new int[size];
        for (int index = 0; index < size; index++) result[index] = index;
        for (int index = size - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int temporary = result[index];
            result[index] = result[other];
            result[other] = temporary;
        }
        return result;
    }

    private static void expectEquals(String label, List<Pair> expected, List<Pair> actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void expectThrows(String label, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(label + ": expected IllegalArgumentException");
    }

    private static List<Pair> pairs(int... endpoints) {
        List<Pair> result = new ArrayList<>();
        for (int index = 0; index < endpoints.length; index += 2) {
            result.add(normalized(endpoints[index], endpoints[index + 1]));
        }
        result.sort(Comparator.comparingInt(Pair::first).thenComparingInt(Pair::second));
        return List.copyOf(result);
    }

    private static void checkTransitionAccounting(
            String label, Analysis analysis, int vertexCount, int edgeCount) {
        int expectedTreeEdges = vertexCount - analysis.roots();
        int expectedVisitedEntries = 2 * edgeCount - 2 * expectedTreeEdges;
        if (analysis.adjacencyScans() != 2 * edgeCount
                || analysis.treeEdges() != expectedTreeEdges
                || analysis.parentSkips() != expectedTreeEdges
                || analysis.visitedEntries() != expectedVisitedEntries
                || analysis.treeEdges() + analysis.parentSkips() + analysis.visitedEntries()
                        != analysis.adjacencyScans()) {
            throw new AssertionError(label + " transition accounting: " + analysis);
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("triangle tail", pairs(1, 3), findBridges(4,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}})); groups++;
        expectEquals("cycle", List.of(), findBridges(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}})); groups++;
        expectEquals("chain", pairs(0, 1, 1, 2, 2, 3), findBridges(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}})); groups++;
        expectEquals("parallel pair", List.of(), findBridges(2,
                new int[][]{{0, 1}, {0, 1}})); groups++;
        expectEquals("disconnected", pairs(3, 4), findBridges(5,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {3, 4}})); groups++;
        expectEquals("self-loop and edge", pairs(0, 1), findBridges(2,
                new int[][]{{0, 0}, {0, 1}})); groups++;
        expectEquals("singleton", List.of(), findBridges(1, new int[][]{})); groups++;
        expectEquals("singleton loop", List.of(), findBridges(1, new int[][]{{0, 0}})); groups++;
        expectEquals("two cycle blocks", pairs(1, 3, 3, 4), findBridges(5,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}, {3, 4}})); groups++;

        Analysis sourceCertificate = analyze(4,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}});
        expectEquals("supplemental source bridge", pairs(1, 3), sourceCertificate.bridges());
        if (!Arrays.equals(sourceCertificate.discovery(), new int[]{0, 1, 2, 3})
                || !Arrays.equals(sourceCertificate.low(), new int[]{0, 0, 0, 3})) {
            throw new AssertionError("supplemental source low-link certificate");
        }
        checkTransitionAccounting("supplemental source", sourceCertificate, 4, 4);
        groups++;

        Analysis occurrenceAccounting = analyze(4,
                new int[][]{{0, 1}, {0, 1}, {2, 2}});
        expectEquals("parallel/self-loop accounting bridges", List.of(),
                occurrenceAccounting.bridges());
        checkTransitionAccounting("parallel/self-loop", occurrenceAccounting, 4, 3);
        groups++;

        expectThrows("zero vertices", () -> findBridges(0, new int[][]{})); groups++;
        expectThrows("above vertex maximum", () -> findBridges(100_001, new int[][]{})); groups++;
        expectThrows("null edges", () -> findBridges(1, null)); groups++;
        expectThrows("too many edges", () -> findBridges(1, new int[200_001][2])); groups++;
        expectThrows("null edge", () -> findBridges(1, new int[][]{null})); groups++;
        expectThrows("bad edge shape", () -> findBridges(1, new int[][]{{0}})); groups++;
        expectThrows("negative endpoint", () -> findBridges(1, new int[][]{{-1, 0}})); groups++;
        expectThrows("endpoint above maximum", () -> findBridges(1, new int[][]{{0, 1}})); groups++;

        int[][] chain = new int[99_999][2];
        for (int vertex = 0; vertex < chain.length; vertex++) chain[vertex] = new int[]{vertex, vertex + 1};
        if (findBridges(100_000, chain).size() != 99_999) throw new AssertionError("deep chain boundary");
        groups++;
        int[][] cycle = Arrays.copyOf(chain, 100_000);
        cycle[cycle.length - 1] = new int[]{99_999, 0};
        expectEquals("large cycle boundary", List.of(), findBridges(100_000, cycle)); groups++;
        int[][] readOnly = {{0, 1}, {1, 2}, {2, 0}, {1, 3}};
        int[][] snapshot = copy(readOnly);
        findBridges(4, readOnly);
        if (!Arrays.deepEquals(snapshot, readOnly)) throw new AssertionError("read-only deterministic input");
        groups++;

        if (groups != 22) throw new AssertionError("expected 22 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static void checkDiscoveryPermutation(Analysis analysis, int vertexCount, int trial) {
        boolean[] seen = new boolean[vertexCount];
        for (int time : analysis.discovery()) {
            if (time < 0 || time >= vertexCount || seen[time]) {
                throw new AssertionError("discovery permutation trial " + trial);
            }
            seen[time] = true;
        }
    }

    private static void checkLowBounds(Analysis analysis, int trial) {
        for (int vertex = 0; vertex < analysis.low().length; vertex++) {
            int low = analysis.low()[vertex];
            if (low < 0 || low > analysis.discovery()[vertex]) {
                throw new AssertionError("low-link bounds trial " + trial + " vertex " + vertex);
            }
        }
    }

    private static int[][] randomEdges(int vertexCount, Random random) {
        int count = random.nextInt(vertexCount * vertexCount * 2 + 1);
        int[][] edges = new int[count][2];
        for (int index = 0; index < count; index++) {
            edges[index][0] = random.nextInt(vertexCount);
            edges[index][1] = random.nextInt(vertexCount);
        }
        return edges;
    }

    private static void randomizedChecks() {
        Random random = new Random(0x55B71D63L);
        int datasets = 20_000;
        long assertions = 0;
        for (int trial = 0; trial < datasets; trial++) {
            int vertexCount = 1 + random.nextInt(8);
            int[][] edges = randomEdges(vertexCount, random);
            int[][] snapshot = copy(edges);
            Analysis analysis = analyze(vertexCount, edges);
            List<Pair> actual = analysis.bridges();
            expectEquals("oracle trial " + trial, deletionOracle(vertexCount, edges), actual); assertions++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial " + trial);
            assertions++;
            checkDiscoveryPermutation(analysis, vertexCount, trial); assertions++;
            checkLowBounds(analysis, trial); assertions++;
            checkTransitionAccounting("trial " + trial, analysis, vertexCount, edges.length);
            assertions++;
            expectEquals("edge-order trial " + trial, actual,
                    findBridges(vertexCount, shuffled(edges, random))); assertions++;
            expectEquals("orientation trial " + trial, actual,
                    findBridges(vertexCount, reversedOrientations(edges))); assertions++;
            expectEquals("self-loop trial " + trial, actual,
                    findBridges(vertexCount, withSelfLoop(edges, random.nextInt(vertexCount)))); assertions++;
            if (findBridges(vertexCount, relabel(edges, randomPermutation(vertexCount, random))).size()
                    != actual.size()) throw new AssertionError("relabel trial " + trial);
            assertions++;
        }
        if (assertions != 180_000) throw new AssertionError("unexpected randomized assertion count");
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
