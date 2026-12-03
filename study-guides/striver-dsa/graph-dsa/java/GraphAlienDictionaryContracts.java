import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;

/** Executable contracts and an exhaustive independent oracle for G-26. */
public final class GraphAlienDictionaryContracts {
    /** Returns the lexicographically smallest valid order, or empty when impossible. */
    static String alienOrder(String[] words, int alphabetSize) {
        validate(words, alphabetSize);
        List<Set<Integer>> graph = new ArrayList<>(alphabetSize);
        for (int symbol = 0; symbol < alphabetSize; symbol++) graph.add(new HashSet<>());

        int[] indegree = new int[alphabetSize];
        for (int pair = 0; pair + 1 < words.length; pair++) {
            String left = words[pair];
            String right = words[pair + 1];
            int limit = Math.min(left.length(), right.length());
            int index = 0;
            while (index < limit && left.charAt(index) == right.charAt(index)) index++;
            if (index == limit) {
                if (left.length() > right.length()) return "";
                continue;
            }
            int from = left.charAt(index) - 'a';
            int to = right.charAt(index) - 'a';
            if (graph.get(from).add(to)) indegree[to]++;
        }

        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int symbol = 0; symbol < alphabetSize; symbol++) {
            if (indegree[symbol] == 0) ready.add(symbol);
        }
        StringBuilder order = new StringBuilder(alphabetSize);
        while (!ready.isEmpty()) {
            int symbol = ready.remove();
            order.append((char) ('a' + symbol));
            for (int next : graph.get(symbol)) {
                if (--indegree[next] == 0) ready.add(next);
            }
        }
        return order.length() == alphabetSize ? order.toString() : "";
    }

    private static void validate(String[] words, int alphabetSize) {
        if (words == null) throw new IllegalArgumentException("words must be non-null");
        if (alphabetSize < 0 || alphabetSize > 26) {
            throw new IllegalArgumentException("alphabetSize must be in 0..26");
        }
        for (String word : words) {
            if (word == null) throw new IllegalArgumentException("words must be non-null");
            for (int index = 0; index < word.length(); index++) {
                int symbol = word.charAt(index) - 'a';
                if (symbol < 0 || symbol >= alphabetSize) {
                    throw new IllegalArgumentException("symbol outside declared alphabet");
                }
            }
        }
    }

    /** Independent oracle: enumerate permutations in lexical order and test the dictionary. */
    private static String exhaustiveOracle(String[] words, int alphabetSize) {
        char[] permutation = new char[alphabetSize];
        boolean[] used = new boolean[alphabetSize];
        return firstValid(words, permutation, used, 0);
    }

    private static String firstValid(String[] words, char[] permutation, boolean[] used, int depth) {
        if (depth == permutation.length) {
            return isSorted(words, new String(permutation)) ? new String(permutation) : null;
        }
        for (int symbol = 0; symbol < permutation.length; symbol++) {
            if (used[symbol]) continue;
            used[symbol] = true;
            permutation[depth] = (char) ('a' + symbol);
            String answer = firstValid(words, permutation, used, depth + 1);
            used[symbol] = false;
            if (answer != null) return answer;
        }
        return depth == 0 ? "" : null;
    }

    private static boolean isSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int index = 0; index < order.length(); index++) rank[order.charAt(index) - 'a'] = index;
        for (int pair = 0; pair + 1 < words.length; pair++) {
            String left = words[pair];
            String right = words[pair + 1];
            int limit = Math.min(left.length(), right.length());
            int index = 0;
            while (index < limit && left.charAt(index) == right.charAt(index)) index++;
            if (index == limit) {
                if (left.length() > right.length()) return false;
            } else if (rank[left.charAt(index) - 'a'] > rank[right.charAt(index) - 'a']) {
                return false;
            }
        }
        return true;
    }

    private static String[] randomWords(Random random, int alphabetSize) {
        int count = random.nextInt(8);
        String[] words = new String[count];
        for (int word = 0; word < count; word++) {
            int length = alphabetSize == 0 ? 0 : random.nextInt(5);
            StringBuilder value = new StringBuilder(length);
            for (int index = 0; index < length; index++) {
                value.append((char) ('a' + random.nextInt(alphabetSize)));
            }
            words[word] = value.toString();
        }
        return words;
    }

    private static String[] duplicateAt(String[] words, int index) {
        if (words.length == 0) return Arrays.copyOf(words, words.length);
        String[] duplicated = new String[words.length + 1];
        System.arraycopy(words, 0, duplicated, 0, index + 1);
        duplicated[index + 1] = words[index];
        System.arraycopy(words, index + 1, duplicated, index + 2, words.length - index - 1);
        return duplicated;
    }

    private static void assertOrder(String expected, String[] words, int alphabetSize, String label) {
        String actual = alienOrder(words, alphabetSize);
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(String[] words, int alphabetSize, String label) {
        try {
            alienOrder(words, alphabetSize);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertOrder("", new String[0], 0, "empty zero alphabet"); groups++;
        assertOrder("abc", new String[0], 3, "empty dictionary"); groups++;
        assertOrder("abc", new String[]{"cb"}, 3, "single word"); groups++;
        assertOrder("bdac", new String[]{"baa", "abcd", "abca", "cab", "cad"}, 4,
                "official sample"); groups++;
        assertOrder("", new String[]{"abc", "ab"}, 3, "invalid prefix"); groups++;
        assertOrder("", new String[]{"ab", "bc", "ca", "aa"}, 3, "cycle"); groups++;
        assertOrder("abcd", new String[]{"aa", "ab"}, 4, "isolated symbols"); groups++;
        assertOrder("ab", new String[]{"aa", "ab", "ba", "bb"}, 2, "duplicate edge"); groups++;
        assertOrder("ab", new String[]{"ab", "ab"}, 2, "repeated word"); groups++;
        assertOrder("a", new String[]{"", "a"}, 1, "empty prefix first"); groups++;
        assertOrder("", new String[]{"a", ""}, 1, "empty prefix second"); groups++;
        assertOrder("cab", new String[]{"c", "a", "b"}, 3, "forced chain"); groups++;
        assertOrder("abc", new String[]{"a", "ab", "abc"}, 3, "nested valid prefixes"); groups++;
        assertOrder("zyxwvutsrqponmlkjihgfedcba",
                new String[]{"z", "y", "x", "w", "v", "u", "t", "s", "r", "q", "p",
                        "o", "n", "m", "l", "k", "j", "i", "h", "g", "f", "e", "d", "c", "b", "a"},
                26, "full descending chain"); groups++;

        String[] stress = new String[50_000];
        Arrays.fill(stress, "a");
        assertOrder("a", stress, 1, "duplicate stress"); groups++;
        expectFailure(null, 1, "null array"); groups++;
        expectFailure(new String[]{"a"}, -1, "negative alphabet"); groups++;
        expectFailure(new String[]{"a"}, 27, "alphabet too large"); groups++;
        expectFailure(new String[]{null}, 1, "null word"); groups++;
        expectFailure(new String[]{"b"}, 1, "symbol outside alphabet"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xA11E26L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int alphabetSize = random.nextInt(7);
            String[] words = randomWords(random, alphabetSize);
            String[] before = Arrays.copyOf(words, words.length);
            String expected = exhaustiveOracle(words, alphabetSize);
            String actual = alienOrder(words, alphabetSize);
            if (!expected.equals(actual)) throw new AssertionError("oracle trial=" + trial);
            checks++;
            if ((!actual.isEmpty() || alphabetSize == 0)
                    && (actual.length() != alphabetSize || !isSorted(words, actual))) {
                throw new AssertionError("certificate trial=" + trial);
            }
            checks++;
            if (!Arrays.equals(words, before)) throw new AssertionError("mutation trial=" + trial);
            checks++;
            if (words.length > 0) {
                String[] duplicated = duplicateAt(words, random.nextInt(words.length));
                if (!actual.equals(alienOrder(duplicated, alphabetSize))) {
                    throw new AssertionError("duplicate trial=" + trial);
                }
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphAlienDictionaryContracts groups=20 trials=20000 checks=" + checks);
    }
}
