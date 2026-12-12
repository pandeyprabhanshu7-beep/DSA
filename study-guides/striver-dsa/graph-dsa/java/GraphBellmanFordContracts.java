import java.util.Arrays;
import java.util.Random;

/** Executable contract and independent checks for G-41 Bellman-Ford. */
public final class GraphBellmanFordContracts {
    public static final long UNREACHABLE = Long.MAX_VALUE;

    public record Result(long[] distances, boolean hasReachableNegativeCycle) {
        public Result {
            distances = distances.clone();
        }

        @Override
        public long[] distances() {
            return distances.clone();
        }
    }

    private record Run(
            Result result,
            int completedMainPasses,
            long mainEdgeScans,
            long mainReachableChecks,
            long mainUnreachableSkips,
            long mainRelaxations,
            long lastMainPassRelaxations,
            long detectionEdgeScans,
            long detectionReachableChecks,
            long detectionUnreachableSkips,
            long detectionRelaxableEdges,
            boolean stoppedAtFixedPoint) {}

    private GraphBellmanFordContracts() {}

    public static Result bellmanFord(int vertexCount, int[][] edges, int source) {
        return run(vertexCount, edges, source).result();
    }

    /** Runs the checked core and retains the exact full-pass scan certificate. */
    private static Run run(int vertexCount, int[][] edges, int source) {
        validate(vertexCount, edges, source);
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, UNREACHABLE);
        distance[source] = 0L;

        int completedMainPasses = 0;
        long mainEdgeScans = 0L;
        long mainReachableChecks = 0L;
        long mainUnreachableSkips = 0L;
        long mainRelaxations = 0L;
        long lastMainPassRelaxations = 0L;
        boolean stoppedAtFixedPoint = false;

        for (int pass = 1; pass < vertexCount; pass++) {
            boolean changed = false;
            long passRelaxations = 0L;
            for (int[] edge : edges) {
                mainEdgeScans++;
                int from = edge[0];
                int to = edge[1];
                if (distance[from] == UNREACHABLE) {
                    mainUnreachableSkips++;
                    continue;
                }
                mainReachableChecks++;
                long candidate = Math.addExact(distance[from], (long) edge[2]);
                if (candidate < distance[to]) {
                    distance[to] = candidate;
                    changed = true;
                    passRelaxations++;
                    mainRelaxations++;
                }
            }
            completedMainPasses++;
            lastMainPassRelaxations = passRelaxations;
            if (!changed) {
                stoppedAtFixedPoint = true;
                break;
            }
        }

        long detectionEdgeScans = 0L;
        long detectionReachableChecks = 0L;
        long detectionUnreachableSkips = 0L;
        long detectionRelaxableEdges = 0L;
        for (int[] edge : edges) {
            detectionEdgeScans++;
            int from = edge[0];
            int to = edge[1];
            if (distance[from] == UNREACHABLE) {
                detectionUnreachableSkips++;
                continue;
            }
            detectionReachableChecks++;
            long candidate = Math.addExact(distance[from], (long) edge[2]);
            if (candidate < distance[to]) {
                detectionRelaxableEdges++;
            }
        }
        return new Run(
                new Result(distance, detectionRelaxableEdges > 0L),
                completedMainPasses,
                mainEdgeScans,
                mainReachableChecks,
                mainUnreachableSkips,
                mainRelaxations,
                lastMainPassRelaxations,
                detectionEdgeScans,
                detectionReachableChecks,
                detectionUnreachableSkips,
                detectionRelaxableEdges,
                stoppedAtFixedPoint);
    }

    private static void validate(int vertexCount, int[][] edges, int source) {
        if (vertexCount <= 0) {
            throw new IllegalArgumentException("vertexCount must be positive");
        }
        if (source < 0 || source >= vertexCount) {
            throw new IllegalArgumentException("source must be inside 0..vertexCount-1");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges must not be null");
        }
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge " + index + " must contain [from,to,weight]");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount
                    || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("edge endpoint outside 0..vertexCount-1");
            }
        }
    }

    /** Independent all-pairs dynamic-programming oracle for small graphs. */
    private static Result floydWarshallOracle(int vertexCount, int[][] edges, int source) {
        validate(vertexCount, edges, source);
        long[][] distance = new long[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            Arrays.fill(distance[from], UNREACHABLE);
            distance[from][from] = 0L;
        }
        for (int[] edge : edges) {
            distance[edge[0]][edge[1]] = Math.min(distance[edge[0]][edge[1]], (long) edge[2]);
        }

        for (int middle = 0; middle < vertexCount; middle++) {
            for (int from = 0; from < vertexCount; from++) {
                if (distance[from][middle] == UNREACHABLE) {
                    continue;
                }
                for (int to = 0; to < vertexCount; to++) {
                    if (distance[middle][to] == UNREACHABLE) {
                        continue;
                    }
                    long candidate = Math.addExact(
                            distance[from][middle], distance[middle][to]);
                    if (candidate < distance[from][to]) {
                        distance[from][to] = candidate;
                    }
                }
            }
        }

        boolean hasReachableNegativeCycle = false;
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (distance[source][vertex] != UNREACHABLE && distance[vertex][vertex] < 0L) {
                hasReachableNegativeCycle = true;
                break;
            }
        }
        return new Result(distance[source], hasReachableNegativeCycle);
    }

    private static int[][] randomGraph(Random random, int vertexCount) {
        int edgeCount = random.nextInt(vertexCount * vertexCount + 5);
        int[][] edges = new int[edgeCount][3];
        for (int index = 0; index < edgeCount; index++) {
            edges[index][0] = random.nextInt(vertexCount);
            edges[index][1] = random.nextInt(vertexCount);
            edges[index][2] = random.nextInt(19) - 9;
        }
        return edges;
    }

    private static int[][] deepCopy(int[][] input) {
        int[][] copy = new int[input.length][];
        for (int index = 0; index < input.length; index++) {
            copy[index] = input[index].clone();
        }
        return copy;
    }

    private static int[][] shuffledCopy(int[][] input, Random random) {
        int[][] copy = deepCopy(input);
        for (int index = copy.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = copy[index];
            copy[index] = copy[other];
            copy[other] = temporary;
        }
        return copy;
    }

    private static void expectResult(
            String label, long[] expectedDistances, boolean expectedCycle, Result actual) {
        if (actual.hasReachableNegativeCycle() != expectedCycle
                || !Arrays.equals(expectedDistances, actual.distances())) {
            throw new AssertionError(label + ": expected "
                    + format(expectedDistances) + "/" + expectedCycle + " but got "
                    + format(actual.distances()) + "/" + actual.hasReachableNegativeCycle());
        }
    }

    private static String format(long[] distances) {
        String[] values = new String[distances.length];
        for (int index = 0; index < distances.length; index++) {
            values[index] = distances[index] == UNREACHABLE
                    ? "INF" : Long.toString(distances[index]);
        }
        return Arrays.toString(values);
    }

    private static void expectThrows(String label, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(label + ": expected IllegalArgumentException");
    }

    private static void expectTrue(String label, boolean condition) {
        if (!condition) {
            throw new AssertionError(label);
        }
    }

    private static void expectEquals(String label, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        expectResult("selected example", new long[]{0, 1, -1}, false,
                bellmanFord(3, new int[][]{{0, 1, 1}, {1, 2, -2}, {0, 2, 4}}, 0));
        groups++;

        expectTrue("reachable negative cycle",
                bellmanFord(3, new int[][]{{0, 1, 1}, {1, 2, -2}, {2, 1, -1}}, 0)
                        .hasReachableNegativeCycle());
        groups++;

        expectResult("unreachable negative cycle", new long[]{0, 2, UNREACHABLE, UNREACHABLE}, false,
                bellmanFord(4, new int[][]{{0, 1, 2}, {2, 3, -5}, {3, 2, 1}}, 0));
        groups++;

        expectResult("singleton", new long[]{0}, false, bellmanFord(1, new int[0][3], 0));
        groups++;

        expectResult("arbitrary source", new long[]{3, 1, 0}, false,
                bellmanFord(3, new int[][]{{2, 1, 1}, {1, 0, 2}}, 2));
        groups++;

        expectResult("parallel edges", new long[]{0, 2}, false,
                bellmanFord(2, new int[][]{{0, 1, 9}, {0, 1, 2}}, 0));
        groups++;

        expectTrue("negative self-loop",
                bellmanFord(1, new int[][]{{0, 0, -1}}, 0).hasReachableNegativeCycle());
        groups++;

        expectResult("zero cycle", new long[]{0, 2}, false,
                bellmanFord(2, new int[][]{{0, 1, 2}, {1, 0, -2}}, 0));
        groups++;

        expectResult("disconnected", new long[]{0, UNREACHABLE, UNREACHABLE}, false,
                bellmanFord(3, new int[0][3], 0));
        groups++;

        expectResult("long total", new long[]{0, 1_500_000_000L, 3_000_000_000L, 4_500_000_000L}, false,
                bellmanFord(4, new int[][]{
                        {0, 1, 1_500_000_000}, {1, 2, 1_500_000_000}, {2, 3, 1_500_000_000}}, 0));
        groups++;

        int[][] adverse = {{2, 3, 3}, {1, 2, -2}, {0, 2, 5}, {0, 1, 4}};
        expectResult("multiple passes", new long[]{0, 4, 2, 5}, false,
                bellmanFord(4, adverse, 0));
        groups++;

        Run adverseRun = run(4, adverse, 0);
        expectEquals("adverse completed passes", 3L, adverseRun.completedMainPasses());
        expectEquals("adverse main scans", 12L, adverseRun.mainEdgeScans());
        expectEquals("adverse detection scans", 4L, adverseRun.detectionEdgeScans());
        expectEquals("adverse relaxable detection edges", 0L,
                adverseRun.detectionRelaxableEdges());
        groups++;

        Run unreachableCycleRun = run(4,
                new int[][]{{0, 1, 2}, {2, 3, -5}, {3, 2, 1}}, 0);
        expectEquals("unreachable-cycle detection scans", 3L,
                unreachableCycleRun.detectionEdgeScans());
        expectEquals("unreachable-cycle reachable checks", 1L,
                unreachableCycleRun.detectionReachableChecks());
        expectEquals("unreachable-cycle skips", 2L,
                unreachableCycleRun.detectionUnreachableSkips());
        expectEquals("unreachable-cycle relaxable edges", 0L,
                unreachableCycleRun.detectionRelaxableEdges());
        groups++;

        int[][] original = deepCopy(adverse);
        bellmanFord(4, adverse, 0);
        expectTrue("input ownership", Arrays.deepEquals(original, adverse));
        groups++;

        Result ordered = bellmanFord(4, adverse, 0);
        Result reversed = bellmanFord(4, new int[][]{
                {0, 1, 4}, {0, 2, 5}, {1, 2, -2}, {2, 3, 3}}, 0);
        expectTrue("edge-order invariance",
                ordered.hasReachableNegativeCycle() == reversed.hasReachableNegativeCycle()
                        && Arrays.equals(ordered.distances(), reversed.distances()));
        groups++;

        int size = 50_000;
        int[][] chain = new int[size - 1][3];
        for (int vertex = 0; vertex + 1 < size; vertex++) {
            chain[vertex] = new int[]{vertex, vertex + 1, 1};
        }
        expectTrue("deep chain", bellmanFord(size, chain, 0).distances()[size - 1] == size - 1L);
        groups++;

        expectThrows("invalid vertex count", () -> bellmanFord(0, new int[0][3], 0));
        groups++;
        expectThrows("invalid source", () -> bellmanFord(2, new int[0][3], 2));
        groups++;
        expectThrows("null edges", () -> bellmanFord(2, null, 0));
        groups++;
        expectThrows("malformed edge", () -> bellmanFord(2, new int[][]{{0, 1}}, 0));
        groups++;
        expectThrows("bad from", () -> bellmanFord(2, new int[][]{{-1, 1, 3}}, 0));
        groups++;
        expectThrows("bad to", () -> bellmanFord(2, new int[][]{{0, 2, 3}}, 0));
        groups++;

        if (groups != 22) {
            throw new AssertionError("expected 22 deterministic groups, got " + groups);
        }
    }

    private static void randomizedChecks() {
        Random random = new Random(0xB311FA41L);
        int trials = 20_000;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 1 + random.nextInt(7);
            int source = random.nextInt(vertexCount);
            int[][] edges = randomGraph(random, vertexCount);
            int[][] snapshot = deepCopy(edges);

            Result expected = floydWarshallOracle(vertexCount, edges, source);
            Run run = run(vertexCount, edges, source);
            Result actual = run.result();
            expectTrue("random cycle flag " + trial,
                    expected.hasReachableNegativeCycle() == actual.hasReachableNegativeCycle());
            if (!expected.hasReachableNegativeCycle()) {
                expectTrue("random distances " + trial,
                        Arrays.equals(expected.distances(), actual.distances()));
            }
            expectTrue("random nonmutation " + trial, Arrays.deepEquals(snapshot, edges));

            Result reordered = bellmanFord(vertexCount, shuffledCopy(edges, random), source);
            expectTrue("random edge order " + trial,
                    actual.hasReachableNegativeCycle() == reordered.hasReachableNegativeCycle()
                            && (actual.hasReachableNegativeCycle()
                            || Arrays.equals(actual.distances(), reordered.distances())));

            expectTrue("random main scan accounting " + trial,
                    run.mainEdgeScans() == (long) run.completedMainPasses() * edges.length);
            expectTrue("random main scan partition " + trial,
                    run.mainEdgeScans()
                            == run.mainReachableChecks() + run.mainUnreachableSkips());
            expectTrue("random detection scan accounting " + trial,
                    run.detectionEdgeScans() == edges.length);
            expectTrue("random detection scan partition " + trial,
                    run.detectionEdgeScans()
                            == run.detectionReachableChecks() + run.detectionUnreachableSkips());
            expectTrue("random cycle certificate " + trial,
                    actual.hasReachableNegativeCycle() == (run.detectionRelaxableEdges() > 0L));
            expectTrue("random pass cap/fixed point " + trial,
                    run.completedMainPasses() <= vertexCount - 1
                            && (!run.stoppedAtFixedPoint()
                            || run.lastMainPassRelaxations() == 0L));
        }
        System.out.println("Randomized checks: " + trials
                + " graphs / 200,000 oracle, ownership, order and scan-certificate checks");
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        System.out.println("PASS GraphBellmanFordContracts — 22 deterministic groups, "
                + "50,000-vertex chain and 200,000 randomized checks");
    }
}
