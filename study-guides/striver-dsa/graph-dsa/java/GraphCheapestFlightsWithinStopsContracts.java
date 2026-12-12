import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Executable contracts for G-38 Cheapest Flights Within K Stops. */
public final class GraphCheapestFlightsWithinStopsContracts {
    private static final long UNREACHABLE = Long.MAX_VALUE;

    private record Flight(int from, int to, int price) {}
    private record Run(long price, int roundsCompleted, long flightScans) {}

    private GraphCheapestFlightsWithinStopsContracts() {}

    /**
     * Returns the minimum price from {@code source} to {@code destination}
     * using at most {@code maxStops} intermediate cities, or {@code -1}.
     *
     * <p>The input is read-only. The reusable contract permits parallel and
     * zero-price flights, while rejecting negative prices. The problem's
     * published constraints are a stricter subset of this contract.</p>
     */
    public static long cheapestPrice(
            int cityCount,
            int[][] flights,
            int source,
            int destination,
            int maxStops) {
        return run(cityCount, flights, source, destination, maxStops).price();
    }

    /** Runs the same checked core while retaining its bounded-work certificate. */
    private static Run run(
            int cityCount,
            int[][] flights,
            int source,
            int destination,
            int maxStops) {
        validate(cityCount, flights, source, destination, maxStops);

        long[] previous = new long[cityCount];
        Arrays.fill(previous, UNREACHABLE);
        previous[source] = 0L;

        if (source == destination) {
            return new Run(0L, 0, 0L);
        }

        // With non-negative prices, deleting cycles never raises route cost.
        int usefulEdgeLimit = Math.min(maxStops + 1, cityCount - 1);
        int roundsCompleted = 0;
        long flightScans = 0L;

        // Round r+1 may extend only routes completed before round r+1.
        for (int edgesAllowed = 1; edgesAllowed <= usefulEdgeLimit; edgesAllowed++) {
            long[] current = previous.clone();
            boolean changed = false;
            for (int[] flight : flights) {
                flightScans++;
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];
                if (previous[from] == UNREACHABLE) {
                    continue;
                }
                long candidate = Math.addExact(previous[from], (long) price);
                if (candidate < current[to]) {
                    current[to] = candidate;
                    changed = true;
                }
            }
            previous = current;
            roundsCompleted++;
            if (!changed) {
                break; // A whole unchanged layer is a fixed point.
            }
        }
        long price = previous[destination] == UNREACHABLE
                ? -1L : previous[destination];
        return new Run(price, roundsCompleted, flightScans);
    }

    private static void validate(
            int cityCount,
            int[][] flights,
            int source,
            int destination,
            int maxStops) {
        if (cityCount <= 0) {
            throw new IllegalArgumentException("cityCount must be positive");
        }
        if (flights == null) {
            throw new IllegalArgumentException("flights must not be null");
        }
        if (source < 0 || source >= cityCount
                || destination < 0 || destination >= cityCount) {
            throw new IllegalArgumentException("source/destination out of range");
        }
        if (maxStops < 0 || maxStops >= cityCount) {
            throw new IllegalArgumentException("maxStops must be in [0, cityCount)");
        }
        for (int index = 0; index < flights.length; index++) {
            int[] flight = flights[index];
            if (flight == null || flight.length != 3) {
                throw new IllegalArgumentException("flight " + index + " must be a triple");
            }
            if (flight[0] < 0 || flight[0] >= cityCount
                    || flight[1] < 0 || flight[1] >= cityCount) {
                throw new IllegalArgumentException("flight endpoint out of range");
            }
            if (flight[2] < 0) {
                throw new IllegalArgumentException("flight prices must be non-negative");
            }
        }
    }

    /** Independent oracle: enumerate every bounded walk without DP relaxation. */
    private static long exhaustiveOracle(
            int cityCount,
            int[][] flights,
            int source,
            int destination,
            int maxStops) {
        validate(cityCount, flights, source, destination, maxStops);
        @SuppressWarnings("unchecked")
        List<Flight>[] outgoing = new List[cityCount];
        for (int city = 0; city < cityCount; city++) {
            outgoing[city] = new ArrayList<>();
        }
        for (int[] flight : flights) {
            outgoing[flight[0]].add(new Flight(flight[0], flight[1], flight[2]));
        }
        long answer = enumerate(
                outgoing, source, destination, maxStops + 1, 0L, UNREACHABLE);
        return answer == UNREACHABLE ? -1L : answer;
    }

    private static long enumerate(
            List<Flight>[] outgoing,
            int city,
            int destination,
            int edgesLeft,
            long cost,
            long best) {
        if (city == destination) {
            best = Math.min(best, cost);
        }
        if (edgesLeft == 0 || cost >= best) {
            return best;
        }
        for (Flight flight : outgoing[city]) {
            long nextCost = Math.addExact(cost, (long) flight.price());
            best = enumerate(
                    outgoing, flight.to(), destination, edgesLeft - 1, nextCost, best);
        }
        return best;
    }

    private static int[][] copy(int[][] flights) {
        int[][] result = new int[flights.length][];
        for (int index = 0; index < flights.length; index++) {
            result[index] = flights[index].clone();
        }
        return result;
    }

    private static int[][] shuffledCopy(int[][] flights, Random random) {
        List<int[]> shuffled = new ArrayList<>();
        for (int[] flight : flights) {
            shuffled.add(flight.clone());
        }
        Collections.shuffle(shuffled, random);
        return shuffled.toArray(int[][]::new);
    }

    private static int[][] scaledCopy(int[][] flights, int factor) {
        int[][] result = copy(flights);
        for (int[] flight : result) {
            flight[2] = Math.multiplyExact(flight[2], factor);
        }
        return result;
    }

    private static void expect(
            long expected,
            int cityCount,
            int[][] flights,
            int source,
            int destination,
            int maxStops) {
        long actual = cheapestPrice(cityCount, flights, source, destination, maxStops);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectEqual(long expected, long actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectIllegal(Runnable operation) {
        try {
            operation.run();
            throw new AssertionError("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int[][] first = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100},
                {1, 3, 600}, {2, 3, 200}};
        expect(700L, 4, first, 0, 3, 1); // 1
        int[][] second = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        expect(200L, 3, second, 0, 2, 1); // 2
        expect(500L, 3, second, 0, 2, 0); // 3
        expect(-1L, 3, new int[][]{{0, 1, 5}}, 0, 2, 1); // 4
        expect(0L, 3, second, 1, 1, 0); // 5: reusable extension
        expect(3L, 2, new int[][]{{0, 1, 8}, {0, 1, 3}}, 0, 1, 0); // 6
        expect(10L, 3, new int[][]{{0, 1, 5}, {1, 0, 1}, {1, 2, 5}}, 0, 2, 1); // 7
        expect(40L, 4, new int[][]{{0, 1, 10}, {1, 2, 10},
                {2, 3, 10}, {0, 3, 40}}, 0, 3, 1); // 8
        expect(30L, 4, new int[][]{{0, 1, 10}, {1, 2, 10},
                {2, 3, 10}, {0, 3, 40}}, 0, 3, 2); // 9
        expect(0L, 2, new int[][]{{0, 1, 0}}, 0, 1, 0); // 10
        expect((long) Integer.MAX_VALUE, 2,
                new int[][]{{0, 1, Integer.MAX_VALUE}}, 0, 1, 0); // 11
        expect(2L * Integer.MAX_VALUE, 3, new int[][]{{0, 1, Integer.MAX_VALUE},
                {1, 2, Integer.MAX_VALUE}}, 0, 2, 1); // 12
        expect(2L, 3, new int[][]{{0, 1, 1}, {1, 1, 0}, {1, 2, 1}}, 0, 2, 2); // 13

        int[][] original = copy(first);
        cheapestPrice(4, first, 0, 3, 1);
        if (!Arrays.deepEquals(original, first)) {
            throw new AssertionError("input flights were mutated");
        } // 14
        expectEqual(700L, exhaustiveOracle(4, first, 0, 3, 1), "oracle"); // 15
        expectIllegal(() -> cheapestPrice(0, new int[0][], 0, 0, 0)); // 16
        expectIllegal(() -> cheapestPrice(2, null, 0, 1, 0)); // 17
        expectIllegal(() -> cheapestPrice(2, new int[][]{{0, 2, 1}}, 0, 1, 0)); // 18
        expectIllegal(() -> cheapestPrice(2, new int[][]{{0, 1, -1}}, 0, 1, 0)); // 19
        expectIllegal(() -> cheapestPrice(2, new int[0][], 0, 1, 2)); // 20

        Run fixedPoint = run(4, new int[][]{{0, 1, 5}}, 0, 3, 3);
        expectEqual(-1L, fixedPoint.price(), "fixed-point price");
        expectEqual(2L, fixedPoint.roundsCompleted(), "fixed-point rounds");
        expectEqual(2L, fixedPoint.flightScans(), "fixed-point scans"); // 21

        int[][] lateImprovement = {{0, 4, 100}, {0, 1, 1}, {1, 2, 1},
                {2, 3, 1}, {3, 4, 1}};
        Run late = run(5, lateImprovement, 0, 4, 3);
        expectEqual(4L, late.price(), "late destination improvement");
        expectEqual(4L, late.roundsCompleted(), "late rounds");
        expectEqual(20L, late.flightScans(), "late scans"); // 22

        int[][] cycle = {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 0}};
        Run capped = run(4, cycle, 0, 3, 3);
        expectEqual(3L, capped.price(), "simple-path cap price");
        expectEqual(3L, capped.roundsCompleted(), "simple-path cap rounds");
        expectEqual(12L, capped.flightScans(), "simple-path cap scans"); // 23
    }

    private static int[][] randomFlights(int cityCount, Random random) {
        List<int[]> flights = new ArrayList<>();
        for (int from = 0; from < cityCount; from++) {
            for (int to = 0; to < cityCount; to++) {
                if (from != to && random.nextInt(100) < 30) {
                    flights.add(new int[]{from, to, 1 + random.nextInt(50)});
                }
            }
        }
        return flights.toArray(int[][]::new);
    }

    public static void main(String[] args) {
        deterministicChecks();

        Random random = new Random(0x4B53544F50534CL);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int cityCount = 2 + random.nextInt(6);
            int[][] flights = randomFlights(cityCount, random);
            int source = random.nextInt(cityCount);
            int destination = random.nextInt(cityCount);
            int maxStops = random.nextInt(cityCount);
            int[][] before = copy(flights);

            Run run = run(
                    cityCount, flights, source, destination, maxStops);
            long actual = run.price();
            long oracle = exhaustiveOracle(
                    cityCount, flights, source, destination, maxStops);
            expectEqual(oracle, actual, "exhaustive oracle");
            checks++;

            if (!Arrays.deepEquals(before, flights)) {
                throw new AssertionError("input flights were mutated");
            }
            checks++;

            long reordered = cheapestPrice(cityCount,
                    shuffledCopy(flights, random), source, destination, maxStops);
            expectEqual(actual, reordered, "edge-order invariance");
            checks++;

            long scaled = cheapestPrice(cityCount,
                    scaledCopy(flights, 2), source, destination, maxStops);
            expectEqual(actual < 0 ? -1L : actual * 2L, scaled, "positive scaling");
            checks++;

            int usefulEdgeLimit = source == destination
                    ? 0 : Math.min(maxStops + 1, cityCount - 1);
            if (run.roundsCompleted() > usefulEdgeLimit) {
                throw new AssertionError("round budget exceeded");
            }
            expectEqual((long) run.roundsCompleted() * flights.length,
                    run.flightScans(), "scan accounting");
            checks++;
        }

        System.out.println("PASS GraphCheapestFlightsWithinStopsContracts"
                + " groups=23 trials=" + trials + " checks=" + checks);
    }
}
