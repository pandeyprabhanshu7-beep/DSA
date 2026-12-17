import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Recursive inorder implementation plus an executable independent-oracle contract. */
public final class RecursiveInorderTraversal {
    static final class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    static List<Integer> inorder(Node root) {
        List<Integer> result = new ArrayList<>();
        collect(root, result);
        return result;
    }

    private static void collect(Node node, List<Integer> result) {
        if (node == null) return;
        collect(node.left, result);
        result.add(node.value);
        collect(node.right, result);
    }

    private static List<Integer> iterativeOracle(Node root) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.value);
            current = current.right;
        }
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

    private static void check(String name, Node root, List<Integer> expected) {
        IdentityHashMap<Node, Node[]> before = snapshot(root);
        List<Integer> actual = inorder(root);
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
        if (!actual.equals(iterativeOracle(root))) {
            throw new AssertionError(name + ": recursive/iterative disagreement");
        }
        if (actual.size() != before.size()) {
            throw new AssertionError(name + ": did not visit each node exactly once");
        }
        assertUnchanged(before);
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
        check("non-BST branched", branched, List.of(4, 2, 5, 1, 3));

        Node zigzag = new Node(1);
        zigzag.right = new Node(2);
        zigzag.right.left = new Node(3);
        check("right child with left subtree", zigzag, List.of(1, 3, 2));

        Random random = new Random(0x1A0_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            Node root = randomTree(random, random.nextInt(81));
            IdentityHashMap<Node, Node[]> before = snapshot(root);
            List<Integer> recursive = inorder(root);
            List<Integer> iterative = iterativeOracle(root);
            if (!recursive.equals(iterative) || recursive.size() != before.size()) {
                throw new AssertionError("seeded tree " + trial + " failed oracle or visit count");
            }
            assertUnchanged(before);
        }
        System.out.println("Recursive inorder contracts passed: 4 examples + " + trials + " seeded trees");
    }
}
