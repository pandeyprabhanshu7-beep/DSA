import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/** Executable contract for H-3: deterministic one-pass Two Sum. */
public final class TwoSum {
    private TwoSum() {
    }

    /**
     * Returns the earliest finishing pair [left, right], retaining the earliest
     * index for each prefix value. Returns an empty array when no pair exists.
     */
    public static int[] twoSumIndices(int[] input, long target) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }

        Map<Long, Integer> firstIndex = new HashMap<>();
        for (int right = 0; right < input.length; right++) {
            long need = target - (long) input[right];
            Integer left = firstIndex.get(need);
            if (left != null) {
                return new int[] {left, right};
            }
            firstIndex.putIfAbsent((long) input[right], right);
        }
        return new int[0];
    }

    private static int[] quadraticOracle(int[] input, long target) {
        for (int right = 0; right < input.length; right++) {
            for (int left = 0; left < right; left++) {
                if ((long) input[left] + input[right] == target) {
                    return new int[] {left, right};
                }
            }
        }
        return new int[0];
    }

    private static void expect(String label, int[] input, long target, int... expected) {
        int[] actual = twoSumIndices(input, target);
        check(actual.length == expected.length,
                label + ": length " + actual.length + " != " + expected.length);
        for (int i = 0; i < expected.length; i++) {
            check(actual[i] == expected[i],
                    label + ": index " + i + " was " + actual[i] + " != " + expected[i]);
        }
        if (actual.length == 2) {
            check(actual[0] < actual[1], label + ": pair is not ordered by scan");
            check((long) input[actual[0]] + input[actual[1]] == target,
                    label + ": returned values do not meet target");
        }
    }

    private static void expectRejectedNull() {
        boolean rejected = false;
        try {
            twoSumIndices(null, 0L);
        } catch (IllegalArgumentException expected) {
            rejected = true;
        }
        check(rejected, "null input was accepted");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        int groups = 0;

        expect("standard", new int[] {2, 7, 11, 15}, 9L, 0, 1);
        groups++;
        expect("duplicate values", new int[] {3, 3}, 6L, 0, 1);
        groups++;
        expect("negative values", new int[] {-1, 4, 2}, 3L, 0, 1);
        groups++;
        expect("full-width target",
                new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE},
                4_294_967_294L, 0, 2);
        groups++;
        check(Long.hashCode(0L) == Long.hashCode(-1L),
                "selected collision keys no longer share a hash");
        expect("colliding Long hashes", new int[] {0, -1, 4}, 3L, 1, 2);
        groups++;
        expectRejectedNull();
        groups++;

        Random random = new Random(0x7A05_5EEDL);
        for (int trial = 0; trial < 10_000; trial++) {
            int[] input = new int[random.nextInt(81)];
            for (int i = 0; i < input.length; i++) {
                int selector = random.nextInt(20);
                input[i] = selector == 0 ? Integer.MIN_VALUE
                        : selector == 1 ? Integer.MAX_VALUE
                        : random.nextInt(101) - 50;
            }
            long target;
            if (input.length >= 2 && random.nextBoolean()) {
                int a = random.nextInt(input.length);
                int b = random.nextInt(input.length - 1);
                if (b >= a) {
                    b++;
                }
                target = (long) input[a] + input[b];
            } else {
                target = random.nextLong();
            }
            int[] expected = quadraticOracle(input, target);
            int[] actual = twoSumIndices(input, target);
            check(actual.length == expected.length,
                    "seeded trial " + trial + " result length mismatch");
            for (int i = 0; i < expected.length; i++) {
                check(actual[i] == expected[i],
                        "seeded trial " + trial + " mismatch at result index " + i);
            }
            groups++;
        }

        int[] boundary = new int[250_001];
        for (int i = 0; i < boundary.length; i++) {
            boundary[i] = i;
        }
        expect("250001-element boundary", boundary, 499_999L, 249_999, 250_000);
        groups++;

        System.out.println("TwoSum passed 4 documented examples + collision/null checks + "
                + "10,000 seeded arrays + one 250,001-element boundary ("
                + groups + " groups)");
    }
}
