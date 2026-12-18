import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Recursive postorder implementation plus an executable independent-oracle contract. */
public final class RecursivePostorderTraversal {
    static final class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    static List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();
        collect(root, result);
        return result;
    }

    private static void collect(Node node, List<Integer> result) {
        if (node == null) return;
        collect(node.left, result);
        collect(node.right, result);
        result.add(node.value);
    }

    /** Independent two-stack oracle: reverse root-right-left into left-right-root. */
    private static List<Integer> iterativeOracle(Node root) {
        if (root == null) return List.of();
        Deque<Node> frontier = new ArrayDeque<>();
        Deque<Node> reverse = new ArrayDeque<>();
        frontier.push(root);
        while (!frontier.isEmpty()) {
            Node node = frontier.pop();
            reverse.push(node);
            if (node.left != null) frontier.push(node.left);
            if (node.right != null) frontier.push(node.right);
        }
        List<Integer> result = new ArrayList<>(reverse.size());
        while (!reverse.isEmpty()) result.add(reverse.pop().value);
        return result;
    }

    private static IdentityHashMap<Node, Node[]> snapshot(Node root) {
        IdentityHashMap<Node, Node[]> state = new IdentityHashMap<>();
        if (root == null) return state;
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            if (state.put(node, new Node[] {node.left, node.right}) != null) {
                throw new IllegalArgumentException("input must be a tree");
            }
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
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
        List<Integer> actual = postorder(root);
        checks++;
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
        checks++;
        if (!actual.equals(iterativeOracle(root))) {
            throw new AssertionError(name + ": recursive/two-stack disagreement");
        }
        checks++;
        if (actual.size() != before.size()) {
            throw new AssertionError(name + ": did not visit each node exactly once");
        }
        assertUnchanged(before);
        checks++;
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

        Node branched = new Node(1);
        branched.left = new Node(2);
        branched.right = new Node(3);
        branched.left.left = new Node(4);
        branched.left.right = new Node(5);
        check("branched", branched, List.of(4, 5, 2, 3, 1));

        Node chain = new Node(8);
        chain.right = new Node(8);
        chain.right.right = new Node(-2);
        chain.right.right.right = new Node(9);
        check("right chain with duplicates", chain, List.of(9, -2, 8, 8));

        Random random = new Random(0x7057_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            Node root = randomTree(random, random.nextInt(81));
            IdentityHashMap<Node, Node[]> before = snapshot(root);
            List<Integer> recursive = postorder(root);
            List<Integer> iterative = iterativeOracle(root);
            checks++;
            if (!recursive.equals(iterative)) {
                throw new AssertionError("seeded tree " + trial + " failed two-stack oracle");
            }
            checks++;
            if (recursive.size() != before.size()) {
                throw new AssertionError("seeded tree " + trial + " failed visit count");
            }
            assertUnchanged(before);
            checks++;
        }
        System.out.println("Recursive postorder contracts passed: 4 examples + " + trials
                + " seeded trees (" + checks + " checks)");
    }
}
