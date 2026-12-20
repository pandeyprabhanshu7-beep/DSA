import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Minimal singly linked-list model used by LL-1.
 *
 * <p>The public helpers assume a finite acyclic list. Run the embedded checks with
 * {@code java SinglyLinkedListBasics.java} on Java 21 or later.
 */
public final class SinglyLinkedListBasics {
    private SinglyLinkedListBasics() {}

    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    /** Builds a fresh list whose encounter order equals {@code values}. */
    public static Node fromValues(int... values) {
        Objects.requireNonNull(values, "values");
        Node head = null;
        Node tail = null;

        for (int value : values) {
            Node node = new Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    /** Returns a new head in O(1); the old suffix is shared and unchanged. */
    public static Node prepend(Node head, int value) {
        Node node = new Node(value);
        node.next = head;
        return node;
    }

    /** Copies the values reached by following next references until null. */
    public static List<Integer> snapshot(Node head) {
        List<Integer> values = new ArrayList<>();
        for (Node current = head; current != null; current = current.next) {
            values.add(current.value);
        }
        return List.copyOf(values);
    }

    private static int checks;

    private static void expect(List<Integer> expected, Node head) {
        checks++;
        List<Integer> actual = snapshot(head);
        if (!actual.equals(expected)) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    private static void expect(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        expect(List.of(), fromValues());
        expect(List.of(42), fromValues(42));
        expect(List.of(7, 4, 7), fromValues(7, 4, 7));

        Node suffix = fromValues(4, 9);
        Node head = prepend(suffix, 7);
        expect(List.of(7, 4, 9), head);
        expect(head.next == suffix, "prepend must preserve the old head by identity");

        Node alias = suffix;
        suffix.next = new Node(11);
        expect(alias.next.value == 11, "aliases must observe the same node mutation");

        try {
            fromValues((int[]) null);
            throw new AssertionError("null array must be rejected");
        } catch (NullPointerException expected) {
            checks++;
        }

        Random random = new Random(0x51A61E11L);
        for (int trial = 0; trial < 10_000; trial++) {
            int[] input = new int[random.nextInt(80)];
            for (int i = 0; i < input.length; i++) {
                input[i] = random.nextInt(21) - 10;
            }
            List<Integer> oracle = Arrays.stream(input).boxed().toList();
            expect(oracle, fromValues(input));
        }

        int[] deep = new int[200_000];
        Arrays.fill(deep, 1);
        List<Integer> deepSnapshot = snapshot(fromValues(deep));
        expect(deepSnapshot.size() == deep.length, "deep iterative traversal lost nodes");

        System.out.println("SinglyLinkedListBasics: " + checks + " checks passed");
    }
}
