import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Executable contracts and independent oracles for G-16 Number of Distinct Islands. */
public final class GraphDistinctIslandsContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    private record Cell(int row, int column) {}
    private record Offset(int rowDelta, int columnDelta) {}
    private record Dimensions(int rows, int columns) {}

    /** Counts four-direction island shapes up to translation only, without mutating input. */
    static int countDistinctIslands(int[][] grid) {
        Dimensions size = validate(grid);
        boolean[][] visited = new boolean[size.rows()][size.columns()];
        Set<Set<Offset>> shapes = new HashSet<>();
        Deque<Cell> queue = new ArrayDeque<>();

        for (int startRow = 0; startRow < size.rows(); startRow++) {
            for (int startColumn = 0; startColumn < size.columns(); startColumn++) {
                if (grid[startRow][startColumn] == 0 || visited[startRow][startColumn]) continue;
                Set<Offset> shape = new HashSet<>();
                visited[startRow][startColumn] = true;
                queue.addLast(new Cell(startRow, startColumn));
                while (!queue.isEmpty()) {
                    Cell current = queue.removeFirst();
                    shape.add(new Offset(current.row() - startRow,
                            current.column() - startColumn));
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = current.row() + direction[0];
                        int nextColumn = current.column() + direction[1];
                        if (nextRow >= 0 && nextRow < size.rows() && nextColumn >= 0
                                && nextColumn < size.columns() && grid[nextRow][nextColumn] == 1
                                && !visited[nextRow][nextColumn]) {
                            visited[nextRow][nextColumn] = true;
                            queue.addLast(new Cell(nextRow, nextColumn));
                        }
                    }
                }
                shapes.add(Set.copyOf(shape));
            }
        }
        return shapes.size();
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

    private static List<List<Cell>> components(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        Deque<Cell> queue = new ArrayDeque<>();
        List<List<Cell>> answer = new ArrayList<>();
        for (int startRow = 0; startRow < rows; startRow++) {
            for (int startColumn = 0; startColumn < columns; startColumn++) {
                if (grid[startRow][startColumn] == 0 || visited[startRow][startColumn]) continue;
                List<Cell> component = new ArrayList<>();
                visited[startRow][startColumn] = true;
                queue.addLast(new Cell(startRow, startColumn));
                while (!queue.isEmpty()) {
                    Cell current = queue.removeFirst();
                    component.add(current);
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
                component.sort(Comparator.comparingInt(Cell::row).thenComparingInt(Cell::column));
                answer.add(component);
            }
        }
        return answer;
    }

    /** Independent oracle: compare absolute components pairwise under every implied translation. */
    private static int pairwiseTranslationOracle(int[][] grid) {
        List<List<Cell>> representatives = new ArrayList<>();
        for (List<Cell> candidate : components(grid)) {
            boolean matched = false;
            for (List<Cell> representative : representatives) {
                if (sameUnderTranslation(representative, candidate)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) representatives.add(candidate);
        }
        return representatives.size();
    }

    private static boolean sameUnderTranslation(List<Cell> left, List<Cell> right) {
        if (left.size() != right.size()) return false;
        int rowShift = right.get(0).row() - left.get(0).row();
        int columnShift = right.get(0).column() - left.get(0).column();
        for (int i = 0; i < left.size(); i++) {
            if (left.get(i).row() + rowShift != right.get(i).row()
                    || left.get(i).column() + columnShift != right.get(i).column()) return false;
        }
        return true;
    }

    /** Independent oracle: render each component's minimal bounding-box bitmap. */
    private static int boundingBoxOracle(int[][] grid) {
        Set<String> signatures = new HashSet<>();
        for (List<Cell> component : components(grid)) {
            int minRow = Integer.MAX_VALUE;
            int maxRow = Integer.MIN_VALUE;
            int minColumn = Integer.MAX_VALUE;
            int maxColumn = Integer.MIN_VALUE;
            Set<Long> occupied = new HashSet<>();
            for (Cell cell : component) {
                minRow = Math.min(minRow, cell.row());
                maxRow = Math.max(maxRow, cell.row());
                minColumn = Math.min(minColumn, cell.column());
                maxColumn = Math.max(maxColumn, cell.column());
                occupied.add(code(cell.row(), cell.column()));
            }
            StringBuilder signature = new StringBuilder();
            signature.append(maxRow - minRow + 1).append('x').append(maxColumn - minColumn + 1)
                    .append(':');
            for (int row = minRow; row <= maxRow; row++) {
                for (int column = minColumn; column <= maxColumn; column++) {
                    signature.append(occupied.contains(code(row, column)) ? '1' : '0');
                }
                signature.append('/');
            }
            signatures.add(signature.toString());
        }
        return signatures.size();
    }

    private static long code(int row, int column) {
        return ((long) row << 32) ^ (column & 0xffffffffL);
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
        int actual = countDistinctIslands(grid);
        if (expected != actual) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(int[][] grid, String label) {
        try {
            countDistinctIslands(grid);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertCount(1, new int[][]{{1, 1, 0, 0, 0}, {1, 1, 0, 0, 0},
                {0, 0, 0, 1, 1}, {0, 0, 0, 1, 1}}, "translated blocks"); groups++;
        assertCount(2, new int[][]{{1, 1, 0, 0, 1, 0}, {1, 0, 0, 0, 1, 1}},
                "rotation distinct"); groups++;
        assertCount(1, new int[][]{{1, 0, 0}, {0, 0, 1}, {1, 0, 0}},
                "singleton shape"); groups++;
        assertCount(2, new int[][]{{1, 1, 1, 0, 1, 1}, {0, 0, 0, 0, 1, 0}},
                "line and L"); groups++;
        assertCount(0, new int[][]{{0, 0}, {0, 0}}, "all water"); groups++;
        assertCount(1, new int[][]{{1}}, "single land"); groups++;
        assertCount(1, new int[][]{{1, 1}, {1, 1}}, "all land"); groups++;
        assertCount(1, new int[][]{{1, 0, 1}, {0, 1, 0}, {1, 0, 1}},
                "diagonal singletons"); groups++;
        assertCount(2, new int[][]{{1, 1, 0, 1, 1, 1}}, "row lengths"); groups++;
        assertCount(2, new int[][]{{1}, {0}, {1}, {1}}, "column lengths"); groups++;
        assertCount(1, new int[][]{{1, 1, 0, 0, 0}, {1, 0, 0, 1, 1},
                {0, 0, 0, 1, 0}}, "translated L"); groups++;
        assertCount(2, new int[][]{{1, 1, 0, 0, 1, 1}, {1, 0, 0, 0, 0, 1}},
                "reflection distinct"); groups++;

        int[][] ownership = {{1, 1, 0}, {1, 0, 0}, {0, 0, 1}};
        int[][] before = deepCopy(ownership);
        countDistinctIslands(ownership);
        if (!Arrays.deepEquals(before, ownership)) throw new AssertionError("input mutated");
        groups++;
        int[][] sample = {{1, 1, 0, 1, 1}, {1, 0, 0, 0, 1}};
        if (countDistinctIslands(sample) != countDistinctIslands(transpose(sample))) {
            throw new AssertionError("transpose count");
        }
        groups++;
        if (countDistinctIslands(sample) != countDistinctIslands(reflectHorizontally(sample))) {
            throw new AssertionError("reflection count");
        }
        groups++;
        if (countDistinctIslands(sample) != countDistinctIslands(sample)) {
            throw new AssertionError("repeat");
        }
        groups++;
        int[][] longLine = new int[1][50_000];
        Arrays.fill(longLine[0], 1);
        assertCount(1, longLine, "stack-safe line"); groups++;
        expectFailure(null, "null/empty");
        expectFailure(new int[0][], "null/empty"); groups++;
        expectFailure(new int[][]{{1, 0}, {1}}, "ragged");
        expectFailure(new int[][]{{1}, null}, "null row"); groups++;
        expectFailure(new int[][]{{0, 2}}, "nonbinary"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xD1571C7L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int rows = 1 + random.nextInt(8);
            int columns = 1 + random.nextInt(8);
            int[][] grid = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = random.nextInt(100) < 43 ? 1 : 0;
                }
            }
            int[][] before = deepCopy(grid);
            int actual = countDistinctIslands(grid);
            if (actual != pairwiseTranslationOracle(grid)) {
                throw new AssertionError("pairwise trial=" + trial);
            }
            checks++;
            if (actual != boundingBoxOracle(grid)) {
                throw new AssertionError("bitmap trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, grid)) throw new AssertionError("mutation trial=" + trial);
            checks++;
            if (actual != countDistinctIslands(transpose(grid))) {
                throw new AssertionError("transpose trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphDistinctIslandsContracts groups=20 trials=20000 checks="
                + checks);
    }
}
