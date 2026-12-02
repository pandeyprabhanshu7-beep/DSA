import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/** Executable contracts and independent oracles for G-15 Number of Enclaves. */
public final class GraphEnclavesContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    private record Cell(int row, int column) {}
    private record Dimensions(int rows, int columns) {}

    /** Counts four-direction land cells that cannot reach the boundary without mutating input. */
    static int countEnclaves(int[][] grid) {
        Dimensions size = validate(grid);
        boolean[][] escaping = new boolean[size.rows()][size.columns()];
        Deque<Cell> queue = new ArrayDeque<>();
        int totalLand = 0;
        for (int[] row : grid) {
            for (int value : row) totalLand += value;
        }

        int escapingLand = 0;
        for (int row = 0; row < size.rows(); row++) {
            if (claim(grid, escaping, row, 0, queue)) escapingLand++;
            if (claim(grid, escaping, row, size.columns() - 1, queue)) escapingLand++;
        }
        for (int column = 0; column < size.columns(); column++) {
            if (claim(grid, escaping, 0, column, queue)) escapingLand++;
            if (claim(grid, escaping, size.rows() - 1, column, queue)) escapingLand++;
        }

        while (!queue.isEmpty()) {
            Cell current = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                int nextRow = current.row() + direction[0];
                int nextColumn = current.column() + direction[1];
                if (claim(grid, escaping, nextRow, nextColumn, queue)) escapingLand++;
            }
        }
        return totalLand - escapingLand;
    }

    private static boolean claim(int[][] grid, boolean[][] escaping, int row, int column,
            Deque<Cell> queue) {
        if (row < 0 || row >= grid.length || column < 0 || column >= grid[0].length
                || grid[row][column] == 0 || escaping[row][column]) return false;
        escaping[row][column] = true;
        queue.addLast(new Cell(row, column));
        return true;
    }

    private static Dimensions validate(int[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("grid must contain at least one row");
        }
        if (grid[0] == null || grid[0].length == 0) {
            throw new IllegalArgumentException("grid rows must be non-null and nonempty");
        }
        int columns = grid[0].length;
        for (int[] row : grid) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("grid must be rectangular");
            }
            for (int value : row) {
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("grid values must be 0 or 1");
                }
            }
        }
        return new Dimensions(grid.length, columns);
    }

    /** Independent oracle: classify every land component and count non-border components' cells. */
    private static int componentOracle(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        Deque<Cell> queue = new ArrayDeque<>();
        int answer = 0;
        for (int startRow = 0; startRow < rows; startRow++) {
            for (int startColumn = 0; startColumn < columns; startColumn++) {
                if (grid[startRow][startColumn] == 0 || visited[startRow][startColumn]) continue;
                int componentSize = 0;
                boolean touchesBorder = false;
                visited[startRow][startColumn] = true;
                queue.addLast(new Cell(startRow, startColumn));
                while (!queue.isEmpty()) {
                    Cell current = queue.removeFirst();
                    componentSize++;
                    touchesBorder |= current.row() == 0 || current.row() == rows - 1
                            || current.column() == 0 || current.column() == columns - 1;
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = current.row() + direction[0];
                        int nextColumn = current.column() + direction[1];
                        if (nextRow >= 0 && nextRow < rows && nextColumn >= 0
                                && nextColumn < columns && grid[nextRow][nextColumn] == 1
                                && !visited[nextRow][nextColumn]) {
                            visited[nextRow][nextColumn] = true;
                            queue.addLast(new Cell(nextRow, nextColumn));
                        }
                    }
                }
                if (!touchesBorder) answer += componentSize;
            }
        }
        return answer;
    }

    /** Independent oracle: connect boundary land to one virtual exterior disjoint-set node. */
    private static int disjointSetOracle(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        int exterior = rows * columns;
        Dsu dsu = new Dsu(exterior + 1);
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 0) continue;
                int cell = row * columns + column;
                if (row == 0 || row == rows - 1 || column == 0 || column == columns - 1) {
                    dsu.union(cell, exterior);
                }
                if (row + 1 < rows && grid[row + 1][column] == 1) {
                    dsu.union(cell, (row + 1) * columns + column);
                }
                if (column + 1 < columns && grid[row][column + 1] == 1) {
                    dsu.union(cell, row * columns + column + 1);
                }
            }
        }
        int answer = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 1
                        && dsu.find(row * columns + column) != dsu.find(exterior)) answer++;
            }
        }
        return answer;
    }

    private static int[][] reflectHorizontally(int[][] grid) {
        int[][] reflected = new int[grid.length][grid[0].length];
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                reflected[row][grid[0].length - 1 - column] = grid[row][column];
            }
        }
        return reflected;
    }

    private static int[][] transpose(int[][] grid) {
        int[][] transposed = new int[grid[0].length][grid.length];
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                transposed[column][row] = grid[row][column];
            }
        }
        return transposed;
    }

    private static int[][] deepCopy(int[][] grid) {
        if (grid == null) return null;
        int[][] copy = new int[grid.length][];
        for (int row = 0; row < grid.length; row++) {
            copy[row] = grid[row] == null ? null : Arrays.copyOf(grid[row], grid[row].length);
        }
        return copy;
    }

    private static void assertCount(int expected, int[][] grid, String label) {
        int actual = countEnclaves(grid);
        if (expected != actual) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(int[][] grid, String label) {
        try {
            countEnclaves(grid);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertCount(3, new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0},
                {0, 1, 1, 0}, {0, 0, 0, 0}}, "canonical"); groups++;
        assertCount(0, new int[][]{{1, 1}, {1, 1}}, "all land"); groups++;
        assertCount(1, new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 0}}, "diagonal"); groups++;
        assertCount(5, new int[][]{{0, 1, 0, 0, 0, 0}, {0, 1, 0, 1, 1, 0},
                {0, 0, 0, 1, 0, 0}, {0, 1, 0, 0, 1, 0}, {0, 0, 0, 0, 0, 0}},
                "several enclaves"); groups++;
        assertCount(0, new int[][]{{0, 0}, {0, 0}}, "all water"); groups++;
        assertCount(0, new int[][]{{1}}, "single land"); groups++;
        assertCount(0, new int[][]{{0}}, "single water"); groups++;
        assertCount(0, new int[][]{{1, 0, 1, 1, 0}}, "one row"); groups++;
        assertCount(0, new int[][]{{1}, {0}, {1}, {1}}, "one column"); groups++;
        assertCount(1, new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}, "center"); groups++;
        assertCount(0, new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}, "connected center"); groups++;
        assertCount(2, new int[][]{{0, 0, 0, 0, 0}, {0, 1, 0, 1, 0},
                {0, 0, 0, 0, 0}}, "two components"); groups++;

        int[][] ownership = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] before = deepCopy(ownership);
        assertCount(1, ownership, "ownership");
        if (!Arrays.deepEquals(before, ownership)) throw new AssertionError("input mutated");
        groups++;
        assertCount(3, reflectHorizontally(new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0},
                {0, 1, 1, 0}, {0, 0, 0, 0}}), "reflection"); groups++;
        assertCount(3, transpose(new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0},
                {0, 1, 1, 0}, {0, 0, 0, 0}}), "transpose"); groups++;
        int[][] repeat = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        if (countEnclaves(repeat) != countEnclaves(repeat)) throw new AssertionError("repeat");
        groups++;
        int[][] longLine = new int[1][50_000];
        Arrays.fill(longLine[0], 1);
        assertCount(0, longLine, "stack-safe line"); groups++;
        expectFailure(null, "null/empty");
        expectFailure(new int[0][], "null/empty"); groups++;
        expectFailure(new int[][]{{0, 1}, {1}}, "ragged"); groups++;
        expectFailure(new int[][]{{0, 2}}, "nonbinary"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xE15C1A5EL);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int rows = 1 + random.nextInt(8);
            int columns = 1 + random.nextInt(8);
            int[][] grid = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = random.nextBoolean() ? 1 : 0;
                }
            }
            int[][] before = deepCopy(grid);
            int actual = countEnclaves(grid);
            if (actual != componentOracle(grid)) throw new AssertionError("component trial=" + trial);
            checks++;
            if (actual != disjointSetOracle(grid)) throw new AssertionError("dsu trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(before, grid)) throw new AssertionError("mutation trial=" + trial);
            checks++;
            if (actual != countEnclaves(reflectHorizontally(grid))) {
                throw new AssertionError("reflection trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    private static final class Dsu {
        private final int[] parent;
        private final byte[] rank;

        Dsu(int size) {
            parent = new int[size];
            rank = new byte[size];
            for (int i = 0; i < size; i++) parent[i] = i;
        }

        int find(int value) {
            while (value != parent[value]) {
                parent[value] = parent[parent[value]];
                value = parent[value];
            }
            return value;
        }

        void union(int left, int right) {
            int a = find(left);
            int b = find(right);
            if (a == b) return;
            if (rank[a] < rank[b]) parent[a] = b;
            else if (rank[a] > rank[b]) parent[b] = a;
            else {
                parent[b] = a;
                rank[a]++;
            }
        }
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphEnclavesContracts groups=20 trials=20000 checks=" + checks);
    }
}
