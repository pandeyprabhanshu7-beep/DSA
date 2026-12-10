import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/** Executable contract and independent exhaustive checks for G-52 Making a Large Island. */
public final class GraphMakingLargeIslandContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private GraphMakingLargeIslandContracts() {}

    public static int largestIsland(int[][] grid) {
        int n = validate(grid);
        Dsu dsu = new Dsu(n * n);
        int best = 0;

        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                if (grid[row][column] == 0) continue;
                int id = row * n + column;
                best = 1;
                if (row + 1 < n && grid[row + 1][column] == 1) {
                    dsu.union(id, (row + 1) * n + column);
                }
                if (column + 1 < n && grid[row][column + 1] == 1) {
                    dsu.union(id, row * n + column + 1);
                }
            }
        }

        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                if (grid[row][column] == 1) {
                    best = Math.max(best, dsu.componentSize(row * n + column));
                    continue;
                }
                Set<Integer> distinctRoots = new HashSet<>(4);
                int candidate = 1;
                for (int[] direction : DIRECTIONS) {
                    int nextRow = row + direction[0];
                    int nextColumn = column + direction[1];
                    if (nextRow < 0 || nextRow >= n || nextColumn < 0 || nextColumn >= n
                            || grid[nextRow][nextColumn] == 0) continue;
                    int root = dsu.find(nextRow * n + nextColumn);
                    if (distinctRoots.add(root)) candidate += dsu.size[root];
                }
                best = Math.max(best, candidate);
            }
        }
        return best;
    }

    private static int validate(int[][] grid) {
        if (grid == null || grid.length < 1 || grid.length > 500) {
            throw new IllegalArgumentException("grid side length must be inside 1..500");
        }
        int n = grid.length;
        for (int[] row : grid) {
            if (row == null || row.length != n) {
                throw new IllegalArgumentException("grid must be a non-null square matrix");
            }
            for (int cell : row) {
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("grid cells must be binary");
                }
            }
        }
        return n;
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int cell = 0; cell < count; cell++) {
                parent[cell] = cell;
                size[cell] = 1;
            }
        }

        private int find(int cell) {
            int root = cell;
            while (root != parent[root]) root = parent[root];
            while (cell != root) {
                int next = parent[cell];
                parent[cell] = root;
                cell = next;
            }
            return root;
        }

        private void union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) return;
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
        }

        private int componentSize(int cell) {
            return size[find(cell)];
        }
    }

    /** Independent oracle: tries no flip and every water cell, recounting by BFS each time. */
    private static int exhaustiveOracle(int[][] grid) {
        int n = grid.length;
        int best = largestByBfs(grid, -1);
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                if (grid[row][column] == 0) {
                    best = Math.max(best, largestByBfs(grid, row * n + column));
                }
            }
        }
        return best;
    }

    private static int largestByBfs(int[][] grid, int flipped) {
        int n = grid.length;
        boolean[] seen = new boolean[n * n];
        Deque<Integer> queue = new ArrayDeque<>();
        int best = 0;
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                int start = row * n + column;
                if (seen[start] || (grid[row][column] == 0 && start != flipped)) continue;
                seen[start] = true;
                queue.addLast(start);
                int area = 0;
                while (!queue.isEmpty()) {
                    int id = queue.removeFirst();
                    area++;
                    int currentRow = id / n;
                    int currentColumn = id % n;
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = currentRow + direction[0];
                        int nextColumn = currentColumn + direction[1];
                        if (nextRow < 0 || nextRow >= n || nextColumn < 0 || nextColumn >= n) continue;
                        int next = nextRow * n + nextColumn;
                        if (!seen[next] && (grid[nextRow][nextColumn] == 1 || next == flipped)) {
                            seen[next] = true;
                            queue.addLast(next);
                        }
                    }
                }
                best = Math.max(best, area);
            }
        }
        return best;
    }

    private static int[][] copy(int[][] source) {
        if (source == null) return null;
        int[][] result = new int[source.length][];
        for (int index = 0; index < source.length; index++) {
            result[index] = source[index] == null ? null : source[index].clone();
        }
        return result;
    }

    private static int[][] transpose(int[][] grid) {
        int n = grid.length;
        int[][] result = new int[n][n];
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) result[column][row] = grid[row][column];
        }
        return result;
    }

    private static int[][] rotateClockwise(int[][] grid) {
        int n = grid.length;
        int[][] result = new int[n][n];
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) result[column][n - 1 - row] = grid[row][column];
        }
        return result;
    }

    private static boolean deepEquals(int[][] first, int[][] second) {
        return Arrays.deepEquals(first, second);
    }

    private static void expectEquals(String label, int expected, int actual) {
        if (expected != actual) {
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

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("diagonal official", 3, largestIsland(new int[][]{{1, 0}, {0, 1}})); groups++;
        expectEquals("almost full official", 4, largestIsland(new int[][]{{1, 1}, {1, 0}})); groups++;
        expectEquals("all land official", 4, largestIsland(new int[][]{{1, 1}, {1, 1}})); groups++;
        expectEquals("ring root dedupe", 9, largestIsland(new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}})); groups++;
        expectEquals("all water", 1, largestIsland(new int[][]{{0, 0}, {0, 0}})); groups++;
        expectEquals("singleton water", 1, largestIsland(new int[][]{{0}})); groups++;
        expectEquals("singleton land", 1, largestIsland(new int[][]{{1}})); groups++;
        expectEquals("four distinct neighbors", 5, largestIsland(new int[][]{{0, 1, 0}, {1, 0, 1}, {0, 1, 0}})); groups++;
        expectEquals("one existing large component", 7, largestIsland(new int[][]{{1, 1, 0}, {1, 0, 0}, {1, 1, 1}})); groups++;

        expectThrows("null", () -> largestIsland(null)); groups++;
        expectThrows("empty", () -> largestIsland(new int[][]{})); groups++;
        expectThrows("null row", () -> largestIsland(new int[][]{null})); groups++;
        expectThrows("non-square", () -> largestIsland(new int[][]{{1, 0}})); groups++;
        expectThrows("ragged", () -> largestIsland(new int[][]{{1, 0}, {1}})); groups++;
        expectThrows("negative cell", () -> largestIsland(new int[][]{{-1}})); groups++;
        expectThrows("cell above binary", () -> largestIsland(new int[][]{{2}})); groups++;

        int[][] allLand = new int[500][500];
        for (int[] row : allLand) Arrays.fill(row, 1);
        expectEquals("500x500 all land", 250_000, largestIsland(allLand)); groups++;
        int[][] allWater = new int[500][500];
        expectEquals("500x500 all water", 1, largestIsland(allWater)); groups++;
        int[][] verticalSplit = new int[500][500];
        for (int row = 0; row < 500; row++) {
            for (int column = 0; column < 249; column++) verticalSplit[row][column] = 1;
            for (int column = 250; column < 500; column++) verticalSplit[row][column] = 1;
        }
        expectEquals("500x500 bridge column", 249_501, largestIsland(verticalSplit)); groups++;
        int[][] readOnly = {{1, 0}, {0, 1}};
        int[][] snapshot = copy(readOnly);
        largestIsland(readOnly);
        if (!deepEquals(snapshot, readOnly)) throw new AssertionError("read-only deterministic input");
        groups++;

        if (groups != 20) throw new AssertionError("expected 20 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0x52A11A5DL);
        int datasets = 20_000;
        long assertions = 0;
        for (int trial = 0; trial < datasets; trial++) {
            int n = 1 + random.nextInt(6);
            int[][] grid = new int[n][n];
            for (int[] row : grid) {
                for (int column = 0; column < n; column++) row[column] = random.nextBoolean() ? 1 : 0;
            }
            int[][] snapshot = copy(grid);
            int actual = largestIsland(grid);
            expectEquals("oracle trial " + trial, exhaustiveOracle(grid), actual); assertions++;
            if (!deepEquals(snapshot, grid)) throw new AssertionError("mutation trial " + trial);
            assertions++;
            expectEquals("transpose trial " + trial, actual, largestIsland(transpose(grid))); assertions++;
            expectEquals("rotation trial " + trial, actual, largestIsland(rotateClockwise(grid))); assertions++;
        }
        if (assertions != 80_000) throw new AssertionError("unexpected randomized assertion count");
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
