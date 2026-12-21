import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;

/**
 * Executable contract for BT-14: whole-tree height balance with topology checks.
 */
public final class BalancedBinaryTree {
    private static final byte VISITING = 1;
    private static final byte DONE = 2;
    private static final int UNBALANCED = -1;

    private BalancedBinaryTree() {
    }

    public static final class Node {
        public final int value;
        public Node left;
        public Node right;

        public Node(int value) {
            this(value, null, null);
        }

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    private record Frame(Node node, boolean expanded) {
    }

    /**
     * Returns true exactly when every node has child-height difference at most one.
     * Null is the empty tree and is balanced.
     *
     * @throws IllegalArgumentException if references form a cycle or shared child
     */
    public static boolean isHeightBalanced(Node root) {
        if (root == null) {
            return true;
        }

        ArrayDeque<Frame> stack = new ArrayDeque<>();
        IdentityHashMap<Node, Byte> state = new IdentityHashMap<>();
        IdentityHashMap<Node, Integer> heights = new IdentityHashMap<>();
        stack.push(new Frame(root, false));

        while (!stack.isEmpty()) {
            Frame frame = stack.pop();
            Node node = frame.node();

            if (!frame.expanded()) {
                Byte previous = state.put(node, VISITING);
                if (previous != null) {
                    String reason = previous == VISITING ? "cycle" : "shared child";
                    throw new IllegalArgumentException("not a proper binary tree: " + reason);
                }

                stack.push(new Frame(node, true));
                if (node.right != null) {
                    stack.push(new Frame(node.right, false));
                }
                if (node.left != null) {
                    stack.push(new Frame(node.left, false));
                }
                continue;
            }

            int leftHeight = node.left == null ? 0 : requireHeight(heights, node.left);
            int rightHeight = node.right == null ? 0 : requireHeight(heights, node.right);
            int height = leftHeight == UNBALANCED
                    || rightHeight == UNBALANCED
                    || Math.abs(leftHeight - rightHeight) > 1
                    ? UNBALANCED
                    : 1 + Math.max(leftHeight, rightHeight);
            heights.put(node, height);
            state.put(node, DONE);
        }

        return heights.get(root) != UNBALANCED;
    }

    private static int requireHeight(IdentityHashMap<Node, Integer> heights, Node child) {
        Integer height = heights.get(child);
        if (height == null) {
            throw new IllegalStateException("postorder child height missing");
        }
        return height;
    }

    private static int recursiveHeightOracle(Node node) {
        if (node == null) {
            return 0;
        }
        int left = recursiveHeightOracle(node.left);
        int right = recursiveHeightOracle(node.right);
        if (left == UNBALANCED
                || right == UNBALANCED
                || Math.abs(left - right) > 1) {
            return UNBALANCED;
        }
        return 1 + Math.max(left, right);
    }

    private static Node randomProperTree(Random random, int size) {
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

    private static void expect(String label, Node root, boolean expected) {
        boolean actual = isHeightBalanced(root);
        check(actual == expected, label + ": expected " + expected + " but got " + actual);
    }

    private static void expectRejected(String label, Node root) {
        boolean rejected = false;
        try {
            isHeightBalanced(root);
        } catch (IllegalArgumentException expected) {
            rejected = true;
        }
        check(rejected, label + ": malformed topology was accepted");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        int groups = 0;

        expect("empty", null, true);
        groups++;
        expect("singleton", new Node(Integer.MIN_VALUE), true);
        groups++;
        Node balanced = new Node(3,
                new Node(9),
                new Node(20, new Node(15), new Node(7)));
        expect("balanced example", balanced, true);
        groups++;
        Node deceptive = new Node(1,
                new Node(2, new Node(3, new Node(4), null), null),
                new Node(5, new Node(6), null));
        expect("root looks balanced but descendant fails", deceptive, false);
        groups++;

        Node cycle = new Node(1);
        cycle.left = cycle;
        expectRejected("cycle", cycle);
        groups++;
        Node shared = new Node(7);
        expectRejected("shared child", new Node(1, shared, shared));
        groups++;

        Random random = new Random(0xBA1A_CEDL);
        for (int trial = 0; trial < 10_000; trial++) {
            Node root = randomProperTree(random, random.nextInt(201));
            boolean expected = recursiveHeightOracle(root) != UNBALANCED;
            boolean actual = isHeightBalanced(root);
            check(actual == expected, "seeded trial " + trial + " mismatch");
            groups++;
        }

        Node chain = null;
        for (int i = 0; i < 100_001; i++) {
            chain = new Node(i, chain, null);
        }
        expect("100001-node chain", chain, false);
        groups++;

        System.out.println("BalancedBinaryTree passed 4 named examples + 2 malformed "
                + "topologies + 10,000 seeded trees + one 100,001-node boundary ("
                + groups + " groups)");
    }
}
