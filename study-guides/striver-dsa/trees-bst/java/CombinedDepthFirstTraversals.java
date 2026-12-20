import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * BT-12 executable companion: preorder, inorder and postorder in one
 * explicit-stack traversal.
 *
 * Run with:
 *   java study-guides/striver-dsa/trees-bst/java/CombinedDepthFirstTraversals.java
 */
public final class CombinedDepthFirstTraversals {
    static final class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }

        Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    record Frame(Node node, int phase) {
        Frame {
            if (node == null || phase < 1 || phase > 3) {
                throw new IllegalArgumentException("node and phase 1..3 required");
            }
        }
    }

    record Traversals(
            List<Integer> preorder,
            List<Integer> inorder,
            List<Integer> postorder) {
        Traversals {
            preorder = List.copyOf(preorder);
            inorder = List.copyOf(inorder);
            postorder = List.copyOf(postorder);
        }
    }

    record Children(Node left, Node right) {}

    static Traversals traverse(Node root) {
        IdentityHashMap<Node, Children> before = validateAndSnapshot(root);
        Traversals result = traverseProperTree(root);
        for (Map.Entry<Node, Children> entry : before.entrySet()) {
            Children children = entry.getValue();
            if (entry.getKey().left != children.left()
                    || entry.getKey().right != children.right()) {
                throw new AssertionError("traversal mutated a child reference");
            }
        }
        return result;
    }

    private static Traversals traverseProperTree(Node root) {
        if (root == null) return new Traversals(List.of(), List.of(), List.of());

        ArrayList<Integer> preorder = new ArrayList<>();
        ArrayList<Integer> inorder = new ArrayList<>();
        ArrayList<Integer> postorder = new ArrayList<>();
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root, 1));

        while (!stack.isEmpty()) {
            Frame frame = stack.pop();
            Node node = frame.node();
            switch (frame.phase()) {
                case 1 -> {
                    preorder.add(node.value);
                    stack.push(new Frame(node, 2));
                    if (node.left != null) stack.push(new Frame(node.left, 1));
                }
                case 2 -> {
                    inorder.add(node.value);
                    stack.push(new Frame(node, 3));
                    if (node.right != null) stack.push(new Frame(node.right, 1));
                }
                case 3 -> postorder.add(node.value);
                default -> throw new IllegalStateException("unreachable phase");
            }
        }
        return new Traversals(preorder, inorder, postorder);
    }

    private static IdentityHashMap<Node, Children> validateAndSnapshot(Node root) {
        IdentityHashMap<Node, Children> seen = new IdentityHashMap<>();
        if (root == null) return seen;
        Deque<Node> work = new ArrayDeque<>();
        work.push(root);
        while (!work.isEmpty()) {
            Node node = work.pop();
            if (seen.put(node, new Children(node.left, node.right)) != null) {
                throw new IllegalArgumentException(
                        "child links must form a proper tree: cycle/shared child");
            }
            if (node.right != null) work.push(node.right);
            if (node.left != null) work.push(node.left);
        }
        return seen;
    }

    private static Traversals recursiveOracle(Node root) {
        ArrayList<Integer> preorder = new ArrayList<>();
        ArrayList<Integer> inorder = new ArrayList<>();
        ArrayList<Integer> postorder = new ArrayList<>();
        recursive(root, preorder, inorder, postorder);
        return new Traversals(preorder, inorder, postorder);
    }

    private static void recursive(
            Node node,
            List<Integer> preorder,
            List<Integer> inorder,
            List<Integer> postorder) {
        if (node == null) return;
        preorder.add(node.value);
        recursive(node.left, preorder, inorder, postorder);
        inorder.add(node.value);
        recursive(node.right, preorder, inorder, postorder);
        postorder.add(node.value);
    }

    private static Node randomTree(Random random, int size) {
        if (size == 0) return null;
        int leftSize = random.nextInt(size);
        Node node = new Node(random.nextInt(11) - 5);
        node.left = randomTree(random, leftSize);
        node.right = randomTree(random, size - 1 - leftSize);
        return node;
    }

    private static long checks;

    private static void expect(Object actual, Object expected, String label) {
        checks++;
        if (!actual.equals(expected)) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectTrue(boolean condition, String label) {
        checks++;
        if (!condition) throw new AssertionError(label);
    }

    private static void expectImmutable(List<Integer> list, String label) {
        checks++;
        try {
            list.add(99);
            throw new AssertionError(label + " accepted mutation");
        } catch (UnsupportedOperationException expected) {
            // Expected.
        }
    }

    private static void expectRejected(Node root, String label) {
        checks++;
        try {
            traverse(root);
            throw new AssertionError(label + " was accepted");
        } catch (IllegalArgumentException expected) {
            // Expected.
        }
    }

    private static void namedExamples() {
        expect(
                traverse(null),
                new Traversals(List.of(), List.of(), List.of()),
                "empty");

        expect(
                traverse(new Node(7)),
                new Traversals(List.of(7), List.of(7), List.of(7)),
                "singleton");

        Node three = new Node(1, new Node(2), new Node(3));
        expect(
                traverse(three),
                new Traversals(List.of(1, 2, 3), List.of(2, 1, 3), List.of(2, 3, 1)),
                "three-node");

        Node duplicate = new Node(
                1,
                new Node(2, new Node(4), new Node(5)),
                new Node(2, null, new Node(6)));
        expect(
                traverse(duplicate),
                new Traversals(
                        List.of(1, 2, 4, 5, 2, 6),
                        List.of(4, 2, 5, 1, 2, 6),
                        List.of(4, 5, 2, 6, 2, 1)),
                "duplicates");
    }

    private static void malformedInputs() {
        Node shared = new Node(9);
        expectRejected(new Node(1, shared, shared), "shared child");
        Node cycle = new Node(1);
        cycle.left = cycle;
        expectRejected(cycle, "cycle");
    }

    private static void seededChecks() {
        Random random = new Random(0xC0B1EDL);
        for (int trial = 0; trial < 10_000; trial++) {
            Node root = randomTree(random, random.nextInt(65));
            IdentityHashMap<Node, Children> snapshot = validateAndSnapshot(root);
            Traversals actual = traverse(root);
            Traversals expected = recursiveOracle(root);
            expect(actual, expected, "oracle trial " + trial);
            expectTrue(
                    actual.preorder().size() == snapshot.size()
                            && actual.inorder().size() == snapshot.size()
                            && actual.postorder().size() == snapshot.size(),
                    "three exact cardinalities " + trial);
            expectImmutable(actual.preorder(), "preorder immutability " + trial);
            expectImmutable(actual.inorder(), "inorder immutability " + trial);
            expectImmutable(actual.postorder(), "postorder immutability " + trial);
            expectTrue(
                    snapshot.isEmpty()
                            || (actual.preorder() != actual.inorder()
                                    && actual.inorder() != actual.postorder()
                                    && actual.preorder() != actual.postorder()),
                    "independent nonempty snapshots " + trial);
            for (Map.Entry<Node, Children> entry : snapshot.entrySet()) {
                expectTrue(
                        entry.getKey().left == entry.getValue().left()
                                && entry.getKey().right == entry.getValue().right(),
                        "child references unchanged " + trial);
            }
        }
    }

    public static void main(String[] args) {
        namedExamples();
        malformedInputs();
        seededChecks();
        System.out.println(
                "CombinedDepthFirstTraversals passed 4 examples + 2 malformed inputs + "
                        + "10000 seeded proper trees (" + checks + " checks)");
    }
}
