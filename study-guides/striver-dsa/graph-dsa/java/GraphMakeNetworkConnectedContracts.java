import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Executable current-problem contract and independent checks for G-49 Make Network Connected. */
public final class GraphMakeNetworkConnectedContracts {
    private GraphMakeNetworkConnectedContracts() {}

    /** Returns the minimum cable moves, or -1 when the valid simple graph has too few cables. */
    public static int makeConnected(int computerCount, int[][] connections) {
        validate(computerCount, connections);
        if (connections.length < computerCount - 1) {
            return -1;
        }
        Dsu dsu = new Dsu(computerCount);
        for (int[] connection : connections) {
            dsu.union(connection[0], connection[1]);
        }
        return dsu.components() - 1;
    }

    private static void validate(int computerCount, int[][] connections) {
        if (computerCount < 1 || computerCount > 100_000) {
            throw new IllegalArgumentException("computerCount must be inside 1..100000");
        }
        if (connections == null || connections.length > 100_000
                || connections.length > (long) computerCount * (computerCount - 1) / 2) {
            throw new IllegalArgumentException("invalid connection count");
        }
        Set<Long> uniqueEdges = new HashSet<>();
        for (int[] edge : connections) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every connection must contain two endpoints");
            }
            int first = edge[0];
            int second = edge[1];
            if (first < 0 || first >= computerCount || second < 0 || second >= computerCount) {
                throw new IllegalArgumentException("endpoint outside 0..n-1");
            }
            if (first == second) {
                throw new IllegalArgumentException("self-cables are outside the problem contract");
            }
            int low = Math.min(first, second);
            int high = Math.max(first, second);
            long key = ((long) low << 32) ^ (high & 0xffffffffL);
            if (!uniqueEdges.add(key)) {
                throw new IllegalArgumentException("repeated undirected connection");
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
            for (int node = 0; node < count; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        private int find(int node) {
            int root = node;
            while (root != parent[root]) {
                root = parent[root];
            }
            while (node != root) {
                int next = parent[node];
                parent[node] = root;
                node = next;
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

    /** Independent BFS oracle: no representatives, path compression, or union-by-size. */
    private static int bfsOracle(int computerCount, int[][] connections) {
        if (connections.length < computerCount - 1) {
            return -1;
        }
        List<List<Integer>> graph = new ArrayList<>(computerCount);
        for (int node = 0; node < computerCount; node++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : connections) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        boolean[] seen = new boolean[computerCount];
        Deque<Integer> queue = new ArrayDeque<>();
        int components = 0;
        for (int start = 0; start < computerCount; start++) {
            if (seen[start]) {
                continue;
            }
            components++;
            seen[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int node = queue.removeFirst();
                for (int neighbor : graph.get(node)) {
                    if (!seen[neighbor]) {
                        seen[neighbor] = true;
                        queue.addLast(neighbor);
                    }
                }
            }
        }
        return components - 1;
    }

    private static int[][] deepCopy(int[][] edges) {
        int[][] copy = new int[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            copy[index] = edges[index] == null ? null : edges[index].clone();
        }
        return copy;
    }

    private static int[][] permuteLabels(int[][] edges, int[] permutation) {
        int[][] result = new int[edges.length][2];
        for (int index = 0; index < edges.length; index++) {
            result[index][0] = permutation[edges[index][0]];
            result[index][1] = permutation[edges[index][1]];
        }
        return result;
    }

    private static int[][] reorderAndOrient(int[][] edges, Random random) {
        List<int[]> shuffled = new ArrayList<>(edges.length);
        for (int[] edge : edges) {
            shuffled.add(random.nextBoolean()
                    ? new int[]{edge[0], edge[1]}
                    : new int[]{edge[1], edge[0]});
        }
        Collections.shuffle(shuffled, random);
        return shuffled.toArray(int[][]::new);
    }

    private static int[][] randomSimpleGraph(Random random, int computerCount) {
        List<int[]> edges = new ArrayList<>();
        for (int first = 0; first < computerCount; first++) {
            for (int second = first + 1; second < computerCount; second++) {
                if (random.nextInt(5) == 0) {
                    edges.add(new int[]{first, second});
                }
            }
        }
        Collections.shuffle(edges, random);
        return edges.toArray(int[][]::new);
    }

    private static int[] randomPermutation(Random random, int size) {
        int[] permutation = new int[size];
        for (int index = 0; index < size; index++) {
            permutation[index] = index;
        }
        for (int index = size - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int temporary = permutation[index];
            permutation[index] = permutation[other];
            permutation[other] = temporary;
        }
        return permutation;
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
        expectEquals("official one move", 1,
                makeConnected(4, new int[][]{{0, 1}, {0, 2}, {1, 2}}));
        groups++;
        expectEquals("official two moves", 2,
                makeConnected(6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}));
        groups++;
        expectEquals("official impossible", -1,
                makeConnected(6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}}));
        groups++;
        expectEquals("already connected chain", 0,
                makeConnected(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}));
        groups++;
        expectEquals("singleton", 0, makeConnected(1, new int[][]{}));
        groups++;
        expectEquals("two computers", 0, makeConnected(2, new int[][]{{0, 1}}));
        groups++;
        expectEquals("two components with a spare", 1,
                makeConnected(5, new int[][]{{0, 1}, {1, 2}, {0, 2}, {3, 4}}));
        groups++;
        expectEquals("dense core plus one isolate", 1,
                makeConnected(5, new int[][]{{0, 1}, {0, 2}, {1, 2}, {0, 3}}));
        groups++;

        int[][] preserved = {{0, 1}, {0, 2}, {1, 2}};
        int[][] snapshot = deepCopy(preserved);
        expectEquals("ownership result", 1, makeConnected(4, preserved));
        expectTrue("connections are read-only", Arrays.deepEquals(snapshot, preserved));
        groups++;
        expectEquals("orientation independent", 1,
                makeConnected(4, new int[][]{{1, 0}, {2, 0}, {2, 1}}));
        groups++;
        expectEquals("order independent", 1,
                makeConnected(4, new int[][]{{1, 2}, {0, 1}, {0, 2}}));
        groups++;

        expectThrows("n below range", () -> makeConnected(0, new int[][]{}));
        groups++;
        expectThrows("n above range", () -> makeConnected(100_001, new int[][]{}));
        groups++;
        expectThrows("null connections", () -> makeConnected(2, null));
        groups++;
        expectThrows("bad edge shape", () -> makeConnected(2, new int[][]{{0}}));
        groups++;
        expectThrows("negative endpoint", () -> makeConnected(2, new int[][]{{-1, 1}}));
        groups++;
        expectThrows("high endpoint", () -> makeConnected(2, new int[][]{{0, 2}}));
        groups++;
        expectThrows("self cable", () -> makeConnected(2, new int[][]{{0, 0}}));
        groups++;
        expectThrows("duplicate cable", () -> makeConnected(3, new int[][]{{0, 1}, {1, 0}}));
        groups++;

        int[][] chainBoundary = new int[99_999][2];
        for (int node = 1; node < 100_000; node++) {
            chainBoundary[node - 1] = new int[]{node - 1, node};
        }
        expectEquals("100000-computer chain boundary", 0, makeConnected(100_000, chainBoundary));
        groups++;
        expectEquals("deterministic group count", 20, groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0x49C0FFEE5EEDL);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int computerCount = 1 + random.nextInt(25);
            int[][] edges = randomSimpleGraph(random, computerCount);
            int[][] snapshot = deepCopy(edges);
            int expected = bfsOracle(computerCount, edges);
            int actual = makeConnected(computerCount, edges);
            expectEquals("random BFS parity " + trial, expected, actual);
            checks++;
            expectTrue("random nonmutation " + trial, Arrays.deepEquals(snapshot, edges));
            checks++;
            expectEquals("random relabeling " + trial, actual,
                    makeConnected(computerCount,
                            permuteLabels(edges, randomPermutation(random, computerCount))));
            checks++;
            expectEquals("random order/orientation " + trial, actual,
                    makeConnected(computerCount, reorderAndOrient(edges, random)));
            checks++;
        }
        expectEquals("random check count", 80_000, checks);
        System.out.println("GraphMakeNetworkConnectedContracts: 20 deterministic groups, "
                + trials + " seeded trials, " + checks + " randomized checks passed");
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
