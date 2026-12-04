import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable contracts for G-37 Path With Minimum Effort. */
public final class GraphMinimumEffortPathContracts {
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {0, 1}, {1, 0}, {0, -1}
    };

    private record State(long effort, int row, int column) {}

    private GraphMinimumEffortPathContracts() {}

    /**
     * Returns the minimum possible maximum adjacent-height difference on an
     * orthogonal path from the top-left to the bottom-right cell.
     *
     * <p>The matrix is read-only. A long result preserves the exact difference
     * even for arbitrary int heights; under the platform's 1..1_000_000
     * constraint, the result also fits in int.</p>
     */
    public static long minimumEffortPath(int[][] heights) {
        int columns = validate(heights);
        int rows = heights.length;

        long[][] best = new long[rows][columns];
        for (long[] row : best) {
            Arrays.fill(row, Long.MAX_VALUE);
        }

        PriorityQueue<State> frontier = new PriorityQueue<>(
                Comparator.comparingLong(State::effort));
        best[0][0] = 0L;
        frontier.add(new State(0L, 0, 0));

        while (!frontier.isEmpty()) {
            State current = frontier.remove();
            if (current.effort() != best[current.row()][current.column()]) {
                continue; // stale entry superseded by a better bottleneck
            }
            if (current.row() == rows - 1 && current.column() == columns - 1) {
                return current.effort();
            }

            for (int[] direction : DIRECTIONS) {
                int nextRow = current.row() + direction[0];
                int nextColumn = current.column() + direction[1];
                if (!inside(nextRow, nextColumn, rows, columns)) {
                    continue;
                }

                long edgeDifference = absoluteDifference(
                        heights[current.row()][current.column()],
                        heights[nextRow][nextColumn]);
                long candidate = Math.max(current.effort(), edgeDifference);
                if (candidate < best[nextRow][nextColumn]) {
                    best[nextRow][nextColumn] = candidate;
                    frontier.add(new State(candidate, nextRow, nextColumn));
                }
            }
        }
        throw new AssertionError("a non-empty rectangular grid is connected");
    }

    private static int validate(int[][] heights) {
        if (heights == null || heights.length == 0 || heights[0] == null
                || heights[0].length == 0) {
            throw new IllegalArgumentException("heights must be non-empty");
        }
        int columns = heights[0].length;
        for (int row = 0; row < heights.length; row++) {
            if (heights[row] == null || heights[row].length != columns) {
                throw new IllegalArgumentException("heights must be rectangular");
            }
        }
        return columns;
    }

    private static boolean inside(int row, int column, int rows, int columns) {
        return row >= 0 && row < rows && column >= 0 && column < columns;
    }

    private static long absoluteDifference(int first, int second) {
        return Math.abs((long) first - second);
    }

    /** Independent oracle: try sorted edge thresholds and test reachability. */
    private static long thresholdReachabilityOracle(int[][] heights) {
        int columns = validate(heights);
        int rows = heights.length;
        if (rows == 1 && columns == 1) {
            return 0L;
        }

        List<Long> thresholds = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (row + 1 < rows) {
                    thresholds.add(absoluteDifference(
                            heights[row][column], heights[row + 1][column]));
                }
                if (column + 1 < columns) {
                    thresholds.add(absoluteDifference(
                            heights[row][column], heights[row][column + 1]));
                }
            }
        }
        thresholds.sort(Long::compare);
        long previous = -1L;
        for (long threshold : thresholds) {
            if (threshold != previous && reachableAtMost(heights, threshold)) {
                return threshold;
            }
            previous = threshold;
        }
        throw new AssertionError("largest grid-edge threshold must connect the grid");
    }

    private static boolean reachableAtMost(int[][] heights, long threshold) {
        int rows = heights.length;
        int columns = heights[0].length;
        boolean[][] seen = new boolean[rows][columns];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        seen[0][0] = true;
        queue.addLast(new int[]{0, 0});

        while (!queue.isEmpty()) {
            int[] current = queue.removeFirst();
            if (current[0] == rows - 1 && current[1] == columns - 1) {
                return true;
            }
            for (int[] direction : DIRECTIONS) {
                int nextRow = current[0] + direction[0];
                int nextColumn = current[1] + direction[1];
                if (inside(nextRow, nextColumn, rows, columns)
                        && !seen[nextRow][nextColumn]
                        && absoluteDifference(heights[current[0]][current[1]],
                                heights[nextRow][nextColumn]) <= threshold) {
                    seen[nextRow][nextColumn] = true;
                    queue.addLast(new int[]{nextRow, nextColumn});
                }
            }
        }
        return false;
    }

    private static int[][] copy(int[][] matrix) {
        int[][] result = new int[matrix.length][];
        for (int row = 0; row < matrix.length; row++) {
            result[row] = matrix[row].clone();
        }
        return result;
    }

    private static int[][] transpose(int[][] matrix) {
        int[][] result = new int[matrix[0].length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[0].length; column++) {
                result[column][row] = matrix[row][column];
            }
        }
        return result;
    }

    private static int[][] reflectHorizontally(int[][] matrix) {
        int[][] result = new int[matrix.length][matrix[0].length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[0].length; column++) {
                result[row][matrix[0].length - 1 - column] = matrix[row][column];
            }
        }
        return result;
    }

    private static int[][] shift(int[][] matrix, int delta) {
        int[][] result = copy(matrix);
        for (int row = 0; row < result.length; row++) {
            for (int column = 0; column < result[0].length; column++) {
                result[row][column] += delta;
            }
        }
        return result;
    }

    private static void expect(long expected, int[][] heights) {
        long actual = minimumEffortPath(heights);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectIllegal(int[][] heights) {
        try {
            minimumEffortPath(heights);
            throw new AssertionError("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectEqual(long first, long second, String label) {
        if (first != second) {
            throw new AssertionError(label + " first=" + first + " second=" + second);
        }
    }

    private static void expectMatrixEqual(int[][] expected, int[][] actual) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError("input matrix was mutated");
        }
    }

    private static void deterministicChecks() {
        expect(2L, new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}); // 1
        expect(1L, new int[][]{{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}); // 2
        expect(0L, new int[][]{{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1},
                {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}); // 3
        expect(0L, new int[][]{{42}}); // 4
        expect(9L, new int[][]{{1, 10, 6}}); // 5
        expect(2L, new int[][]{{1}, {3}, {2}}); // 6
        expect(1L, new int[][]{{-5, 5}, {-4, -3}}); // 7
        expect(4_294_967_295L, new int[][]{{Integer.MIN_VALUE, Integer.MAX_VALUE}}); // 8
        expect(1L, new int[][]{{1, 100, 1}, {2, 3, 4}}); // 9
        expect(0L, new int[][]{{7, 7}, {7, 7}}); // 10
        expectIllegal(null); // 11
        expectIllegal(new int[0][]); // 12
        expectIllegal(new int[][]{{}}); // 13
        expectIllegal(new int[][]{{1, 2}, {3}}); // 14
        expectIllegal(new int[][]{{1}, null}); // 15

        int[][] sample = {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        int[][] before = copy(sample);
        minimumEffortPath(sample);
        expectMatrixEqual(before, sample); // 16
        expectEqual(minimumEffortPath(sample), thresholdReachabilityOracle(sample), "oracle"); // 17
        expectEqual(minimumEffortPath(sample), minimumEffortPath(transpose(sample)), "transpose"); // 18
        expectEqual(minimumEffortPath(sample),
                minimumEffortPath(reflectHorizontally(sample)), "reflection"); // 19
        expectEqual(minimumEffortPath(sample), minimumEffortPath(shift(sample, 100)), "shift"); // 20
    }

    public static void main(String[] args) {
        deterministicChecks();

        Random random = new Random(0x6D696E696D61784CL);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int rows = 1 + random.nextInt(6);
            int columns = 1 + random.nextInt(6);
            int[][] heights = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    heights[row][column] = random.nextInt(101) - 50;
                }
            }

            int[][] before = copy(heights);
            long actual = minimumEffortPath(heights);
            expectEqual(actual, thresholdReachabilityOracle(heights), "threshold oracle");
            checks++;
            expectMatrixEqual(before, heights);
            checks++;
            expectEqual(actual, minimumEffortPath(transpose(heights)), "transpose");
            checks++;
            expectEqual(actual, minimumEffortPath(shift(heights, random.nextInt(21) - 10)),
                    "constant shift");
            checks++;
        }

        System.out.printf("PASS GraphMinimumEffortPathContracts groups=20 trials=%d checks=%d%n",
                trials, checks);
    }
}
