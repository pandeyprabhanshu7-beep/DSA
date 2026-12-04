import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Random;

/** Executable contracts and independent oracles for G-36 binary-maze shortest distance. */
public final class GraphBinaryMazeShortestDistanceContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    /**
     * Returns the minimum number of orthogonal moves through cells containing 1,
     * or -1 when destination is unreachable. The maze and coordinates are read-only.
     */
    static int shortestDistance(int[][] maze, int[] source, int[] destination) {
        validate(maze, source, destination);
        int rows = maze.length;
        int columns = maze[0].length;
        int sourceRow = source[0], sourceColumn = source[1];
        int destinationRow = destination[0], destinationColumn = destination[1];

        if (maze[sourceRow][sourceColumn] == 0
                || maze[destinationRow][destinationColumn] == 0) return -1;
        if (sourceRow == destinationRow && sourceColumn == destinationColumn) return 0;

        int[][] distance = new int[rows][columns];
        for (int[] row : distance) Arrays.fill(row, -1);
        distance[sourceRow][sourceColumn] = 0;
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.addLast(new int[]{sourceRow, sourceColumn});

        while (!queue.isEmpty()) {
            int[] current = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                int nextRow = current[0] + direction[0];
                int nextColumn = current[1] + direction[1];
                if (!inside(nextRow, nextColumn, rows, columns)
                        || maze[nextRow][nextColumn] == 0
                        || distance[nextRow][nextColumn] != -1) continue;
                distance[nextRow][nextColumn] = distance[current[0]][current[1]] + 1;
                if (nextRow == destinationRow && nextColumn == destinationColumn) {
                    return distance[nextRow][nextColumn];
                }
                queue.addLast(new int[]{nextRow, nextColumn});
            }
        }
        return -1;
    }

    private static boolean inside(int row, int column, int rows, int columns) {
        return row >= 0 && row < rows && column >= 0 && column < columns;
    }

    private static void validate(int[][] maze, int[] source, int[] destination) {
        if (maze == null || maze.length == 0) {
            throw new IllegalArgumentException("maze must have at least one row");
        }
        if (maze[0] == null || maze[0].length == 0) {
            throw new IllegalArgumentException("maze must have at least one column");
        }
        int columns = maze[0].length;
        for (int[] row : maze) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("maze must be rectangular");
            }
            for (int value : row) {
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("maze values must be 0 or 1");
                }
            }
        }
        validateCoordinate(source, maze.length, columns, "source");
        validateCoordinate(destination, maze.length, columns, "destination");
    }

    private static void validateCoordinate(int[] coordinate, int rows, int columns,
                                           String label) {
        if (coordinate == null || coordinate.length != 2) {
            throw new IllegalArgumentException(label + " must be [row,column]");
        }
        if (!inside(coordinate[0], coordinate[1], rows, columns)) {
            throw new IllegalArgumentException(label + " outside maze");
        }
    }

    /** Independent oracle: repeated whole-grid relaxation without a queue. */
    private static int relaxationOracle(int[][] maze, int[] source, int[] destination) {
        int rows = maze.length, columns = maze[0].length;
        if (maze[source[0]][source[1]] == 0 || maze[destination[0]][destination[1]] == 0) {
            return -1;
        }
        int unreachable = Integer.MAX_VALUE;
        int[][] distance = new int[rows][columns];
        for (int[] row : distance) Arrays.fill(row, unreachable);
        distance[source[0]][source[1]] = 0;

        for (int pass = 1; pass < rows * columns; pass++) {
            boolean changed = false;
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    if (maze[row][column] == 0 || distance[row][column] == unreachable) continue;
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = row + direction[0], nextColumn = column + direction[1];
                        if (!inside(nextRow, nextColumn, rows, columns)
                                || maze[nextRow][nextColumn] == 0) continue;
                        int candidate = distance[row][column] + 1;
                        if (candidate < distance[nextRow][nextColumn]) {
                            distance[nextRow][nextColumn] = candidate;
                            changed = true;
                        }
                    }
                }
            }
            if (!changed) break;
        }
        int answer = distance[destination[0]][destination[1]];
        return answer == unreachable ? -1 : answer;
    }

    private static int[][] copy(int[][] maze) {
        if (maze == null) return null;
        int[][] result = new int[maze.length][];
        for (int row = 0; row < maze.length; row++) {
            result[row] = maze[row] == null ? null : maze[row].clone();
        }
        return result;
    }

    private static void assertDistance(int expected, int[][] maze, int[] source,
                                       int[] destination, String label) {
        int[][] snapshot = copy(maze);
        int[] sourceSnapshot = source.clone();
        int[] destinationSnapshot = destination.clone();
        int actual = shortestDistance(maze, source, destination);
        if (actual != expected) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
        if (!Arrays.deepEquals(snapshot, maze)
                || !Arrays.equals(sourceSnapshot, source)
                || !Arrays.equals(destinationSnapshot, destination)) {
            throw new AssertionError(label + " mutated input");
        }
        int oracle = relaxationOracle(maze, source, destination);
        if (oracle != actual) throw new AssertionError(label + " oracle=" + oracle);
    }

    private static void expectIllegal(int[][] maze, int[] source, int[] destination,
                                      String label) {
        try {
            shortestDistance(maze, source, destination);
            throw new AssertionError(label + " should reject input");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertDistance(3,
                new int[][]{{1, 1, 1, 1}, {1, 1, 0, 1}, {1, 1, 1, 1},
                        {1, 1, 0, 0}, {1, 0, 0, 1}},
                new int[]{0, 1}, new int[]{2, 2}, "official sample"); groups++;
        assertDistance(2, new int[][]{{1, 1}, {0, 1}}, new int[]{0, 0},
                new int[]{1, 1}, "two by two orthogonal route"); groups++;
        assertDistance(0, new int[][]{{1}}, new int[]{0, 0}, new int[]{0, 0},
                "valid source equals destination"); groups++;
        assertDistance(-1, new int[][]{{0}}, new int[]{0, 0}, new int[]{0, 0},
                "blocked source equals destination"); groups++;
        assertDistance(-1, new int[][]{{0, 1}, {1, 1}}, new int[]{0, 0},
                new int[]{1, 1}, "blocked source"); groups++;
        assertDistance(-1, new int[][]{{1, 1}, {1, 0}}, new int[]{0, 0},
                new int[]{1, 1}, "blocked destination"); groups++;
        assertDistance(-1, new int[][]{{1, 0, 1}, {1, 0, 1}, {1, 0, 1}},
                new int[]{0, 0}, new int[]{2, 2}, "disconnected columns"); groups++;
        assertDistance(4, new int[][]{{1, 1, 1, 1}, {0, 0, 0, 1}},
                new int[]{0, 0}, new int[]{1, 3}, "rectangular corridor"); groups++;
        assertDistance(4, new int[][]{{1, 1, 1, 1, 1}}, new int[]{0, 0},
                new int[]{0, 4}, "single row"); groups++;
        assertDistance(3, new int[][]{{1}, {1}, {1}, {1}}, new int[]{3, 0},
                new int[]{0, 0}, "single column reverse direction"); groups++;
        expectIllegal(null, new int[]{0, 0}, new int[]{0, 0}, "null maze"); groups++;
        expectIllegal(new int[0][], new int[]{0, 0}, new int[]{0, 0}, "empty maze"); groups++;
        expectIllegal(new int[][]{null}, new int[]{0, 0}, new int[]{0, 0}, "null row"); groups++;
        expectIllegal(new int[][]{{1}, {1, 1}}, new int[]{0, 0}, new int[]{0, 0},
                "ragged maze"); groups++;
        expectIllegal(new int[][]{{}}, new int[]{0, 0}, new int[]{0, 0}, "empty row"); groups++;
        expectIllegal(new int[][]{{2}}, new int[]{0, 0}, new int[]{0, 0},
                "non-binary value"); groups++;
        expectIllegal(new int[][]{{1}}, null, new int[]{0, 0}, "null source"); groups++;
        expectIllegal(new int[][]{{1}}, new int[]{0}, new int[]{0, 0},
                "short source coordinate"); groups++;
        expectIllegal(new int[][]{{1}}, new int[]{-1, 0}, new int[]{0, 0},
                "source outside maze"); groups++;
        expectIllegal(new int[][]{{1}}, new int[]{0, 0}, new int[]{0, 1},
                "destination outside maze"); groups++;
        if (groups != 20) throw new AssertionError("deterministic group count=" + groups);
    }

    private static int[][] horizontalReflection(int[][] maze) {
        int rows = maze.length, columns = maze[0].length;
        int[][] reflected = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                reflected[row][columns - 1 - column] = maze[row][column];
            }
        }
        return reflected;
    }

    private static int[][] transpose(int[][] maze) {
        int rows = maze.length, columns = maze[0].length;
        int[][] transposed = new int[columns][rows];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                transposed[column][row] = maze[row][column];
            }
        }
        return transposed;
    }

    private static void randomizedChecks() {
        Random random = new Random(0xB1A4A36L);
        int trials = 20_000;
        long checks = 0L;
        for (int trial = 0; trial < trials; trial++) {
            int rows = 1 + random.nextInt(8), columns = 1 + random.nextInt(8);
            int[][] maze = new int[rows][columns];
            for (int[] row : maze) {
                for (int column = 0; column < columns; column++) {
                    row[column] = random.nextInt(100) < 68 ? 1 : 0;
                }
            }
            int[] source = {random.nextInt(rows), random.nextInt(columns)};
            int[] destination = {random.nextInt(rows), random.nextInt(columns)};
            int[][] snapshot = copy(maze);
            int actual = shortestDistance(maze, source, destination);
            int oracle = relaxationOracle(maze, source, destination);
            if (actual != oracle) throw new AssertionError("oracle trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(snapshot, maze)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            int[][] reflected = horizontalReflection(maze);
            int[] reflectedSource = {source[0], columns - 1 - source[1]};
            int[] reflectedDestination = {destination[0], columns - 1 - destination[1]};
            if (shortestDistance(reflected, reflectedSource, reflectedDestination) != actual) {
                throw new AssertionError("reflection trial=" + trial);
            }
            checks++;

            int[][] transposed = transpose(maze);
            int[] transposedSource = {source[1], source[0]};
            int[] transposedDestination = {destination[1], destination[0]};
            if (shortestDistance(transposed, transposedSource, transposedDestination) != actual) {
                throw new AssertionError("transpose trial=" + trial);
            }
            checks++;
        }
        if (checks != 80_000L) throw new AssertionError("random check count=" + checks);
        System.out.println("PASS GraphBinaryMazeShortestDistanceContracts groups=20 trials="
                + trials + " checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
