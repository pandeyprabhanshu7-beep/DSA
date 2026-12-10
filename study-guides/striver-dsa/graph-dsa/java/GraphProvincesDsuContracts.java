import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/** Executable current-problem contract and independent checks for G-48 Provinces via DSU. */
public final class GraphProvincesDsuContracts {
    private GraphProvincesDsuContracts() {}

    /** Returns the number of connected components in a valid city-connectivity matrix. */
    public static int findCircleNum(int[][] isConnected) {
        validate(isConnected);
        int cityCount = isConnected.length;
        Dsu dsu = new Dsu(cityCount);
        for (int first = 0; first < cityCount; first++) {
            for (int second = first + 1; second < cityCount; second++) {
                if (isConnected[first][second] == 1) {
                    dsu.union(first, second);
                }
            }
        }
        return dsu.components();
    }

    private static void validate(int[][] matrix) {
        if (matrix == null || matrix.length < 1 || matrix.length > 200) {
            throw new IllegalArgumentException("matrix size must be inside 1..200");
        }
        int cityCount = matrix.length;
        for (int row = 0; row < cityCount; row++) {
            if (matrix[row] == null || matrix[row].length != cityCount) {
                throw new IllegalArgumentException("isConnected must be square");
            }
            for (int column = 0; column < cityCount; column++) {
                int value = matrix[row][column];
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("matrix entries must be binary");
                }
                if (row == column && value != 1) {
                    throw new IllegalArgumentException("every city must connect to itself");
                }
                if (column < row && value != matrix[column][row]) {
                    throw new IllegalArgumentException("matrix must be symmetric");
                }
            }
        }
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;
        private int components;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            components = count;
            for (int city = 0; city < count; city++) {
                parent[city] = city;
                size[city] = 1;
            }
        }

        private int find(int city) {
            int root = city;
            while (root != parent[root]) {
                root = parent[root];
            }
            while (city != root) {
                int next = parent[city];
                parent[city] = root;
                city = next;
            }
            return root;
        }

        private boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return false;
            }
            if (size[firstRoot] < size[secondRoot]
                    || (size[firstRoot] == size[secondRoot] && firstRoot > secondRoot)) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            components--;
            return true;
        }

        private int components() {
            return components;
        }
    }

    /** Independent iterative BFS oracle: no representatives, sizes, or union operations. */
    private static int bfsOracle(int[][] matrix) {
        boolean[] seen = new boolean[matrix.length];
        Deque<Integer> queue = new ArrayDeque<>();
        int components = 0;
        for (int start = 0; start < matrix.length; start++) {
            if (seen[start]) {
                continue;
            }
            components++;
            seen[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int city = queue.removeFirst();
                for (int neighbor = 0; neighbor < matrix.length; neighbor++) {
                    if (matrix[city][neighbor] == 1 && !seen[neighbor]) {
                        seen[neighbor] = true;
                        queue.addLast(neighbor);
                    }
                }
            }
        }
        return components;
    }

    private static int[] bfsLabels(int[][] matrix) {
        int[] label = new int[matrix.length];
        Arrays.fill(label, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        int nextLabel = 0;
        for (int start = 0; start < matrix.length; start++) {
            if (label[start] != -1) {
                continue;
            }
            label[start] = nextLabel;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int city = queue.removeFirst();
                for (int neighbor = 0; neighbor < matrix.length; neighbor++) {
                    if (matrix[city][neighbor] == 1 && label[neighbor] == -1) {
                        label[neighbor] = nextLabel;
                        queue.addLast(neighbor);
                    }
                }
            }
            nextLabel++;
        }
        return label;
    }

    private static int[][] deepCopy(int[][] input) {
        int[][] copy = new int[input.length][];
        for (int row = 0; row < input.length; row++) {
            copy[row] = input[row] == null ? null : input[row].clone();
        }
        return copy;
    }

    private static int[][] permute(int[][] matrix, int[] permutation) {
        int[][] result = new int[matrix.length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                result[row][column] = matrix[permutation[row]][permutation[column]];
            }
        }
        return result;
    }

    /** Adds all redundant within-province direct edges without merging provinces. */
    private static int[][] transitiveClosureCopy(int[][] matrix) {
        int[] label = bfsLabels(matrix);
        int[][] result = deepCopy(matrix);
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                if (label[row] == label[column]) {
                    result[row][column] = 1;
                }
            }
        }
        return result;
    }

    private static int[][] randomMatrix(Random random, int cityCount) {
        int[][] matrix = new int[cityCount][cityCount];
        for (int city = 0; city < cityCount; city++) {
            matrix[city][city] = 1;
        }
        for (int first = 0; first < cityCount; first++) {
            for (int second = first + 1; second < cityCount; second++) {
                int connected = random.nextInt(5) == 0 ? 1 : 0;
                matrix[first][second] = connected;
                matrix[second][first] = connected;
            }
        }
        return matrix;
    }

    private static void expectEquals(String label, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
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
        expectEquals("official two provinces", 2, findCircleNum(
                new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
        groups++;
        expectEquals("official three provinces", 3, findCircleNum(
                new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
        groups++;
        expectEquals("transitive chain", 1, findCircleNum(
                new int[][]{{1, 1, 0}, {1, 1, 1}, {0, 1, 1}}));
        groups++;
        expectEquals("singleton", 1, findCircleNum(new int[][]{{1}}));
        groups++;
        expectEquals("two dense groups", 2, findCircleNum(new int[][]{
                {1, 1, 0, 0}, {1, 1, 0, 0}, {0, 0, 1, 1}, {0, 0, 1, 1}}));
        groups++;
        expectEquals("interleaved labels", 2, findCircleNum(new int[][]{
                {1, 0, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 0}, {1, 0, 0, 1}}));
        groups++;
        expectEquals("redundant triangle", 1, findCircleNum(
                new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}));
        groups++;

        int[][] preserved = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        int[][] snapshot = deepCopy(preserved);
        expectEquals("ownership result", 2, findCircleNum(preserved));
        expectTrue("matrix is read-only", Arrays.deepEquals(snapshot, preserved));
        groups++;

        int[][] identityBoundary = new int[200][200];
        for (int city = 0; city < 200; city++) {
            identityBoundary[city][city] = 1;
        }
        expectEquals("200-city identity boundary", 200, findCircleNum(identityBoundary));
        groups++;
        int[][] chainBoundary = new int[200][200];
        for (int city = 0; city < 200; city++) {
            chainBoundary[city][city] = 1;
            if (city > 0) {
                chainBoundary[city - 1][city] = 1;
                chainBoundary[city][city - 1] = 1;
            }
        }
        expectEquals("200-city chain boundary", 1, findCircleNum(chainBoundary));
        groups++;

        expectThrows("null matrix", () -> findCircleNum(null));
        groups++;
        expectThrows("empty matrix", () -> findCircleNum(new int[0][0]));
        groups++;
        expectThrows("more than 200 cities", () -> findCircleNum(new int[201][201]));
        groups++;
        expectThrows("null row", () -> findCircleNum(new int[][]{null}));
        groups++;
        expectThrows("ragged matrix", () -> findCircleNum(new int[][]{{1, 0}, {0}}));
        groups++;
        expectThrows("rectangular matrix", () -> findCircleNum(
                new int[][]{{1, 0, 0}, {0, 1, 0}}));
        groups++;
        expectThrows("nonbinary high", () -> findCircleNum(new int[][]{{1, 2}, {2, 1}}));
        groups++;
        expectThrows("nonbinary low", () -> findCircleNum(new int[][]{{1, -1}, {-1, 1}}));
        groups++;
        expectThrows("zero diagonal", () -> findCircleNum(new int[][]{{0}}));
        groups++;
        expectThrows("asymmetric matrix", () -> findCircleNum(new int[][]{{1, 1}, {0, 1}}));
        groups++;
        expectEquals("deterministic group count", 20, groups);
        System.out.println("deterministic groups=" + groups + ", boundary cities=200");
    }

    private static void randomizedChecks() {
        Random random = new Random(48_048L);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int cityCount = 1 + random.nextInt(30);
            int[][] matrix = randomMatrix(random, cityCount);
            int[][] snapshot = deepCopy(matrix);
            int expected = bfsOracle(matrix);
            int actual = findCircleNum(matrix);
            expectEquals("BFS oracle trial " + trial, expected, actual);
            checks++;
            expectTrue("nonmutation trial " + trial, Arrays.deepEquals(snapshot, matrix));
            checks++;

            int[] permutation = new int[cityCount];
            for (int city = 0; city < cityCount; city++) {
                permutation[city] = city;
            }
            for (int city = cityCount - 1; city > 0; city--) {
                int other = random.nextInt(city + 1);
                int temporary = permutation[city];
                permutation[city] = permutation[other];
                permutation[other] = temporary;
            }
            expectEquals("label permutation trial " + trial, expected,
                    findCircleNum(permute(matrix, permutation)));
            checks++;
            expectEquals("redundant within-province edges trial " + trial, expected,
                    findCircleNum(transitiveClosureCopy(matrix)));
            checks++;
        }
        expectEquals("random check count", 80_000, checks);
        System.out.println("seeded trials=" + trials + ", independent/metamorphic checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        System.out.println("GraphProvincesDsuContracts: PASS");
    }
}
