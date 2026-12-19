import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Iterative left-right-root traversal plus an independent recursive oracle. */
public final class IterativePostorderTwoStacks {
    static final class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    /**
     * Returns an immutable left-right-root value list. The input must be a
     * proper finite tree: no cycle and no shared node identity.
     */
    static List<Integer> postorderTwoStacks(Node root) {
        if (root == null) return List.of();

        Deque<Node> discover = new ArrayDeque<>();
        Deque<Node> reverse = new ArrayDeque<>();
        discover.push(root);

        while (!discover.isEmpty()) {
            Node node = discover.pop();
            reverse.push(node);
            if (node.left != null) discover.push(node.left);
            if (node.right != null) discover.push(node.right);
        }

        List<Integer> order = new ArrayList<>(reverse.size());
        while (!reverse.isEmpty()) order.add(reverse.pop().value);
        return List.copyOf(order);
    }

    /** Independent oracle with the recursive left-right-root specification. */
    private static List<Integer> recursiveOracle(Node root) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        return List.copyOf(order);
    }

    private static void collect(Node node, List<Integer> order) {
        if (node == null) return;
        collect(node.left, order);
        collect(node.right, order);
        order.add(node.value);
    }

    private static IdentityHashMap<Node, Node[]> snapshot(Node root) {
        IdentityHashMap<Node, Node[]> state = new IdentityHashMap<>();
        if (root == null) return state;
        Deque<Node> frontier = new ArrayDeque<>();
        frontier.push(root);
        while (!frontier.isEmpty()) {
            Node node = frontier.pop();
            if (state.put(node, new Node[] {node.left, node.right}) != null) {
                throw new IllegalArgumentException("input must be a proper tree");
            }
            if (node.right != null) frontier.push(node.right);
            if (node.left != null) frontier.push(node.left);
        }
        return state;
    }

    private static void assertUnchanged(Map<Node, Node[]> before) {
        for (Map.Entry<Node, Node[]> entry : before.entrySet()) {
            Node node = entry.getKey();
            Node[] children = entry.getValue();
            if (node.left != children[0] || node.right != children[1]) {
                throw new AssertionError("traversal mutated a child reference");
            }
        }
    }

    private static long checks;

    private static void check(String name, Node root, List<Integer> expected) {
        IdentityHashMap<Node, Node[]> before = snapshot(root);
        List<Integer> actual = postorderTwoStacks(root);
        checks++;
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
        checks++;
        if (!actual.equals(recursiveOracle(root))) {
            throw new AssertionError(name + ": two-stack/recursive-oracle disagreement");
        }
        checks++;
        if (actual.size() != before.size()) {
            throw new AssertionError(name + ": did not visit each identity exactly once");
        }
        assertUnchanged(before);
        checks++;
        try {
            actual.add(0);
            throw new AssertionError(name + ": result must be immutable");
        } catch (UnsupportedOperationException expectedFailure) {
            // expected
        }
    }

    private static Node randomTree(Random random, int size) {
        if (size == 0) return null;
        Node root = new Node(random.nextInt(21) - 10);
        List<Node> open = new ArrayList<>();
        open.add(root);
        for (int i = 1; i < size; i++) {
            Node child = new Node(random.nextInt(21) - 10);
            Node parent = open.get(random.nextInt(open.size()));
            if (parent.left == null && parent.right == null) {
                if (random.nextBoolean()) parent.left = child;
                else parent.right = child;
            } else if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
            }
            if (parent.left != null && parent.right != null) open.remove(parent);
            open.add(child);
        }
        return root;
    }

    public static void main(String[] args) {
        check("empty", null, List.of());
        check("singleton", new Node(7), List.of(7));

        Node three = new Node(1);
        three.left = new Node(2);
        three.right = new Node(3);
        check("three nodes", three, List.of(2, 3, 1));

        Node branched = new Node(8);
        branched.left = new Node(4);
        branched.right = new Node(10);
        branched.left.left = new Node(2);
        branched.left.right = new Node(6);
        branched.right.right = new Node(12);
        check("branched", branched, List.of(2, 6, 4, 12, 10, 8));

        Random random = new Random(0x2A11_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            Node root = randomTree(random, random.nextInt(81));
            IdentityHashMap<Node, Node[]> before = snapshot(root);
            List<Integer> actual = postorderTwoStacks(root);
            checks++;
            if (!actual.equals(recursiveOracle(root))) {
                throw new AssertionError("seeded tree " + trial + " failed recursive oracle");
            }
            checks++;
            if (actual.size() != before.size()) {
                throw new AssertionError("seeded tree " + trial + " failed visit count");
            }
            assertUnchanged(before);
            checks++;
        }

        Node shared = new Node(8);
        Node alias = new Node(9);
        shared.left = alias;
        shared.right = alias;
        checks++;
        try {
            snapshot(shared);
            throw new AssertionError("shared child identity must violate the tree precondition");
        } catch (IllegalArgumentException expected) {
            // expected
        }

        System.out.println("Two-stack postorder contracts passed: 4 examples + " + trials
                + " seeded trees (" + checks + " checks)");
    }
}
