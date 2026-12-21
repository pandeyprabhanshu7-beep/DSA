import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.Random;

/**
 * Executable contract for H-2: exact frequency counting and verified majority.
 */
public final class MajorityElement {
    private MajorityElement() {
    }

    /**
     * Returns value -> occurrence count without modifying {@code values}.
     *
     * @throws NullPointerException when values is null
     */
    public static Map<Integer, Integer> frequencyTable(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = HashMap.newHashMap(values.length);
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        return Map.copyOf(counts);
    }

    /**
     * Returns the unique value occurring strictly more than floor(n / 2) times,
     * or OptionalInt.empty() when no such value exists. The input is not changed.
     *
     * @throws NullPointerException when values is null
     */
    public static OptionalInt majorityOrEmpty(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) {
            return OptionalInt.empty();
        }

        int candidate = 0;
        int balance = 0;
        for (int value : values) {
            if (balance == 0) {
                candidate = value;
                balance = 1;
            } else if (value == candidate) {
                balance++;
            } else {
                balance--;
            }
        }

        int occurrences = 0;
        for (int value : values) {
            if (value == candidate) {
                occurrences++;
            }
        }
        return occurrences > values.length / 2
                ? OptionalInt.of(candidate)
                : OptionalInt.empty();
    }

    private static OptionalInt countingOracle(int[] values) {
        Map<Integer, Integer> counts = frequencyTable(values);
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > values.length / 2) {
                return OptionalInt.of(entry.getKey());
            }
        }
        return OptionalInt.empty();
    }

    private static void expect(String label, int[] input, OptionalInt expected) {
        int[] before = input.clone();
        OptionalInt actual = majorityOrEmpty(input);
        check(actual.equals(expected), label + ": expected " + expected + " but got " + actual);
        check(Arrays.equals(input, before), label + ": input was modified");

        Map<Integer, Integer> table = frequencyTable(input);
        int total = table.values().stream().mapToInt(Integer::intValue).sum();
        check(total == input.length, label + ": frequency total mismatch");
        for (int value : input) {
            check(table.getOrDefault(value, 0) > 0, label + ": missing frequency");
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        int groups = 0;

        expect("empty", new int[] {}, OptionalInt.empty());
        groups++;
        expect("singleton extreme", new int[] {Integer.MIN_VALUE},
                OptionalInt.of(Integer.MIN_VALUE));
        groups++;
        expect("verified majority", new int[] {2, 2, 1, 1, 1, 2, 2},
                OptionalInt.of(2));
        groups++;
        expect("mode is not majority", new int[] {1, 2, 3, 2},
                OptionalInt.empty());
        groups++;

        boolean rejectedNull = false;
        try {
            majorityOrEmpty(null);
        } catch (NullPointerException expected) {
            rejectedNull = true;
        }
        check(rejectedNull, "null input must be rejected");
        groups++;

        Random random = new Random(0xB0A7E2L);
        for (int trial = 0; trial < 20_000; trial++) {
            int[] input = new int[random.nextInt(201)];
            for (int i = 0; i < input.length; i++) {
                input[i] = random.nextInt(17) - 8;
            }
            int[] before = input.clone();
            OptionalInt expected = countingOracle(input);
            OptionalInt actual = majorityOrEmpty(input);
            check(actual.equals(expected), "seeded trial " + trial + " mismatch");
            check(Arrays.equals(input, before), "seeded trial " + trial + " mutated input");
            groups++;
        }

        int[] boundary = new int[1_000_001];
        Arrays.fill(boundary, 0, 500_001, Integer.MAX_VALUE);
        for (int i = 500_001; i < boundary.length; i++) {
            boundary[i] = i;
        }
        expect("one-million boundary", boundary, OptionalInt.of(Integer.MAX_VALUE));
        groups++;

        System.out.println("MajorityElement passed 4 named examples + null rejection + "
                + "20,000 seeded arrays + one 1,000,001-element boundary (" + groups
                + " groups)");
    }
}
