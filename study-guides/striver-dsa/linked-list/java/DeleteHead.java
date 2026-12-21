import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Executable contract for LL-3: remove the first node from the returned view.
 */
public final class DeleteHead {
    private DeleteHead() {
    }

    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    /**
     * Returns the suffix after {@code head}. No node or link is mutated.
     */
    public static Node deleteHead(Node head) {
        return head == null ? null : head.next;
    }

    private static List<Node> build(int[] values) {
        List<Node> nodes = new ArrayList<>(values.length);
        Node tail = null;
        for (int value : values) {
            Node node = new Node(value);
            nodes.add(node);
            if (tail != null) {
                tail.next = node;
            }
            tail = node;
        }
        return nodes;
    }

    private static void checkDeletion(String label, int[] values) {
        List<Node> nodes = build(values);
        Node head = nodes.isEmpty() ? null : nodes.get(0);
        List<Node> originalNext = new ArrayList<>(nodes.size());
        for (Node node : nodes) {
            originalNext.add(node.next);
        }

        Node actual = deleteHead(head);
        Node expected = nodes.size() < 2 ? null : nodes.get(1);
        check(actual == expected, label + ": returned the wrong node identity");

        for (int i = 0; i < nodes.size(); i++) {
            check(nodes.get(i).next == originalNext.get(i),
                    label + ": changed link at index " + i);
        }

        Node cursor = actual;
        for (int i = 1; i < nodes.size(); i++) {
            check(cursor == nodes.get(i),
                    label + ": suffix identity mismatch at index " + i);
            cursor = cursor.next;
        }
        check(cursor == null, label + ": returned suffix has extra nodes");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        int groups = 0;

        checkDeletion("empty", new int[] {});
        groups++;
        checkDeletion("singleton", new int[] {42});
        groups++;
        checkDeletion("ordinary", new int[] {10, 20, 30});
        groups++;
        checkDeletion("duplicates and extremes",
                new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE});
        groups++;

        Random random = new Random(0xD31E_7EADL);
        for (int trial = 0; trial < 10_000; trial++) {
            int[] values = new int[random.nextInt(201)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt();
            }
            checkDeletion("seeded trial " + trial, values);
            groups++;
        }

        Node head = new Node(0);
        Node tail = head;
        Node expectedSecond = null;
        for (int i = 1; i <= 250_000; i++) {
            Node node = new Node(i);
            tail.next = node;
            tail = node;
            if (i == 1) {
                expectedSecond = node;
            }
        }
        Node boundaryResult = deleteHead(head);
        check(boundaryResult == expectedSecond, "boundary returned wrong second node");
        check(head.next == expectedSecond, "boundary changed old-head link");
        int count = 0;
        for (Node cursor = boundaryResult; cursor != null; cursor = cursor.next) {
            count++;
        }
        check(count == 250_000, "boundary suffix length mismatch");
        groups++;

        System.out.println("DeleteHead passed 4 named examples + 10,000 seeded lists + "
                + "one 250,001-node boundary (" + groups + " groups)");
    }
}
