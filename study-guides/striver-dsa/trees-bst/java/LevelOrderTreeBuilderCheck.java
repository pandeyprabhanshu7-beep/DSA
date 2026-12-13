import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class LevelOrderTreeBuilderCheck {
    private static final long SEED = 0x425432L;

    public static void main(String[] args) {
        deterministicChecks();
        randomizedRoundTrips();
        System.out.println("PASS LevelOrderTreeBuilder deterministic + 10000 seeded round trips");
    }

    private static void deterministicChecks() {
        require(LevelOrderTreeBuilder.build(List.of()) == null, "[] must be empty");
        require(LevelOrderTreeBuilder.build(Collections.singletonList(null)) == null,
                "[null] must be empty");

        LevelOrderTreeBuilder.TreeNode root = LevelOrderTreeBuilder.build(
                Arrays.asList(1, 2, 3, null, 4));
        require(root.value == 1, "root");
        require(root.left.value == 2 && root.right.value == 3, "root children");
        require(root.left.left == null && root.left.right.value == 4, "node 2 children");
        require(LevelOrderTreeBuilder.serialize(root).equals(Arrays.asList(1, 2, 3, null, 4)),
                "example round trip");

        require(LevelOrderTreeBuilder.serialize(
                LevelOrderTreeBuilder.build(Arrays.asList(7, 7, 7))).equals(Arrays.asList(7, 7, 7)),
                "duplicate values remain separate positions");
        require(LevelOrderTreeBuilder.serialize(
                LevelOrderTreeBuilder.build(Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE)))
                .equals(Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE)), "extreme values");

        expectInvalid(Arrays.asList(null, 1));
        expectInvalid(Arrays.asList(1, null, null, 4));
        try {
            LevelOrderTreeBuilder.build(null);
            throw new AssertionError("null List reference must fail");
        } catch (NullPointerException expected) {
            // Contract requires a non-null List reference.
        }
    }

    private static void randomizedRoundTrips() {
        Random random = new Random(SEED);
        for (int trial = 0; trial < 10_000; trial++) {
            LevelOrderTreeBuilder.TreeNode original = randomTree(random, 80);
            List<Integer> encoded = LevelOrderTreeBuilder.serialize(original);
            LevelOrderTreeBuilder.TreeNode rebuilt = LevelOrderTreeBuilder.build(encoded);
            require(LevelOrderTreeBuilder.serialize(rebuilt).equals(encoded),
                    "round trip failed at trial " + trial);
            require(uniqueNodeCount(rebuilt) == uniqueNodeCount(original),
                    "identity/count failed at trial " + trial);
        }
    }

    private static LevelOrderTreeBuilder.TreeNode randomTree(Random random, int limit) {
        if (random.nextInt(8) == 0) return null;
        LevelOrderTreeBuilder.TreeNode root = new LevelOrderTreeBuilder.TreeNode(random.nextInt(11) - 5);
        Deque<LevelOrderTreeBuilder.TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int count = 1;

        while (!queue.isEmpty() && count < limit) {
            LevelOrderTreeBuilder.TreeNode parent = queue.removeFirst();
            if (random.nextInt(100) < 62 && count < limit) {
                parent.left = new LevelOrderTreeBuilder.TreeNode(random.nextInt());
                queue.addLast(parent.left);
                count++;
            }
            if (random.nextInt(100) < 62 && count < limit) {
                parent.right = new LevelOrderTreeBuilder.TreeNode(random.nextInt());
                queue.addLast(parent.right);
                count++;
            }
        }
        return root;
    }

    private static int uniqueNodeCount(LevelOrderTreeBuilder.TreeNode root) {
        if (root == null) return 0;
        Set<LevelOrderTreeBuilder.TreeNode> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<LevelOrderTreeBuilder.TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            LevelOrderTreeBuilder.TreeNode node = queue.removeFirst();
            require(seen.add(node), "cycle/shared child found");
            if (node.left != null) queue.addLast(node.left);
            if (node.right != null) queue.addLast(node.right);
        }
        return seen.size();
    }

    private static void expectInvalid(List<Integer> tokens) {
        try {
            LevelOrderTreeBuilder.build(tokens);
            throw new AssertionError("expected invalid: " + tokens);
        } catch (IllegalArgumentException expected) {
            // Expected.
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
