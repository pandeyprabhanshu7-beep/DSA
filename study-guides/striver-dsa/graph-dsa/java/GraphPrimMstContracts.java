import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;

/** Executable current-judge contract and independent checks for G-45 Prim MST. */
public final class GraphPrimMstContracts {
    private GraphPrimMstContracts() {}

    private record Arc(int to, int weight, int edgeIndex) {}

    private record State(int weight, int vertex, int parent, int edgeIndex) {}

    /**
     * Returns the MST weight for the current connected, simple, undirected judge contract.
     * The caller's edge array is read-only. A disconnected graph is rejected explicitly.
     */
    public static int spanningTree(int vertexCount, int[][] edges) {
        validate(vertexCount, edges);
        List<List<Arc>> graph = adjacency(vertexCount, edges);
        boolean[] inTree = new boolean[vertexCount];
        PriorityQueue<State> heap = new PriorityQueue<>(
                Comparator.comparingInt(State::weight)
                        .thenComparingInt(State::vertex)
                        .thenComparingInt(State::parent)
                        .thenComparingInt(State::edgeIndex));
        heap.add(new State(0, 0, -1, -1));

        long total = 0L;
        int selectedVertices = 0;
        while (!heap.isEmpty() && selectedVertices < vertexCount) {
            State state = heap.remove();
            if (inTree[state.vertex()]) {
                continue;
            }
            inTree[state.vertex()] = true;
            selectedVertices++;
            total = Math.addExact(total, (long) state.weight());
            for (Arc arc : graph.get(state.vertex())) {
                if (!inTree[arc.to()]) {
                    heap.add(new State(arc.weight(), arc.to(),
                            state.vertex(), arc.edgeIndex()));
                }
            }
        }
        if (selectedVertices != vertexCount) {
            throw new IllegalArgumentException("graph must be connected");
        }
        return Math.toIntExact(total);
    }

    private static List<List<Arc>> adjacency(int vertexCount, int[][] edges) {
        List<List<Arc>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            graph.add(new ArrayList<>());
        }
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            graph.get(edge[0]).add(new Arc(edge[1], edge[2], index));
            graph.get(edge[1]).add(new Arc(edge[0], edge[2], index));
        }
        return graph;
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

    /** Independent sorted-edge/DSU oracle. */
    private static int kruskalOracle(int vertexCount, int[][] edges) {
        validate(vertexCount, edges);
        Integer[] order = new Integer[edges.length];
        for (int index = 0; index < order.length; index++) {
            order[index] = index;
        }
        Arrays.sort(order, Comparator.comparingInt(index -> edges[index][2]));
        Dsu dsu = new Dsu(vertexCount);
        long total = 0L;
        int selected = 0;
        for (int index : order) {
            int[] edge = edges[index];
            if (dsu.union(edge[0], edge[1])) {
                total = Math.addExact(total, (long) edge[2]);
                if (++selected == vertexCount - 1) {
                    return Math.toIntExact(total);
                }
            }
        }
        throw new IllegalArgumentException("graph must be connected");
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

    private static int[][] connectedRandomGraph(Random random, int vertexCount) {
        List<int[]> edges = new ArrayList<>();
        Set<Long> pairs = new HashSet<>();
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int parent = random.nextInt(vertex);
            addEdge(edges, pairs, vertexCount, parent, vertex, 1 + random.nextInt(300));
        }
        int maxEdges = vertexCount * (vertexCount - 1) / 2;
        int target = Math.min(maxEdges,
                vertexCount - 1 + random.nextInt(Math.min(20, maxEdges - vertexCount + 2)));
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

    private static int[][] shuffledCopy(int[][] input, Random random) {
        int[][] copy = deepCopy(input);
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

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("current sample one", 4, spanningTree(3,
                new int[][]{{0, 1, 5}, {1, 2, 3}, {0, 2, 1}}));
        groups++;
        expectEquals("current sample two", 5, spanningTree(2,
                new int[][]{{0, 1, 5}}));
        groups++;
        expectEquals("Take U Forward sample one", 16, spanningTree(5,
                new int[][]{{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8},
                        {1, 4, 5}, {2, 4, 7}, {3, 4, 9}}));
        groups++;
        expectEquals("Take U Forward sample two", 6, spanningTree(4,
                new int[][]{{0, 1, 1}, {0, 2, 2}, {1, 2, 2}, {1, 3, 3}, {2, 3, 3}}));
        groups++;
        expectEquals("equal cycle", 3, spanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}}));
        groups++;
        expectEquals("tree input", 12, spanningTree(4,
                new int[][]{{0, 1, 3}, {1, 2, 4}, {2, 3, 5}}));
        groups++;
        expectEquals("stale heap entry", 4, spanningTree(4,
                new int[][]{{0, 1, 10}, {0, 2, 1}, {2, 1, 1}, {1, 3, 2}, {2, 3, 9}}));
        groups++;
        expectEquals("star", 10, spanningTree(5,
                new int[][]{{0, 1, 1}, {0, 2, 2}, {0, 3, 3}, {0, 4, 4}}));
        groups++;
        expectEquals("complete triangle", 11, spanningTree(3,
                new int[][]{{0, 1, 9}, {0, 2, 5}, {1, 2, 6}}));
        groups++;
        expectEquals("orientation irrelevant", 4, spanningTree(3,
                new int[][]{{1, 0, 5}, {2, 1, 3}, {2, 0, 1}}));
        groups++;

        int[][] owned = {{0, 1, 5}, {1, 2, 3}, {0, 2, 1}};
        int[][] snapshot = deepCopy(owned);
        spanningTree(3, owned);
        expectTrue("input nonmutation", Arrays.deepEquals(owned, snapshot));
        groups++;
        expectEquals("edge order", 4, spanningTree(3,
                new int[][]{{0, 2, 1}, {0, 1, 5}, {1, 2, 3}}));
        groups++;
        expectEquals("positive scaling", 12, spanningTree(3, scaledCopy(owned, 3)));
        groups++;
        expectEquals("Kruskal agreement", kruskalOracle(3, owned), spanningTree(3, owned));
        groups++;
        expectThrows("disconnected", () -> spanningTree(4,
                new int[][]{{0, 1, 1}, {0, 2, 2}, {1, 2, 3}}));
        groups++;
        expectThrows("parallel pair", () -> spanningTree(3,
                new int[][]{{0, 1, 1}, {1, 0, 2}, {1, 2, 3}}));
        groups++;
        expectThrows("self loop", () -> spanningTree(2,
                new int[][]{{0, 0, 1}}));
        groups++;
        expectThrows("zero weight", () -> spanningTree(2,
                new int[][]{{0, 1, 0}}));
        groups++;
        expectThrows("singleton outside judge", () -> spanningTree(1, new int[0][]));
        groups++;
        expectThrows("bad row", () -> spanningTree(2,
                new int[][]{{0, 1}}));
        groups++;
        expectEquals("deterministic group count", 20, groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0x5A17_45L);
        for (int trial = 0; trial < 20_000; trial++) {
            int vertexCount = 2 + random.nextInt(18);
            int[][] edges = connectedRandomGraph(random, vertexCount);
            int[][] snapshot = deepCopy(edges);
            int actual = spanningTree(vertexCount, edges);
            expectEquals("random Kruskal " + trial, kruskalOracle(vertexCount, edges), actual);
            expectTrue("random nonmutation " + trial, Arrays.deepEquals(edges, snapshot));
            expectEquals("random order " + trial, actual,
                    spanningTree(vertexCount, shuffledCopy(edges, random)));
            expectEquals("random scaling " + trial, Math.multiplyExact(actual, 3),
                    spanningTree(vertexCount, scaledCopy(edges, 3)));
        }
    }

    private static void upperVertexBoundCheck() {
        int vertexCount = 1_000;
        int[][] chain = new int[vertexCount - 1][3];
        int expected = 0;
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int weight = 1 + vertex % 1_000;
            chain[vertex - 1] = new int[]{vertex - 1, vertex, weight};
            expected += weight;
        }
        expectEquals("1,000-vertex bound", expected, spanningTree(vertexCount, chain));
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        upperVertexBoundCheck();
        System.out.println("GraphPrimMstContracts: 20 deterministic groups, "
                + "1,000-vertex bound, and 20,000 seeded trials with "
                + "80,000 independent checks passed.");
    }
}
