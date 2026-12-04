import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;

/** Executable contract and independent checks for G-43 threshold-reachable cities. */
public final class GraphCityThresholdContracts {
    private static final long UNREACHABLE = Long.MAX_VALUE;

    private GraphCityThresholdContracts() {}

    /**
     * Returns the greatest-index city among those reaching the fewest other cities
     * at shortest-path distance <= distanceThreshold.
     */
    public static int findCity(int cityCount, int[][] edges, int distanceThreshold) {
        validate(cityCount, edges, distanceThreshold);
        long[][] distance = new long[cityCount][cityCount];
        for (int city = 0; city < cityCount; city++) {
            Arrays.fill(distance[city], UNREACHABLE);
            distance[city][city] = 0L;
        }
        for (int[] edge : edges) {
            int first = edge[0];
            int second = edge[1];
            distance[first][second] = edge[2];
            distance[second][first] = edge[2];
        }

        for (int middle = 0; middle < cityCount; middle++) {
            for (int from = 0; from < cityCount; from++) {
                if (distance[from][middle] == UNREACHABLE) {
                    continue;
                }
                for (int to = 0; to < cityCount; to++) {
                    if (distance[middle][to] == UNREACHABLE) {
                        continue;
                    }
                    long candidate = Math.addExact(
                            distance[from][middle], distance[middle][to]);
                    if (candidate < distance[from][to]) {
                        distance[from][to] = candidate;
                    }
                }
            }
        }

        int answer = -1;
        int bestCount = Integer.MAX_VALUE;
        for (int city = 0; city < cityCount; city++) {
            int reachable = 0;
            for (int other = 0; other < cityCount; other++) {
                if (other != city && distance[city][other] <= distanceThreshold) {
                    reachable++;
                }
            }
            if (reachable <= bestCount) {
                bestCount = reachable;
                answer = city;
            }
        }
        return answer;
    }

    private static void validate(int cityCount, int[][] edges, int distanceThreshold) {
        if (cityCount < 2 || cityCount > 100) {
            throw new IllegalArgumentException("cityCount must be inside 2..100");
        }
        if (distanceThreshold < 1 || distanceThreshold > 10_000) {
            throw new IllegalArgumentException("distanceThreshold must be inside 1..10000");
        }
        if (edges == null || edges.length == 0
                || edges.length > cityCount * (cityCount - 1) / 2) {
            throw new IllegalArgumentException("edge count is outside the problem contract");
        }
        Set<Long> pairs = new HashSet<>();
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge " + index + " must be [from,to,weight]");
            }
            int from = edge[0];
            int to = edge[1];
            if (from < 0 || from >= cityCount || to <= from || to >= cityCount) {
                throw new IllegalArgumentException("edge endpoints must satisfy 0 <= from < to < n");
            }
            if (edge[2] < 1 || edge[2] > 10_000) {
                throw new IllegalArgumentException("edge weight must be inside 1..10000");
            }
            long key = (long) from * cityCount + to;
            if (!pairs.add(key)) {
                throw new IllegalArgumentException("duplicate city pair");
            }
        }
    }

    private record Arc(int to, int weight) {}

    /** Independent repeated-Dijkstra oracle for positive-weight test graphs. */
    private static int dijkstraOracle(int cityCount, int[][] edges, int distanceThreshold) {
        validate(cityCount, edges, distanceThreshold);
        List<List<Arc>> graph = new ArrayList<>(cityCount);
        for (int city = 0; city < cityCount; city++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(new Arc(edge[1], edge[2]));
            graph.get(edge[1]).add(new Arc(edge[0], edge[2]));
        }

        int answer = -1;
        int bestCount = Integer.MAX_VALUE;
        for (int source = 0; source < cityCount; source++) {
            long[] distance = new long[cityCount];
            Arrays.fill(distance, UNREACHABLE);
            distance[source] = 0L;
            PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
            heap.add(new long[]{0L, source});
            while (!heap.isEmpty()) {
                long[] state = heap.remove();
                long currentDistance = state[0];
                int city = (int) state[1];
                if (currentDistance != distance[city]) {
                    continue;
                }
                if (currentDistance > distanceThreshold) {
                    break;
                }
                for (Arc arc : graph.get(city)) {
                    long candidate = Math.addExact(currentDistance, (long) arc.weight());
                    if (candidate < distance[arc.to()] && candidate <= distanceThreshold) {
                        distance[arc.to()] = candidate;
                        heap.add(new long[]{candidate, arc.to()});
                    }
                }
            }

            int reachable = 0;
            for (int city = 0; city < cityCount; city++) {
                if (city != source && distance[city] <= distanceThreshold) {
                    reachable++;
                }
            }
            if (reachable <= bestCount) {
                bestCount = reachable;
                answer = source;
            }
        }
        return answer;
    }

    private static int[][] randomGraph(Random random, int cityCount) {
        List<int[]> edges = new ArrayList<>();
        for (int from = 0; from < cityCount; from++) {
            for (int to = from + 1; to < cityCount; to++) {
                if (random.nextInt(100) < 38) {
                    edges.add(new int[]{from, to, 1 + random.nextInt(30)});
                }
            }
        }
        if (edges.isEmpty()) {
            edges.add(new int[]{0, 1, 1 + random.nextInt(30)});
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
        expectEquals("official sample one", 3, findCity(4,
                new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4));
        groups++;
        expectEquals("official sample two", 0, findCity(5,
                new int[][]{{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2},
                        {2, 3, 1}, {3, 4, 1}}, 2));
        groups++;
        expectEquals("isolated city", 2,
                findCity(3, new int[][]{{0, 1, 1}, {0, 2, 3}}, 2));
        groups++;
        expectEquals("indirect inclusive quiz", 2,
                findCity(3, new int[][]{{0, 1, 2}, {1, 2, 1}, {0, 2, 4}}, 2));
        groups++;
        expectEquals("threshold isolates every city", 3,
                findCity(4, new int[][]{{0, 1, 5}}, 1));
        groups++;
        expectEquals("disconnected components", 4,
                findCity(5, new int[][]{{0, 1, 1}, {1, 2, 1}, {3, 4, 1}}, 2));
        groups++;
        expectEquals("threshold equality counts", 2,
                findCity(3, new int[][]{{0, 1, 2}, {1, 2, 2}}, 2));
        groups++;
        expectEquals("complete equal counts choose greatest", 3,
                findCity(4, new int[][]{
                        {0, 1, 1}, {0, 2, 1}, {0, 3, 1},
                        {1, 2, 1}, {1, 3, 1}, {2, 3, 1}}, 1));
        groups++;
        expectEquals("two cities", 1, findCity(2, new int[][]{{0, 1, 1}}, 1));
        groups++;

        int[][] owned = {{0, 1, 3}, {1, 2, 1}, {2, 3, 1}};
        int[][] snapshot = deepCopy(owned);
        findCity(4, owned, 4);
        expectTrue("input ownership", Arrays.deepEquals(snapshot, owned));
        groups++;
        expectEquals("edge-order invariance", findCity(4, owned, 4),
                findCity(4, new int[][]{{2, 3, 1}, {1, 2, 1}, {0, 1, 3}}, 4));
        groups++;

        int cityCount = 100;
        int[][] dense = new int[cityCount * (cityCount - 1) / 2][3];
        int index = 0;
        for (int from = 0; from < cityCount; from++) {
            for (int to = from + 1; to < cityCount; to++) {
                dense[index++] = new int[]{from, to, 1};
            }
        }
        expectEquals("dense upper-bound run", 99, findCity(cityCount, dense, 1));
        groups++;

        expectThrows("invalid city count low", () -> findCity(1, new int[][]{{0, 1, 1}}, 1));
        expectThrows("invalid city count high", () -> findCity(101, new int[][]{{0, 1, 1}}, 1));
        groups++;
        expectThrows("null edges", () -> findCity(2, null, 1));
        groups++;
        expectThrows("empty edges", () -> findCity(2, new int[0][3], 1));
        groups++;
        expectThrows("malformed edge", () -> findCity(2, new int[][]{{0, 1}}, 1));
        groups++;
        expectThrows("self-loop", () -> findCity(2, new int[][]{{0, 0, 1}}, 1));
        expectThrows("reversed endpoints", () -> findCity(2, new int[][]{{1, 0, 1}}, 1));
        expectThrows("endpoint outside", () -> findCity(2, new int[][]{{0, 2, 1}}, 1));
        groups++;
        expectThrows("zero weight", () -> findCity(2, new int[][]{{0, 1, 0}}, 1));
        expectThrows("weight too large", () -> findCity(2, new int[][]{{0, 1, 10_001}}, 1));
        groups++;
        expectThrows("duplicate pair", () -> findCity(3,
                new int[][]{{0, 1, 2}, {0, 1, 3}}, 2));
        groups++;
        expectThrows("zero threshold", () -> findCity(2, new int[][]{{0, 1, 1}}, 0));
        expectThrows("threshold too large", () -> findCity(2, new int[][]{{0, 1, 1}}, 10_001));
        groups++;

        if (groups != 20) {
            throw new AssertionError("expected 20 deterministic groups, got " + groups);
        }
    }

    private static void randomizedChecks() {
        Random random = new Random(0xC17443L);
        int trials = 20_000;
        for (int trial = 0; trial < trials; trial++) {
            int cityCount = 2 + random.nextInt(7);
            int[][] edges = randomGraph(random, cityCount);
            int threshold = 1 + random.nextInt(100);
            int[][] snapshot = deepCopy(edges);
            int actual = findCity(cityCount, edges, threshold);
            expectEquals("Dijkstra oracle trial " + trial,
                    dijkstraOracle(cityCount, edges, threshold), actual);
            expectTrue("ownership trial " + trial, Arrays.deepEquals(snapshot, edges));
            expectEquals("edge order trial " + trial, actual,
                    findCity(cityCount, shuffledCopy(edges, random), threshold));
            expectEquals("positive scaling trial " + trial, actual,
                    findCity(cityCount, scaledCopy(edges, 2), threshold * 2));
        }
        System.out.println("PASS randomized trials=" + trials + " checks=" + (trials * 4));
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
        System.out.println("PASS deterministic groups=20");
        System.out.println("PASS dense cities=100 edges=4950");
    }
}
