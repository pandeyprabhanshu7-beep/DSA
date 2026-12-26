import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class MaximumTreePath {
    private MaximumTreePath() {}

    public static final class Node {
        public final int value;
        public Node left, right;

        public Node(int value) { this.value = value; }
    }

    private static final class Frame {
        final Node node;
        int phase; // 0: schedule left; 1: schedule right; 2: combine
        long leftGain, rightGain;
        Frame(Node node) { this.node = node; }
    }

    /** Stable, nonempty proper tree; rejects cycles and shared node identities. */
    public static long maxPathSum(Node root) {
        if (root == null) throw new IllegalArgumentException("Nonempty tree required");
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        ArrayDeque<Frame> stack = new ArrayDeque<>();
        push(root, stack, seen);
        long best = Long.MIN_VALUE;
        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            if (f.phase == 0) {
                f.phase = 1;
                push(f.node.left, stack, seen);
            } else if (f.phase == 1) {
                f.phase = 2;
                push(f.node.right, stack, seen);
            } else {
                long left = Math.max(0L, f.leftGain);
                long right = Math.max(0L, f.rightGain);
                best = Math.max(best, (long) f.node.value + left + right);
                long gain = (long) f.node.value + Math.max(left, right);
                stack.pop();
                Frame parent = stack.peek();
                if (parent != null) {
                    if (parent.phase == 1) parent.leftGain = gain;
                    else parent.rightGain = gain;
                }
            }
        }
        return best;
    }

    private static void push(Node node, ArrayDeque<Frame> stack, Set<Node> seen) {
        if (node == null) return;
        if (!seen.add(node)) throw new IllegalArgumentException("Repeated node identity");
        stack.push(new Frame(node));
    }

    private static Node tree(int value, Node left, Node right) {
        Node n = new Node(value);
        n.left = left;
        n.right = right;
        return n;
    }

    private static Node leaf(int value) { return new Node(value); }

    // Independent oracle: enumerate simple paths in the undirected tree.
    private static long oracle(Node root) {
        List<Node> nodes = new ArrayList<>();
        IdentityHashMap<Node, Node> parent = new IdentityHashMap<>();
        nodes.add(root);
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            if (n.left != null) { parent.put(n.left, n); nodes.add(n.left); }
            if (n.right != null) { parent.put(n.right, n); nodes.add(n.right); }
        }
        long best = Long.MIN_VALUE;
        for (Node start : nodes) best = Math.max(best, walk(start, null, 0L, parent));
        return best;
    }

    private static long walk(Node n, Node prev, long prefix, IdentityHashMap<Node, Node> parent) {
        long sum = prefix + n.value;
        long best = sum;
        Node up = parent.get(n);
        if (up != null && up != prev) best = Math.max(best, walk(up, n, sum, parent));
        if (n.left != null && n.left != prev) best = Math.max(best, walk(n.left, n, sum, parent));
        if (n.right != null && n.right != prev) best = Math.max(best, walk(n.right, n, sum, parent));
        return best;
    }

    private static Node randomTree(Random random, int size) {
        if (size == 0) return null;
        int left = random.nextInt(size);
        return tree(random.nextInt(41) - 20, randomTree(random, left),
                randomTree(random, size - 1 - left));
    }

    private static void expect(Node root, long expected) {
        long got = maxPathSum(root);
        if (got != expected) throw new AssertionError("expected " + expected + ", got " + got);
    }

    private static void reject(Node root) {
        try {
            maxPathSum(root);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("invalid topology accepted");
    }

    public static void main(String[] args) {
        expect(tree(1, leaf(2), leaf(3)), 6);
        expect(tree(-10, leaf(9), tree(20, leaf(15), leaf(7))), 42);
        expect(leaf(-3), -3);
        expect(tree(-2, leaf(-1), leaf(-3)), -1);
        expect(tree(Integer.MAX_VALUE, leaf(Integer.MAX_VALUE), leaf(Integer.MAX_VALUE)),
                3L * Integer.MAX_VALUE);
        reject(null);
        Node self = leaf(1);
        self.left = self;
        reject(self);
        Node shared = leaf(1);
        reject(tree(2, shared, tree(3, null, shared)));
        Random random = new Random(0xB716);
        for (int i = 0; i < 10_000; i++) {
            Node root = randomTree(random, 1 + random.nextInt(24));
            expect(root, oracle(root));
        }
        Node chain = null;
        for (int i = 0; i < 100_001; i++) chain = tree(1, null, chain);
        expect(chain, 100_001);
        System.out.println("Passed 4 guide examples, 1 wide sum, 3 rejections, "
                + "10,000 all-path oracle comparisons, and a 100,001-node chain.");
    }
}
