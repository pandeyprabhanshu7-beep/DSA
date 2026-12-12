import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable contracts and independent oracles for G-32 priority-queue Dijkstra. */
public final class GraphDijkstraPriorityQueueContracts {
    static final long INF = Long.MAX_VALUE;

    record Edge(int to, long weight) {}
    private record State(long distance, int vertex) {}
    private record Run(long[] distance, long pops, long stalePops, long scannedEdges) {}

    /**
     * Returns source distances for a directed or undirected non-negative weighted graph.
     * Unreachable vertices retain {@link #INF}; the edge table is read-only.
     */
    static long[] shortestPaths(int vertexCount, long[][] edges, int source,
                                boolean undirected) {
        return runShortestPaths(vertexCount, edges, source, undirected).distance();
    }

    /**
     * Returns source distances from a caller-owned adjacency list. The input and
     * its rows are read-only; validation creates an immutable snapshot before the
     * same heap core used by the edge-table entry point runs.
     */
    static long[] shortestPaths(List<List<Edge>> graph, int source) {
        return runAdjacency(validatedAdjacencyCopy(graph, source), source).distance();
    }

    private static Run runShortestPaths(int vertexCount, long[][] edges, int source,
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

        return runAdjacency(graph, source);
    }

    private static Run runAdjacency(List<List<Edge>> graph, int source) {
        long[] distance = new long[graph.size()];
        Arrays.fill(distance, INF);
        distance[source] = 0L;
        PriorityQueue<State> frontier = new PriorityQueue<>(
                Comparator.comparingLong(State::distance)
                        .thenComparingInt(State::vertex));
        frontier.offer(new State(0L, source));

        long pops = 0L;
        long stalePops = 0L;
        long scannedEdges = 0L;
        while (!frontier.isEmpty()) {
            State current = frontier.poll();
            pops++;
            if (current.distance() != distance[current.vertex()]) {
                stalePops++;
                continue;
            }
            for (Edge edge : graph.get(current.vertex())) {
                scannedEdges++;
                long candidate = checkedCandidate(current.distance(), edge.weight());
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    frontier.offer(new State(candidate, edge.to()));
                }
            }
        }
        return new Run(distance, pops, stalePops, scannedEdges);
    }

    private static List<List<Edge>> validatedAdjacencyCopy(List<List<Edge>> graph,
                                                            int source) {
        if (graph == null || graph.isEmpty()) {
            throw new IllegalArgumentException("graph must be non-null and non-empty");
        }
        int vertexCount = graph.size();
        if (source < 0 || source >= vertexCount) {
            throw new IllegalArgumentException("source outside graph");
        }
        List<List<Edge>> snapshot = new ArrayList<>(vertexCount);
        for (List<Edge> row : graph) {
            if (row == null) throw new IllegalArgumentException("adjacency row must be non-null");
            List<Edge> rowCopy = new ArrayList<>(row.size());
            for (Edge edge : row) {
                if (edge == null) {
                    throw new IllegalArgumentException("adjacency edge must be non-null");
                }
                if (edge.to() < 0 || edge.to() >= vertexCount) {
                    throw new IllegalArgumentException("edge destination outside graph");
                }
                if (edge.weight() < 0) throw new IllegalArgumentException("negative weight");
                rowCopy.add(edge);
            }
            snapshot.add(List.copyOf(rowCopy));
        }
        return List.copyOf(snapshot);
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

    /** Independent small-graph oracle: repeated edge relaxation, not a priority queue. */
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

    private static List<List<Edge>> adjacency(int vertexCount, long[][] edges,
                                               boolean undirected) {
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            int from = Math.toIntExact(edge[0]);
            int to = Math.toIntExact(edge[1]);
            graph.get(from).add(new Edge(to, edge[2]));
            if (undirected && from != to) graph.get(to).add(new Edge(from, edge[2]));
        }
        return graph;
    }

    private static List<List<Edge>> adjacencySnapshot(List<List<Edge>> graph) {
        List<List<Edge>> snapshot = new ArrayList<>(graph.size());
        for (List<Edge> row : graph) snapshot.add(row == null ? null : List.copyOf(row));
        return snapshot;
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

    private static void assertAdjacencyDistances(long[] expected, List<List<Edge>> graph,
                                                  int source, String label) {
        List<List<Edge>> snapshot = adjacencySnapshot(graph);
        long[] actual = shortestPaths(graph, source);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
        if (!snapshot.equals(graph)) throw new AssertionError(label + " mutated input");
    }

    private static void expectAdjacencyIllegal(List<List<Edge>> graph, int source,
                                                String label) {
        try {
            shortestPaths(graph, source);
            throw new AssertionError(label + " should reject input");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectAdjacencyOverflow(List<List<Edge>> graph, int source,
                                                 String label) {
        try {
            shortestPaths(graph, source);
            throw new AssertionError(label + " should reject overflow");
        } catch (ArithmeticException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertDistances(new long[]{0, 3, 1}, 3,
                new long[][]{{0, 1, 4}, {0, 2, 1}, {2, 1, 2}}, 0, false,
                "stale improvement"); groups++;
        Run supplemental = runShortestPaths(3,
                new long[][]{{0, 1, 10}, {0, 2, 1}, {2, 1, 1}}, 0, false);
        if (!Arrays.equals(supplemental.distance(), new long[]{0, 2, 1})
                || supplemental.pops() != 4L || supplemental.stalePops() != 1L
                || supplemental.scannedEdges() != 3L) {
            throw new AssertionError("supplemental stale-skip certificate=" + supplemental);
        }
        groups++;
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
        assertDistances(new long[]{0, 5, 5}, 3,
                new long[][]{{0, 1, 5}, {0, 2, 5}, {1, 2, 0}}, 0, false,
                "equal routes"); groups++;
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
        assertAdjacencyDistances(new long[]{0, 2, 1}, adjacency(3,
                new long[][]{{0, 1, 10}, {0, 2, 1}, {2, 1, 1}}, false), 0,
                "source adjacency shape"); groups++;
        assertAdjacencyDistances(new long[]{0, 2, 5, INF}, adjacency(4,
                new long[][]{{0, 1, 9}, {0, 1, 2}, {1, 1, 0}, {1, 2, 3}}, false), 0,
                "adjacency parallel self loop disconnected"); groups++;
        expectAdjacencyIllegal(null, 0, "null adjacency"); groups++;
        expectAdjacencyIllegal(List.of(), 0, "empty adjacency"); groups++;
        expectAdjacencyIllegal(adjacency(2, new long[0][], false), -1,
                "adjacency negative source"); groups++;
        expectAdjacencyIllegal(adjacency(2, new long[0][], false), 2,
                "adjacency high source"); groups++;
        List<List<Edge>> nullRow = new ArrayList<>();
        nullRow.add(null);
        expectAdjacencyIllegal(nullRow, 0, "null adjacency row"); groups++;
        List<List<Edge>> nullEdge = new ArrayList<>();
        nullEdge.add(Arrays.asList((Edge) null));
        expectAdjacencyIllegal(nullEdge, 0, "null adjacency edge"); groups++;
        expectAdjacencyIllegal(List.of(List.of(new Edge(-1, 2))), 0,
                "negative adjacency destination"); groups++;
        expectAdjacencyIllegal(List.of(List.of(new Edge(1, 2))), 0,
                "high adjacency destination"); groups++;
        expectAdjacencyIllegal(List.of(List.of(new Edge(0, -1))), 0,
                "negative adjacency weight"); groups++;
        expectAdjacencyOverflow(adjacency(3,
                new long[][]{{0, 1, Long.MAX_VALUE - 2}, {1, 2, 3}}, false), 0,
                "adjacency path overflow"); groups++;
        if (groups != 33) throw new AssertionError("deterministic group count=" + groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0xD1A57A32L);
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
            Run run = runShortestPaths(vertexCount, edges, source, undirected);
            long[] actual = run.distance();
            long[] oracle = bellmanFordOracle(vertexCount, edges, source, undirected);
            if (!Arrays.equals(oracle, actual)) throw new AssertionError("oracle trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            List<List<Edge>> graph = adjacency(vertexCount, edges, undirected);
            List<List<Edge>> graphSnapshot = adjacencySnapshot(graph);
            if (!Arrays.equals(actual, shortestPaths(graph, source))
                    || !graphSnapshot.equals(graph)) {
                throw new AssertionError("adjacency adapter trial=" + trial);
            }
            checks++;

            long reachableVertices = 0L;
            for (long distance : actual) {
                if (distance != INF) reachableVertices++;
            }
            long expectedScans = 0L;
            for (long[] edge : edges) {
                int from = (int) edge[0];
                int to = (int) edge[1];
                if (actual[from] != INF) expectedScans++;
                if (undirected && from != to && actual[to] != INF) expectedScans++;
            }
            if (run.pops() - run.stalePops() != reachableVertices
                    || run.scannedEdges() != expectedScans) {
                throw new AssertionError("operational certificate trial=" + trial);
            }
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
        if (checks != 120_000L) throw new AssertionError("random check count=" + checks);
        System.out.println("PASS GraphDijkstraPriorityQueueContracts groups=33 trials="
                + trials + " checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
