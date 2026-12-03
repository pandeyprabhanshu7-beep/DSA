import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Executable contracts and independent oracles for G-29 Word Ladder I. */
public final class GraphWordLadderContracts {
    private record Step(String word, int length) {}

    /** Returns the number of words in a shortest ladder, or 0 when none exists. */
    static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        validate(beginWord, endWord, wordList);
        if (beginWord.equals(endWord)) return 1; // repository extension beyond common judges

        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(endWord)) return 0;
        unused.remove(beginWord);

        Deque<Step> queue = new ArrayDeque<>();
        queue.addLast(new Step(beginWord, 1));
        while (!queue.isEmpty()) {
            Step current = queue.removeFirst();
            char[] letters = current.word().toCharArray();
            for (int position = 0; position < letters.length; position++) {
                char original = letters[position];
                for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                    if (replacement == original) continue;
                    letters[position] = replacement;
                    String next = new String(letters);
                    if (!unused.remove(next)) continue;
                    int nextLength = current.length() + 1;
                    if (next.equals(endWord)) return nextLength;
                    queue.addLast(new Step(next, nextLength));
                }
                letters[position] = original;
            }
        }
        return 0;
    }

    private static void validate(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) {
            throw new IllegalArgumentException("words and list must be non-null");
        }
        if (beginWord.isEmpty() || beginWord.length() != endWord.length()
                || !lowercaseAscii(beginWord) || !lowercaseAscii(endWord)) {
            throw new IllegalArgumentException("endpoints must be equal-length lowercase words");
        }
        for (String word : wordList) {
            if (word == null || word.length() != beginWord.length() || !lowercaseAscii(word)) {
                throw new IllegalArgumentException("dictionary words must match the endpoint contract");
            }
        }
    }

    private static boolean lowercaseAscii(String word) {
        for (int index = 0; index < word.length(); index++) {
            char character = word.charAt(index);
            if (character < 'a' || character > 'z') return false;
        }
        return true;
    }

    /** Independent oracle: materialize the small dictionary graph, then BFS its edges. */
    private static int explicitGraphOracle(String beginWord, String endWord, List<String> words) {
        if (beginWord.equals(endWord)) return 1;
        Set<String> unique = new HashSet<>(words);
        if (!unique.contains(endWord)) return 0;
        unique.add(beginWord);
        List<String> vertices = new ArrayList<>(unique);
        int source = vertices.indexOf(beginWord);
        int target = vertices.indexOf(endWord);
        int[] distance = new int[vertices.size()];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[source] = 1;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int from = queue.removeFirst();
            for (int to = 0; to < vertices.size(); to++) {
                if (distance[to] != -1 || !oneDifference(vertices.get(from), vertices.get(to))) continue;
                distance[to] = distance[from] + 1;
                if (to == target) return distance[to];
                queue.addLast(to);
            }
        }
        return 0;
    }

    /** Second oracle: enumerate all simple paths in the tiny explicit graph. */
    private static int exhaustivePathOracle(String beginWord, String endWord, List<String> words) {
        if (beginWord.equals(endWord)) return 1;
        Set<String> unique = new HashSet<>(words);
        if (!unique.contains(endWord)) return 0;
        unique.add(beginWord);
        List<String> vertices = new ArrayList<>(unique);
        boolean[] used = new boolean[vertices.size()];
        int shortest = dfsShortest(vertices, vertices.indexOf(beginWord), vertices.indexOf(endWord),
                used, 1, Integer.MAX_VALUE);
        return shortest == Integer.MAX_VALUE ? 0 : shortest;
    }

    private static int dfsShortest(List<String> vertices, int current, int target, boolean[] used,
                                   int length, int best) {
        if (current == target) return length;
        if (length >= best) return best;
        used[current] = true;
        for (int next = 0; next < vertices.size(); next++) {
            if (!used[next] && oneDifference(vertices.get(current), vertices.get(next))) {
                best = Math.min(best, dfsShortest(vertices, next, target, used, length + 1, best));
            }
        }
        used[current] = false;
        return best;
    }

    private static boolean oneDifference(String left, String right) {
        int differences = 0;
        for (int index = 0; index < left.length(); index++) {
            if (left.charAt(index) != right.charAt(index) && ++differences > 1) return false;
        }
        return differences == 1;
    }

    private static String randomWord(int length, int alphabet, Random random) {
        char[] letters = new char[length];
        for (int index = 0; index < length; index++) {
            letters[index] = (char) ('a' + random.nextInt(alphabet));
        }
        return new String(letters);
    }

    private static char[] alphabetPermutation(Random random) {
        char[] permutation = new char[26];
        for (int index = 0; index < permutation.length; index++) permutation[index] = (char) ('a' + index);
        for (int index = permutation.length - 1; index > 0; index--) {
            int swap = random.nextInt(index + 1);
            char temporary = permutation[index];
            permutation[index] = permutation[swap];
            permutation[swap] = temporary;
        }
        return permutation;
    }

    private static String relabel(String word, char[] permutation) {
        char[] result = word.toCharArray();
        for (int index = 0; index < result.length; index++) {
            result[index] = permutation[result[index] - 'a'];
        }
        return new String(result);
    }

    private static List<String> relabel(List<String> words, char[] permutation) {
        List<String> result = new ArrayList<>(words.size());
        for (String word : words) result.add(relabel(word, permutation));
        return result;
    }

    private static void assertLength(int expected, String beginWord, String endWord,
                                     List<String> words, String label) {
        int actual = ladderLength(beginWord, endWord, words);
        if (actual != expected) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(String beginWord, String endWord, List<String> words,
                                      String label) {
        try {
            ladderLength(beginWord, endWord, words);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertLength(5, "hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"),
                "classic sample"); groups++;
        assertLength(0, "hit", "cog", List.of("hot", "dot", "dog", "lot", "log"),
                "missing target"); groups++;
        assertLength(1, "same", "same", List.of(), "equal endpoints extension"); groups++;
        assertLength(4, "red", "tax", List.of("ted", "tex", "red", "tax", "tad", "den", "rex", "pee"),
                "two shortest routes"); groups++;
        assertLength(2, "a", "z", List.of("z"), "direct one-letter ladder"); groups++;
        assertLength(5, "hit", "cog", List.of("hot", "hot", "dot", "dog", "lot", "log", "cog", "cog"),
                "duplicates accepted"); groups++;
        assertLength(4, "aaa", "bbb", List.of("aab", "abb", "bbb", "ccc"),
                "reachable target"); groups++;
        assertLength(0, "aaa", "bbb", List.of("aac", "acc", "ccc", "bbb"),
                "disconnected target"); groups++;
        assertLength(4, "hit", "cog", List.of("hit", "hot", "cot", "cog"),
                "begin word in dictionary"); groups++;
        List<String> large = new ArrayList<>();
        for (int index = 0; index < 50_000; index++) large.add(index % 2 == 0 ? "hot" : "dot");
        large.addAll(List.of("dog", "cog"));
        assertLength(5, "hit", "cog", large, "large duplicate dictionary"); groups++;

        expectFailure(null, "a", List.of("a"), "null begin"); groups++;
        expectFailure("a", null, List.of("a"), "null end"); groups++;
        expectFailure("a", "b", null, "null list"); groups++;
        expectFailure("", "", List.of(), "empty endpoints"); groups++;
        expectFailure("ab", "a", List.of("ab"), "endpoint length mismatch"); groups++;
        expectFailure("ab", "ac", Arrays.asList("ac", null), "null dictionary word"); groups++;
        expectFailure("ab", "ac", List.of("a"), "dictionary length mismatch"); groups++;
        expectFailure("Ab", "ac", List.of("ac"), "uppercase begin"); groups++;
        expectFailure("ab", "a1", List.of("a1"), "nonletter endpoint"); groups++;
        expectFailure("ab", "ac", List.of("a-"), "nonletter dictionary word"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xBEEF29L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int length = 1 + random.nextInt(4);
            String beginWord = randomWord(length, 3, random);
            String endWord = randomWord(length, 3, random);
            List<String> words = new ArrayList<>();
            int count = random.nextInt(9);
            for (int index = 0; index < count; index++) {
                String word = randomWord(length, 3, random);
                words.add(word);
                if (random.nextInt(5) == 0) words.add(word);
            }
            if (random.nextBoolean()) words.add(endWord);
            List<String> before = new ArrayList<>(words);

            int actual = ladderLength(beginWord, endWord, words);
            if (actual != explicitGraphOracle(beginWord, endWord, words)) {
                throw new AssertionError("explicit graph trial=" + trial);
            }
            checks++;
            if (actual != exhaustivePathOracle(beginWord, endWord, words)) {
                throw new AssertionError("exhaustive paths trial=" + trial);
            }
            checks++;
            if (!words.equals(before)) throw new AssertionError("input mutation trial=" + trial);
            checks++;

            char[] permutation = alphabetPermutation(random);
            int relabeled = ladderLength(relabel(beginWord, permutation), relabel(endWord, permutation),
                    relabel(words, permutation));
            if (actual != relabeled) throw new AssertionError("alphabet relabel trial=" + trial);
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphWordLadderContracts groups=20 trials=20000 checks=" + checks);
    }
}
