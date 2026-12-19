import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** One-stack left-right-root traversal plus an independent recursive oracle. */
public final class IterativePostorderOneStack {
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
    static List<Integer> postorderOneStack(Node root) {
        List<Integer> order = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        Node lastVisited = null;

        while (current != null || !stack.isEmpty()) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                Node candidate = stack.peek();
                if (candidate.right != null && candidate.right != lastVisited) {
                    current = candidate.right;
                } else {
                    order.add(candidate.value);
                    lastVisited = stack.pop();
                }
            }
        }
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
        List<Integer> actual = postorderOneStack(root);
        checks++;
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
        checks++;
        if (!actual.equals(recursiveOracle(root))) {
            throw new AssertionError(name + ": one-stack/recursive-oracle disagreement");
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
        Node root = new Node(random.nextInt(9) - 4);
        List<Node> open = new ArrayList<>();
        open.add(root);
        for (int i = 1; i < size; i++) {
            Node child = new Node(random.nextInt(9) - 4);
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

        Node rightSkewed = new Node(1);
        rightSkewed.right = new Node(2);
        rightSkewed.right.right = new Node(3);
        check("right skewed", rightSkewed, List.of(3, 2, 1));

        Node sourceExample = new Node(1);
        sourceExample.left = new Node(2);
        sourceExample.right = new Node(3);
        sourceExample.left.left = new Node(4);
        sourceExample.left.right = new Node(5);
        check("source branched", sourceExample, List.of(4, 5, 2, 3, 1));

        Random random = new Random(0x1A57_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            Node root = randomTree(random, random.nextInt(81));
            IdentityHashMap<Node, Node[]> before = snapshot(root);
            List<Integer> actual = postorderOneStack(root);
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
        Node alias = new Node(5);
        shared.left = alias;
        shared.right = alias;
        checks++;
        try {
            snapshot(shared);
            throw new AssertionError("shared child identity must violate the tree precondition");
        } catch (IllegalArgumentException expected) {
            // expected
        }

        System.out.println("One-stack postorder contracts passed: 4 examples + " + trials
                + " seeded trees (" + checks + " checks)");
    }
}
