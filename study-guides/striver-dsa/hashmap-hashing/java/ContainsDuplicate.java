import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

/** Membership-only H-1 solution with a deterministic oracle harness. */
public final class ContainsDuplicate {
    private ContainsDuplicate() {}

    /**
     * Returns true exactly when two different indices hold equal int values.
     * The input is read-only.
     */
    public static boolean containsDuplicate(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        for (int value : values) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }

    private static boolean quadraticOracle(int[] values) {
        for (int right = 1; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if (values[left] == values[right]) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int checks;

    private static void expect(boolean expected, int... input) {
        checks++;
        boolean actual = containsDuplicate(input);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    private static void expect(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        expect(false);
        expect(false, 7);
        expect(true, 1, 2, 3, 1);
        expect(true, -5, Integer.MAX_VALUE, -5);
        expect(false, 128, 129, 130);
        expect(true, 128, 129, 128); // value equality, not Integer identity

        try {
            containsDuplicate(null);
            throw new AssertionError("null input must be rejected");
        } catch (NullPointerException expected) {
            checks++;
        }

        Random random = new Random(0xC0111510L);
        for (int trial = 0; trial < 20_000; trial++) {
            int[] input = new int[random.nextInt(45)];
            for (int i = 0; i < input.length; i++) {
                input[i] = random.nextInt(81) - 40;
            }
            expect(containsDuplicate(input) == quadraticOracle(input),
                    "hash result disagreed with quadratic oracle");
        }

        int[] lateDuplicate = new int[500_001];
        for (int i = 0; i < 500_000; i++) {
            lateDuplicate[i] = i;
        }
        lateDuplicate[500_000] = 499_999;
        expect(containsDuplicate(lateDuplicate), "late duplicate was missed");

        System.out.println("ContainsDuplicate: " + checks + " checks passed");
    }
}
