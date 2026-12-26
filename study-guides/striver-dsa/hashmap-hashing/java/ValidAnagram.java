import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.PrimitiveIterator;
import java.util.Random;

public final class ValidAnagram {
    private ValidAnagram() {}

    /** Both inputs must be non-null and contain only ASCII a-z. */
    public static boolean lowercase(String s, String t) {
        Objects.requireNonNull(s);
        Objects.requireNonNull(t);
        if (s.length() != t.length()) return false;
        int[] remaining = new int[26];
        for (int i = 0; i < s.length(); i++) remaining[s.charAt(i) - 'a']++;
        for (int i = 0; i < t.length(); i++) {
            if (--remaining[t.charAt(i) - 'a'] < 0) return false;
        }
        return true;
    }

    /** Exact Java String.codePoints() multiset; no normalization or case folding. */
    public static boolean codePoints(String s, String t) {
        Objects.requireNonNull(s);
        Objects.requireNonNull(t);
        if (s.length() != t.length()) return false;
        Map<Integer, Integer> remaining = new HashMap<>();
        s.codePoints().forEach(cp -> remaining.merge(cp, 1, Integer::sum));
        PrimitiveIterator.OfInt it = t.codePoints().iterator();
        while (it.hasNext()) {
            int cp = it.nextInt();
            Integer count = remaining.get(cp);
            if (count == null) return false;
            if (count == 1) remaining.remove(cp);
            else remaining.put(cp, count - 1);
        }
        return remaining.isEmpty();
    }

    private static boolean oracle(String s, String t) {
        int[] a = s.codePoints().toArray();
        int[] b = t.codePoints().toArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    private static void expect(boolean expected, boolean actual) {
        if (expected != actual) throw new AssertionError("expected " + expected);
    }

    private static String randomString(Random random, int[] alphabet, int len) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < len; i++) out.appendCodePoint(alphabet[random.nextInt(alphabet.length)]);
        return out.toString();
    }

    private static String shuffled(Random random, String text) {
        int[] a = text.codePoints().toArray();
        for (int i = a.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int v = a[i];
            a[i] = a[j];
            a[j] = v;
        }
        return new String(a, 0, a.length);
    }

    public static void main(String[] args) {
        expect(true, lowercase("anagram", "nagaram"));
        expect(false, lowercase("aab", "abb"));
        expect(false, lowercase("ab", "a"));
        expect(true, codePoints("😀a", "a😀"));
        expect(true, lowercase("", ""));
        expect(false, codePoints("\u00e9", "e\u0301"));
        String x = "\uD800\uDC00\uD801\uDC01";
        String y = "\uD800\uDC01\uD801\uDC00";
        char[] xa = x.toCharArray();
        char[] ya = y.toCharArray();
        Arrays.sort(xa);
        Arrays.sort(ya);
        expect(true, Arrays.equals(xa, ya));
        expect(false, codePoints(x, y));
        expect(true, codePoints("\uD800a", "a\uD800"));
        String longA = "a".repeat(49_999) + "b";
        expect(true, lowercase(longA, "b" + "a".repeat(49_999)));
        expect(false, lowercase(longA, "a".repeat(50_000)));

        Random random = new Random(0xA6A4L);
        int[] lower = {'a', 'b', 'c', 'd'};
        int[] unicode = {'a', 'A', 0x00e9, 0x0301, 0x1F600, 0x10000, 0x10401};
        for (int i = 0; i < 10_000; i++) {
            for (int[] alphabet : new int[][]{lower, unicode}) {
                int len = random.nextInt(32);
                String a = randomString(random, alphabet, len);
                String b = switch (i % 3) {
                    case 0 -> shuffled(random, a);
                    case 1 -> randomString(random, alphabet, len);
                    default -> randomString(random, alphabet, random.nextInt(32));
                };
                boolean expected = oracle(a, b);
                expect(expected, codePoints(a, b));
                if (alphabet == lower) expect(expected, lowercase(a, b));
            }
        }
        System.out.println("Passed 20,000 seeded sorted-code-point comparisons and named/boundary checks.");
    }
}
