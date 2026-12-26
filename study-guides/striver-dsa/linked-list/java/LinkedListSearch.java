import java.util.Random;

/** Read-only search of a stable, null-terminated singly linked list. */
public final class LinkedListSearch {
    private LinkedListSearch() {}

    public static final class Node {
        public final int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }

    public static boolean contains(Node head, int target) {
        return firstMatch(head, target) != null;
    }

    /** Returns the first original matching node, or null. Requires acyclicity. */
    public static Node firstMatch(Node head, int target) {
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.value == target) return cur;
        }
        return null;
    }

    private static Node[] chain(int... values) {
        Node[] nodes = new Node[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new Node(values[i]);
            if (i > 0) nodes[i - 1].next = nodes[i];
        }
        return nodes;
    }

    private static void verify(Node head, int target, Node expected) {
        if (firstMatch(head, target) != expected || contains(head, target) != (expected != null)) {
            throw new AssertionError("wrong presence or first node for target " + target);
        }
    }

    public static void main(String[] args) {
        verify(null, 7, null);
        Node[] duplicate = chain(7, 2, 7);
        verify(duplicate[0], 7, duplicate[0]);
        Node[] tail = chain(4, 2, 9);
        verify(tail[0], 9, tail[2]);
        Node[] absent = chain(8, 2, 5);
        verify(absent[0], 1, null);
        verify(duplicate[1], 7, duplicate[2]);
        Node[] extreme = chain(Integer.MIN_VALUE, Integer.MAX_VALUE);
        verify(extreme[0], Integer.MAX_VALUE, extreme[1]);

        Random rng = new Random(0x115L);
        for (int trial = 0; trial < 10_000; trial++) {
            int[] values = new int[rng.nextInt(64)];
            for (int i = 0; i < values.length; i++) values[i] = rng.nextInt(21) - 10;
            Node[] nodes = chain(values);
            int start = rng.nextInt(nodes.length + 1);
            int target = rng.nextInt(25) - 12;
            Node expected = null;
            // Scan backward over the independent array, retaining the earliest match.
            for (int i = values.length - 1; i >= start; i--) {
                if (values[i] == target) expected = nodes[i];
            }
            verify(start == nodes.length ? null : nodes[start], target, expected);
            for (int i = 0; i < nodes.length; i++) {
                Node next = i + 1 == nodes.length ? null : nodes[i + 1];
                if (nodes[i].next != next || nodes[i].value != values[i]) {
                    throw new AssertionError("search mutated its input");
                }
            }
        }
        Node[] deep = chain(new int[250_001]);
        verify(deep[0], 1, null);
        System.out.println("Passed 6 named cases, 10,000 seeded suffix/link checks, "
                + "and one 250,001-node miss.");
    }
}
