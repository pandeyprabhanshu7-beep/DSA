import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;

/** Executable current-judge contract and independent checks for G-47 Kruskal MST. */
public final class GraphKruskalMstContracts {
    private GraphKruskalMstContracts() {}

    private record Edge(int first, int second, int weight, int inputIndex) {}

    private record Arc(int to, int weight) {}

    private record PrimState(int vertex, int weight) {}

    /**
     * Returns the MST weight for the current connected, simple, undirected judge contract.
     * The caller's edge array is read-only. A disconnected graph is rejected explicitly.
     */
    public static int spanningTree(int vertexCount, int[][] edges) {
        // Validate the complete table before the V-1 early return can bypass a trailing row.
        validate(vertexCount, edges);
        Edge[] ordered = new Edge[edges.length];
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            int low = Math.min(edge[0], edge[1]);
            int high = Math.max(edge[0], edge[1]);
            ordered[index] = new Edge(low, high, edge[2], index);
        }
        Arrays.sort(ordered, Comparator.comparingInt(Edge::weight)
                .thenComparingInt(Edge::first)
                .thenComparingInt(Edge::second)
                .thenComparingInt(Edge::inputIndex));

        Dsu dsu = new Dsu(vertexCount);
        long total = 0L;
        int selected = 0;
        for (Edge edge : ordered) {
            if (!dsu.union(edge.first(), edge.second())) {
                continue;
            }
            total = Math.addExact(total, (long) edge.weight());
            if (++selected == vertexCount - 1) {
                return Math.toIntExact(total);
            }
        }
        throw new IllegalArgumentException("graph must be connected");
    }

    private static void validate(int vertexCount, int[][] edges) {
        if (vertexCount < 2 || vertexCount > 1_000) {
            throw new IllegalArgumentException("vertexCount must be inside 2..1000");
        }
        int maxEdges = vertexCount * (vertexCount - 1) / 2;
        if (edges == null || edges.length < vertexCount - 1 || edges.length > maxEdges) {
            throw new IllegalArgumentException("edge count is outside V-1..V(V-1)/2");
        }
        Set<Long> pairs = new HashSet<>();
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge " + index + " must be [u,v,weight]");
            }
            int first = edge[0];
            int second = edge[1];
            int weight = edge[2];
            if (first < 0 || first >= vertexCount || second < 0 || second >= vertexCount
                    || first == second) {
                throw new IllegalArgumentException("edge endpoints must be distinct vertices");
            }
            if (weight < 1 || weight > 1_000) {
                throw new IllegalArgumentException("edge weight must be inside 1..1000");
            }
            int low = Math.min(first, second);
            int high = Math.max(first, second);
            long key = (long) low * vertexCount + high;
            if (!pairs.add(key)) {
                throw new IllegalArgumentException("parallel edges are outside the judge contract");
            }
        }
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int index = 0; index < count; index++) {
                parent[index] = index;
                size[index] = 1;
            }
        }

        private int find(int vertex) {
            int root = vertex;
            while (root != parent[root]) {
                root = parent[root];
            }
            while (vertex != root) {
                int next = parent[vertex];
                parent[vertex] = root;
                vertex = next;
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
            return true;
        }
    }

    /** Independent lazy-Prim oracle: no sorted-edge scan and no DSU. */
    private static int primOracle(int vertexCount, int[][] edges) {
        validate(vertexCount, edges);
        List<List<Arc>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(new Arc(edge[1], edge[2]));
            graph.get(edge[1]).add(new Arc(edge[0], edge[2]));
        }

        boolean[] selected = new boolean[vertexCount];
        PriorityQueue<PrimState> heap = new PriorityQueue<>(
                Comparator.comparingInt(PrimState::weight)
                        .thenComparingInt(PrimState::vertex));
        heap.add(new PrimState(0, 0));
        long total = 0L;
        int count = 0;
        while (!heap.isEmpty() && count < vertexCount) {
            PrimState state = heap.remove();
            if (selected[state.vertex()]) {
                continue;
            }
            selected[state.vertex()] = true;
            count++;
            total = Math.addExact(total, (long) state.weight());
            for (Arc arc : graph.get(state.vertex())) {
                if (!selected[arc.to()]) {
                    heap.add(new PrimState(arc.to(), arc.weight()));
                }
            }
        }
        if (count != vertexCount) {
            throw new IllegalArgumentException("graph must be connected");
        }
        return Math.toIntExact(total);
    }

    private static int[][] connectedRandomGraph(Random random, int vertexCount) {
        List<int[]> edges = new ArrayList<>();
        Set<Long> pairs = new HashSet<>();
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int parent = random.nextInt(vertex);
            addEdge(edges, pairs, vertexCount, parent, vertex, 1 + random.nextInt(300));
        }
        int maxEdges = vertexCount * (vertexCount - 1) / 2;
        int extraBound = Math.min(24, maxEdges - vertexCount + 2);
        int target = vertexCount - 1 + random.nextInt(extraBound);
        while (edges.size() < target) {
            int first = random.nextInt(vertexCount);
            int second = random.nextInt(vertexCount);
            if (first != second) {
                addEdge(edges, pairs, vertexCount, first, second, 1 + random.nextInt(300));
            }
        }
        return edges.toArray(int[][]::new);
    }

    private static void addEdge(List<int[]> edges, Set<Long> pairs, int vertexCount,
            int first, int second, int weight) {
        int low = Math.min(first, second);
        int high = Math.max(first, second);
        long key = (long) low * vertexCount + high;
        if (pairs.add(key)) {
            edges.add(new int[]{first, second, weight});
        }
    }

    private static int[][] deepCopy(int[][] input) {
        int[][] copy = new int[input.length][];
        for (int index = 0; index < input.length; index++) {
            copy[index] = input[index].clone();
        }
        return copy;
    }

    private static int[][] shuffledOrientedCopy(int[][] input, Random random) {
        int[][] copy = deepCopy(input);
        for (int[] edge : copy) {
            if (random.nextBoolean()) {
                int temporary = edge[0];
                edge[0] = edge[1];
                edge[1] = temporary;
            }
        }
        for (int index = copy.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = copy[index];
            copy[index] = copy[other];
            copy[other] = temporary;
        }
        return copy;
    }

    private static int[][] scaledCopy(int[][] input, int factor) {
        int[][] copy = deepCopy(input);
        for (int[] edge : copy) {
            edge[2] = Math.multiplyExact(edge[2], factor);
        }
        return copy;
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

    private static void expectRejectsWithoutMutation(
            String label, int vertexCount, int[][] edges) {
        int[][] snapshot = deepCopy(edges);
        expectThrows(label, () -> spanningTree(vertexCount, edges));
        expectTrue(label + " preserves caller-owned rows", Arrays.deepEquals(snapshot, edges));
    }

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("current sample one", 4, spanningTree(3,
                new int[][]{{0, 1, 5}, {1, 2, 3}, {0, 2, 1}}));
        groups++;
        expectEquals("current sample two", 5, spanningTree(2,
                new int[][]{{0, 1, 5}}));
        groups++;
        expectEquals("equal-weight multiple MST", 3, spanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}, {0, 2, 2}}));
        groups++;
        expectEquals("five-vertex case", 16, spanningTree(5,
                new int[][]{{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8},
                        {1, 4, 5}, {2, 4, 7}, {3, 4, 9}}));
        groups++;
        expectEquals("cycle edge skipped", 6, spanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 2}, {0, 2, 3}, {2, 3, 3}, {1, 3, 8}}));
        groups++;

        int[][] ownership = {{2, 0, 9}, {1, 2, 2}, {0, 1, 4}};
        int[][] snapshot = deepCopy(ownership);
        expectEquals("owned input result", 6, spanningTree(3, ownership));
        expectTrue("input rows remain unchanged", Arrays.deepEquals(snapshot, ownership));
        groups++;
        expectEquals("edge order irrelevant", 6, spanningTree(3,
                new int[][]{{0, 1, 4}, {2, 0, 9}, {1, 2, 2}}));
        groups++;
        expectEquals("endpoint orientation irrelevant", 6, spanningTree(3,
                new int[][]{{1, 0, 4}, {0, 2, 9}, {2, 1, 2}}));
        groups++;

        int[][] chain = new int[999][3];
        for (int vertex = 1; vertex < 1_000; vertex++) {
            chain[vertex - 1] = new int[]{vertex - 1, vertex, 1_000};
        }
        expectEquals("1000-vertex boundary", 999_000, spanningTree(1_000, chain));
        groups++;
        expectEquals("independent oracle", 11, primOracle(4,
                new int[][]{{0, 1, 7}, {0, 2, 2}, {1, 2, 3}, {1, 3, 6}, {2, 3, 9}}));
        groups++;

        expectThrows("vertex count below range", () -> spanningTree(1, new int[0][3]));
        groups++;
        expectThrows("vertex count above range", () -> spanningTree(1_001, new int[1_000][3]));
        groups++;
        expectThrows("null edges", () -> spanningTree(2, null));
        groups++;
        expectThrows("too few edges", () -> spanningTree(3, new int[][]{{0, 1, 1}}));
        groups++;
        expectThrows("bad row shape", () -> spanningTree(2, new int[][]{{0, 1}}));
        groups++;
        expectThrows("endpoint outside range", () -> spanningTree(2, new int[][]{{0, 2, 1}}));
        groups++;
        expectThrows("self loop", () -> spanningTree(2, new int[][]{{0, 0, 1}}));
        groups++;
        expectThrows("weight below range", () -> spanningTree(2, new int[][]{{0, 1, 0}}));
        groups++;
        expectThrows("parallel edge", () -> spanningTree(3,
                new int[][]{{0, 1, 1}, {1, 0, 2}, {1, 2, 3}}));
        groups++;
        expectRejectsWithoutMutation("disconnected extension", 4,
                new int[][]{{1, 2, 2}, {0, 2, 3}, {0, 1, 1}});
        groups++;
        expectRejectsWithoutMutation("invalid trailing row cannot hide behind early completion", 3,
                new int[][]{{0, 1, 1}, {1, 2, 2}, {2, 2, 999}});
        groups++;
        expectEquals("deterministic group count", 21, groups);
        System.out.println("deterministic groups=" + groups + ", boundary vertices=1000");
    }

    private static void randomizedChecks() {
        Random random = new Random(47_047L);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 2 + random.nextInt(14);
            int[][] edges = connectedRandomGraph(random, vertexCount);
            int[][] snapshot = deepCopy(edges);
            int expected = primOracle(vertexCount, edges);
            int actual = spanningTree(vertexCount, edges);
            expectEquals("Prim oracle trial " + trial, expected, actual);
            checks++;
            expectTrue("nonmutation trial " + trial, Arrays.deepEquals(snapshot, edges));
            checks++;
            expectEquals("edge-order/orientation trial " + trial, expected,
                    spanningTree(vertexCount, shuffledOrientedCopy(edges, random)));
            checks++;
            int factor = 2 + random.nextInt(2);
            expectEquals("positive scaling trial " + trial, Math.multiplyExact(expected, factor),
                    spanningTree(vertexCount, scaledCopy(edges, factor)));
            checks++;
        }
        expectEquals("random check count", 80_000, checks);
        System.out.println("seeded trials=" + trials + ", independent/metamorphic checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        System.out.println("GraphKruskalMstContracts: PASS");
    }
}
