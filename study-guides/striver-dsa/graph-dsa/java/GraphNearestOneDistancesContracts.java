import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/** Executable contracts and independent oracles for G-13 nearest-one distances. */
public final class GraphNearestOneDistancesContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    private record Cell(int row, int column) {}
    private record Dimensions(int rows, int columns) {}

    /** Returns four-direction Manhattan distance to the nearest 1 without mutating grid. */
    static int[][] nearestOne(int[][] grid) {
        Dimensions size = validate(grid);
        int[][] distance = new int[size.rows()][size.columns()];
        Deque<Cell> queue = new ArrayDeque<>();

        for (int row = 0; row < size.rows(); row++) {
            Arrays.fill(distance[row], -1);
            for (int column = 0; column < size.columns(); column++) {
                if (grid[row][column] == 1) {
                    distance[row][column] = 0;
                    queue.addLast(new Cell(row, column));
                }
            }
        }

        while (!queue.isEmpty()) {
            Cell current = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                int nextRow = current.row() + direction[0];
                int nextColumn = current.column() + direction[1];
                if (nextRow < 0 || nextRow >= size.rows()
                        || nextColumn < 0 || nextColumn >= size.columns()
                        || distance[nextRow][nextColumn] != -1) {
                    continue;
                }
                distance[nextRow][nextColumn] = distance[current.row()][current.column()] + 1;
                queue.addLast(new Cell(nextRow, nextColumn));
            }
        }
        return distance;
    }

    private static Dimensions validate(int[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("grid must contain at least one row");
        }
        if (grid[0] == null || grid[0].length == 0) {
            throw new IllegalArgumentException("grid rows must be non-null and nonempty");
        }
        int columns = grid[0].length;
        boolean hasOne = false;
        for (int row = 0; row < grid.length; row++) {
            if (grid[row] == null || grid[row].length != columns) {
                throw new IllegalArgumentException("grid must be rectangular");
            }
            for (int value : grid[row]) {
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("grid values must be 0 or 1");
                }
                hasOne |= value == 1;
            }
        }
        if (!hasOne) throw new IllegalArgumentException("grid must contain at least one 1");
        return new Dimensions(grid.length, columns);
    }

    /** Independent exhaustive oracle: minimize Manhattan distance over every source cell. */
    private static int[][] exhaustiveOracle(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] answer = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int best = Integer.MAX_VALUE;
                for (int sourceRow = 0; sourceRow < rows; sourceRow++) {
                    for (int sourceColumn = 0; sourceColumn < columns; sourceColumn++) {
                        if (grid[sourceRow][sourceColumn] == 1) {
                            best = Math.min(best,
                                    Math.abs(row - sourceRow) + Math.abs(column - sourceColumn));
                        }
                    }
                }
                answer[row][column] = best;
            }
        }
        return answer;
    }

    private static int[][] deepCopy(int[][] matrix) {
        if (matrix == null) return null;
        int[][] copy = new int[matrix.length][];
        for (int row = 0; row < matrix.length; row++) {
            copy[row] = matrix[row] == null ? null : Arrays.copyOf(matrix[row], matrix[row].length);
        }
        return copy;
    }

    private static int[][] reflectHorizontally(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        int[][] reflected = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                reflected[row][columns - 1 - column] = matrix[row][column];
            }
        }
        return reflected;
    }

    private static int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        int[][] transposed = new int[columns][rows];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                transposed[column][row] = matrix[row][column];
            }
        }
        return transposed;
    }

    private static void assertMatrix(int[][] expected, int[][] actual, String label) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.deepToString(expected)
                    + " actual=" + Arrays.deepToString(actual));
        }
    }

    private static void expectFailure(int[][] grid, String label) {
        try {
            nearestOne(grid);
            throw new AssertionError(label + " did not fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static int deterministicGroups() {
        int groups = 0;
        assertMatrix(new int[][]{{0}}, nearestOne(new int[][]{{1}}), "single one"); groups++;
        assertMatrix(new int[][]{{2, 1, 2}, {1, 0, 1}, {2, 1, 2}},
                nearestOne(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}), "center source"); groups++;
        assertMatrix(new int[][]{{0, 0}, {0, 0}},
                nearestOne(new int[][]{{1, 1}, {1, 1}}), "all ones"); groups++;
        assertMatrix(new int[][]{{1, 0, 0, 1}, {0, 0, 1, 1}, {1, 1, 0, 0}},
                nearestOne(new int[][]{{0, 1, 1, 0}, {1, 1, 0, 0}, {0, 0, 1, 1}}),
                "practice sample"); groups++;
        assertMatrix(new int[][]{{0, 1}, {1, 2}},
                nearestOne(new int[][]{{1, 0}, {0, 0}}), "diagonal costs two"); groups++;
        assertMatrix(new int[][]{{2, 1, 0, 1, 2}},
                nearestOne(new int[][]{{0, 0, 1, 0, 0}}), "one row"); groups++;
        assertMatrix(new int[][]{{3}, {2}, {1}, {0}},
                nearestOne(new int[][]{{0}, {0}, {0}, {1}}), "one column"); groups++;
        assertMatrix(new int[][]{{0, 1, 1, 0}, {1, 2, 2, 1}},
                nearestOne(new int[][]{{1, 0, 0, 1}, {0, 0, 0, 0}}), "two sources"); groups++;

        int[][] original = {{0, 1, 0}, {0, 0, 0}};
        int[][] snapshot = deepCopy(original);
        assertMatrix(new int[][]{{1, 0, 1}, {2, 1, 2}}, nearestOne(original), "nonmutation");
        if (!Arrays.deepEquals(snapshot, original)) throw new AssertionError("input mutation");
        groups++;

        int columns = 50_000;
        int[][] line = new int[1][columns];
        line[0][columns - 1] = 1;
        int[][] lineDistance = nearestOne(line);
        if (lineDistance[0][0] != columns - 1 || lineDistance[0][columns - 1] != 0) {
            throw new AssertionError("large linear grid");
        }
        groups++;

        expectFailure(null, "null grid"); groups++;
        expectFailure(new int[0][], "zero rows"); groups++;
        expectFailure(new int[][]{null}, "null first row"); groups++;
        expectFailure(new int[][]{{}}, "zero columns"); groups++;
        expectFailure(new int[][]{{1, 0}, {1}}, "ragged short row"); groups++;
        expectFailure(new int[][]{{1}, null}, "later null row"); groups++;
        expectFailure(new int[][]{{1, -1}}, "negative value"); groups++;
        expectFailure(new int[][]{{1, 2}}, "value above one"); groups++;
        expectFailure(new int[][]{{0, 0}, {0, 0}}, "no source"); groups++;
        expectFailure(new int[][]{{1, 0}, {0, 1, 0}}, "ragged long row"); groups++;
        return groups;
    }

    private static long randomizedChecks(int trials) {
        Random random = new Random(0xD157A13L);
        long checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int rows = 1 + random.nextInt(8);
            int columns = 1 + random.nextInt(8);
            int[][] grid = new int[rows][columns];
            boolean hasOne = false;
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = random.nextInt(4) == 0 ? 1 : 0;
                    hasOne |= grid[row][column] == 1;
                }
            }
            if (!hasOne) grid[random.nextInt(rows)][random.nextInt(columns)] = 1;

            int[][] snapshot = deepCopy(grid);
            int[][] actual = nearestOne(grid);
            assertMatrix(exhaustiveOracle(grid), actual, "oracle trial " + trial); checks++;
            if (!Arrays.deepEquals(snapshot, grid)) throw new AssertionError("mutation trial " + trial);
            checks++;
            assertMatrix(reflectHorizontally(actual), nearestOne(reflectHorizontally(grid)),
                    "reflection trial " + trial); checks++;
            assertMatrix(transpose(actual), nearestOne(transpose(grid)),
                    "transpose trial " + trial); checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        int groups = deterministicGroups();
        int trials = 20_000;
        long checks = randomizedChecks(trials);
        System.out.printf("PASS GraphNearestOneDistancesContracts groups=%d trials=%d checks=%d%n",
                groups, trials, checks);
    }
}
