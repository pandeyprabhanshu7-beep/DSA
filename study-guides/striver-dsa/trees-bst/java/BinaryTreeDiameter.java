import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;

/** Executable contract for BT-15: maximum simple-path length measured in edges. */
public final class BinaryTreeDiameter {
    private static final byte VISITING = 1;
    private static final byte DONE = 2;

    private BinaryTreeDiameter() {
    }

    public static final class Node {
        public final int value;
        public Node left;
        public Node right;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    private record Frame(Node node, boolean exiting) {
    }

    /**
     * Returns the diameter in edges and rejects cycles or shared-child DAGs.
     * Empty and singleton trees both have diameter zero.
     */
    public static int diameterEdges(Node root) {
        if (root == null) {
            return 0;
        }

        ArrayDeque<Frame> stack = new ArrayDeque<>();
        IdentityHashMap<Node, Byte> state = new IdentityHashMap<>();
        IdentityHashMap<Node, Integer> height = new IdentityHashMap<>();
        stack.push(new Frame(root, false));
        int best = 0;

        while (!stack.isEmpty()) {
            Frame frame = stack.pop();
            Node node = frame.node();
            if (!frame.exiting()) {
                if (state.put(node, VISITING) != null) {
                    throw new IllegalArgumentException(
                            "input must be a proper tree: repeated node identity");
                }
                stack.push(new Frame(node, true));
                if (node.right != null) {
                    stack.push(new Frame(node.right, false));
                }
                if (node.left != null) {
                    stack.push(new Frame(node.left, false));
                }
            } else {
                int leftHeight = node.left == null ? 0 : requireHeight(height, node.left);
                int rightHeight = node.right == null ? 0 : requireHeight(height, node.right);
                best = Math.max(best, leftHeight + rightHeight);
                height.put(node, 1 + Math.max(leftHeight, rightHeight));
                state.put(node, DONE);
            }
        }
        return best;
    }

    private static int requireHeight(
            IdentityHashMap<Node, Integer> height, Node child) {
        Integer value = height.get(child);
        if (value == null) {
            throw new IllegalStateException("child height not finalized");
        }
        return value;
    }

    private static List<Node> collect(Node root) {
        List<Node> nodes = new ArrayList<>();
        if (root == null) {
            return nodes;
        }
        ArrayDeque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            nodes.add(node);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return nodes;
    }

    /** Independent all-sources BFS oracle over the undirected tree. */
    private static int quadraticDistanceOracle(Node root) {
        List<Node> nodes = collect(root);
        IdentityHashMap<Node, Node> parent = new IdentityHashMap<>();
        for (Node node : nodes) {
            if (node.left != null) {
                parent.put(node.left, node);
            }
            if (node.right != null) {
                parent.put(node.right, node);
            }
        }

        int best = 0;
        for (Node source : nodes) {
            ArrayDeque<Node> queue = new ArrayDeque<>();
            IdentityHashMap<Node, Integer> distance = new IdentityHashMap<>();
            queue.add(source);
            distance.put(source, 0);
            while (!queue.isEmpty()) {
                Node node = queue.remove();
                int nextDistance = distance.get(node) + 1;
                Node up = parent.get(node);
                if (node.left != null && !distance.containsKey(node.left)) {
                    distance.put(node.left, nextDistance);
                    queue.add(node.left);
                }
                if (node.right != null && !distance.containsKey(node.right)) {
                    distance.put(node.right, nextDistance);
                    queue.add(node.right);
                }
                if (up != null && !distance.containsKey(up)) {
                    distance.put(up, nextDistance);
                    queue.add(up);
                }
                best = Math.max(best, distance.get(node));
            }
        }
        return best;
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

    private static void expect(String label, Node root, int expected) {
        int actual = diameterEdges(root);
        check(actual == expected,
                label + ": expected " + expected + " but got " + actual);
    }

    private static void expectRejected(String label, Node root) {
        boolean rejected = false;
        try {
            diameterEdges(root);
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

        expect("empty", null, 0);
        groups++;
        expect("singleton", new Node(Integer.MIN_VALUE), 0);
        groups++;
        Node official = new Node(1,
                new Node(2, new Node(4), new Node(5)),
                new Node(3));
        expect("official example", official, 3);
        groups++;
        Node offRoot = new Node(1,
                new Node(2,
                        new Node(4, new Node(6), null),
                        new Node(5, null, new Node(7))),
                null);
        expect("diameter excludes root", offRoot, 4);
        groups++;

        Node cycle = new Node(1);
        cycle.left = cycle;
        expectRejected("cycle", cycle);
        groups++;
        Node shared = new Node(7);
        expectRejected("shared child", new Node(1, shared, shared));
        groups++;

        Random random = new Random(0xD1A0_E7E2L);
        for (int trial = 0; trial < 10_000; trial++) {
            Node root = randomProperTree(random, random.nextInt(51));
            int expected = quadraticDistanceOracle(root);
            int actual = diameterEdges(root);
            check(actual == expected, "seeded trial " + trial + " mismatch");
            groups++;
        }

        Node chain = null;
        for (int i = 0; i < 100_001; i++) {
            chain = new Node(i, chain, null);
        }
        expect("100001-node chain", chain, 100_000);
        groups++;

        System.out.println("BinaryTreeDiameter passed 4 named examples + 2 malformed "
                + "topologies + 10,000 seeded all-pairs oracles + one 100,001-node "
                + "boundary (" + groups + " groups)");
    }
}
