import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** Executable contract and independent component checks for G-53 Most Stones Removed. */
public final class GraphMostStonesRemovedContracts {
    private GraphMostStonesRemovedContracts() {}

    public static int removeStones(int[][] stones) {
        validate(stones);
        Dsu dsu = new Dsu(stones.length * 2);
        Map<Integer, Integer> nodeByCoordinate = new HashMap<>();
        int nextNode = 0;

        for (int[] stone : stones) {
            int rowKey = stone[0] << 1;
            int columnKey = (stone[1] << 1) | 1; // odd keys keep columns separate from rows
            Integer rowNode = nodeByCoordinate.get(rowKey);
            if (rowNode == null) {
                rowNode = nextNode++;
                nodeByCoordinate.put(rowKey, rowNode);
            }
            Integer columnNode = nodeByCoordinate.get(columnKey);
            if (columnNode == null) {
                columnNode = nextNode++;
                nodeByCoordinate.put(columnKey, columnNode);
            }
            dsu.union(rowNode, columnNode);
        }

        Set<Integer> roots = new HashSet<>();
        for (int node = 0; node < nextNode; node++) roots.add(dsu.find(node));
        return stones.length - roots.size();
    }

    private static void validate(int[][] stones) {
        if (stones == null || stones.length < 1 || stones.length > 1000) {
            throw new IllegalArgumentException("stone count must be inside 1..1000");
        }
        Set<Long> positions = new HashSet<>();
        for (int[] stone : stones) {
            if (stone == null || stone.length != 2) {
                throw new IllegalArgumentException("every stone must contain one row and column");
            }
            if (stone[0] < 0 || stone[0] > 10_000 || stone[1] < 0 || stone[1] > 10_000) {
                throw new IllegalArgumentException("coordinates must be inside 0..10000");
            }
            long position = ((long) stone[0] << 32) | (stone[1] & 0xffffffffL);
            if (!positions.add(position)) throw new IllegalArgumentException("stone positions must be unique");
        }
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int node = 0; node < count; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        private int find(int node) {
            int root = node;
            while (root != parent[root]) root = parent[root];
            while (node != root) {
                int next = parent[node];
                parent[node] = root;
                node = next;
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
    }

    /** Independent oracle: builds the quadratic stone graph and counts its BFS components. */
    private static int bfsOracle(int[][] stones) {
        int n = stones.length;
        boolean[] seen = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        int components = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) continue;
            components++;
            seen[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int next = 0; next < n; next++) {
                    if (!seen[next] && (stones[current][0] == stones[next][0]
                            || stones[current][1] == stones[next][1])) {
                        seen[next] = true;
                        queue.addLast(next);
                    }
                }
            }
        }
        return n - components;
    }

    private static int[][] copy(int[][] source) {
        if (source == null) return null;
        int[][] result = new int[source.length][];
        for (int index = 0; index < source.length; index++) {
            result[index] = source[index] == null ? null : source[index].clone();
        }
        return result;
    }

    private static int[][] permute(int[][] stones, Random random) {
        int[][] result = copy(stones);
        for (int index = result.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = result[index];
            result[index] = result[other];
            result[other] = temporary;
        }
        return result;
    }

    private static int[][] swapAxes(int[][] stones) {
        int[][] result = new int[stones.length][2];
        for (int index = 0; index < stones.length; index++) {
            result[index][0] = stones[index][1];
            result[index][1] = stones[index][0];
        }
        return result;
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
        expectEquals("official connected", 5, removeStones(new int[][]{
                {0, 0}, {0, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 2}})); groups++;
        expectEquals("official split", 3, removeStones(new int[][]{
                {0, 0}, {0, 2}, {1, 1}, {2, 0}, {2, 2}})); groups++;
        expectEquals("singleton", 0, removeStones(new int[][]{{0, 0}})); groups++;
        expectEquals("one row", 3, removeStones(new int[][]{{2, 0}, {2, 3}, {2, 7}, {2, 10}})); groups++;
        expectEquals("one column", 3, removeStones(new int[][]{{0, 4}, {3, 4}, {7, 4}, {10, 4}})); groups++;
        expectEquals("two components", 2, removeStones(new int[][]{{0, 0}, {0, 1}, {2, 2}, {3, 2}})); groups++;
        expectEquals("row-column chain", 2, removeStones(new int[][]{{0, 0}, {0, 1}, {1, 1}, {2, 2}})); groups++;
        expectEquals("coordinate maximum", 2, removeStones(new int[][]{{10_000, 10_000}, {10_000, 0}, {0, 0}})); groups++;
        expectEquals("all isolated", 0, removeStones(new int[][]{{0, 0}, {1, 1}, {2, 2}})); groups++;

        expectThrows("null", () -> removeStones(null)); groups++;
        expectThrows("empty", () -> removeStones(new int[][]{})); groups++;
        expectThrows("too many", () -> removeStones(new int[1001][2])); groups++;
        expectThrows("null stone", () -> removeStones(new int[][]{null})); groups++;
        expectThrows("bad shape", () -> removeStones(new int[][]{{0}})); groups++;
        expectThrows("negative coordinate", () -> removeStones(new int[][]{{-1, 0}})); groups++;
        expectThrows("coordinate above maximum", () -> removeStones(new int[][]{{0, 10_001}})); groups++;
        expectThrows("duplicate position", () -> removeStones(new int[][]{{1, 2}, {1, 2}})); groups++;

        int[][] sameRow = new int[1000][2];
        for (int index = 0; index < sameRow.length; index++) sameRow[index] = new int[]{10_000, index};
        expectEquals("1000 same-row boundary", 999, removeStones(sameRow)); groups++;
        int[][] diagonal = new int[1000][2];
        for (int index = 0; index < diagonal.length; index++) diagonal[index] = new int[]{index, index};
        expectEquals("1000 isolated boundary", 0, removeStones(diagonal)); groups++;
        int[][] readOnly = {{0, 0}, {0, 1}, {1, 1}};
        int[][] snapshot = copy(readOnly);
        removeStones(readOnly);
        if (!Arrays.deepEquals(snapshot, readOnly)) throw new AssertionError("read-only deterministic input");
        groups++;

        if (groups != 20) throw new AssertionError("expected 20 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static int[][] randomStones(Random random) {
        int count = 1 + random.nextInt(20);
        int[][] stones = new int[count][2];
        Set<Integer> used = new HashSet<>();
        int index = 0;
        while (index < count) {
            int row = random.nextInt(8);
            int column = random.nextInt(8);
            if (!used.add(row * 8 + column)) continue;
            stones[index++] = new int[]{row, column};
        }
        return stones;
    }

    private static void randomizedChecks() {
        Random random = new Random(0x53A11A5DL);
        int datasets = 20_000;
        long assertions = 0;
        for (int trial = 0; trial < datasets; trial++) {
            int[][] stones = randomStones(random);
            int[][] snapshot = copy(stones);
            int actual = removeStones(stones);
            expectEquals("oracle trial " + trial, bfsOracle(stones), actual); assertions++;
            if (!Arrays.deepEquals(snapshot, stones)) throw new AssertionError("mutation trial " + trial);
            assertions++;
            expectEquals("permutation trial " + trial, actual, removeStones(permute(stones, random))); assertions++;
            expectEquals("axis-swap trial " + trial, actual, removeStones(swapAxes(stones))); assertions++;
        }
        if (assertions != 80_000) throw new AssertionError("unexpected randomized assertion count");
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
