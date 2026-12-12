import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contract and independent recomputation checks for G-51 Number of Islands II. */
public final class GraphDynamicIslandsContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private GraphDynamicIslandsContracts() {}

    /** Mutually exclusive branch totals for the online activation loop. */
    public record WorkCertificate(
            int operations,
            int duplicateNoOps,
            int activations,
            int directionSlots,
            int outOfBoundsSkips,
            int waterSkips,
            int alreadyConnectedSkips,
            int successfulUnions,
            int finalIslands) {
        public WorkCertificate {
            if (operations != duplicateNoOps + activations) {
                throw new IllegalArgumentException("each operation is duplicate or activation");
            }
            if (directionSlots != Math.multiplyExact(4, activations)
                    || directionSlots != outOfBoundsSkips + waterSkips
                    + alreadyConnectedSkips + successfulUnions) {
                throw new IllegalArgumentException("direction outcomes must partition 4A");
            }
            if (finalIslands != activations - successfulUnions) {
                throw new IllegalArgumentException("component conservation is A-U");
            }
        }
    }

    public record CertifiedResult(List<Integer> islandCounts, WorkCertificate certificate) {
        public CertifiedResult {
            islandCounts = List.copyOf(islandCounts);
        }
    }

    public static List<Integer> numOfIslands(int rows, int columns, int[][] operators) {
        return analyze(rows, columns, operators).islandCounts();
    }

    /** Runs the same checked core while certifying every operation and direction branch. */
    public static CertifiedResult analyze(int rows, int columns, int[][] operators) {
        validate(rows, columns, operators);
        int cells = rows * columns;
        Dsu dsu = new Dsu(cells);
        boolean[] land = new boolean[cells];
        List<Integer> answer = new ArrayList<>(operators.length);
        int islands = 0;
        int duplicateNoOps = 0;
        int activations = 0;
        int outOfBoundsSkips = 0;
        int waterSkips = 0;
        int alreadyConnectedSkips = 0;
        int successfulUnions = 0;

        for (int[] operator : operators) {
            int row = operator[0];
            int column = operator[1];
            int id = row * columns + column;
            if (land[id]) {
                duplicateNoOps++;
                answer.add(islands);
                continue;
            }

            land[id] = true;
            activations++;
            islands++;
            for (int[] direction : DIRECTIONS) {
                int nextRow = row + direction[0];
                int nextColumn = column + direction[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    outOfBoundsSkips++;
                    continue;
                }
                int neighbor = nextRow * columns + nextColumn;
                if (!land[neighbor]) {
                    waterSkips++;
                } else if (dsu.union(id, neighbor)) {
                    successfulUnions++;
                    islands--;
                } else {
                    alreadyConnectedSkips++;
                }
            }
            answer.add(islands);
        }
        WorkCertificate certificate = new WorkCertificate(
                operators.length, duplicateNoOps, activations,
                Math.multiplyExact(4, activations), outOfBoundsSkips, waterSkips,
                alreadyConnectedSkips, successfulUnions, islands);
        return new CertifiedResult(answer, certificate);
    }

    private static void validate(int rows, int columns, int[][] operators) {
        if (rows < 1 || rows > 1000 || columns < 1 || columns > 1000) {
            throw new IllegalArgumentException("rows and columns must be inside 1..1000");
        }
        if (operators == null || operators.length < 1 || operators.length > 10_000) {
            throw new IllegalArgumentException("operator count must be inside 1..10000");
        }
        for (int[] operator : operators) {
            if (operator == null || operator.length != 2) {
                throw new IllegalArgumentException("every operator must contain one row and column");
            }
            if (operator[0] < 0 || operator[0] >= rows
                    || operator[1] < 0 || operator[1] >= columns) {
                throw new IllegalArgumentException("operator cell is outside the grid");
            }
        }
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

        private boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) return false;
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            return true;
        }
    }

    /** Independent oracle: after every insertion, recounts all current components with BFS. */
    private static List<Integer> bfsOracle(int rows, int columns, int[][] operators) {
        boolean[][] land = new boolean[rows][columns];
        List<Integer> answer = new ArrayList<>(operators.length);
        for (int[] operator : operators) {
            land[operator[0]][operator[1]] = true;
            answer.add(countByBfs(land));
        }
        return answer;
    }

    private static int countByBfs(boolean[][] land) {
        int rows = land.length;
        int columns = land[0].length;
        boolean[][] seen = new boolean[rows][columns];
        Deque<Integer> queue = new ArrayDeque<>();
        int islands = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (!land[row][column] || seen[row][column]) continue;
                islands++;
                seen[row][column] = true;
                queue.addLast(row * columns + column);
                while (!queue.isEmpty()) {
                    int id = queue.removeFirst();
                    int currentRow = id / columns;
                    int currentColumn = id % columns;
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = currentRow + direction[0];
                        int nextColumn = currentColumn + direction[1];
                        if (nextRow >= 0 && nextRow < rows && nextColumn >= 0 && nextColumn < columns
                                && land[nextRow][nextColumn] && !seen[nextRow][nextColumn]) {
                            seen[nextRow][nextColumn] = true;
                            queue.addLast(nextRow * columns + nextColumn);
                        }
                    }
                }
            }
        }
        return islands;
    }

    private static int[][] deepCopy(int[][] source) {
        if (source == null) return null;
        int[][] copy = new int[source.length][];
        for (int index = 0; index < source.length; index++) {
            copy[index] = source[index] == null ? null : source[index].clone();
        }
        return copy;
    }

    private static void expectEquals(String label, List<Integer> expected, List<Integer> actual) {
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

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("current official", List.of(1, 1, 2, 2), numOfIslands(4, 5,
                new int[][]{{1, 1}, {0, 1}, {3, 3}, {3, 4}})); groups++;
        expectEquals("duplicate then bridge", List.of(1, 1, 2, 1), numOfIslands(3, 3,
                new int[][]{{0, 0}, {0, 0}, {1, 1}, {0, 1}})); groups++;
        WorkCertificate bridgeCertificate = analyze(3, 3,
                new int[][]{{0, 0}, {0, 0}, {1, 1}, {0, 1}}).certificate();
        if (!bridgeCertificate.equals(new WorkCertificate(
                4, 1, 3, 12, 3, 7, 0, 2, 1))) {
            throw new AssertionError("duplicate/bridge work certificate");
        }
        groups++;
        expectEquals("diagonal stays separate", List.of(1, 2, 3, 4), numOfIslands(4, 5,
                new int[][]{{0, 0}, {1, 1}, {2, 2}, {3, 3}})); groups++;
        expectEquals("multi-component bridge", List.of(1, 2, 2, 2, 1), numOfIslands(3, 3,
                new int[][]{{0, 0}, {0, 2}, {1, 0}, {1, 2}, {1, 1}})); groups++;
        expectEquals("singleton", List.of(1), numOfIslands(1, 1, new int[][]{{0, 0}})); groups++;
        expectEquals("repeated singleton", List.of(1, 1, 1), numOfIslands(1, 1,
                new int[][]{{0, 0}, {0, 0}, {0, 0}})); groups++;
        expectEquals("row chain", List.of(1, 1, 1, 1), numOfIslands(1, 4,
                new int[][]{{0, 3}, {0, 2}, {0, 1}, {0, 0}})); groups++;
        expectEquals("column chain", List.of(1, 1, 1, 1), numOfIslands(4, 1,
                new int[][]{{3, 0}, {2, 0}, {1, 0}, {0, 0}})); groups++;
        expectEquals("two neighbors same component", List.of(1, 1, 1, 1), numOfIslands(2, 2,
                new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}})); groups++;
        WorkCertificate cycleCertificate = analyze(2, 2,
                new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}}).certificate();
        if (!cycleCertificate.equals(new WorkCertificate(
                4, 0, 4, 16, 8, 4, 1, 3, 1))) {
            throw new AssertionError("already-connected work certificate");
        }
        groups++;

        expectThrows("null operators", () -> numOfIslands(1, 1, null)); groups++;
        expectThrows("rows below range", () -> numOfIslands(0, 1, new int[][]{{0, 0}})); groups++;
        expectThrows("rows above range", () -> numOfIslands(1001, 1, new int[][]{{0, 0}})); groups++;
        expectThrows("columns below range", () -> numOfIslands(1, 0, new int[][]{{0, 0}})); groups++;
        expectThrows("columns above range", () -> numOfIslands(1, 1001, new int[][]{{0, 0}})); groups++;
        expectThrows("empty operators", () -> numOfIslands(1, 1, new int[][]{})); groups++;
        expectThrows("bad operator shape", () -> numOfIslands(1, 1, new int[][]{{0}})); groups++;
        expectThrows("negative cell", () -> numOfIslands(2, 2, new int[][]{{-1, 0}})); groups++;
        expectThrows("row outside", () -> numOfIslands(2, 2, new int[][]{{2, 0}})); groups++;
        expectThrows("column outside", () -> numOfIslands(2, 2, new int[][]{{0, 2}})); groups++;

        int[][] boundary = new int[10_000][2];
        int index = 0;
        for (int row = 0; row < 10; row++) {
            if ((row & 1) == 0) {
                for (int column = 0; column < 1000; column++) boundary[index++] = new int[]{row, column};
            } else {
                for (int column = 999; column >= 0; column--) boundary[index++] = new int[]{row, column};
            }
        }
        List<Integer> boundaryResult = numOfIslands(1000, 1000, boundary);
        if (boundaryResult.size() != 10_000 || boundaryResult.get(9_999) != 1) {
            throw new AssertionError("1000x1000 / 10000-operation boundary");
        }
        groups++;
        if (groups != 22) throw new AssertionError("expected 22 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static int[][] randomOperators(Random random, int rows, int columns) {
        int count = 1 + random.nextInt(30);
        int[][] operators = new int[count][2];
        for (int index = 0; index < count; index++) {
            if (index > 0 && random.nextInt(4) == 0) {
                operators[index] = operators[random.nextInt(index)].clone();
            } else {
                operators[index][0] = random.nextInt(rows);
                operators[index][1] = random.nextInt(columns);
            }
        }
        return operators;
    }

    private static int[][] transpose(int[][] operators) {
        int[][] result = new int[operators.length][2];
        for (int index = 0; index < operators.length; index++) {
            result[index][0] = operators[index][1];
            result[index][1] = operators[index][0];
        }
        return result;
    }

    private static int[][] insertDuplicate(int[][] operators, int duplicateIndex) {
        int[][] result = new int[operators.length + 1][2];
        for (int source = 0, target = 0; source < operators.length; source++, target++) {
            result[target] = operators[source].clone();
            if (source == duplicateIndex) result[++target] = operators[source].clone();
        }
        return result;
    }

    private static List<Integer> withDuplicateCount(List<Integer> original, int duplicateIndex) {
        List<Integer> expected = new ArrayList<>(original.size() + 1);
        for (int index = 0; index < original.size(); index++) {
            expected.add(original.get(index));
            if (index == duplicateIndex) expected.add(original.get(index));
        }
        return expected;
    }

    private static void randomizedChecks() {
        Random random = new Random(0x151A2DL);
        int datasets = 20_000;
        int assertions = 0;
        for (int dataset = 0; dataset < datasets; dataset++) {
            int rows = 1 + random.nextInt(6);
            int columns = 1 + random.nextInt(6);
            int[][] operators = randomOperators(random, rows, columns);
            int[][] snapshot = deepCopy(operators);
            List<Integer> actual = numOfIslands(rows, columns, operators);
            expectEquals("oracle parity " + dataset, bfsOracle(rows, columns, operators), actual);
            assertions++;
            if (!Arrays.deepEquals(snapshot, operators)) throw new AssertionError("nonmutation " + dataset);
            assertions++;
            expectEquals("transpose invariance " + dataset, actual,
                    numOfIslands(columns, rows, transpose(operators)));
            assertions++;
            int duplicateIndex = random.nextInt(operators.length);
            expectEquals("duplicate insertion " + dataset, withDuplicateCount(actual, duplicateIndex),
                    numOfIslands(rows, columns, insertDuplicate(operators, duplicateIndex)));
            assertions++;
        }
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
