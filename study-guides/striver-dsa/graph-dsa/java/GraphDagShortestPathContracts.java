import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-27 DAG shortest paths. */
public final class GraphDagShortestPathContracts {
    static final long UNREACHABLE = Long.MAX_VALUE;

    record Edge(int to, long weight) {}

    /** Returns exact long distances; UNREACHABLE marks vertices with no source path. */
    static long[] dagShortestPaths(int vertices, long[][] edges, int source) {
        validate(vertices, edges, source);
        List<List<Edge>> graph = adjacency(vertices, edges);
        int[] indegree = new int[vertices];
        for (long[] edge : edges) indegree[(int) edge[1]]++;

        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (indegree[vertex] == 0) ready.addLast(vertex);
        }
        int[] order = new int[vertices];
        int count = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.removeFirst();
            order[count++] = vertex;
            for (Edge edge : graph.get(vertex)) {
                if (--indegree[edge.to()] == 0) ready.addLast(edge.to());
            }
        }
        if (count != vertices) throw new IllegalArgumentException("graph must be acyclic");

        long[] distance = new long[vertices];
        Arrays.fill(distance, UNREACHABLE);
        distance[source] = 0;
        for (int vertex : order) {
            if (distance[vertex] == UNREACHABLE) continue;
            for (Edge edge : graph.get(vertex)) {
                long candidate = Math.addExact(distance[vertex], edge.weight());
                if (candidate < distance[edge.to()]) distance[edge.to()] = candidate;
            }
        }
        return distance;
    }

    private static void validate(int vertices, long[][] edges, int source) {
        if (vertices <= 0) throw new IllegalArgumentException("vertices must be positive");
        if (source < 0 || source >= vertices) throw new IllegalArgumentException("invalid source");
        if (edges == null) throw new IllegalArgumentException("edges must be non-null");
        for (long[] edge : edges) {
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge must be [from,to,weight]");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("endpoint outside 0..V-1");
            }
        }
    }

    private static List<List<Edge>> adjacency(int vertices, long[][] edges) {
        List<List<Edge>> graph = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            graph.get((int) edge[0]).add(new Edge((int) edge[1], edge[2]));
        }
        return graph;
    }

    /** Independent oracle: Bellman-Ford repeated relaxation. */
    private static long[] bellmanFordOracle(int vertices, long[][] edges, int source) {
        long[] distance = new long[vertices];
        Arrays.fill(distance, UNREACHABLE);
        distance[source] = 0;
        for (int pass = 1; pass < vertices; pass++) {
            boolean changed = false;
            for (long[] edge : edges) {
                int from = (int) edge[0], to = (int) edge[1];
                if (distance[from] == UNREACHABLE) continue;
                long candidate = Math.addExact(distance[from], edge[2]);
                if (candidate < distance[to]) {
                    distance[to] = candidate;
                    changed = true;
                }
            }
            if (!changed) break;
        }
        return distance;
    }

    /** Independent small-DAG oracle: enumerate every source-rooted path. */
    private static long[] pathOracle(int vertices, long[][] edges, int source) {
        List<List<Edge>> graph = adjacency(vertices, edges);
        long[] best = new long[vertices];
        Arrays.fill(best, UNREACHABLE);
        enumerate(source, 0, graph, best);
        return best;
    }

    private static void enumerate(int vertex, long cost, List<List<Edge>> graph, long[] best) {
        if (cost < best[vertex]) best[vertex] = cost;
        for (Edge edge : graph.get(vertex)) {
            enumerate(edge.to(), Math.addExact(cost, edge.weight()), graph, best);
        }
    }

    private static long[][] randomDag(int vertices, Random random) {
        int[] order = permutation(vertices, random);
        List<long[]> edges = new ArrayList<>();
        for (int earlier = 0; earlier < vertices; earlier++) {
            for (int later = earlier + 1; later < vertices; later++) {
                if (random.nextInt(100) < 28) {
                    long[] edge = {order[earlier], order[later], random.nextInt(41) - 20};
                    edges.add(edge);
                    if (random.nextInt(100) < 8) {
                        edges.add(new long[]{edge[0], edge[1], random.nextInt(41) - 20});
                    }
                }
            }
        }
        return edges.toArray(long[][]::new);
    }

    private static int[] permutation(int length, Random random) {
        int[] result = new int[length];
        for (int index = 0; index < length; index++) result[index] = index;
        for (int index = length - 1; index > 0; index--) {
            int swap = random.nextInt(index + 1);
            int temporary = result[index];
            result[index] = result[swap];
            result[swap] = temporary;
        }
        return result;
    }

    private static long[][] relabel(long[][] edges, int[] newLabel) {
        long[][] result = deepCopy(edges);
        for (long[] edge : result) {
            edge[0] = newLabel[(int) edge[0]];
            edge[1] = newLabel[(int) edge[1]];
        }
        return result;
    }

    private static long[][] deepCopy(long[][] edges) {
        if (edges == null) return null;
        long[][] copy = new long[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            copy[index] = edges[index] == null ? null : Arrays.copyOf(edges[index], edges[index].length);
        }
        return copy;
    }

    private static void assertDistances(long[] expected, int vertices, long[][] edges,
                                        int source, String label) {
        long[] actual = dagShortestPaths(vertices, edges, source);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
    }

    private static void expectFailure(int vertices, long[][] edges, int source, String label) {
        try {
            dagShortestPaths(vertices, edges, source);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectOverflow(int vertices, long[][] edges, int source, String label) {
        try {
            dagShortestPaths(vertices, edges, source);
            throw new AssertionError(label + " should overflow");
        } catch (ArithmeticException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertDistances(new long[]{0}, 1, new long[0][], 0, "singleton"); groups++;
        assertDistances(new long[]{0, 0, 1}, 3,
                new long[][]{{0, 1, 2}, {0, 2, 1}, {2, 1, -1}}, 0, "selected sample"); groups++;
        assertDistances(new long[]{0, 2, 3, 6, 1, 5}, 6,
                new long[][]{{0, 1, 2}, {0, 4, 1}, {4, 5, 4}, {4, 2, 2},
                        {1, 2, 3}, {2, 3, 6}, {5, 3, 1}}, 0, "six vertex sample"); groups++;
        assertDistances(new long[]{0, 4, 2, 5}, 4,
                new long[][]{{0, 1, 4}, {0, 2, 5}, {1, 2, -2}, {2, 3, 3}}, 0,
                "negative edge"); groups++;
        assertDistances(new long[]{UNREACHABLE, 0, UNREACHABLE, 2, UNREACHABLE}, 5,
                new long[][]{{1, 3, 2}, {0, 2, -7}, {2, 4, 1}}, 1,
                "unreachable negative component"); groups++;
        assertDistances(new long[]{0, 2}, 2, new long[][]{{0, 1, 7}, {0, 1, 2}}, 0,
                "parallel edges"); groups++;
        assertDistances(new long[]{0, 0, 0}, 3, new long[][]{{0, 1, 0}, {1, 2, 0}}, 0,
                "zero weights"); groups++;
        assertDistances(new long[]{UNREACHABLE, 0, -3}, 3, new long[][]{{1, 2, -3}}, 1,
                "nonzero source"); groups++;
        assertDistances(new long[]{0, 3_000_000_000L, 6_000_000_000L}, 3,
                new long[][]{{0, 1, 3_000_000_000L}, {1, 2, 3_000_000_000L}}, 0,
                "long arithmetic"); groups++;
        expectOverflow(3, new long[][]{{0, 1, Long.MAX_VALUE - 1}, {1, 2, 10}}, 0,
                "checked overflow"); groups++;

        int vertices = 50_000;
        long[][] chain = new long[vertices - 1][3];
        for (int vertex = 0; vertex + 1 < vertices; vertex++) {
            chain[vertex] = new long[]{vertex, vertex + 1, 1};
        }
        long[] chainDistance = dagShortestPaths(vertices, chain, 0);
        if (chainDistance[vertices - 1] != vertices - 1L) throw new AssertionError("long chain");
        groups++;

        expectFailure(1, null, 0, "null edges"); groups++;
        expectFailure(0, new long[0][], 0, "zero vertices"); groups++;
        expectFailure(2, new long[0][], 2, "bad source"); groups++;
        expectFailure(2, new long[][]{null}, 0, "null row"); groups++;
        expectFailure(2, new long[][]{{0, 1}}, 0, "short row"); groups++;
        expectFailure(2, new long[][]{{0, 2, 1}}, 0, "endpoint above range"); groups++;
        expectFailure(2, new long[][]{{-1, 1, 1}}, 0, "negative endpoint"); groups++;
        expectFailure(1, new long[][]{{0, 0, 1}}, 0, "self loop"); groups++;
        expectFailure(3, new long[][]{{0, 1, 1}, {1, 2, 1}, {2, 0, 1}}, 0,
                "directed cycle"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xDA627L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int vertices = 1 + random.nextInt(8);
            long[][] edges = randomDag(vertices, random);
            int source = random.nextInt(vertices);
            long[][] before = deepCopy(edges);
            long[] actual = dagShortestPaths(vertices, edges, source);

            if (!Arrays.equals(actual, bellmanFordOracle(vertices, edges, source))) {
                throw new AssertionError("Bellman-Ford trial=" + trial);
            }
            checks++;
            if (!Arrays.equals(actual, pathOracle(vertices, edges, source))) {
                throw new AssertionError("path enumeration trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(edges, before)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            int[] newLabel = permutation(vertices, random);
            long[] relabeled = dagShortestPaths(vertices, relabel(edges, newLabel), newLabel[source]);
            for (int oldVertex = 0; oldVertex < vertices; oldVertex++) {
                if (actual[oldVertex] != relabeled[newLabel[oldVertex]]) {
                    throw new AssertionError("relabel trial=" + trial);
                }
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphDagShortestPathContracts groups=20 trials=20000 checks=" + checks);
    }
}
