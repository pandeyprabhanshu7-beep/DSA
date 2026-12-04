import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable contracts and independent oracles for G-35 shortest-path reconstruction. */
public final class GraphShortestPathReconstructionContracts {
    static final long INF = Long.MAX_VALUE;

    private record Edge(int to, long weight) {}
    private record State(long distance, int vertex) {}

    /**
     * Implements the Take U Forward G-35 contract: vertices are 1..n, edges are
     * undirected with positive weights, source is 1, and destination is n.
     * Returns [totalWeight, path vertices...] or [-1] when n is unreachable.
     */
    static long[] shortestPath(int vertexCount, long[][] edges) {
        validate(vertexCount, edges);
        List<List<Edge>> graph = new ArrayList<>(vertexCount + 1);
        for (int vertex = 0; vertex <= vertexCount; vertex++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            int from = Math.toIntExact(edge[0]);
            int to = Math.toIntExact(edge[1]);
            long weight = edge[2];
            graph.get(from).add(new Edge(to, weight));
            if (from != to) graph.get(to).add(new Edge(from, weight));
        }

        long[] distance = new long[vertexCount + 1];
        Arrays.fill(distance, INF);
        int[] parent = new int[vertexCount + 1];
        for (int vertex = 1; vertex <= vertexCount; vertex++) parent[vertex] = vertex;
        distance[1] = 0L;

        PriorityQueue<State> frontier = new PriorityQueue<>(
                Comparator.comparingLong(State::distance)
                        .thenComparingInt(State::vertex));
        frontier.offer(new State(0L, 1));

        while (!frontier.isEmpty()) {
            State current = frontier.poll();
            if (current.distance() != distance[current.vertex()]) continue;
            if (current.vertex() == vertexCount) break;
            for (Edge edge : graph.get(current.vertex())) {
                long candidate = checkedCandidate(current.distance(), edge.weight());
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    parent[edge.to()] = current.vertex();
                    frontier.offer(new State(candidate, edge.to()));
                }
            }
        }

        if (distance[vertexCount] == INF) return new long[]{-1L};

        List<Long> reversed = new ArrayList<>();
        int current = vertexCount;
        for (int hops = 0; ; hops++) {
            if (hops >= vertexCount) {
                throw new IllegalStateException("parent chain did not reach source");
            }
            reversed.add((long) current);
            if (current == 1) break;
            int predecessor = parent[current];
            if (predecessor == current) {
                throw new IllegalStateException("reachable destination has no parent chain");
            }
            current = predecessor;
        }
        Collections.reverse(reversed);
        long[] result = new long[reversed.size() + 1];
        result[0] = distance[vertexCount];
        for (int index = 0; index < reversed.size(); index++) result[index + 1] = reversed.get(index);
        return result;
    }

    private static long checkedCandidate(long distance, long weight) {
        long candidate = Math.addExact(distance, weight);
        if (candidate == INF) {
            throw new ArithmeticException("Long.MAX_VALUE is reserved for unreachable");
        }
        return candidate;
    }

    private static void validate(int vertexCount, long[][] edges) {
        if (vertexCount <= 0) throw new IllegalArgumentException("vertexCount must be positive");
        if (edges == null) throw new IllegalArgumentException("edges must be non-null");
        for (long[] edge : edges) {
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("each edge must be [from,to,weight]");
            }
            if (edge[0] < 1 || edge[0] > vertexCount
                    || edge[1] < 1 || edge[1] > vertexCount) {
                throw new IllegalArgumentException("edge endpoint outside [1, vertexCount]");
            }
            if (edge[2] <= 0) throw new IllegalArgumentException("weight must be positive");
        }
    }

    /** Independent distance oracle: repeated relaxation, not a priority queue or parent chain. */
    private static long[] repeatedRelaxationOracle(int vertexCount, long[][] edges) {
        long[] distance = new long[vertexCount + 1];
        Arrays.fill(distance, INF);
        distance[1] = 0L;
        for (int pass = 1; pass < vertexCount; pass++) {
            boolean changed = false;
            for (long[] edge : edges) {
                int from = (int) edge[0];
                int to = (int) edge[1];
                changed |= relax(distance, from, to, edge[2]);
                changed |= relax(distance, to, from, edge[2]);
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

    private static long minimumEdge(long[][] edges, int from, int to) {
        long minimum = INF;
        for (long[] edge : edges) {
            int left = (int) edge[0];
            int right = (int) edge[1];
            if ((left == from && right == to) || (left == to && right == from)) {
                minimum = Math.min(minimum, edge[2]);
            }
        }
        return minimum;
    }

    private static void assertCertificate(long[] result, int vertexCount, long[][] edges,
                                          long oracleDistance, String label) {
        if (oracleDistance == INF) {
            if (!Arrays.equals(result, new long[]{-1L})) {
                throw new AssertionError(label + " unreachable result=" + Arrays.toString(result));
            }
            return;
        }
        if (result.length < 2 || result[0] != oracleDistance
                || result[1] != 1 || result[result.length - 1] != vertexCount) {
            throw new AssertionError(label + " malformed result=" + Arrays.toString(result));
        }
        if (result.length > vertexCount + 2) {
            throw new AssertionError(label + " repeated-vertex path=" + Arrays.toString(result));
        }
        boolean[] seen = new boolean[vertexCount + 1];
        long sum = 0L;
        for (int index = 1; index < result.length; index++) {
            int vertex = Math.toIntExact(result[index]);
            if (vertex < 1 || vertex > vertexCount || seen[vertex]) {
                throw new AssertionError(label + " invalid path vertex=" + vertex);
            }
            seen[vertex] = true;
            if (index == 1) continue;
            int previous = Math.toIntExact(result[index - 1]);
            long weight = minimumEdge(edges, previous, vertex);
            if (weight == INF) throw new AssertionError(label + " missing path edge");
            sum = checkedCandidate(sum, weight);
        }
        if (sum != result[0]) {
            throw new AssertionError(label + " path sum=" + sum + " result=" + result[0]);
        }
    }

    private static long[][] copy(long[][] edges) {
        long[][] result = new long[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            result[index] = edges[index] == null ? null : edges[index].clone();
        }
        return result;
    }

    private static void assertPath(long[] expected, int vertexCount, long[][] edges, String label) {
        long[][] snapshot = copy(edges);
        long[] actual = shortestPath(vertexCount, edges);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
        if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError(label + " mutated input");
        long oracle = repeatedRelaxationOracle(vertexCount, edges)[vertexCount];
        assertCertificate(actual, vertexCount, edges, oracle, label);
    }

    private static void expectIllegal(int vertexCount, long[][] edges, String label) {
        try {
            shortestPath(vertexCount, edges);
            throw new AssertionError(label + " should reject input");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void expectOverflow(int vertexCount, long[][] edges, String label) {
        try {
            shortestPath(vertexCount, edges);
            throw new AssertionError(label + " should reject overflow or reserved sentinel");
        } catch (ArithmeticException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertPath(new long[]{5, 1, 4, 3, 5}, 5,
                new long[][]{{1, 2, 2}, {2, 5, 5}, {2, 3, 4},
                        {1, 4, 1}, {4, 3, 3}, {3, 5, 1}},
                "official weighted sample"); groups++;
        assertPath(new long[]{-1}, 2, new long[0][], "unreachable destination"); groups++;
        assertPath(new long[]{4, 1, 2, 3, 4}, 4,
                new long[][]{{1, 2, 7}, {1, 2, 1}, {2, 2, 5},
                        {2, 3, 1}, {3, 4, 2}, {1, 4, 9}},
                "parallel edge and self loop"); groups++;
        assertPath(new long[]{0, 1}, 1, new long[0][], "singleton source destination"); groups++;
        assertPath(new long[]{2, 1, 2, 4}, 4,
                new long[][]{{1, 2, 1}, {1, 3, 1}, {2, 4, 1}, {3, 4, 1}},
                "equal shortest routes implementation tie"); groups++;
        assertPath(new long[]{9, 1, 2}, 2, new long[][]{{1, 2, 9}}, "direct edge"); groups++;
        assertPath(new long[]{-1}, 4, new long[][]{{1, 2, 1}, {3, 4, 1}},
                "disconnected noise"); groups++;
        assertPath(new long[]{6, 1, 3}, 3,
                new long[][]{{1, 2, 4}, {2, 3, 4}, {1, 3, 6}},
                "direct edge beats two-hop route"); groups++;
        expectIllegal(2, new long[][]{{1, 2, 0}}, "zero weight"); groups++;
        expectIllegal(2, new long[][]{{1, 2, -1}}, "negative weight"); groups++;
        expectIllegal(0, new long[0][], "empty vertex domain"); groups++;
        expectIllegal(2, null, "null edge table"); groups++;
        expectIllegal(2, new long[][]{null}, "null edge row"); groups++;
        expectIllegal(2, new long[][]{{1, 2}}, "short edge row"); groups++;
        expectIllegal(2, new long[][]{{-1, 2, 1}}, "negative endpoint"); groups++;
        expectIllegal(2, new long[][]{{0, 2, 1}}, "zero endpoint"); groups++;
        expectIllegal(2, new long[][]{{1, 3, 1}}, "high endpoint"); groups++;
        expectIllegal(2, new long[][]{{1, Long.MAX_VALUE, 1}}, "non-int endpoint"); groups++;
        expectOverflow(3, new long[][]{{1, 2, Long.MAX_VALUE - 2}, {2, 3, 3}},
                "path overflow"); groups++;
        expectOverflow(2, new long[][]{{1, 2, Long.MAX_VALUE}}, "reserved sentinel"); groups++;
        if (groups != 20) throw new AssertionError("deterministic group count=" + groups);
    }

    private static void randomizedChecks() {
        Random random = new Random(0xD1A57A35L);
        int trials = 20_000;
        long checks = 0L;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 1 + random.nextInt(8);
            int edgeCount = random.nextInt(vertexCount * vertexCount + 5);
            long[][] edges = new long[edgeCount][3];
            for (long[] edge : edges) {
                edge[0] = 1 + random.nextInt(vertexCount);
                edge[1] = 1 + random.nextInt(vertexCount);
                edge[2] = 1 + random.nextInt(20);
            }
            long[][] snapshot = copy(edges);
            long oracle = repeatedRelaxationOracle(vertexCount, edges)[vertexCount];
            long[] actual = shortestPath(vertexCount, edges);
            assertCertificate(actual, vertexCount, edges, oracle, "oracle trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            long[][] reversed = copy(edges);
            for (int left = 0, right = reversed.length - 1; left < right; left++, right--) {
                long[] temporary = reversed[left];
                reversed[left] = reversed[right];
                reversed[right] = temporary;
            }
            long[] reordered = shortestPath(vertexCount, reversed);
            assertCertificate(reordered, vertexCount, reversed, oracle, "edge-order trial=" + trial);
            checks++;

            long[][] scaled = copy(edges);
            for (long[] edge : scaled) edge[2] *= 3L;
            long[] scaledResult = shortestPath(vertexCount, scaled);
            long scaledOracle = oracle == INF ? INF : oracle * 3L;
            assertCertificate(scaledResult, vertexCount, scaled, scaledOracle,
                    "scale trial=" + trial);
            checks++;
        }
        if (checks != 80_000L) throw new AssertionError("random check count=" + checks);
        System.out.println("PASS GraphShortestPathReconstructionContracts groups=20 trials="
                + trials + " checks=" + checks);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
