import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Random;

/** Executable contracts for G-39 Minimum Multiplications to Reach End. */
public final class GraphMinimumMultiplicationsContracts {
    public static final int MODULUS = 100_000;

    private GraphMinimumMultiplicationsContracts() {}

    /** Returns the fewest multiplications needed under modulo 100000, or -1. */
    public static int minimumMultiplications(int[] multipliers, int start, int end) {
        return minimumMultiplications(multipliers, start, end, MODULUS);
    }

    /** Generalized contract used to exhaustively verify small residue graphs. */
    static int minimumMultiplications(
            int[] multipliers, int start, int end, int modulus) {
        validate(multipliers, start, end, modulus);
        if (start == end) {
            return 0;
        }

        int[] distance = new int[modulus];
        Arrays.fill(distance, -1);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        distance[start] = 0;
        queue.addLast(start);

        while (!queue.isEmpty()) {
            int current = queue.removeFirst();
            for (int multiplier : multipliers) {
                int next = nextResidue(current, multiplier, modulus);
                if (distance[next] != -1) {
                    continue;
                }
                distance[next] = distance[current] + 1; // claim on enqueue
                if (next == end) {
                    return distance[next];
                }
                queue.addLast(next);
            }
        }
        return -1;
    }

    private static void validate(
            int[] multipliers, int start, int end, int modulus) {
        if (modulus <= 0) {
            throw new IllegalArgumentException("modulus must be positive");
        }
        if (multipliers == null || multipliers.length == 0) {
            throw new IllegalArgumentException("multipliers must be non-empty");
        }
        if (start < 0 || start >= modulus || end < 0 || end >= modulus) {
            throw new IllegalArgumentException("start/end must be residues");
        }
        for (int multiplier : multipliers) {
            if (multiplier <= 0) {
                throw new IllegalArgumentException("multipliers must be positive");
            }
        }
    }

    private static int nextResidue(int current, int multiplier, int modulus) {
        return (int) (((long) current * multiplier) % modulus);
    }

    /** Independent oracle: repeated whole-graph relaxation, with no queue. */
    private static int relaxationOracle(
            int[] multipliers, int start, int end, int modulus) {
        validate(multipliers, start, end, modulus);
        int infinity = modulus + 1;
        int[] previous = new int[modulus];
        Arrays.fill(previous, infinity);
        previous[start] = 0;
        if (start == end) {
            return 0;
        }

        // A shortest path never needs to repeat one of the finite residue states.
        for (int edges = 1; edges < modulus; edges++) {
            int[] current = previous.clone();
            boolean changed = false;
            for (int residue = 0; residue < modulus; residue++) {
                if (previous[residue] == infinity) {
                    continue;
                }
                for (int multiplier : multipliers) {
                    int next = nextResidue(residue, multiplier, modulus);
                    if (previous[residue] + 1 < current[next]) {
                        current[next] = previous[residue] + 1;
                        changed = true;
                    }
                }
            }
            previous = current;
            if (!changed) {
                break;
            }
        }
        return previous[end] == infinity ? -1 : previous[end];
    }

    private static void expect(int expected, int[] multipliers, int start, int end) {
        int actual = minimumMultiplications(multipliers, start, end);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectEqual(int expected, int actual, String label) {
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

    private static int[] shuffledCopy(int[] values, Random random) {
        int[] result = values.clone();
        for (int index = result.length - 1; index > 0; index--) {
            int swap = random.nextInt(index + 1);
            int temporary = result[index];
            result[index] = result[swap];
            result[swap] = temporary;
        }
        return result;
    }

    private static int[] withDuplicate(int[] values) {
        int[] result = Arrays.copyOf(values, values.length + 1);
        result[result.length - 1] = values[0];
        return result;
    }

    private static void deterministicChecks() {
        expect(2, new int[]{2, 5, 7}, 3, 30); // 1
        expect(4, new int[]{3, 4, 65}, 7, 66_175); // 2
        expect(0, new int[]{2, 5, 7}, 30, 30); // 3
        expect(-1, new int[]{2, 4}, 3, 5); // 4
        expect(1, new int[]{3, 4, 65}, 7, 21); // 5
        expect(-1, new int[]{1}, 7, 8); // 6
        expect(1, new int[]{99_999}, 1, 99_999); // 7
        expect(1, new int[]{10_000}, 99_999, 90_000); // 8
        expect(2, new int[]{2, 5}, 3, 30); // 9
        expect(2, new int[]{5, 2, 5}, 3, 30); // 10
        expect(1, new int[]{Integer.MAX_VALUE}, 99_999,
                nextResidue(99_999, Integer.MAX_VALUE, MODULUS)); // 11
        expectEqual(2, minimumMultiplications(new int[]{2, 5}, 3, 30, 100), "small graph"); // 12
        expectEqual(2, relaxationOracle(new int[]{2, 5}, 3, 30, 100), "oracle"); // 13
        int[] input = {2, 5, 7};
        int[] before = input.clone();
        minimumMultiplications(input, 3, 30);
        if (!Arrays.equals(before, input)) {
            throw new AssertionError("input multipliers were mutated");
        } // 14
        expectIllegal(() -> minimumMultiplications(null, 1, 2)); // 15
        expectIllegal(() -> minimumMultiplications(new int[0], 1, 2)); // 16
        expectIllegal(() -> minimumMultiplications(new int[]{0}, 1, 2)); // 17
        expectIllegal(() -> minimumMultiplications(new int[]{-2}, 1, 2)); // 18
        expectIllegal(() -> minimumMultiplications(new int[]{2}, -1, 2)); // 19
        expectIllegal(() -> minimumMultiplications(new int[]{2}, 1, MODULUS)); // 20
    }

    public static void main(String[] args) {
        deterministicChecks();

        Random random = new Random(0x4D4F44554C4F42L);
        int trials = 20_000;
        int checks = 0;
        for (int trial = 0; trial < trials; trial++) {
            int modulus = 2 + random.nextInt(30);
            int[] multipliers = new int[1 + random.nextInt(5)];
            for (int index = 0; index < multipliers.length; index++) {
                multipliers[index] = 1 + random.nextInt(40);
            }
            int start = random.nextInt(modulus);
            int end = random.nextInt(modulus);
            int[] before = multipliers.clone();

            int actual = minimumMultiplications(multipliers, start, end, modulus);
            int oracle = relaxationOracle(multipliers, start, end, modulus);
            expectEqual(oracle, actual, "relaxation oracle");
            checks++;

            if (!Arrays.equals(before, multipliers)) {
                throw new AssertionError("input multipliers were mutated");
            }
            checks++;

            int reordered = minimumMultiplications(
                    shuffledCopy(multipliers, random), start, end, modulus);
            expectEqual(actual, reordered, "multiplier-order invariance");
            checks++;

            int duplicate = minimumMultiplications(
                    withDuplicate(multipliers), start, end, modulus);
            expectEqual(actual, duplicate, "duplicate-multiplier invariance");
            checks++;
        }

        System.out.println("PASS GraphMinimumMultiplicationsContracts"
                + " groups=20 trials=" + trials + " checks=" + checks);
    }
}
