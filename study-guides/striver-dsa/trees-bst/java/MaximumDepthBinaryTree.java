import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Stack-safe, identity-validating companion for BT-13 maximum depth. */
public final class MaximumDepthBinaryTree {
    private MaximumDepthBinaryTree() {}

    public static final class Node {
        public final int value;
        public Node left;
        public Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    /**
     * Returns node-count depth. Rejects cycles and shared-child DAGs because
     * those inputs are not trees under this guide's contract.
     */
    public static int maxDepthChecked(Node root) {
        if (root == null) {
            return 0;
        }

        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<Node> queue = new ArrayDeque<>();
        seen.add(root);
        queue.offer(root);
        int depth = 0;

        while (!queue.isEmpty()) {
            int nodesThisLevel = queue.size();
            for (int i = 0; i < nodesThisLevel; i++) {
                Node node = queue.remove();
                enqueueFresh(node.left, seen, queue);
                enqueueFresh(node.right, seen, queue);
            }
            depth++;
        }
        return depth;
    }

    private static void enqueueFresh(Node child, Set<Node> seen, Deque<Node> queue) {
        if (child == null) {
            return;
        }
        if (!seen.add(child)) {
            throw new IllegalArgumentException("input contains a cycle or shared child");
        }
        queue.offer(child);
    }

    /** Independent specification used only on bounded proper trees. */
    private static int recursiveOracle(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(recursiveOracle(node.left), recursiveOracle(node.right));
    }

    private static Node randomTree(Random random, int size) {
        if (size == 0) {
            return null;
        }
        Node root = new Node(random.nextInt());
        List<Node> open = new ArrayList<>();
        open.add(root);

        for (int i = 1; i < size; i++) {
            Node child = new Node(random.nextInt());
            int parentIndex = random.nextInt(open.size());
            Node parent = open.get(parentIndex);
            if (parent.left == null && parent.right == null) {
                if (random.nextBoolean()) {
                    parent.left = child;
                } else {
                    parent.right = child;
                }
            } else if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
            }
            if (parent.left != null && parent.right != null) {
                open.remove(parentIndex);
            }
            open.add(child);
        }
        return root;
    }

    private static int checks;

    private static void expect(int expected, Node root) {
        checks++;
        int actual = maxDepthChecked(root);
        if (actual != expected) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    private static void expectRejected(Node root) {
        checks++;
        try {
            maxDepthChecked(root);
            throw new AssertionError("malformed identity graph was accepted");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    public static void main(String[] args) {
        expect(0, null);
        expect(1, new Node(42));

        Node example = new Node(3);
        example.left = new Node(9);
        example.right = new Node(20);
        example.right.left = new Node(15);
        example.right.right = new Node(7);
        expect(3, example);

        Node chain = new Node(1);
        chain.right = new Node(2);
        chain.right.right = new Node(3);
        chain.right.right.right = new Node(4);
        expect(4, chain);

        Node sharedRoot = new Node(0);
        Node shared = new Node(1);
        sharedRoot.left = shared;
        sharedRoot.right = shared;
        expectRejected(sharedRoot);

        Node cycle = new Node(0);
        cycle.left = cycle;
        expectRejected(cycle);

        Random random = new Random(0xD3F7B13L);
        for (int trial = 0; trial < 10_000; trial++) {
            Node root = randomTree(random, random.nextInt(180));
            expect(recursiveOracle(root), root);
        }

        Node deep = new Node(0);
        Node tail = deep;
        for (int i = 1; i < 100_000; i++) {
            tail.right = new Node(i);
            tail = tail.right;
        }
        expect(100_000, deep);

        System.out.println("MaximumDepthBinaryTree: " + checks + " checks passed");
    }
}
