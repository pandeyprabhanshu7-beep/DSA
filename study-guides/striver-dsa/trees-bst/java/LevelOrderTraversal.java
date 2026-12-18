import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Level-order traversal plus an executable independent depth-collection oracle. */
public final class LevelOrderTraversal {
    static final class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    /**
     * Returns values left-to-right inside each level. The input must be a proper
     * finite tree: no cycle and no node identity reachable through two parents.
     */
    static List<List<Integer>> levelOrder(Node root) {
        if (root == null) return List.of();

        List<List<Integer>> result = new ArrayList<>();
        Deque<Node> queue = new ArrayDeque<>();
        queue.addLast(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // snapshot before children change the queue
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                Node node = queue.removeFirst();
                level.add(node.value);
                if (node.left != null) queue.addLast(node.left);
                if (node.right != null) queue.addLast(node.right);
            }
            result.add(List.copyOf(level));
        }
        return List.copyOf(result);
    }

    /** Independent oracle: recursive DFS groups each value by its depth. */
    private static List<List<Integer>> depthOracle(Node root) {
        List<List<Integer>> levels = new ArrayList<>();
        collectByDepth(root, 0, levels);
        List<List<Integer>> frozen = new ArrayList<>(levels.size());
        for (List<Integer> level : levels) frozen.add(List.copyOf(level));
        return List.copyOf(frozen);
    }

    private static void collectByDepth(Node node, int depth, List<List<Integer>> levels) {
        if (node == null) return;
        if (depth == levels.size()) levels.add(new ArrayList<>());
        levels.get(depth).add(node.value);
        collectByDepth(node.left, depth + 1, levels);
        collectByDepth(node.right, depth + 1, levels);
    }

    private static IdentityHashMap<Node, Node[]> snapshot(Node root) {
        IdentityHashMap<Node, Node[]> state = new IdentityHashMap<>();
        if (root == null) return state;
        Deque<Node> frontier = new ArrayDeque<>();
        frontier.addLast(root);
        while (!frontier.isEmpty()) {
            Node node = frontier.removeFirst();
            if (state.put(node, new Node[] {node.left, node.right}) != null) {
                throw new IllegalArgumentException("input must be a proper tree");
            }
            if (node.left != null) frontier.addLast(node.left);
            if (node.right != null) frontier.addLast(node.right);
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

    private static int flattenedSize(List<List<Integer>> levels) {
        int size = 0;
        for (List<Integer> level : levels) size += level.size();
        return size;
    }

    private static long checks;

    private static void check(String name, Node root, List<List<Integer>> expected) {
        IdentityHashMap<Node, Node[]> before = snapshot(root);
        List<List<Integer>> actual = levelOrder(root);
        checks++;
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
        checks++;
        if (!actual.equals(depthOracle(root))) {
            throw new AssertionError(name + ": queue/depth-oracle disagreement");
        }
        checks++;
        if (flattenedSize(actual) != before.size()) {
            throw new AssertionError(name + ": did not visit each identity exactly once");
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
        check("singleton", new Node(1), List.of(List.of(1)));

        Node example = new Node(3);
        example.left = new Node(9);
        example.right = new Node(20);
        example.right.left = new Node(15);
        example.right.right = new Node(7);
        check("branched", example, List.of(List.of(3), List.of(9, 20), List.of(15, 7)));

        Node duplicates = new Node(5);
        duplicates.left = new Node(5);
        duplicates.right = new Node(5);
        duplicates.left.right = new Node(4);
        duplicates.right.left = new Node(4);
        check("duplicates and gaps", duplicates,
                List.of(List.of(5), List.of(5, 5), List.of(4, 4)));

        Random random = new Random(0x1E8E1_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            Node root = randomTree(random, random.nextInt(81));
            IdentityHashMap<Node, Node[]> before = snapshot(root);
            List<List<Integer>> actual = levelOrder(root);
            checks++;
            if (!actual.equals(depthOracle(root))) {
                throw new AssertionError("seeded tree " + trial + " failed depth oracle");
            }
            checks++;
            if (flattenedSize(actual) != before.size()) {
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

        System.out.println("Level-order contracts passed: 4 examples + " + trials
                + " seeded trees (" + checks + " checks)");
    }
}
