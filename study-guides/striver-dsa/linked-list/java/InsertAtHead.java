import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;

/** Inserts one fresh node before a trusted proper finite singly linked list. */
public final class InsertAtHead {
    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this(value, null);
        }

        private Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private InsertAtHead() {}

    /**
     * Returns a fresh head whose suffix is exactly the original list by identity.
     * The caller must supply null or the head of a proper finite acyclic list.
     */
    public static Node prepend(Node head, int value) {
        return new Node(value, head);
    }

    public static void main(String[] args) {
        long groups = 0;

        Node emptyResult = prepend(null, 5);
        require(emptyResult.value == 5 && emptyResult.next == null, "empty list");
        groups++;

        Node twenty = new Node(20);
        Node ten = new Node(10);
        ten.next = twenty;
        Node seven = prepend(ten, 7);
        requireList(seven, List.of(7, 10, 20), "typical values");
        require(seven != ten && seven.next == ten && ten.next == twenty, "typical identity");
        groups++;

        Node secondFour = new Node(4);
        Node firstFour = new Node(4);
        firstFour.next = secondFour;
        Node thirdFour = prepend(firstFour, 4);
        requireList(thirdFour, List.of(4, 4, 4), "duplicate values");
        require(thirdFour != firstFour && firstFour != secondFour, "duplicates stay distinct");
        groups++;

        Node maximum = new Node(Integer.MAX_VALUE);
        Node minimum = prepend(maximum, Integer.MIN_VALUE);
        requireList(minimum, List.of(Integer.MIN_VALUE, Integer.MAX_VALUE), "extreme values");
        groups++;

        Node sharedSuffix = new Node(30);
        Node oldHead = new Node(20);
        oldHead.next = sharedSuffix;
        Node alias = oldHead;
        Node newHead = prepend(oldHead, 10);
        require(newHead.next == alias && alias.next == sharedSuffix, "alias-preserved suffix");
        groups++;

        Random random = new Random(0x11A7A11DL);
        for (int trial = 0; trial < 10_000; trial++) {
            int length = random.nextInt(81);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(201) - 100;

            Node[] original = nodes(values);
            Node head = original.length == 0 ? null : original[0];
            int added = random.nextInt();
            Node result = prepend(head, added);

            require(result != head && result.value == added && result.next == head,
                    "seeded new head " + trial);
            requireOriginalLinks(original, trial);
            List<Integer> snapshot = snapshotChecked(result);
            require(snapshot.size() == length + 1 && snapshot.get(0) == added,
                    "seeded size/value " + trial);
            for (int i = 0; i < length; i++) {
                require(snapshot.get(i + 1) == values[i], "seeded suffix value " + trial);
            }
            groups++;
        }

        Node deep = null;
        for (int i = 249_999; i >= 0; i--) deep = new Node(i, deep);
        Node deepResult = prepend(deep, -1);
        require(deepResult.next == deep, "deep identity");
        require(snapshotChecked(deepResult).size() == 250_001, "deep iterative traversal");
        groups++;

        System.out.println(
                "InsertAtHead passed 5 named scenarios + 10,000 seeded lists"
                        + " + one 250,001-node boundary (" + groups + " groups)");
    }

    private static Node[] nodes(int[] values) {
        Node[] nodes = new Node[values.length];
        for (int i = 0; i < values.length; i++) nodes[i] = new Node(values[i]);
        for (int i = 0; i + 1 < nodes.length; i++) nodes[i].next = nodes[i + 1];
        return nodes;
    }

    private static void requireOriginalLinks(Node[] nodes, int trial) {
        for (int i = 0; i < nodes.length; i++) {
            Node expected = i + 1 < nodes.length ? nodes[i + 1] : null;
            require(nodes[i].next == expected, "seeded suffix identity " + trial);
        }
    }

    private static List<Integer> snapshotChecked(Node head) {
        IdentityHashMap<Node, Boolean> seen = new IdentityHashMap<>();
        List<Integer> values = new ArrayList<>();
        for (Node current = head; current != null; current = current.next) {
            if (seen.put(current, Boolean.TRUE) != null) {
                throw new IllegalArgumentException("cycle in test topology");
            }
            values.add(current.value);
        }
        return List.copyOf(values);
    }

    private static void requireList(Node head, List<Integer> expected, String label) {
        List<Integer> actual = snapshotChecked(head);
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void require(boolean condition, String label) {
        if (!condition) throw new AssertionError(label);
    }
}
