import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable contract, certificate checks, and independent oracles for G-44 MST theory. */
public final class GraphMstTheoryContracts {
    private GraphMstTheoryContracts() {}

    public record Edge(int inputIndex, int first, int second, int weight) {}

    public record MstResult(long totalWeight, List<Edge> edges) {
        public MstResult {
            edges = List.copyOf(edges);
        }
    }

    private record Arc(int to, int weight, int inputIndex) {}

    private record Candidate(int from, int to, int weight, int inputIndex) {}

    /**
     * Returns one minimum spanning tree for a connected undirected weighted multigraph.
     * Parallel edges, equal weights, negative weights, and self-loops are legal; self-loops
     * can never enter a tree. The input is not mutated. A disconnected graph is rejected.
     */
    public static MstResult minimumSpanningTree(int vertexCount, int[][] edges) {
        validateShape(vertexCount, edges);
        if (vertexCount == 1) {
            return new MstResult(0L, List.of());
        }

        List<List<Arc>> graph = adjacency(vertexCount, edges);
        boolean[] inTree = new boolean[vertexCount];
        PriorityQueue<Candidate> frontier = new PriorityQueue<>(
                Comparator.comparingInt(Candidate::weight)
                        .thenComparingInt(Candidate::inputIndex)
                        .thenComparingInt(Candidate::from)
                        .thenComparingInt(Candidate::to));
        inTree[0] = true;
        addFrontier(0, graph, inTree, frontier);

        List<Edge> chosen = new ArrayList<>(vertexCount - 1);
        long total = 0L;
        while (!frontier.isEmpty() && chosen.size() < vertexCount - 1) {
            Candidate candidate = frontier.remove();
            if (inTree[candidate.to()]) {
                continue;
            }
            inTree[candidate.to()] = true;
            total = Math.addExact(total, (long) candidate.weight());
            chosen.add(new Edge(candidate.inputIndex(), candidate.from(),
                    candidate.to(), candidate.weight()));
            addFrontier(candidate.to(), graph, inTree, frontier);
        }
        if (chosen.size() != vertexCount - 1) {
            throw new IllegalArgumentException("graph must be connected");
        }
        MstResult result = new MstResult(total, chosen);
        if (!isSpanningTree(vertexCount, result.edges())) {
            throw new AssertionError("internal MST witness is not a spanning tree");
        }
        return result;
    }

    private static void addFrontier(int from, List<List<Arc>> graph, boolean[] inTree,
            PriorityQueue<Candidate> frontier) {
        for (Arc arc : graph.get(from)) {
            if (!inTree[arc.to()]) {
                frontier.add(new Candidate(from, arc.to(), arc.weight(), arc.inputIndex()));
            }
        }
    }

    private static List<List<Arc>> adjacency(int vertexCount, int[][] edges) {
        List<List<Arc>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            graph.add(new ArrayList<>());
        }
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            graph.get(edge[0]).add(new Arc(edge[1], edge[2], index));
            if (edge[0] != edge[1]) {
                graph.get(edge[1]).add(new Arc(edge[0], edge[2], index));
            }
        }
        return graph;
    }

    private static void validateShape(int vertexCount, int[][] edges) {
        if (vertexCount < 1) {
            throw new IllegalArgumentException("vertexCount must be positive");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges must not be null");
        }
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge " + index + " must be [u,v,weight]");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount
                    || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("edge endpoint outside 0..vertexCount-1");
            }
        }
    }

    /** A V-1-edge acyclic witness is automatically connected. */
    private static boolean isSpanningTree(int vertexCount, List<Edge> selected) {
        if (selected.size() != vertexCount - 1) {
            return false;
        }
        Dsu dsu = new Dsu(vertexCount);
        for (Edge edge : selected) {
            if (!dsu.union(edge.first(), edge.second())) {
                return false;
            }
        }
        return dsu.components == 1;
    }

    /** Independent edge-order/DSU implementation used as the main oracle. */
    private static long kruskalOracle(int vertexCount, int[][] edges) {
        validateShape(vertexCount, edges);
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
                selected++;
                if (selected == vertexCount - 1) {
                    return total;
                }
            }
        }
        if (vertexCount == 1) {
            return 0L;
        }
        throw new IllegalArgumentException("graph must be connected");
    }

    /** Exponential small-graph oracle: enumerate every V-1-edge subset. */
    private static long exhaustiveOracle(int vertexCount, int[][] edges) {
        if (edges.length >= Long.SIZE - 1) {
            throw new IllegalArgumentException("exhaustive oracle is only for small graphs");
        }
        long best = Long.MAX_VALUE;
        long limit = 1L << edges.length;
        for (long mask = 0; mask < limit; mask++) {
            if (Long.bitCount(mask) != vertexCount - 1) {
                continue;
            }
            Dsu dsu = new Dsu(vertexCount);
            long total = 0L;
            boolean acyclic = true;
            for (int index = 0; index < edges.length; index++) {
                if ((mask & (1L << index)) == 0L) {
                    continue;
                }
                int[] edge = edges[index];
                if (!dsu.union(edge[0], edge[1])) {
                    acyclic = false;
                    break;
                }
                total = Math.addExact(total, (long) edge[2]);
            }
            if (acyclic && dsu.components == 1 && total < best) {
                best = total;
            }
        }
        if (best == Long.MAX_VALUE) {
            throw new IllegalArgumentException("graph must be connected");
        }
        return best;
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;
        private int components;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            components = count;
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
            components--;
            return true;
        }
    }

    private static int[][] connectedRandomGraph(Random random, int vertexCount, int maxEdges) {
        List<int[]> edges = new ArrayList<>();
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int parent = random.nextInt(vertex);
            edges.add(new int[]{parent, vertex, random.nextInt(61) - 30});
        }
        int target = Math.max(edges.size(), random.nextInt(maxEdges + 1));
        while (edges.size() < target) {
            int first = random.nextInt(vertexCount);
            int second = random.nextInt(vertexCount);
            edges.add(new int[]{first, second, random.nextInt(61) - 30});
        }
        return edges.toArray(int[][]::new);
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

    private static void expectEquals(String label, long expected, long actual) {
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
        expectEquals("triangle", 3L, minimumSpanningTree(3,
                new int[][]{{0, 1, 1}, {1, 2, 2}, {0, 2, 5}}).totalWeight());
        groups++;
        expectEquals("singleton", 0L, minimumSpanningTree(1, new int[0][]).totalWeight());
        groups++;
        expectEquals("negative edge", -2L, minimumSpanningTree(3,
                new int[][]{{0, 1, -4}, {1, 2, 2}, {0, 2, 5}}).totalWeight());
        groups++;
        expectEquals("equal-weight cycle", 3L, minimumSpanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}}).totalWeight());
        groups++;
        expectEquals("parallel edge", 3L, minimumSpanningTree(3,
                new int[][]{{0, 1, 7}, {0, 1, 1}, {1, 2, 2}, {0, 2, 9}}).totalWeight());
        groups++;
        expectEquals("self-loop ignored", 3L, minimumSpanningTree(3,
                new int[][]{{0, 0, -100}, {0, 1, 1}, {1, 2, 2}}).totalWeight());
        groups++;
        expectEquals("all negative", -11L, minimumSpanningTree(4,
                new int[][]{{0, 1, -5}, {1, 2, -4}, {2, 3, -2}, {0, 3, 1}}).totalWeight());
        groups++;
        expectEquals("zero weights", 0L, minimumSpanningTree(3,
                new int[][]{{0, 1, 0}, {1, 2, 0}, {0, 2, 4}}).totalWeight());
        groups++;
        expectEquals("tree is its MST", 12L, minimumSpanningTree(4,
                new int[][]{{0, 1, 3}, {1, 2, 4}, {2, 3, 5}}).totalWeight());
        groups++;
        expectEquals("cycle property", 6L, minimumSpanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 2}, {2, 3, 3}, {0, 3, 9}, {0, 2, 8}})
                .totalWeight());
        groups++;

        int[][] owned = {{0, 1, 5}, {1, 2, -1}, {0, 2, 4}};
        int[][] snapshot = deepCopy(owned);
        minimumSpanningTree(3, owned);
        expectTrue("input nonmutation", Arrays.deepEquals(owned, snapshot));
        groups++;
        expectEquals("edge-order invariance", 3L, minimumSpanningTree(3,
                new int[][]{{0, 2, 4}, {0, 1, 5}, {1, 2, -1}}).totalWeight());
        groups++;
        expectEquals("positive scaling", 9L,
                minimumSpanningTree(3, scaledCopy(owned, 3)).totalWeight());
        groups++;
        expectEquals("Prim/Kruskal agreement", kruskalOracle(3, owned),
                minimumSpanningTree(3, owned).totalWeight());
        groups++;
        expectEquals("exhaustive agreement", exhaustiveOracle(3, owned),
                minimumSpanningTree(3, owned).totalWeight());
        groups++;
        expectTrue("witness edge count", minimumSpanningTree(4,
                new int[][]{{0, 1, 1}, {1, 2, 2}, {2, 3, 3}, {0, 3, 4}})
                .edges().size() == 3);
        groups++;
        expectThrows("disconnected", () -> minimumSpanningTree(3,
                new int[][]{{0, 1, 1}}));
        groups++;
        expectThrows("null edges", () -> minimumSpanningTree(2, null));
        groups++;
        expectThrows("bad endpoint", () -> minimumSpanningTree(2,
                new int[][]{{0, 2, 1}}));
        groups++;
        expectThrows("zero vertices", () -> minimumSpanningTree(0, new int[0][]));
        groups++;
        expectEquals("deterministic group count", 20L, groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0x5A17_44L);
        for (int trial = 0; trial < 20_000; trial++) {
            int vertexCount = 1 + random.nextInt(10);
            int[][] edges = connectedRandomGraph(random, vertexCount, 24);
            int[][] snapshot = deepCopy(edges);
            long actual = minimumSpanningTree(vertexCount, edges).totalWeight();
            expectEquals("random Kruskal " + trial,
                    kruskalOracle(vertexCount, edges), actual);
            expectTrue("random nonmutation " + trial, Arrays.deepEquals(edges, snapshot));
            expectEquals("random order " + trial, actual,
                    minimumSpanningTree(vertexCount, shuffledCopy(edges, random)).totalWeight());
            expectEquals("random scaling " + trial, Math.multiplyExact(actual, 3L),
                    minimumSpanningTree(vertexCount, scaledCopy(edges, 3)).totalWeight());
        }
        for (int trial = 0; trial < 2_000; trial++) {
            int vertexCount = 1 + random.nextInt(6);
            int[][] edges = connectedRandomGraph(random, vertexCount, 10);
            expectEquals("random exhaustive " + trial, exhaustiveOracle(vertexCount, edges),
                    minimumSpanningTree(vertexCount, edges).totalWeight());
        }
    }

    private static void largeCheck() {
        int vertexCount = 50_000;
        int[][] chain = new int[vertexCount - 1][3];
        long expected = 0L;
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int weight = (vertex % 101) - 50;
            chain[vertex - 1] = new int[]{vertex - 1, vertex, weight};
            expected += weight;
        }
        expectEquals("50,000-vertex chain", expected,
                minimumSpanningTree(vertexCount, chain).totalWeight());
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        largeCheck();
        System.out.println("GraphMstTheoryContracts: 20 deterministic groups, "
                + "2,000 exhaustive small-graph oracles, and 20,000 seeded trials "
                + "with 80,000 independent checks passed.");
    }
}
