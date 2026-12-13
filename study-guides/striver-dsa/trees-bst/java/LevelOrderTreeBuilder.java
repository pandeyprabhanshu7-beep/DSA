import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

/** Builds a binary tree from the compact parent-driven level-order contract in BT-2. */
public final class LevelOrderTreeBuilder {
    public static final class TreeNode {
        public final int value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int value) {
            this.value = value;
        }
    }

    private LevelOrderTreeBuilder() {}

    public static TreeNode build(List<Integer> tokens) {
        Objects.requireNonNull(tokens, "tokens");
        if (tokens.isEmpty()) return null;
        if (tokens.get(0) == null) {
            if (tokens.size() == 1) return null;
            throw new IllegalArgumentException("null root has trailing tokens");
        }

        TreeNode root = new TreeNode(tokens.get(0));
        Deque<TreeNode> parents = new ArrayDeque<>();
        parents.addLast(root);
        int cursor = 1;

        while (cursor < tokens.size()) {
            if (parents.isEmpty()) {
                throw new IllegalArgumentException("unreachable token at index " + cursor);
            }
            TreeNode parent = parents.removeFirst();

            Integer left = tokens.get(cursor++);
            if (left != null) {
                parent.left = new TreeNode(left);
                parents.addLast(parent.left);
            }

            if (cursor < tokens.size()) {
                Integer right = tokens.get(cursor++);
                if (right != null) {
                    parent.right = new TreeNode(right);
                    parents.addLast(parent.right);
                }
            }
        }
        return root;
    }

    /** Returns the same compact format and removes nulls that occur only at the end. */
    public static List<Integer> serialize(TreeNode root) {
        if (root == null) return List.of();

        List<Integer> tokens = new ArrayList<>();
        tokens.add(root.value);
        Deque<TreeNode> parents = new ArrayDeque<>();
        parents.addLast(root);

        while (!parents.isEmpty()) {
            TreeNode parent = parents.removeFirst();
            tokens.add(parent.left == null ? null : parent.left.value);
            tokens.add(parent.right == null ? null : parent.right.value);
            if (parent.left != null) parents.addLast(parent.left);
            if (parent.right != null) parents.addLast(parent.right);
        }

        int end = tokens.size();
        while (end > 1 && tokens.get(end - 1) == null) end--;
        return new ArrayList<>(tokens.subList(0, end));
    }
}
