import java.util.Random;

/** LL-4: count reachable nodes without changing any link. */
public final class LinkedListLength {
    private LinkedListLength() {}

    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    /** Counts a stable, null-terminated chain. The caller guarantees acyclicity. */
    public static int length(Node head) {
        int count = 0;
        for (Node current = head; current != null; current = current.next) {
            count = Math.incrementExact(count);
        }
        return count;
    }

    /** Rejects a reachable cycle; otherwise returns the same count as length. */
    public static int checkedLength(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                throw new IllegalArgumentException("reachable cycle");
            }
        }
        return length(head);
    }

    private static void expect(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("expected " + expected + ", got " + actual);
        }
    }

    private static void verify(Node head, int expected) {
        expect(expected, length(head));
        expect(expected, checkedLength(head));
    }

    private static Node[] chain(int... values) {
        Node[] nodes = new Node[values.length];
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = new Node(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        return nodes;
    }

    private static void expectCycle(Node head) {
        try {
            checkedLength(head);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("expected a cycle rejection");
    }

    public static void main(String[] args) {
        verify(null, 0);
        verify(chain(8)[0], 1);
        verify(chain(4, 4, 9)[0], 3);
        Node[] suffix = chain(1, 5, 6);
        verify(suffix[1], 2);

        Random random = new Random(0x114L);
        for (int trial = 0; trial < 10_000; trial++) {
            int n = random.nextInt(80);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = random.nextInt(5) - 2;
            }
            Node[] nodes = chain(values);
            int start = random.nextInt(n + 1);
            verify(start == n ? null : nodes[start], n - start);
            for (int i = 0; i < n; i++) {
                Node expectedNext = i + 1 < n ? nodes[i + 1] : null;
                if (nodes[i].next != expectedNext || nodes[i].value != values[i]) {
                    throw new AssertionError("input changed");
                }
            }
        }

        int cycles = 0;
        for (int prefix = 0; prefix <= 12; prefix++) {
            for (int period = 1; period <= 12; period++) {
                Node[] nodes = chain(new int[prefix + period]);
                nodes[nodes.length - 1].next = nodes[prefix];
                expectCycle(nodes[0]);
                for (int i = 0; i < nodes.length; i++) {
                    Node expectedNext = nodes[i + 1 < nodes.length ? i + 1 : prefix];
                    if (nodes[i].next != expectedNext) {
                        throw new AssertionError("cycle link changed");
                    }
                }
                cycles++;
            }
        }

        Node[] deep = chain(new int[250_001]);
        verify(deep[0], deep.length);
        System.out.printf("Passed 4 examples, 10,000 seeded suffix/link checks, "
                + "%d reachable cycles, and one 250,001-node chain.%n", cycles);
    }
}
