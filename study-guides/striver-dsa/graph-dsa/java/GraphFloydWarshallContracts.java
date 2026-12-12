import java.util.Arrays;
import java.util.Random;

/** Executable contract and independent checks for G-42 Floyd-Warshall. */
public final class GraphFloydWarshallContracts {
    public static final int JUDGE_INFINITY = 100_000_000;
    public static final long UNREACHABLE = Long.MAX_VALUE;

    public record Result(long[][] distances, boolean hasNegativeCycle) {
        public Result {
            distances = deepCopy(distances);
        }

        @Override
        public long[][] distances() {
            return deepCopy(distances);
        }
    }

    /** Exact accounting for the conceptual V^3 transition cube. */
    public record TransitionCertificate(
            long theoreticalTransitions,
            long prunedByUnreachableFromMiddle,
            long skippedByUnreachableMiddleTo,
            long candidatesChecked,
            long successfulRelaxations,
            long[] successfulRelaxationsByPhase) {
        public TransitionCertificate {
            successfulRelaxationsByPhase = successfulRelaxationsByPhase.clone();
            if (theoreticalTransitions
                    != prunedByUnreachableFromMiddle
                    + skippedByUnreachableMiddleTo
                    + candidatesChecked) {
                throw new IllegalArgumentException("transition partition must cover V^3");
            }
            if (successfulRelaxations < 0 || successfulRelaxations > candidatesChecked) {
                throw new IllegalArgumentException("relaxations must be checked candidates");
            }
        }

        @Override
        public long[] successfulRelaxationsByPhase() {
            return successfulRelaxationsByPhase.clone();
        }
    }

    private GraphFloydWarshallContracts() {}

    /**
     * Returns an owned long-distance matrix. Off-diagonal 10^8 means no direct edge;
     * diagonal entries must be zero. Negative edges are allowed.
     */
    public static Result allPairsShortestPaths(int[][] matrix) {
        validate(matrix);
        int vertexCount = matrix.length;
        long[][] distance = new long[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            for (int to = 0; to < vertexCount; to++) {
                distance[from][to] = from != to && matrix[from][to] == JUDGE_INFINITY
                        ? UNREACHABLE : matrix[from][to];
            }
        }

        // Invariant: after middle=k, internal vertices are drawn only from 0..k.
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

        boolean hasNegativeCycle = false;
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (distance[vertex][vertex] < 0L) {
                hasNegativeCycle = true;
                break;
            }
        }
        return new Result(distance, hasNegativeCycle);
    }

    /**
     * Replays the guarded loop and certifies where every conceptual (middle,from,to)
     * transition went. An unreachable from->middle prunes all V choices of to.
     */
    public static TransitionCertificate transitionCertificate(int[][] matrix) {
        validate(matrix);
        int vertexCount = matrix.length;
        long[][] distance = new long[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            for (int to = 0; to < vertexCount; to++) {
                distance[from][to] = from != to && matrix[from][to] == JUDGE_INFINITY
                        ? UNREACHABLE : matrix[from][to];
            }
        }

        long outerPruned = 0L;
        long innerSkipped = 0L;
        long candidatesChecked = 0L;
        long successfulRelaxations = 0L;
        long[] successfulByPhase = new long[vertexCount];
        for (int middle = 0; middle < vertexCount; middle++) {
            for (int from = 0; from < vertexCount; from++) {
                if (distance[from][middle] == UNREACHABLE) {
                    outerPruned += vertexCount;
                    continue;
                }
                for (int to = 0; to < vertexCount; to++) {
                    if (distance[middle][to] == UNREACHABLE) {
                        innerSkipped++;
                        continue;
                    }
                    candidatesChecked++;
                    long candidate = Math.addExact(
                            distance[from][middle], distance[middle][to]);
                    if (candidate < distance[from][to]) {
                        distance[from][to] = candidate;
                        successfulRelaxations++;
                        successfulByPhase[middle]++;
                    }
                }
            }
        }

        long theoretical = Math.multiplyExact(
                Math.multiplyExact((long) vertexCount, vertexCount), vertexCount);
        return new TransitionCertificate(theoretical, outerPruned, innerSkipped,
                candidatesChecked, successfulRelaxations, successfulByPhase);
    }

    /** Exact current judge adapter: mutate the int matrix and preserve 10^8 for unreachable. */
    public static void floydWarshallInPlace(int[][] matrix) {
        Result result = allPairsShortestPaths(matrix);
        if (result.hasNegativeCycle()) {
            throw new IllegalArgumentException("judge contract excludes negative cycles");
        }
        long[][] distance = result.distances();
        for (int from = 0; from < matrix.length; from++) {
            for (int to = 0; to < matrix.length; to++) {
                if (distance[from][to] == UNREACHABLE) {
                    matrix[from][to] = JUDGE_INFINITY;
                    continue;
                }
                try {
                    matrix[from][to] = Math.toIntExact(distance[from][to]);
                } catch (ArithmeticException overflow) {
                    throw new IllegalArgumentException(
                            "judge int matrix cannot represent the shortest distance", overflow);
                }
            }
        }
    }

    private static void validate(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("matrix must be non-null and non-empty");
        }
        int vertexCount = matrix.length;
        for (int row = 0; row < vertexCount; row++) {
            if (matrix[row] == null || matrix[row].length != vertexCount) {
                throw new IllegalArgumentException("matrix must be square");
            }
            if (matrix[row][row] != 0) {
                throw new IllegalArgumentException("matrix diagonal must be zero");
            }
        }
    }

    private static long[][] bellmanFordOracle(int[][] matrix) {
        validate(matrix);
        int vertexCount = matrix.length;
        long[][] answer = new long[vertexCount][vertexCount];
        for (int source = 0; source < vertexCount; source++) {
            Arrays.fill(answer[source], UNREACHABLE);
            answer[source][source] = 0L;
            for (int pass = 1; pass < vertexCount; pass++) {
                boolean changed = false;
                for (int from = 0; from < vertexCount; from++) {
                    if (answer[source][from] == UNREACHABLE) {
                        continue;
                    }
                    for (int to = 0; to < vertexCount; to++) {
                        if (from == to || matrix[from][to] == JUDGE_INFINITY) {
                            continue;
                        }
                        long candidate = Math.addExact(answer[source][from], (long) matrix[from][to]);
                        if (candidate < answer[source][to]) {
                            answer[source][to] = candidate;
                            changed = true;
                        }
                    }
                }
                if (!changed) {
                    break;
                }
            }
        }
        return answer;
    }

    /** Bellman-Ford with a conceptual zero-cost super-source detects a cycle anywhere. */
    private static boolean negativeCycleOracle(int[][] matrix) {
        int vertexCount = matrix.length;
        long[] distance = new long[vertexCount];
        for (int pass = 1; pass <= vertexCount; pass++) {
            boolean changed = false;
            for (int from = 0; from < vertexCount; from++) {
                for (int to = 0; to < vertexCount; to++) {
                    if (from == to || matrix[from][to] == JUDGE_INFINITY) {
                        continue;
                    }
                    long candidate = Math.addExact(distance[from], (long) matrix[from][to]);
                    if (candidate < distance[to]) {
                        distance[to] = candidate;
                        changed = true;
                        if (pass == vertexCount) {
                            return true;
                        }
                    }
                }
            }
            if (!changed) {
                return false;
            }
        }
        return false;
    }

    private static int[][] randomMatrix(Random random, int vertexCount) {
        int[][] matrix = new int[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            for (int to = 0; to < vertexCount; to++) {
                if (from == to) {
                    matrix[from][to] = 0;
                } else if (random.nextInt(100) < 48) {
                    matrix[from][to] = JUDGE_INFINITY;
                } else {
                    matrix[from][to] = random.nextInt(18) - 8;
                }
            }
        }
        return matrix;
    }

    private static int[][] transpose(int[][] matrix) {
        int[][] result = new int[matrix.length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                result[column][row] = matrix[row][column];
            }
        }
        return result;
    }

    private static int[][] deepCopy(int[][] input) {
        int[][] copy = new int[input.length][];
        for (int row = 0; row < input.length; row++) {
            copy[row] = input[row].clone();
        }
        return copy;
    }

    private static long[][] deepCopy(long[][] input) {
        long[][] copy = new long[input.length][];
        for (int row = 0; row < input.length; row++) {
            copy[row] = input[row].clone();
        }
        return copy;
    }

    private static void expectResult(
            String label, long[][] expected, boolean expectedCycle, Result actual) {
        if (actual.hasNegativeCycle() != expectedCycle
                || !Arrays.deepEquals(expected, actual.distances())) {
            throw new AssertionError(label + ": unexpected result");
        }
    }

    private static void expectTrue(String label, boolean condition) {
        if (!condition) {
            throw new AssertionError(label);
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

    private static void deterministicChecks() {
        int groups = 0;
        int inf = JUDGE_INFINITY;

        expectResult("selected example", new long[][]{{0, 3, 4}, {inf(), 0, 1}, {inf(), inf(), 0}}, false,
                allPairsShortestPaths(new int[][]{{0, 3, inf}, {inf, 0, 1}, {inf, inf, 0}}));
        groups++;

        TransitionCertificate selectedCertificate = transitionCertificate(
                new int[][]{{0, 3, inf}, {inf, 0, 1}, {inf, inf, 0}});
        expectTrue("selected transition partition",
                selectedCertificate.theoreticalTransitions() == 27
                && selectedCertificate.prunedByUnreachableFromMiddle() == 9
                && selectedCertificate.skippedByUnreachableMiddleTo() == 9
                && selectedCertificate.candidatesChecked() == 9
                && selectedCertificate.successfulRelaxations() == 1
                && Arrays.equals(selectedCertificate.successfulRelaxationsByPhase(),
                        new long[]{0, 1, 0}));
        groups++;

        expectResult("ordered intermediates", new long[][]{
                {0, 5, 8, 9}, {inf(), 0, 3, 4}, {inf(), inf(), 0, 1}, {inf(), inf(), inf(), 0}}, false,
                allPairsShortestPaths(new int[][]{
                        {0, 5, inf, 10}, {inf, 0, 3, inf}, {inf, inf, 0, 1}, {inf, inf, inf, 0}}));
        groups++;

        expectResult("negative edge", new long[][]{{0, -1, 2}, {1, 0, 3}, {2, 1, 0}}, false,
                allPairsShortestPaths(new int[][]{{0, -1, 2}, {1, 0, inf}, {3, 1, 0}}));
        groups++;

        expectTrue("negative cycle", allPairsShortestPaths(
                new int[][]{{0, 1, inf}, {inf, 0, -2}, {-2, inf, 0}}).hasNegativeCycle());
        groups++;

        expectResult("disconnected", new long[][]{{0, inf(), inf()}, {inf(), 0, 2}, {inf(), inf(), 0}}, false,
                allPairsShortestPaths(new int[][]{{0, inf, inf}, {inf, 0, 2}, {inf, inf, 0}}));
        groups++;

        expectResult("singleton", new long[][]{{0}}, false, allPairsShortestPaths(new int[][]{{0}}));
        groups++;

        expectResult("long total", new long[][]{
                {0, 1_500_000_000L, 3_000_000_000L, 4_500_000_000L},
                {inf(), 0, 1_500_000_000L, 3_000_000_000L},
                {inf(), inf(), 0, 1_500_000_000L}, {inf(), inf(), inf(), 0}}, false,
                allPairsShortestPaths(new int[][]{
                        {0, 1_500_000_000, inf, inf}, {inf, 0, 1_500_000_000, inf},
                        {inf, inf, 0, 1_500_000_000}, {inf, inf, inf, 0}}));
        groups++;

        int[][] owned = {{0, 3, inf}, {inf, 0, 1}, {inf, inf, 0}};
        int[][] snapshot = deepCopy(owned);
        Result ownedResult = allPairsShortestPaths(owned);
        expectTrue("input ownership", Arrays.deepEquals(owned, snapshot));
        groups++;
        long[][] leaked = ownedResult.distances();
        leaked[0][2] = 999;
        expectTrue("result ownership", ownedResult.distances()[0][2] == 4);
        groups++;

        int[][] judge = deepCopy(owned);
        floydWarshallInPlace(judge);
        expectTrue("judge adapter", Arrays.deepEquals(judge,
                new int[][]{{0, 3, 4}, {inf, 0, 1}, {inf, inf, 0}}));
        groups++;

        expectThrows("judge cycle rejection", () -> floydWarshallInPlace(
                new int[][]{{0, -2}, {1, 0}}));
        groups++;

        int size = 280;
        int[][] dense = new int[size][size];
        for (int from = 0; from < size; from++) {
            for (int to = 0; to < size; to++) {
                dense[from][to] = from == to ? 0 : Math.abs(from - to) + 7;
            }
        }
        expectTrue("dense cubic run", allPairsShortestPaths(dense).distances()[0][size - 1] == size + 6L);
        groups++;

        expectThrows("null matrix", () -> allPairsShortestPaths(null));
        groups++;
        expectThrows("empty matrix", () -> allPairsShortestPaths(new int[0][0]));
        groups++;
        expectThrows("null row", () -> allPairsShortestPaths(new int[][]{null}));
        groups++;
        expectThrows("ragged matrix", () -> allPairsShortestPaths(new int[][]{{0, 1}, {1}}));
        groups++;
        expectThrows("wide matrix", () -> allPairsShortestPaths(new int[][]{{0, 1, 2}, {1, 0, 3}}));
        groups++;
        expectThrows("bad diagonal", () -> allPairsShortestPaths(new int[][]{{1}}));
        groups++;
        expectThrows("judge int overflow", () -> floydWarshallInPlace(new int[][]{
                {0, 1_500_000_000, inf, inf}, {inf, 0, 1_500_000_000, inf},
                {inf, inf, 0, 1_500_000_000}, {inf, inf, inf, 0}}));
        groups++;

        Result transposed = allPairsShortestPaths(transpose(owned));
        long[][] expectedTranspose = transpose(ownedResult.distances());
        expectTrue("transpose invariance", Arrays.deepEquals(expectedTranspose, transposed.distances()));
        groups++;

        if (groups != 21) {
            throw new AssertionError("expected 21 deterministic groups, got " + groups);
        }
    }

    private static long[][] transpose(long[][] matrix) {
        long[][] result = new long[matrix.length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                result[column][row] = matrix[row][column];
            }
        }
        return result;
    }

    private static long inf() {
        return UNREACHABLE;
    }

    private static void randomizedChecks() {
        Random random = new Random(0xF10D42L);
        int trials = 20_000;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 1 + random.nextInt(7);
            int[][] matrix = randomMatrix(random, vertexCount);
            int[][] snapshot = deepCopy(matrix);
            Result actual = allPairsShortestPaths(matrix);
            boolean expectedCycle = negativeCycleOracle(matrix);
            expectTrue("random cycle trial " + trial,
                    actual.hasNegativeCycle() == expectedCycle);
            if (!expectedCycle) {
                expectTrue("random distance trial " + trial,
                        Arrays.deepEquals(bellmanFordOracle(matrix), actual.distances()));
            }
            expectTrue("random ownership trial " + trial,
                    Arrays.deepEquals(snapshot, matrix));

            Result reversed = allPairsShortestPaths(transpose(matrix));
            expectTrue("random transpose flag trial " + trial,
                    reversed.hasNegativeCycle() == actual.hasNegativeCycle());
            if (!expectedCycle) {
                expectTrue("random transpose distance trial " + trial,
                        Arrays.deepEquals(transpose(actual.distances()), reversed.distances()));
            }
        }
        System.out.println("PASS randomized trials=" + trials + " checks=" + (trials * 4));
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        System.out.println("PASS deterministic groups=21");
        System.out.println("PASS dense vertices=280");
    }
}
