import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/** Executable contract and independent checks for G-40 shortest-route counting. */
public final class GraphShortestPathCountingContracts {
    private static final int MOD = 1_000_000_007;

    private record Edge(int to, int weight) {}
    private record State(long distance, int vertex) {}
    private record Run(
            int answer,
            long strictRelaxations,
            long equalRelaxations,
            long heapRemovals,
            long staleRemovals,
            long adjacencyScans) {}

    private GraphShortestPathCountingContracts() {}

    public static int countShortestPaths(int vertexCount, int[][] roads) {
        return run(vertexCount, roads).answer();
    }

    /** Runs the checked core and retains its exact useful/stale work certificate. */
    private static Run run(int vertexCount, int[][] roads) {
        List<Edge>[] graph = validateAndBuild(vertexCount, roads);

        long[] distance = new long[vertexCount];
        Arrays.fill(distance, Long.MAX_VALUE);
        int[] ways = new int[vertexCount];
        PriorityQueue<State> frontier = new PriorityQueue<>(
                Comparator.comparingLong(State::distance)
                        .thenComparingInt(State::vertex));

        distance[0] = 0L;
        ways[0] = 1;
        frontier.add(new State(0L, 0));

        long strictRelaxations = 0L;
        long equalRelaxations = 0L;
        long heapRemovals = 0L;
        long staleRemovals = 0L;
        long adjacencyScans = 0L;

        while (!frontier.isEmpty()) {
            State current = frontier.remove();
            heapRemovals++;
            int from = current.vertex();
            if (current.distance() != distance[from]) {
                staleRemovals++;
                continue;
            }

            for (Edge edge : graph[from]) {
                adjacencyScans++;
                long candidate = Math.addExact(current.distance(), (long) edge.weight());
                int to = edge.to();
                if (candidate < distance[to]) {
                    strictRelaxations++;
                    distance[to] = candidate;
                    ways[to] = ways[from];
                    frontier.add(new State(candidate, to));
                } else if (candidate == distance[to]) {
                    equalRelaxations++;
                    ways[to] = (int) (((long) ways[to] + ways[from]) % MOD);
                }
            }
        }
        return new Run(
                ways[vertexCount - 1],
                strictRelaxations,
                equalRelaxations,
                heapRemovals,
                staleRemovals,
                adjacencyScans);
    }

    @SuppressWarnings("unchecked")
    private static List<Edge>[] validateAndBuild(int vertexCount, int[][] roads) {
        if (vertexCount <= 0) {
            throw new IllegalArgumentException("vertexCount must be positive");
        }
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }

        List<Edge>[] graph = new List[vertexCount];
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            graph[vertex] = new ArrayList<>();
        }
        boolean[][] seen = new boolean[vertexCount][vertexCount];

        for (int index = 0; index < roads.length; index++) {
            int[] road = roads[index];
            if (road == null || road.length != 3) {
                throw new IllegalArgumentException("road " + index + " must contain [u,v,time]");
            }
            int from = road[0];
            int to = road[1];
            int time = road[2];
            if (from < 0 || from >= vertexCount || to < 0 || to >= vertexCount) {
                throw new IllegalArgumentException("road endpoint outside 0..vertexCount-1");
            }
            if (from == to) {
                throw new IllegalArgumentException("self-roads are outside the selected contract");
            }
            if (time <= 0) {
                throw new IllegalArgumentException("road times must be positive");
            }
            int low = Math.min(from, to);
            int high = Math.max(from, to);
            if (seen[low][high]) {
                throw new IllegalArgumentException("parallel roads are outside the selected contract");
            }
            seen[low][high] = true;
            graph[from].add(new Edge(to, time));
            graph[to].add(new Edge(from, time));
        }

        boolean[] reached = new boolean[vertexCount];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        reached[0] = true;
        queue.addLast(0);
        int reachedCount = 1;
        while (!queue.isEmpty()) {
            int from = queue.removeFirst();
            for (Edge edge : graph[from]) {
                if (reached[edge.to()]) {
                    continue;
                }
                reached[edge.to()] = true;
                reachedCount++;
                queue.addLast(edge.to());
            }
        }
        if (reachedCount != vertexCount) {
            throw new IllegalArgumentException("the selected contract requires a connected graph");
        }
        return graph;
    }

    private static int exhaustiveSimplePathOracle(int vertexCount, int[][] roads) {
        List<Edge>[] graph = validateAndBuild(vertexCount, roads);
        boolean[] onPath = new boolean[vertexCount];
        OracleResult result = new OracleResult();
        onPath[0] = true;
        enumerate(0, vertexCount - 1, 0L, graph, onPath, result);
        return result.count;
    }

    private static final class OracleResult {
        long best = Long.MAX_VALUE;
        int count;
    }

    private static void enumerate(
            int from,
            int destination,
            long cost,
            List<Edge>[] graph,
            boolean[] onPath,
            OracleResult result) {
        if (cost > result.best) {
            return;
        }
        if (from == destination) {
            if (cost < result.best) {
                result.best = cost;
                result.count = 1;
            } else if (cost == result.best) {
                result.count = result.count == MOD - 1 ? 0 : result.count + 1;
            }
            return;
        }

        for (Edge edge : graph[from]) {
            if (onPath[edge.to()]) {
                continue;
            }
            onPath[edge.to()] = true;
            enumerate(
                    edge.to(),
                    destination,
                    Math.addExact(cost, (long) edge.weight()),
                    graph,
                    onPath,
                    result);
            onPath[edge.to()] = false;
        }
    }

    private static int[][] randomConnectedGraph(Random random, int vertexCount) {
        List<int[]> roads = new ArrayList<>();
        boolean[][] seen = new boolean[vertexCount][vertexCount];
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            int parent = random.nextInt(vertex);
            addRoad(roads, seen, vertex, parent, 1 + random.nextInt(9));
        }

        int possible = vertexCount * (vertexCount - 1) / 2 - roads.size();
        int extras = possible == 0 ? 0 : random.nextInt(Math.min(4, possible) + 1);
        while (extras > 0) {
            int from = random.nextInt(vertexCount);
            int to = random.nextInt(vertexCount);
            if (from == to || seen[Math.min(from, to)][Math.max(from, to)]) {
                continue;
            }
            addRoad(roads, seen, from, to, 1 + random.nextInt(9));
            extras--;
        }

        int[][] answer = roads.toArray(int[][]::new);
        for (int[] road : answer) {
            if (random.nextBoolean()) {
                int temporary = road[0];
                road[0] = road[1];
                road[1] = temporary;
            }
        }
        shuffle(answer, random);
        return answer;
    }

    private static void addRoad(
            List<int[]> roads, boolean[][] seen, int from, int to, int weight) {
        int low = Math.min(from, to);
        int high = Math.max(from, to);
        seen[low][high] = true;
        roads.add(new int[]{from, to, weight});
    }

    private static int[][] layeredDiamonds(int stages) {
        int[][] roads = new int[stages * 4][3];
        int current = 0;
        int nextVertex = 1;
        int at = 0;
        for (int stage = 0; stage < stages; stage++) {
            int upper = nextVertex++;
            int lower = nextVertex++;
            int join = nextVertex++;
            roads[at++] = new int[]{current, upper, 1};
            roads[at++] = new int[]{current, lower, 1};
            roads[at++] = new int[]{upper, join, 1};
            roads[at++] = new int[]{lower, join, 1};
            current = join;
        }
        return roads;
    }

    private static int[][] deepCopy(int[][] input) {
        int[][] copy = new int[input.length][];
        for (int index = 0; index < input.length; index++) {
            copy[index] = input[index].clone();
        }
        return copy;
    }

    private static void shuffle(int[][] input, Random random) {
        for (int index = input.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = input[index];
            input[index] = input[other];
            input[other] = temporary;
        }
    }

    private static int[][] shuffledCopy(int[][] input, Random random) {
        int[][] copy = deepCopy(input);
        shuffle(copy, random);
        return copy;
    }

    private static int[][] scaledCopy(int[][] input, int factor) {
        int[][] copy = deepCopy(input);
        for (int[] road : copy) {
            road[2] = Math.multiplyExact(road[2], factor);
        }
        return copy;
    }

    private static void expectEquals(String label, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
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
            throw new AssertionError(label + ": expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Expected contract rejection.
        }
    }

    private static int powMod(int base, int exponent) {
        long result = 1L;
        long factor = base;
        while (exponent > 0) {
            if ((exponent & 1) != 0) {
                result = result * factor % MOD;
            }
            factor = factor * factor % MOD;
            exponent >>>= 1;
        }
        return (int) result;
    }

    public static void main(String[] args) {
        int groups = 0;

        int[][] official = {
            {0, 6, 7}, {0, 1, 2}, {1, 2, 3}, {1, 3, 3}, {6, 3, 3},
            {3, 5, 1}, {6, 5, 1}, {2, 5, 1}, {0, 4, 5}, {4, 6, 2}
        };
        expectEquals("official four routes", 4, countShortestPaths(7, official));
        groups++;

        expectEquals("official two vertices", 1,
                countShortestPaths(2, new int[][]{{1, 0, 10}}));
        groups++;

        int[][] diamond = {{0, 1, 1}, {0, 2, 1}, {1, 3, 1}, {2, 3, 1}};
        expectEquals("equal diamond routes", 2, countShortestPaths(4, diamond));
        groups++;

        Run diamondRun = run(4, diamond);
        expectEquals("diamond strict relaxations", 3L, diamondRun.strictRelaxations());
        expectEquals("diamond equal relaxations", 1L, diamondRun.equalRelaxations());
        expectEquals("diamond heap removals", 4L, diamondRun.heapRemovals());
        expectEquals("diamond stale removals", 0L, diamondRun.staleRemovals());
        expectEquals("diamond adjacency scans", 8L, diamondRun.adjacencyScans());
        groups++;

        expectEquals("singleton empty route", 1, countShortestPaths(1, new int[0][3]));
        groups++;

        int[][] wideChain = {
            {0, 1, 1_000_000_000}, {1, 2, 1_000_000_000}, {2, 3, 1_000_000_000}
        };
        expectEquals("distance exceeds int", 1, countShortestPaths(4, wideChain));
        groups++;

        int[][] directWins = {{0, 3, 2}, {0, 1, 1}, {1, 2, 1}, {2, 3, 1}};
        expectEquals("longer route does not count", 1, countShortestPaths(4, directWins));
        groups++;

        int[][] stale = {{0, 1, 10}, {0, 2, 1}, {2, 1, 1}, {1, 3, 1}, {2, 3, 10}};
        expectEquals("stale heap entry", 1, countShortestPaths(4, stale));
        groups++;

        Run staleRun = run(4, stale);
        expectEquals("stale strict relaxations", 5L, staleRun.strictRelaxations());
        expectEquals("stale equal relaxations", 0L, staleRun.equalRelaxations());
        expectEquals("stale heap removals", 6L, staleRun.heapRemovals());
        expectEquals("stale removals", 2L, staleRun.staleRemovals());
        expectEquals("stale adjacency scans", 10L, staleRun.adjacencyScans());
        groups++;

        int[][] threeWays = {
            {0, 1, 1}, {0, 2, 1}, {0, 3, 1}, {1, 4, 2}, {2, 4, 2}, {3, 4, 2}
        };
        expectEquals("three equal routes", 3, countShortestPaths(5, threeWays));
        groups++;

        int stages = 60;
        expectEquals("modulo path count", powMod(2, stages),
                countShortestPaths(1 + 3 * stages, layeredDiamonds(stages)));
        groups++;

        int[][] ownership = deepCopy(official);
        countShortestPaths(7, ownership);
        expectTrue("roads remain unchanged", Arrays.deepEquals(official, ownership));
        groups++;

        expectThrows("positive vertex count", () -> countShortestPaths(0, new int[0][3]));
        groups++;
        expectThrows("nonnull roads", () -> countShortestPaths(1, null));
        groups++;
        expectThrows("road triple", () -> countShortestPaths(2, new int[][]{{0, 1}}));
        groups++;
        expectThrows("endpoint range", () -> countShortestPaths(2, new int[][]{{0, 2, 1}}));
        groups++;
        expectThrows("no self-road", () -> countShortestPaths(1, new int[][]{{0, 0, 1}}));
        groups++;
        expectThrows("positive road time", () -> countShortestPaths(2, new int[][]{{0, 1, 0}}));
        groups++;
        expectThrows("negative road time", () -> countShortestPaths(2, new int[][]{{0, 1, -1}}));
        groups++;
        expectThrows("no parallel road", () -> countShortestPaths(2,
                new int[][]{{0, 1, 2}, {1, 0, 3}}));
        groups++;
        expectThrows("connected graph", () -> countShortestPaths(3, new int[][]{{0, 1, 1}}));
        groups++;
        expectEquals("deterministic order invariance", 4,
                countShortestPaths(7, shuffledCopy(official, new Random(40L))));
        expectEquals("deterministic scaling invariance", 4,
                countShortestPaths(7, scaledCopy(official, 5)));
        groups++;

        Random random = new Random(0x40A7715L);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int vertexCount = 1 + random.nextInt(7);
            int[][] roads = randomConnectedGraph(random, vertexCount);
            int[][] before = deepCopy(roads);
            int expected = exhaustiveSimplePathOracle(vertexCount, roads);
            Run run = run(vertexCount, roads);
            int actual = run.answer();
            expectEquals("oracle parity trial " + trial, expected, actual);
            checks++;
            expectTrue("nonmutation trial " + trial, Arrays.deepEquals(before, roads));
            checks++;
            expectEquals("road-order trial " + trial, actual,
                    countShortestPaths(vertexCount, shuffledCopy(roads, random)));
            checks++;
            expectEquals("positive-scaling trial " + trial, actual,
                    countShortestPaths(vertexCount, scaledCopy(roads, 1 + random.nextInt(5))));
            checks++;

            expectEquals("heap insertion/removal accounting trial " + trial,
                    run.strictRelaxations() + 1L, run.heapRemovals());
            checks++;
            expectEquals("one useful removal per vertex trial " + trial,
                    vertexCount, run.heapRemovals() - run.staleRemovals());
            checks++;
            expectEquals("adjacency scan accounting trial " + trial,
                    2L * roads.length, run.adjacencyScans());
            checks++;
            expectEquals("stale/strict accounting trial " + trial,
                    run.strictRelaxations() - (vertexCount - 1L), run.staleRemovals());
            checks++;
        }

        expectEquals("deterministic group count", 22, groups);
        expectEquals("random check count", 160_000, checks);
        System.out.println("PASS GraphShortestPathCountingContracts groups=" + groups
                + " trials=" + trials + " checks=" + checks);
    }
}
