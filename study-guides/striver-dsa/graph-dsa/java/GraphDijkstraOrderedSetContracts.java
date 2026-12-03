import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

/** Executable contracts and independent oracles for G-33 ordered-set Dijkstra. */
public final class GraphDijkstraOrderedSetContracts {
    static final long INF = Long.MAX_VALUE;

    private record Edge(int to, long weight) {}
    private record State(long distance, int vertex) {}

    private static final Comparator<State> STATE_ORDER =
            Comparator.comparingLong(State::distance).thenComparingInt(State::vertex);

    /**
     * Returns source distances for a directed or undirected non-negative weighted graph.
     * Unreachable vertices retain {@link #INF}; the edge table is read-only.
     */
    static long[] shortestPaths(int vertexCount, long[][] edges, int source,
                                boolean undirected) {
        validate(vertexCount, edges, source);
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            int from = Math.toIntExact(edge[0]);
            int to = Math.toIntExact(edge[1]);
            long weight = edge[2];
            graph.get(from).add(new Edge(to, weight));
            if (undirected && from != to) graph.get(to).add(new Edge(from, weight));
        }

        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        distance[source] = 0L;
        TreeSet<State> frontier = new TreeSet<>(STATE_ORDER);
        frontier.add(new State(0L, source));

        while (!frontier.isEmpty()) {
            State current = frontier.pollFirst();
            for (Edge edge : graph.get(current.vertex())) {
                long candidate = checkedCandidate(current.distance(), edge.weight());
                if (candidate < distance[edge.to()]) {
                    if (distance[edge.to()] != INF) {
                        boolean removed = frontier.remove(
                                new State(distance[edge.to()], edge.to()));
                        if (!removed) throw new AssertionError("missing frontier state");
                    }
                    distance[edge.to()] = candidate;
                    frontier.add(new State(candidate, edge.to()));
                }
            }
        }
        return distance;
    }

    private static long checkedCandidate(long distance, long weight) {
        long candidate = Math.addExact(distance, weight);
        if (candidate == INF) {
            throw new ArithmeticException("Long.MAX_VALUE is reserved for unreachable");
        }
        return candidate;
    }

    private static void validate(int vertexCount, long[][] edges, int source) {
        if (vertexCount <= 0) throw new IllegalArgumentException("vertexCount must be positive");
        if (source < 0 || source >= vertexCount) {
            throw new IllegalArgumentException("source outside [0, vertexCount)");
        }
        if (edges == null) throw new IllegalArgumentException("edges must be non-null");
        for (long[] edge : edges) {
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("each edge must be [from,to,weight]");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount
                    || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("edge endpoint outside graph");
            }
            if (edge[2] < 0) throw new IllegalArgumentException("negative weight");
        }
    }

    /** Independent small-graph oracle: repeated edge relaxation, not an ordered set. */
    private static long[] bellmanFordOracle(int vertexCount, long[][] edges, int source,
                                             boolean undirected) {
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        distance[source] = 0L;
        for (int pass = 1; pass < vertexCount; pass++) {
            boolean changed = false;
            for (long[] edge : edges) {
                int from = (int) edge[0];
                int to = (int) edge[1];
                long weight = edge[2];
                changed |= relax(distance, from, to, weight);
                if (undirected) changed |= relax(distance, to, from, weight);
            }
            if (!changed) break;
        }
        return distance;
    }

    private static boolean relax(long[] distance, int from, int to, long weight) {
        if (distance[from] == INF) return false;
        long candidate = checkedCandidate(distance[from], weight);
        if (candidate >= distance[to]) return false;
        distance[to] = candidate;
        return true;
    }

    private static long[][] copy(long[][] edges) {
        long[][] result = new long[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            result[index] = edges[index] == null ? null : edges[index].clone();
        }
        return result;
    }

    private static void assertDistances(long[] expected, int vertexCount, long[][] edges,
                                        int source, boolean undirected, String label) {
        long[][] snapshot = copy(edges);
        long[] actual = shortestPaths(vertexCount, edges, source, undirected);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
        if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError(label + " mutated input");
    }

    private static void expectIllegal(int vertexCount, long[][] edges, int source,
                                      boolean undirected, String label) {
        try {
            shortestPaths(vertexCount, edges, source, undirected);
            throw new AssertionError(label + " should reject input");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectOverflow(int vertexCount, long[][] edges, int source,
                                       boolean undirected, String label) {
        try {
            shortestPaths(vertexCount, edges, source, undirected);
            throw new AssertionError(label + " should reject overflow");
        } catch (ArithmeticException expected) {
            // expected
        }
    }

    private static void comparatorChecks() {
        TreeSet<State> states = new TreeSet<>(STATE_ORDER);
        if (!states.add(new State(5, 1)) || !states.add(new State(5, 2)) || states.size() != 2) {
            throw new AssertionError("equal distances must retain distinct vertices");
        }
        if (STATE_ORDER.compare(new State(5, 1), new State(5, 1)) != 0
                || STATE_ORDER.compare(new State(5, 1), new State(5, 2)) >= 0) {
            throw new AssertionError("state ordering is not distance-then-vertex");
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertDistances(new long[]{0, 3, 1}, 3,
                new long[][]{{0, 1, 4}, {0, 2, 1}, {2, 1, 2}}, 0, false,
                "erase old improvement"); groups++;
        assertDistances(new long[]{0, 5, 5}, 3,
                new long[][]{{0, 1, 5}, {0, 2, 5}}, 0, false,
                "equal tentative distances"); groups++;
        assertDistances(new long[]{4, 3, 0}, 3,
                new long[][]{{0, 1, 1}, {0, 2, 6}, {1, 2, 3}}, 2, true,
                "official undirected sample"); groups++;
        assertDistances(new long[]{0, 2, 5, INF}, 4,
                new long[][]{{0, 1, 9}, {0, 1, 2}, {1, 1, 0}, {1, 2, 3}}, 0, false,
                "parallel self loop disconnected"); groups++;
        assertDistances(new long[]{INF, INF, 0}, 3, new long[0][], 2, false,
                "isolated source"); groups++;
        assertDistances(new long[]{0}, 1, new long[0][], 0, true,
                "singleton"); groups++;
        assertDistances(new long[]{0, 7, INF}, 3, new long[][]{{0, 1, 7}, {2, 1, 1}},
                0, false, "directed ownership"); groups++;
        assertDistances(new long[]{0, 7, 8}, 3, new long[][]{{0, 1, 7}, {2, 1, 1}},
                0, true, "undirected ownership"); groups++;
        assertDistances(new long[]{0, 0, 0, 2}, 4,
                new long[][]{{0, 1, 0}, {1, 2, 0}, {2, 0, 0}, {2, 3, 2}}, 0, false,
                "zero cycle"); groups++;
        assertDistances(new long[]{0, Long.MAX_VALUE - 2}, 2,
                new long[][]{{0, 1, Long.MAX_VALUE - 2}}, 0, false,
                "large representable path"); groups++;
        expectIllegal(0, new long[0][], 0, false, "empty vertex domain"); groups++;
        expectIllegal(3, new long[0][], -1, false, "negative source"); groups++;
        expectIllegal(3, new long[0][], 3, false, "high source"); groups++;
        expectIllegal(3, null, 0, false, "null edge table"); groups++;
        expectIllegal(3, new long[][]{null}, 0, false, "null edge row"); groups++;
        expectIllegal(3, new long[][]{{0, 1}}, 0, false, "short edge row"); groups++;
        expectIllegal(3, new long[][]{{-1, 1, 2}}, 0, false, "negative endpoint"); groups++;
        expectIllegal(3, new long[][]{{0, 3, 2}}, 0, false, "high endpoint"); groups++;
        expectIllegal(3, new long[][]{{0, 1, -2}}, 0, false, "negative weight"); groups++;
        expectOverflow(3, new long[][]{{0, 1, Long.MAX_VALUE - 2}, {1, 2, 3}},
                0, false, "path overflow"); groups++;
        comparatorChecks();
        if (groups != 20) throw new AssertionError("deterministic group count=" + groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0xD1A57A33L);
        int trials = 20_000;
        long checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 1 + random.nextInt(8);
            int edgeCount = random.nextInt(vertexCount * vertexCount + 5);
            boolean undirected = random.nextBoolean();
            int source = random.nextInt(vertexCount);
            long[][] edges = new long[edgeCount][3];
            for (long[] edge : edges) {
                edge[0] = random.nextInt(vertexCount);
                edge[1] = random.nextInt(vertexCount);
                edge[2] = random.nextInt(21);
            }
            long[][] snapshot = copy(edges);
            long[] actual = shortestPaths(vertexCount, edges, source, undirected);
            long[] oracle = bellmanFordOracle(vertexCount, edges, source, undirected);
            if (!Arrays.equals(oracle, actual)) throw new AssertionError("oracle trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            long[][] reversedOrder = copy(edges);
            for (int left = 0, right = reversedOrder.length - 1; left < right; left++, right--) {
                long[] temporary = reversedOrder[left];
                reversedOrder[left] = reversedOrder[right];
                reversedOrder[right] = temporary;
            }
            if (!Arrays.equals(actual,
                    shortestPaths(vertexCount, reversedOrder, source, undirected))) {
                throw new AssertionError("edge-order trial=" + trial);
            }
            checks++;

            long[][] scaled = copy(edges);
            for (long[] edge : scaled) edge[2] *= 3L;
            long[] scaledDistance = shortestPaths(vertexCount, scaled, source, undirected);
            for (int vertex = 0; vertex < vertexCount; vertex++) {
                long expected = actual[vertex] == INF ? INF : actual[vertex] * 3L;
                if (scaledDistance[vertex] != expected) {
                    throw new AssertionError("scale trial=" + trial + " vertex=" + vertex);
                }
            }
            checks++;
        }
        if (checks != 80_000L) throw new AssertionError("random check count=" + checks);
        System.out.println("PASS GraphDijkstraOrderedSetContracts groups=20 trials="
                + trials + " checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
