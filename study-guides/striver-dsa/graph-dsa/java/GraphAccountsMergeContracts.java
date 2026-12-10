import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** Executable contract and independent graph-oracle checks for G-50 Accounts Merge. */
public final class GraphAccountsMergeContracts {
    private GraphAccountsMergeContracts() {}

    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        validate(accounts);
        Dsu dsu = new Dsu(accounts.size());
        Map<String, Integer> firstOwner = new HashMap<>();
        for (int account = 0; account < accounts.size(); account++) {
            List<String> row = accounts.get(account);
            for (int column = 1; column < row.size(); column++) {
                String email = row.get(column);
                Integer owner = firstOwner.putIfAbsent(email, account);
                if (owner != null) {
                    dsu.union(account, owner);
                }
            }
        }

        Map<Integer, List<String>> emailsByRoot = new HashMap<>();
        for (Map.Entry<String, Integer> entry : firstOwner.entrySet()) {
            int root = dsu.find(entry.getValue());
            emailsByRoot.computeIfAbsent(root, ignored -> new ArrayList<>()).add(entry.getKey());
        }

        List<List<String>> answer = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : emailsByRoot.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);
            List<String> merged = new ArrayList<>(emails.size() + 1);
            merged.add(accounts.get(entry.getKey()).get(0));
            merged.addAll(emails);
            answer.add(merged);
        }
        return answer;
    }

    private static void validate(List<List<String>> accounts) {
        if (accounts == null || accounts.isEmpty() || accounts.size() > 1000) {
            throw new IllegalArgumentException("account count must be inside 1..1000");
        }
        Map<String, String> nameByEmail = new HashMap<>();
        for (List<String> row : accounts) {
            if (row == null || row.size() < 2 || row.size() > 10) {
                throw new IllegalArgumentException("each row must contain a name and 1..9 emails");
            }
            String name = row.get(0);
            if (name == null || name.isEmpty() || name.length() > 30 || !name.matches("[A-Za-z]+")) {
                throw new IllegalArgumentException("invalid name");
            }
            Set<String> insideRow = new HashSet<>();
            for (int column = 1; column < row.size(); column++) {
                String email = row.get(column);
                if (email == null || email.isEmpty() || email.length() > 30
                        || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                    throw new IllegalArgumentException("invalid email");
                }
                if (!insideRow.add(email)) {
                    throw new IllegalArgumentException("duplicate email inside one account row");
                }
                String previousName = nameByEmail.putIfAbsent(email, name);
                if (previousName != null && !previousName.equals(name)) {
                    throw new IllegalArgumentException("shared email must have one name");
                }
            }
        }
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        private Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int node = 0; node < count; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        private int find(int node) {
            int root = node;
            while (root != parent[root]) root = parent[root];
            while (node != root) {
                int next = parent[node];
                parent[node] = root;
                node = next;
            }
            return root;
        }

        private void union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) return;
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
        }
    }

    /** Independent oracle: materializes the account graph and enumerates components with BFS. */
    private static List<List<String>> graphOracle(List<List<String>> accounts) {
        int count = accounts.size();
        List<Set<Integer>> graph = new ArrayList<>();
        for (int account = 0; account < count; account++) graph.add(new HashSet<>());
        Map<String, List<Integer>> rowsByEmail = new HashMap<>();
        for (int account = 0; account < count; account++) {
            for (int column = 1; column < accounts.get(account).size(); column++) {
                rowsByEmail.computeIfAbsent(accounts.get(account).get(column), ignored -> new ArrayList<>())
                        .add(account);
            }
        }
        for (List<Integer> rows : rowsByEmail.values()) {
            int first = rows.get(0);
            for (int index = 1; index < rows.size(); index++) {
                graph.get(first).add(rows.get(index));
                graph.get(rows.get(index)).add(first);
            }
        }

        boolean[] seen = new boolean[count];
        List<List<String>> answer = new ArrayList<>();
        for (int start = 0; start < count; start++) {
            if (seen[start]) continue;
            Set<String> emails = new HashSet<>();
            Deque<Integer> queue = new ArrayDeque<>();
            seen[start] = true;
            queue.add(start);
            while (!queue.isEmpty()) {
                int account = queue.removeFirst();
                emails.addAll(accounts.get(account).subList(1, accounts.get(account).size()));
                for (int neighbor : graph.get(account)) {
                    if (!seen[neighbor]) {
                        seen[neighbor] = true;
                        queue.addLast(neighbor);
                    }
                }
            }
            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(start).get(0));
            List<String> sortedEmails = new ArrayList<>(emails);
            Collections.sort(sortedEmails);
            merged.addAll(sortedEmails);
            answer.add(merged);
        }
        return answer;
    }

    private static List<List<String>> normalized(List<List<String>> result) {
        List<List<String>> copy = deepCopy(result);
        copy.sort(Comparator.comparing((List<String> row) -> row.get(0))
                .thenComparing(row -> row.size() > 1 ? row.get(1) : "")
                .thenComparing(Object::toString));
        return copy;
    }

    private static List<List<String>> deepCopy(List<List<String>> source) {
        if (source == null) return null;
        List<List<String>> copy = new ArrayList<>();
        for (List<String> row : source) copy.add(row == null ? null : new ArrayList<>(row));
        return copy;
    }

    private static List<String> row(String... values) {
        List<String> row = new ArrayList<>();
        Collections.addAll(row, values);
        return row;
    }

    @SafeVarargs
    private static List<List<String>> accounts(List<String>... rows) {
        List<List<String>> result = new ArrayList<>();
        Collections.addAll(result, rows);
        return result;
    }

    private static void expectMerged(String label, List<List<String>> input, List<List<String>> expected) {
        List<List<String>> snapshot = deepCopy(input);
        List<List<String>> actual = accountsMerge(input);
        if (!normalized(expected).equals(normalized(actual))) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
        if (!snapshot.equals(input)) throw new AssertionError(label + ": input was mutated");
    }

    private static void expectThrows(String label, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(label + ": expected IllegalArgumentException");
    }

    private static void deterministicChecks() {
        int groups = 0;
        expectMerged("official", accounts(
                row("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                row("John", "johnsmith@mail.com", "john00@mail.com"),
                row("Mary", "mary@mail.com"), row("John", "johnnybravo@mail.com")), accounts(
                row("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                row("Mary", "mary@mail.com"), row("John", "johnnybravo@mail.com"))); groups++;
        expectMerged("transitive bridge", accounts(row("Ana", "a@x.com", "bridge@x.com"),
                row("Ana", "bridge@x.com", "c@x.com"), row("Ana", "c@x.com", "d@x.com")),
                accounts(row("Ana", "a@x.com", "bridge@x.com", "c@x.com", "d@x.com"))); groups++;
        expectMerged("same name separate", accounts(row("Sam", "left@x.com"), row("Sam", "right@x.com")),
                accounts(row("Sam", "left@x.com"), row("Sam", "right@x.com"))); groups++;
        expectMerged("sort singleton", accounts(row("Zoe", "z@x.com", "a@x.com", "m@x.com")),
                accounts(row("Zoe", "a@x.com", "m@x.com", "z@x.com"))); groups++;
        expectMerged("reverse bridge", accounts(row("Bea", "c@x.com"), row("Bea", "b@x.com", "c@x.com"),
                row("Bea", "a@x.com", "b@x.com")), accounts(row("Bea", "a@x.com", "b@x.com", "c@x.com"))); groups++;
        expectMerged("disjoint names", accounts(row("A", "a@x.com"), row("B", "b@x.com")),
                accounts(row("A", "a@x.com"), row("B", "b@x.com"))); groups++;
        expectMerged("shared appears thrice", accounts(row("Kai", "x@x.com"), row("Kai", "x@x.com", "y@x.com"),
                row("Kai", "x@x.com", "z@x.com")), accounts(row("Kai", "x@x.com", "y@x.com", "z@x.com"))); groups++;
        expectMerged("case-sensitive emails", accounts(row("Li", "A@x.com"), row("Li", "a@x.com")),
                accounts(row("Li", "A@x.com"), row("Li", "a@x.com"))); groups++;
        expectMerged("one email", accounts(row("Q", "q@x.com")), accounts(row("Q", "q@x.com"))); groups++;

        expectThrows("null", () -> accountsMerge(null)); groups++;
        expectThrows("empty", () -> accountsMerge(new ArrayList<>())); groups++;
        expectThrows("null row", () -> accountsMerge(accounts((List<String>) null))); groups++;
        expectThrows("name only", () -> accountsMerge(accounts(row("A")))); groups++;
        expectThrows("bad name", () -> accountsMerge(accounts(row("A1", "a@x.com")))); groups++;
        expectThrows("bad email", () -> accountsMerge(accounts(row("A", "not-email")))); groups++;
        expectThrows("duplicate inside row", () -> accountsMerge(accounts(row("A", "a@x.com", "a@x.com")))); groups++;
        expectThrows("conflicting names", () -> accountsMerge(accounts(row("A", "x@x.com"), row("B", "x@x.com")))); groups++;
        expectThrows("too many columns", () -> accountsMerge(accounts(row("A", "a0@x.com", "a1@x.com", "a2@x.com",
                "a3@x.com", "a4@x.com", "a5@x.com", "a6@x.com", "a7@x.com", "a8@x.com", "a9@x.com")))); groups++;

        List<List<String>> boundary = new ArrayList<>();
        for (int index = 0; index < 1000; index++) boundary.add(row("A", "e" + index + "@x.com"));
        if (accountsMerge(boundary).size() != 1000) throw new AssertionError("1000-row boundary");
        groups++;
        List<List<String>> chain = new ArrayList<>();
        for (int index = 0; index < 999; index++) {
            chain.add(row("A", "e" + index + "@x.com", "e" + (index + 1) + "@x.com"));
        }
        if (accountsMerge(chain).size() != 1) throw new AssertionError("999-row chain boundary");
        groups++;
        if (groups != 20) throw new AssertionError("expected 20 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static List<List<String>> randomAccounts(Random random) {
        List<List<String>> result = new ArrayList<>();
        int people = 1 + random.nextInt(6);
        for (int person = 0; person < people; person++) {
            String name = "P".replace("P", "Person") + (char) ('A' + person);
            int rows = 1 + random.nextInt(4);
            String bridge = "p" + person + "bridge@x.com";
            for (int account = 0; account < rows; account++) {
                List<String> row = new ArrayList<>();
                row.add(name);
                if (rows > 1) row.add(bridge);
                row.add("p" + person + "a" + account + "@x.com");
                if (random.nextBoolean()) row.add("p" + person + "b" + account + "@x.com");
                Collections.shuffle(row.subList(1, row.size()), random);
                result.add(row);
            }
        }
        Collections.shuffle(result, random);
        return result;
    }

    private static List<List<String>> reordered(List<List<String>> input, Random random, boolean reorderRows) {
        List<List<String>> copy = deepCopy(input);
        for (List<String> row : copy) Collections.shuffle(row.subList(1, row.size()), random);
        if (reorderRows) Collections.shuffle(copy, random);
        return copy;
    }

    private static void randomizedChecks() {
        Random random = new Random(0xACCE551L);
        int datasets = 20_000;
        int assertions = 0;
        for (int dataset = 0; dataset < datasets; dataset++) {
            List<List<String>> input = randomAccounts(random);
            List<List<String>> snapshot = deepCopy(input);
            List<List<String>> actual = normalized(accountsMerge(input));
            if (!actual.equals(normalized(graphOracle(input)))) throw new AssertionError("oracle parity " + dataset);
            assertions++;
            if (!snapshot.equals(input)) throw new AssertionError("nonmutation " + dataset);
            assertions++;
            if (!actual.equals(normalized(accountsMerge(reordered(input, random, true))))) {
                throw new AssertionError("account-order invariance " + dataset);
            }
            assertions++;
            if (!actual.equals(normalized(accountsMerge(reordered(input, random, false))))) {
                throw new AssertionError("email-order invariance " + dataset);
            }
            assertions++;
        }
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
