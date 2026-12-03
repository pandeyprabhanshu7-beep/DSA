import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** Executable contracts and independent oracles for G-31 optimized Word Ladder II. */
public final class GraphWordLadderOptimizedContracts {
    /** BFS stores each word once, records every shortest parent, then backtracks the DAG. */
    static List<List<String>> findLadders(String beginWord, String endWord,
                                          List<String> wordList) {
        validate(beginWord, endWord, wordList);
        List<List<String>> answers = new ArrayList<>();
        if (beginWord.equals(endWord)) {
            answers.add(List.of(beginWord));
            return answers;
        }

        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) return answers;

        Map<String, Integer> distance = new HashMap<>();
        Map<String, List<String>> parents = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        distance.put(beginWord, 0);
        queue.addLast(beginWord);
        int targetDistance = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {
            String word = queue.removeFirst();
            int currentDistance = distance.get(word);
            if (currentDistance >= targetDistance) break;
            int nextDistance = currentDistance + 1;

            char[] letters = word.toCharArray();
            for (int position = 0; position < letters.length; position++) {
                char original = letters[position];
                for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                    if (replacement == original) continue;
                    letters[position] = replacement;
                    String next = new String(letters);
                    if (!dictionary.contains(next)) continue;

                    Integer knownDistance = distance.get(next);
                    if (knownDistance == null) {
                        distance.put(next, nextDistance);
                        parents.computeIfAbsent(next, ignored -> new ArrayList<>()).add(word);
                        queue.addLast(next);
                        if (next.equals(endWord)) targetDistance = nextDistance;
                    } else if (knownDistance == nextDistance) {
                        parents.computeIfAbsent(next, ignored -> new ArrayList<>()).add(word);
                    }
                }
                letters[position] = original;
            }
        }

        if (targetDistance != Integer.MAX_VALUE) {
            Deque<String> reversedPath = new ArrayDeque<>();
            backtrack(endWord, beginWord, parents, reversedPath, answers);
        }
        return answers;
    }

    private static void backtrack(String word, String beginWord,
                                  Map<String, List<String>> parents,
                                  Deque<String> reversedPath,
                                  List<List<String>> answers) {
        reversedPath.addFirst(word);
        if (word.equals(beginWord)) {
            answers.add(List.copyOf(reversedPath));
        } else {
            for (String parent : parents.getOrDefault(word, List.of())) {
                backtrack(parent, beginWord, parents, reversedPath, answers);
            }
        }
        reversedPath.removeFirst();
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

    /** Independent oracle: materialize the small graph, BFS distances, then DFS forward. */
    private static List<List<String>> explicitGraphOracle(String beginWord, String endWord,
                                                           List<String> wordList) {
        List<List<String>> answers = new ArrayList<>();
        if (beginWord.equals(endWord)) {
            answers.add(List.of(beginWord));
            return answers;
        }
        Set<String> unique = new HashSet<>(wordList);
        if (!unique.contains(endWord)) return answers;
        unique.add(beginWord);
        List<String> vertices = new ArrayList<>(unique);
        Collections.sort(vertices);
        int source = vertices.indexOf(beginWord);
        int target = vertices.indexOf(endWord);
        List<List<Integer>> graph = new ArrayList<>(vertices.size());
        for (int index = 0; index < vertices.size(); index++) graph.add(new ArrayList<>());
        for (int left = 0; left < vertices.size(); left++) {
            for (int right = left + 1; right < vertices.size(); right++) {
                if (oneDifference(vertices.get(left), vertices.get(right))) {
                    graph.get(left).add(right);
                    graph.get(right).add(left);
                }
            }
        }

        int[] distance = new int[vertices.size()];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[source] = 0;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            for (int next : graph.get(vertex)) {
                if (distance[next] != -1) continue;
                distance[next] = distance[vertex] + 1;
                queue.addLast(next);
            }
        }
        if (distance[target] == -1) return answers;
        List<String> path = new ArrayList<>();
        path.add(beginWord);
        enumerateShortest(source, target, vertices, graph, distance, path, answers);
        return answers;
    }

    private static void enumerateShortest(int vertex, int target, List<String> vertices,
                                          List<List<Integer>> graph, int[] distance,
                                          List<String> path, List<List<String>> answers) {
        if (vertex == target) {
            answers.add(List.copyOf(path));
            return;
        }
        for (int next : graph.get(vertex)) {
            if (distance[next] != distance[vertex] + 1 || distance[next] > distance[target]) continue;
            path.add(vertices.get(next));
            enumerateShortest(next, target, vertices, graph, distance, path, answers);
            path.remove(path.size() - 1);
        }
    }

    private static boolean oneDifference(String left, String right) {
        int differences = 0;
        for (int index = 0; index < left.length(); index++) {
            if (left.charAt(index) != right.charAt(index) && ++differences > 1) return false;
        }
        return differences == 1;
    }

    private static Set<String> normalize(List<List<String>> paths) {
        Set<String> result = new HashSet<>();
        for (List<String> path : paths) {
            String key = String.join("\u0000", path);
            if (!result.add(key)) throw new AssertionError("duplicate output path " + path);
        }
        return result;
    }

    private static void assertCertificate(String beginWord, String endWord, List<String> words,
                                          List<List<String>> paths, String label) {
        Set<String> dictionary = new HashSet<>(words);
        int length = paths.isEmpty() ? -1 : paths.get(0).size();
        Set<String> uniquePaths = new HashSet<>();
        for (List<String> path : paths) {
            if (path.isEmpty() || !path.get(0).equals(beginWord)
                    || !path.get(path.size() - 1).equals(endWord) || path.size() != length) {
                throw new AssertionError(label + " endpoint/length certificate");
            }
            if (!uniquePaths.add(String.join("\u0000", path))) {
                throw new AssertionError(label + " duplicate path");
            }
            if (new HashSet<>(path).size() != path.size()) {
                throw new AssertionError(label + " repeated word in shortest path");
            }
            for (int index = 1; index < path.size(); index++) {
                if (!dictionary.contains(path.get(index))
                        || !oneDifference(path.get(index - 1), path.get(index))) {
                    throw new AssertionError(label + " illegal transformation");
                }
            }
        }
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
        char[] letters = word.toCharArray();
        for (int index = 0; index < letters.length; index++) {
            letters[index] = permutation[letters[index] - 'a'];
        }
        return new String(letters);
    }

    private static List<String> relabelWords(List<String> words, char[] permutation) {
        List<String> result = new ArrayList<>(words.size());
        for (String word : words) result.add(relabel(word, permutation));
        return result;
    }

    private static List<List<String>> relabelPaths(List<List<String>> paths, char[] permutation) {
        List<List<String>> result = new ArrayList<>(paths.size());
        for (List<String> path : paths) result.add(relabelWords(path, permutation));
        return result;
    }

    private static void assertPaths(List<List<String>> expected, String beginWord, String endWord,
                                    List<String> words, String label) {
        List<List<String>> actual = findLadders(beginWord, endWord, words);
        if (!normalize(expected).equals(normalize(actual))) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
        assertCertificate(beginWord, endWord, words, actual, label);
    }

    private static void expectFailure(String beginWord, String endWord, List<String> words,
                                      String label) {
        try {
            findLadders(beginWord, endWord, words);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertPaths(List.of(
                        List.of("hit", "hot", "dot", "dog", "cog"),
                        List.of("hit", "hot", "lot", "log", "cog")),
                "hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"),
                "classic sample"); groups++;
        assertPaths(List.of(
                        List.of("aaa", "aab", "abb", "bbb"),
                        List.of("aaa", "aba", "abb", "bbb"),
                        List.of("aaa", "aba", "bba", "bbb")),
                "aaa", "bbb", List.of("aab", "abb", "bbb", "aba", "bba"),
                "branch and merge"); groups++;
        assertPaths(List.of(), "hit", "cog", List.of("hot", "dot", "dog", "lot", "log"),
                "missing target"); groups++;
        assertPaths(List.of(List.of("same")), "same", "same", List.of(),
                "equal endpoints extension"); groups++;
        assertPaths(List.of(List.of("a", "z")), "a", "z", List.of("z"),
                "direct one-letter ladder"); groups++;
        assertPaths(List.of(
                        List.of("hit", "hot", "dot", "dog", "cog"),
                        List.of("hit", "hot", "lot", "log", "cog")),
                "hit", "cog", List.of("hot", "hot", "dot", "dog", "lot", "log", "cog", "cog"),
                "duplicates accepted"); groups++;
        assertPaths(List.of(List.of("hit", "hot", "cot", "cog")),
                "hit", "cog", List.of("hit", "hot", "cot", "cog"),
                "begin in dictionary"); groups++;
        assertPaths(List.of(), "aaa", "bbb", List.of("aac", "acc", "ccc", "bbb"),
                "disconnected target"); groups++;
        assertPaths(List.of(
                        List.of("red", "ted", "tad", "tax"),
                        List.of("red", "ted", "tex", "tax"),
                        List.of("red", "rex", "tex", "tax")),
                "red", "tax", List.of("ted", "tex", "red", "tax", "tad", "den", "rex", "pee"),
                "three merging routes"); groups++;
        List<String> large = new ArrayList<>();
        for (int index = 0; index < 50_000; index++) large.add(index % 2 == 0 ? "hot" : "dot");
        large.addAll(List.of("dog", "lot", "log", "cog"));
        assertPaths(List.of(
                        List.of("hit", "hot", "dot", "dog", "cog"),
                        List.of("hit", "hot", "lot", "log", "cog")),
                "hit", "cog", large, "large duplicate dictionary"); groups++;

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
        Random random = new Random(0xBEEF31L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int length = 1 + random.nextInt(3);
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

            List<List<String>> actual = findLadders(beginWord, endWord, words);
            List<List<String>> oracle = explicitGraphOracle(beginWord, endWord, words);
            if (!normalize(actual).equals(normalize(oracle))) {
                throw new AssertionError("explicit graph trial=" + trial);
            }
            checks++;
            assertCertificate(beginWord, endWord, words, actual, "trial=" + trial);
            checks++;
            if (!words.equals(before)) throw new AssertionError("input mutation trial=" + trial);
            checks++;

            char[] permutation = alphabetPermutation(random);
            List<List<String>> relabeled = findLadders(relabel(beginWord, permutation),
                    relabel(endWord, permutation), relabelWords(words, permutation));
            if (!normalize(relabeled).equals(normalize(relabelPaths(actual, permutation)))) {
                throw new AssertionError("alphabet relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphWordLadderOptimizedContracts groups=20 trials=20000 checks=" + checks);
    }
}
