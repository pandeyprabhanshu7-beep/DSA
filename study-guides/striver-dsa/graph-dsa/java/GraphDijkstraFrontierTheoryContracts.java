import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable frontier-order and complexity contracts for G-34 Dijkstra theory. */
public final class GraphDijkstraFrontierTheoryContracts {
    static final long INF = Long.MAX_VALUE;

    private record Edge(int to, long weight) {}
    private record State(long distance, int vertex) {}
    private record Run(long[] distance, long removals, long staleRemovals,
                       long edgeScans, long insertions) {}

    /** Lazy binary-heap Dijkstra with counters that expose the complexity argument. */
    static Run dijkstra(int vertexCount, long[][] edges, int source, boolean undirected) {
        List<List<Edge>> graph = buildValidated(vertexCount, edges, source, undirected);
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        distance[source] = 0L;
        PriorityQueue<State> frontier = new PriorityQueue<>(
                Comparator.comparingLong(State::distance)
                        .thenComparingInt(State::vertex));
        frontier.offer(new State(0L, source));
        long removals = 0L, stale = 0L, scans = 0L, insertions = 1L;

        while (!frontier.isEmpty()) {
            State current = frontier.poll();
            removals++;
            if (current.distance() != distance[current.vertex()]) {
                stale++;
                continue;
            }
            for (Edge edge : graph.get(current.vertex())) {
                scans++;
                long candidate = checkedCandidate(current.distance(), edge.weight());
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    frontier.offer(new State(candidate, edge.to()));
                    insertions++;
                }
            }
        }
        return new Run(distance, removals, stale, scans, insertions);
    }

    /**
     * FIFO label correction: correct here, but a vertex can be processed repeatedly.
     * This is not BFS finalization and does not have Dijkstra's settled-minimum proof.
     */
    static Run fifoLabelCorrecting(int vertexCount, long[][] edges, int source,
                                   boolean undirected) {
        List<List<Edge>> graph = buildValidated(vertexCount, edges, source, undirected);
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        boolean[] queued = new boolean[vertexCount];
        Deque<Integer> frontier = new ArrayDeque<>();
        distance[source] = 0L;
        frontier.addLast(source);
        queued[source] = true;
        long removals = 0L, scans = 0L, insertions = 1L;

        while (!frontier.isEmpty()) {
            int vertex = frontier.removeFirst();
            removals++;
            queued[vertex] = false;
            for (Edge edge : graph.get(vertex)) {
                scans++;
                long candidate = checkedCandidate(distance[vertex], edge.weight());
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    if (!queued[edge.to()]) {
                        queued[edge.to()] = true;
                        frontier.addLast(edge.to());
                        insertions++;
                    }
                }
            }
        }
        return new Run(distance, removals, 0L, scans, insertions);
    }

    /** Deliberately wrong weighted-BFS policy: first discovery is treated as final. */
    static long[] visitedOnceFifo(int vertexCount, long[][] edges, int source,
                                  boolean undirected) {
        List<List<Edge>> graph = buildValidated(vertexCount, edges, source, undirected);
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        Deque<Integer> frontier = new ArrayDeque<>();
        distance[source] = 0L;
        frontier.addLast(source);
        while (!frontier.isEmpty()) {
            int vertex = frontier.removeFirst();
            for (Edge edge : graph.get(vertex)) {
                if (distance[edge.to()] != INF) continue;
                distance[edge.to()] = checkedCandidate(distance[vertex], edge.weight());
                frontier.addLast(edge.to());
            }
        }
        return distance;
    }

    private static List<List<Edge>> buildValidated(int vertexCount, long[][] edges,
                                                    int source, boolean undirected) {
        if (vertexCount <= 0) throw new IllegalArgumentException("vertexCount must be positive");
        if (source < 0 || source >= vertexCount) {
            throw new IllegalArgumentException("source outside [0, vertexCount)");
        }
        if (edges == null) throw new IllegalArgumentException("edges must be non-null");
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("each edge must be [from,to,weight]");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount
                    || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("edge endpoint outside graph");
            }
            if (edge[2] < 0) throw new IllegalArgumentException("negative weight");
            int from = Math.toIntExact(edge[0]);
            int to = Math.toIntExact(edge[1]);
            graph.get(from).add(new Edge(to, edge[2]));
            if (undirected && from != to) graph.get(to).add(new Edge(from, edge[2]));
        }
        return graph;
    }

    private static long checkedCandidate(long distance, long weight) {
        long candidate = Math.addExact(distance, weight);
        if (candidate == INF) {
            throw new ArithmeticException("Long.MAX_VALUE is reserved for unreachable");
        }
        return candidate;
    }

    /** Independent oracle: repeated full-edge relaxation, not a heap or FIFO frontier. */
    private static long[] bellmanFordOracle(int vertexCount, long[][] edges, int source,
                                             boolean undirected) {
        long[] distance = new long[vertexCount];
        Arrays.fill(distance, INF);
        distance[source] = 0L;
        for (int pass = 1; pass < vertexCount; pass++) {
            boolean changed = false;
            for (long[] edge : edges) {
                int from = (int) edge[0], to = (int) edge[1];
                changed |= relax(distance, from, to, edge[2]);
                if (undirected) changed |= relax(distance, to, from, edge[2]);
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
        long[] actual = dijkstra(vertexCount, edges, source, undirected).distance();
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
        if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError(label + " mutated input");
    }

    private static void expectIllegal(int vertexCount, long[][] edges, int source,
                                      boolean undirected, String label) {
        try {
            dijkstra(vertexCount, edges, source, undirected);
            throw new AssertionError(label + " should reject input");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectOverflow(int vertexCount, long[][] edges, int source,
                                       boolean undirected, String label) {
        try {
            dijkstra(vertexCount, edges, source, undirected);
            throw new AssertionError(label + " should reject overflow");
        } catch (ArithmeticException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        long[][] weightedCounterexample = {{0, 1, 10}, {0, 2, 1}, {2, 1, 1}};
        assertDistances(new long[]{0, 2, 1}, 3, weightedCounterexample, 0, false,
                "weighted first-discovery counterexample");
        if (!Arrays.equals(new long[]{0, 10, 1},
                visitedOnceFifo(3, weightedCounterexample, 0, false))) {
            throw new AssertionError("visited-once FIFO should expose the weighted counterexample");
        }
        groups++;

        long[][] churn = {{0, 1, 100}, {0, 2, 1}, {2, 1, 1}, {1, 3, 1}, {2, 3, 100}};
        Run heap = dijkstra(4, churn, 0, false);
        Run fifo = fifoLabelCorrecting(4, churn, 0, false);
        if (!Arrays.equals(new long[]{0, 2, 1, 3}, heap.distance())
                || !Arrays.equals(heap.distance(), fifo.distance())
                || fifo.edgeScans() <= heap.edgeScans()) {
            throw new AssertionError("FIFO churn metrics heap=" + heap + " fifo=" + fifo);
        }
        groups++;

        assertDistances(new long[]{0, 1, 2, 3}, 4,
                new long[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}}, 0, false,
                "unit-weight chain"); groups++;
        assertDistances(new long[]{0, 3, 1, 4, 7}, 5,
                new long[][]{{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1},
                        {2, 3, 5}, {3, 4, 3}}, 0, false,
                "lazy stale entries"); groups++;
        assertDistances(new long[]{4, 3, 0}, 3,
                new long[][]{{0, 1, 1}, {0, 2, 6}, {1, 2, 3}}, 2, true,
                "undirected source"); groups++;
        assertDistances(new long[]{0, 0, 0, INF}, 4,
                new long[][]{{0, 1, 0}, {1, 2, 0}, {2, 0, 0}}, 0, false,
                "zero cycle and disconnected"); groups++;
        assertDistances(new long[]{0}, 1, new long[0][], 0, true,
                "singleton"); groups++;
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
        Run isolated = fifoLabelCorrecting(3, new long[0][], 2, false);
        if (!Arrays.equals(new long[]{INF, INF, 0}, isolated.distance())) {
            throw new AssertionError("isolated FIFO");
        }
        groups++;
        Run stale = dijkstra(3, weightedCounterexample, 0, false);
        if (stale.staleRemovals() != 1L || stale.insertions() != 4L) {
            throw new AssertionError("lazy stale accounting=" + stale);
        }
        groups++;
        if (groups != 20) throw new AssertionError("deterministic group count=" + groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0xD1A57A34L);
        int trials = 20_000;
        long checks = 0L;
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
            long[] oracle = bellmanFordOracle(vertexCount, edges, source, undirected);
            Run heap = dijkstra(vertexCount, edges, source, undirected);
            if (!Arrays.equals(oracle, heap.distance())) {
                throw new AssertionError("heap oracle trial=" + trial);
            }
            checks++;
            Run fifo = fifoLabelCorrecting(vertexCount, edges, source, undirected);
            if (!Arrays.equals(oracle, fifo.distance())) {
                throw new AssertionError("FIFO oracle trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            long[][] scaled = copy(edges);
            for (long[] edge : scaled) edge[2] *= 3L;
            long[] scaledDistance = dijkstra(vertexCount, scaled, source, undirected).distance();
            for (int vertex = 0; vertex < vertexCount; vertex++) {
                long expected = oracle[vertex] == INF ? INF : oracle[vertex] * 3L;
                if (scaledDistance[vertex] != expected) {
                    throw new AssertionError("scale trial=" + trial + " vertex=" + vertex);
                }
            }
            checks++;
        }
        if (checks != 80_000L) throw new AssertionError("random check count=" + checks);
        System.out.println("PASS GraphDijkstraFrontierTheoryContracts groups=20 trials="
                + trials + " checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
