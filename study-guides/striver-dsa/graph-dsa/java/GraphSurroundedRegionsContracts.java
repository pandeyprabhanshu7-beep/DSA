import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/** Executable contracts and independent oracles for G-14 Surrounded Regions. */
public final class GraphSurroundedRegionsContracts {
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    private record Cell(int row, int column) {}
    private record Dimensions(int rows, int columns) {}

    /** Captures four-direction O regions that do not touch the border, in place. */
    static void captureInPlace(char[][] board) {
        Dimensions size = validate(board);
        Deque<Cell> queue = new ArrayDeque<>();

        for (int row = 0; row < size.rows(); row++) {
            markSafe(board, row, 0, queue);
            markSafe(board, row, size.columns() - 1, queue);
        }
        for (int column = 0; column < size.columns(); column++) {
            markSafe(board, 0, column, queue);
            markSafe(board, size.rows() - 1, column, queue);
        }

        while (!queue.isEmpty()) {
            Cell current = queue.removeFirst();
            for (int[] direction : DIRECTIONS) {
                markSafe(board, current.row() + direction[0],
                        current.column() + direction[1], queue);
            }
        }

        for (int row = 0; row < size.rows(); row++) {
            for (int column = 0; column < size.columns(); column++) {
                if (board[row][column] == 'O') board[row][column] = 'X';
                else if (board[row][column] == 'S') board[row][column] = 'O';
            }
        }
    }

    /** Preservation wrapper for callers that do not authorize input mutation. */
    static char[][] captureCopy(char[][] board) {
        validate(board);
        char[][] copy = deepCopy(board);
        captureInPlace(copy);
        return copy;
    }

    private static void markSafe(char[][] board, int row, int column, Deque<Cell> queue) {
        if (row < 0 || row >= board.length || column < 0
                || column >= board[0].length || board[row][column] != 'O') return;
        board[row][column] = 'S';
        queue.addLast(new Cell(row, column));
    }

    private static Dimensions validate(char[][] board) {
        if (board == null || board.length == 0) {
            throw new IllegalArgumentException("board must contain at least one row");
        }
        if (board[0] == null || board[0].length == 0) {
            throw new IllegalArgumentException("board rows must be non-null and nonempty");
        }
        int columns = board[0].length;
        for (int row = 0; row < board.length; row++) {
            if (board[row] == null || board[row].length != columns) {
                throw new IllegalArgumentException("board must be rectangular");
            }
            for (char value : board[row]) {
                if (value != 'X' && value != 'O') {
                    throw new IllegalArgumentException("board values must be X or O");
                }
            }
        }
        return new Dimensions(board.length, columns);
    }

    /** Independent oracle: classify each connected O component and whether it touches a border. */
    private static char[][] componentOracle(char[][] source) {
        int rows = source.length;
        int columns = source[0].length;
        char[][] answer = deepCopy(source);
        boolean[][] visited = new boolean[rows][columns];
        Deque<Cell> component = new ArrayDeque<>();
        Deque<Cell> frontier = new ArrayDeque<>();

        for (int startRow = 0; startRow < rows; startRow++) {
            for (int startColumn = 0; startColumn < columns; startColumn++) {
                if (source[startRow][startColumn] != 'O' || visited[startRow][startColumn]) continue;
                boolean touchesBorder = false;
                visited[startRow][startColumn] = true;
                frontier.addLast(new Cell(startRow, startColumn));
                while (!frontier.isEmpty()) {
                    Cell current = frontier.removeFirst();
                    component.addLast(current);
                    touchesBorder |= current.row() == 0 || current.row() == rows - 1
                            || current.column() == 0 || current.column() == columns - 1;
                    for (int[] direction : DIRECTIONS) {
                        int nextRow = current.row() + direction[0];
                        int nextColumn = current.column() + direction[1];
                        if (nextRow >= 0 && nextRow < rows && nextColumn >= 0
                                && nextColumn < columns && source[nextRow][nextColumn] == 'O'
                                && !visited[nextRow][nextColumn]) {
                            visited[nextRow][nextColumn] = true;
                            frontier.addLast(new Cell(nextRow, nextColumn));
                        }
                    }
                }
                if (!touchesBorder) {
                    for (Cell cell : component) answer[cell.row()][cell.column()] = 'X';
                }
                component.clear();
            }
        }
        return answer;
    }

    /** Independent oracle: connect every border O to one virtual disjoint-set node. */
    private static char[][] disjointSetOracle(char[][] source) {
        int rows = source.length;
        int columns = source[0].length;
        int border = rows * columns;
        Dsu dsu = new Dsu(border + 1);
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (source[row][column] != 'O') continue;
                int cell = row * columns + column;
                if (row == 0 || row == rows - 1 || column == 0 || column == columns - 1) {
                    dsu.union(cell, border);
                }
                if (row + 1 < rows && source[row + 1][column] == 'O') {
                    dsu.union(cell, (row + 1) * columns + column);
                }
                if (column + 1 < columns && source[row][column + 1] == 'O') {
                    dsu.union(cell, row * columns + column + 1);
                }
            }
        }
        char[][] answer = deepCopy(source);
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (source[row][column] == 'O'
                        && dsu.find(row * columns + column) != dsu.find(border)) {
                    answer[row][column] = 'X';
                }
            }
        }
        return answer;
    }

    private static char[][] reflectHorizontally(char[][] board) {
        int rows = board.length;
        int columns = board[0].length;
        char[][] reflected = new char[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                reflected[row][columns - 1 - column] = board[row][column];
            }
        }
        return reflected;
    }

    private static char[][] deepCopy(char[][] board) {
        if (board == null) return null;
        char[][] copy = new char[board.length][];
        for (int row = 0; row < board.length; row++) {
            copy[row] = board[row] == null ? null : Arrays.copyOf(board[row], board[row].length);
        }
        return copy;
    }

    private static void assertBoard(char[][] expected, char[][] actual, String label) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.deepToString(expected)
                    + " actual=" + Arrays.deepToString(actual));
        }
    }

    private static void expectFailure(char[][] board, String label) {
        char[][] snapshot = deepCopy(board);
        try {
            captureInPlace(board);
            throw new AssertionError(label + " did not fail");
        } catch (IllegalArgumentException expected) {
            if (!Arrays.deepEquals(snapshot, board)) throw new AssertionError(label + " mutated input");
        }
    }

    private static int deterministicGroups() {
        int groups = 0;
        assertBoard(new char[][]{{'X','X','X','X'},{'X','X','X','X'},{'X','X','X','X'},{'X','O','X','X'}},
                captureCopy(new char[][]{{'X','X','X','X'},{'X','O','O','X'},{'X','X','O','X'},{'X','O','X','X'}}), "canonical"); groups++;
        assertBoard(new char[][]{{'X','X','X'},{'X','X','X'},{'X','X','X'}},
                captureCopy(new char[][]{{'X','X','X'},{'X','O','X'},{'X','X','X'}}), "center"); groups++;
        assertBoard(new char[][]{{'O','X','X'},{'X','X','X'},{'X','X','X'}},
                captureCopy(new char[][]{{'O','X','X'},{'X','O','X'},{'X','X','X'}}), "diagonal excluded"); groups++;
        assertBoard(new char[][]{{'O','O','O'},{'O','O','O'}},
                captureCopy(new char[][]{{'O','O','O'},{'O','O','O'}}), "all O"); groups++;
        assertBoard(new char[][]{{'X','X'},{'X','X'}},
                captureCopy(new char[][]{{'X','X'},{'X','X'}}), "all X"); groups++;
        assertBoard(new char[][]{{'O'}}, captureCopy(new char[][]{{'O'}}), "single O"); groups++;
        assertBoard(new char[][]{{'X'}}, captureCopy(new char[][]{{'X'}}), "single X"); groups++;
        assertBoard(new char[][]{{'X','O','O','X'}},
                captureCopy(new char[][]{{'X','O','O','X'}}), "one row"); groups++;
        assertBoard(new char[][]{{'O'},{'O'},{'X'}},
                captureCopy(new char[][]{{'O'},{'O'},{'X'}}), "one column"); groups++;
        assertBoard(new char[][]{{'X','X','X','X','X'},{'X','X','X','X','X'},{'X','X','X','X','X'},{'O','X','X','X','O'}},
                captureCopy(new char[][]{{'X','X','X','X','X'},{'X','O','X','O','X'},{'X','X','X','X','X'},{'O','X','X','X','O'}}), "two enclosed groups"); groups++;

        char[][] source = {{'X','O','X'},{'X','X','X'}};
        char[][] snapshot = deepCopy(source);
        char[][] copied = captureCopy(source);
        assertBoard(snapshot, source, "copy preserves input");
        if (copied == source || copied[0] == source[0]) throw new AssertionError("copy aliases input");
        groups++;

        char[][] idempotent = {{'X','X','X'},{'X','O','X'},{'X','X','X'}};
        captureInPlace(idempotent);
        char[][] once = deepCopy(idempotent);
        captureInPlace(idempotent);
        assertBoard(once, idempotent, "idempotence"); groups++;

        char[][] line = new char[1][50_000];
        Arrays.fill(line[0], 'O');
        captureInPlace(line);
        if (line[0][0] != 'O' || line[0][49_999] != 'O') throw new AssertionError("large line");
        groups++;

        expectFailure(null, "null"); groups++;
        expectFailure(new char[0][], "zero rows"); groups++;
        expectFailure(new char[][]{null}, "null first row"); groups++;
        expectFailure(new char[][]{{}}, "zero columns"); groups++;
        expectFailure(new char[][]{{'X','O'},{'X'}}, "ragged"); groups++;
        expectFailure(new char[][]{{'X'},null}, "later null row"); groups++;
        expectFailure(new char[][]{{'X','S'}}, "invalid value"); groups++;
        return groups;
    }

    private static long randomizedChecks(int trials) {
        Random random = new Random(0x5A77014L);
        long checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int rows = 1 + random.nextInt(8);
            int columns = 1 + random.nextInt(8);
            char[][] source = new char[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    source[row][column] = random.nextBoolean() ? 'O' : 'X';
                }
            }
            char[][] snapshot = deepCopy(source);
            char[][] actual = captureCopy(source);
            assertBoard(componentOracle(source), actual, "component oracle trial " + trial); checks++;
            assertBoard(disjointSetOracle(source), actual, "DSU oracle trial " + trial); checks++;
            assertBoard(snapshot, source, "copy nonmutation trial " + trial); checks++;
            assertBoard(reflectHorizontally(actual), captureCopy(reflectHorizontally(source)),
                    "reflection trial " + trial); checks++;
        }
        return checks;
    }

    private static final class Dsu {
        private final int[] parent;
        private final byte[] rank;

        Dsu(int size) {
            parent = new int[size];
            rank = new byte[size];
            for (int index = 0; index < size; index++) parent[index] = index;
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
            else { parent[b] = a; rank[a]++; }
        }
    }

    public static void main(String[] args) {
        int groups = deterministicGroups();
        int trials = 20_000;
        long checks = randomizedChecks(trials);
        System.out.printf("PASS GraphSurroundedRegionsContracts groups=%d trials=%d checks=%d%n",
                groups, trials, checks);
    }
}
