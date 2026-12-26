# Striver / Take U Forward — Linked List Deep Study Guide

## Navigation and Index

> Use this as the home page for the book. Every card ends with a return link.

| ID | Topic | Jump |
|---|---|---|
| **LL-1** | Introduction to Singly Linked List | [Jump](#ll-1-introduction-to-singly-linked-list) |
| **LL-2** | Insertion at the Head of a Singly Linked List | [Jump](#ll-2-insertion-at-the-head-of-a-singly-linked-list) |
| **LL-3** | Deletion of the Head of a Singly Linked List | [Jump](#ll-3-deletion-of-the-head-of-a-singly-linked-list) |
| **LL-4** | Find the Length of a Linked List | [Jump](#ll-4-find-the-length-of-a-linked-list) |
| **LL-5** | Search an Element in a Linked List | [Jump](#ll-5-search-an-element-in-a-linked-list) |
| **LL-6** | Introduction to Doubly Linked List | [Jump](#ll-6-introduction-to-doubly-linked-list) |
| **LL-7** | Insert Before Head in a Doubly Linked List | [Jump](#ll-7-insert-before-head-in-a-doubly-linked-list) |
| **LL-8** | Delete Head of a Doubly Linked List | [Jump](#ll-8-delete-head-of-a-doubly-linked-list) |
| **LL-9** | Reverse a Doubly Linked List | [Jump](#ll-9-reverse-a-doubly-linked-list) |
| **LL-10** | Middle of a Linked List — Tortoise/Hare | [Jump](#ll-10-middle-of-a-linked-list-tortoise-hare) |
| **LL-11** | Reverse a Linked List — Iterative | [Jump](#ll-11-reverse-a-linked-list-iterative) |
| **LL-12** | Reverse a Linked List — Recursive | [Jump](#ll-12-reverse-a-linked-list-recursive) |
| **LL-13** | Detect a Loop in a Linked List | [Jump](#ll-13-detect-a-loop-in-a-linked-list) |
| **LL-14** | Find the Starting Point of a Loop | [Jump](#ll-14-find-the-starting-point-of-a-loop) |
| **LL-15** | Find the Length of a Loop | [Jump](#ll-15-find-the-length-of-a-loop) |
| **LL-16** | Check if a Linked List is a Palindrome | [Jump](#ll-16-check-if-a-linked-list-is-a-palindrome) |
| **LL-17** | Segregate Odd and Even Indexed Nodes | [Jump](#ll-17-segregate-odd-and-even-indexed-nodes) |
| **LL-18** | Remove the N-th Node from the End | [Jump](#ll-18-remove-the-n-th-node-from-the-end) |
| **LL-19** | Delete the Middle Node | [Jump](#ll-19-delete-the-middle-node) |
| **LL-20** | Sort a Linked List — Merge Sort | [Jump](#ll-20-sort-a-linked-list-merge-sort) |
| **LL-21** | Sort a Linked List of 0s, 1s and 2s by Changing Links | [Jump](#ll-21-sort-a-linked-list-of-0s-1s-and-2s-by-changing-links) |
| **LL-22** | Intersection Point of Two Y-Shaped Linked Lists | [Jump](#ll-22-intersection-point-of-two-y-shaped-linked-lists) |
| **LL-23** | Add 1 to a Number Represented by a Linked List | [Jump](#ll-23-add-1-to-a-number-represented-by-a-linked-list) |
| **LL-24** | Add Two Numbers Represented by Linked Lists | [Jump](#ll-24-add-two-numbers-represented-by-linked-lists) |
| **LL-25** | Delete All Occurrences of a Key in a Doubly Linked List | [Jump](#ll-25-delete-all-occurrences-of-a-key-in-a-doubly-linked-list) |
| **LL-26** | Find Pairs with a Given Sum in a Sorted Doubly Linked List | [Jump](#ll-26-find-pairs-with-a-given-sum-in-a-sorted-doubly-linked-list) |
| **LL-27** | Remove Duplicates from a Sorted Doubly Linked List | [Jump](#ll-27-remove-duplicates-from-a-sorted-doubly-linked-list) |
| **LL-28** | Reverse Nodes in Groups of K | [Jump](#ll-28-reverse-nodes-in-groups-of-k) |
| **LL-29** | Rotate a Linked List | [Jump](#ll-29-rotate-a-linked-list) |
| **LL-30** | Flatten a Multi-Level Sorted Linked List | [Jump](#ll-30-flatten-a-multi-level-sorted-linked-list) |
| **LL-31** | Clone a Linked List with Next and Random Pointers | [Jump](#ll-31-clone-a-linked-list-with-next-and-random-pointers) |

## How to study this book

Treat next/prev/random pointers as mutable graph edges. Before overwriting a reference, know whether it is your only route to the remaining suffix. Distinguish node identity from node value—cycle, intersection and deep-copy questions depend on identity.

**Required reading order:** requirement → examples → data picture → brute force → repeated-work diagnosis → invariant → optimized plan → dry run → Java → correctness → boundaries → complexity → memory trick → variations.

> **Source transparency:** topic ordering follows the retained Striver/Take U Forward study structure from this project. Extra examples, memory tricks, research notes and explanations are study-guide additions unless explicitly marked as verified from a creator/source.

## Pattern recognition cheat sheet

| Clue | Think about first |
|---|---|
| next/previous greater/smaller | monotonic stack |
| fixed-size best window | deque / sliding window |
| shortest unweighted path | BFS |
| nonnegative weighted shortest path | Dijkstra |
| negative edges | Bellman-Ford |
| dependencies | topological sort |
| repeated component merges | DSU |
| critical edge/vertex | low-link DFS |
| linked-list middle/cycle | slow/fast pointers |
| tree child summaries | postorder DP |
| repeated lookup/count | HashMap / HashSet |
| subarray sum/count with negatives | prefix state + HashMap |

<a id="ll-1-introduction-to-singly-linked-list"></a>
## LL-1. Introduction to Singly Linked List

[Index](#navigation-and-index) · [LL-2 →](#ll-2-insertion-at-the-head-of-a-singly-linked-list)

### Requirement: define the representation before the operations

A **proper finite singly linked list** is a sequence of node objects reached from one reference named `head`. Each node stores a value and exactly one `next` reference.

- `head == null` represents the empty list.
- Otherwise, `head` refers to the first node.
- Following `next` visits the remaining nodes in encounter order.
- The last reachable node has `next == null`.
- This introductory card assumes the reachable chain is finite and acyclic. Cycle-aware operations appear in LL-13–LL-15.
- Node **identity** and stored **value** are different: two distinct nodes may both store `7`, and two variables may refer to the same node.

The representation does not promise contiguous memory or constant-time access by index. To reach index `i`, start at `head` and follow `next` exactly `i` times, rejecting the request if `null` appears first.

### Four requirement-clarifying examples

| # | Setup | Reachable sequence | What it proves |
|---:|---|---|---|
| 1 | `head = null` | `[]` | Empty is represented by the null reference; there is no dummy data node unless the API explicitly adds one. |
| 2 | `head → Node(42) → null` | `[42]` | A singleton is both first and last; its `next` is null. |
| 3 | three distinct nodes storing `7, 4, 7` | `[7, 4, 7]` | Duplicate values do not merge nodes; position and identity still differ. |
| 4 | `oldHead` is `5 → 8 → null`; prepend `3` | `3 → 5 → 8 → null` | The new node points at the old head. The suffix nodes are preserved by identity, not copied. |

> **Aliasing check:** if `a` and `b` both refer to the same node, changing `a.next` also changes what is observed through `b.next`. Java variables store references to objects; assignment copies the reference, not the object.

### Data picture and invariants

```mermaid
flowchart LR
    H["head"] --> A["Node A: 7"]
    A --> B["Node B: 4"]
    B --> C["Node C: 9"]
    C --> N["null"]
```

For `7 → 4 → 9`, the four representation invariants are:

1. `head` identifies Node A.
2. A, B and C are three distinct objects even if any values happen to be equal.
3. Each `next` edge preserves encounter order: A→B, B→C.
4. C terminates the proper list with `next == null`.

### Pattern recognition

Use a linked representation when the algorithm naturally carries node references and needs local splices. A known-node insertion/removal can change a constant number of links. Prefer an array-like structure when indexed access, compact storage or cache locality is the dominant requirement.

Do not casually say “linked-list insertion is O(1).” Finding the insertion position can cost O(n); only the pointer splice is O(1) once the required node reference is already known.

### Construction invariant

To build a list from left to right, maintain:

> After processing the first `k` values, `head` reaches exactly those `k` values in order, `tail` is the last reachable node when `k > 0`, and `tail.next == null`.

For each new value, allocate one node. If the list is empty, assign both `head` and `tail` to it. Otherwise set `tail.next` to the new node, then advance `tail`. The order of those two writes matters: advancing `tail` first would lose the node whose `next` must be changed.

### Exact construction trace for `[7, 4, 9]`

| Step | New node | Pointer write | `head` | `tail` | Reachable chain |
|---:|---|---|---|---|---|
| 0 | — | initialize both references | `null` | `null` | `[]` |
| 1 | A=`7` | empty case: `head = tail = A` | A | A | `7` |
| 2 | B=`4` | `A.next = B`; then `tail = B` | A | B | `7 → 4` |
| 3 | C=`9` | `B.next = C`; then `tail = C` | A | C | `7 → 4 → 9` |

Traversal then uses `current = head`. Read `current.value`, advance to `current.next`, and stop only at `null`: A/7 → B/4 → C/9 → null. Exactly three nodes are read and three `next` edges (including C→null) are examined.

### Java implementation

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class SinglyLinkedListBasics {
    private SinglyLinkedListBasics() {}

    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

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

    public static Node prepend(Node head, int value) {
        Node node = new Node(value);
        node.next = head;
        return node;
    }

    public static List<Integer> snapshot(Node head) {
        List<Integer> values = new ArrayList<>();
        for (Node current = head; current != null; current = current.next) {
            values.add(current.value);
        }
        return List.copyOf(values);
    }
}
```

The checked repository companion is [`SinglyLinkedListBasics.java`](../java/SinglyLinkedListBasics.java). Its executable harness covers the four named behaviors, null-array rejection, aliasing, 10,000 seeded arrays and a 200,000-node iterative traversal.

### Key lines to highlight

```java
tail.next = node;  // preserve encounter order by extending the old tail
tail = node;       // only then move the local tail reference
```

For constant-time prepend, the corresponding order is `node.next = head` followed by returning the new node as the new head. No suffix node is copied or mutated.

### Correctness argument

**Construction.** Initially zero values have been processed, and `head == tail == null`, so the invariant holds. For the first value, both references select the one-node chain. For every later value, `tail.next = node` appends exactly that fresh node and changes no earlier edge; moving `tail` to the node restores `tail.next == null`. By induction, after all values are processed, following `next` yields every input value exactly once and in order.

**Traversal.** Before each loop iteration, `current` is the next unreported reachable node. Reporting its value and assigning `current = current.next` advances by exactly one edge without changing the list. A finite proper list eventually reaches null, so every reachable node is reported once and the loop terminates.

**Prepend.** The fresh node becomes the only new first node, and its `next` is the former head. Therefore the old reachable sequence remains intact as the new suffix.

### Boundary conditions and failure modes

- Empty varargs build: return `null`; `snapshot(null)` returns an empty immutable list.
- Null array reference: reject it explicitly rather than confusing it with an empty array.
- Singleton: the only node must keep `next == null`.
- Duplicate/negative/extreme `int` values affect data, not topology.
- A cycle violates this card’s precondition and would make plain traversal non-terminating; use the cycle-aware cards before traversing untrusted topology.
- Sharing a suffix between two heads is legal aliasing but means pointer mutation through either view affects both lists.
- This code is not thread-safe; concurrent structural mutation needs an external synchronization/ownership contract.

### Complexity — separate navigation from mutation

| Operation | Time | Auxiliary space | Reason |
|---|---:|---:|---|
| Build `n` nodes with a maintained tail | O(n) | O(1) besides the `n` output nodes | one allocation and O(1) link work per value |
| Traverse/snapshot `n` nodes | O(n) | O(n) for the returned values; O(1) traversal state | each reachable node is visited once |
| Read index `i` | O(i), worst-case O(n) | O(1) | no random access; follow `next` |
| Prepend with the old head known | O(1) | O(1) plus one output node | two reference assignments |
| Append with only `head` known | O(n) | O(1) | first scan to the tail |
| Append with a valid `tail` reference | O(1) | O(1) plus one output node | direct tail splice |

The C++ working draft describes `forward_list` as forward-only, with constant-time insert/erase at a known position and no fast random access. Those are representation-level properties, not a promise that every linked-list API operation is constant time.

### Source and verification notes

- **Confirmed repository source:** canonical Markdown Git blob `56172d25b573e45f297bc01599e7401f3475f68b`; this pass replaces only its generic LL-1 card and preserves LL-2 onward.
- [Java Language Specification 25 §4.3.1](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.3.1) verifies object/reference/null and aliasing semantics.
- [C++ working draft `[forward.list]`](https://eel.is/c++draft/forward.list) verifies the standard singly linked container’s forward iteration, known-position update complexity and lack of fast random access.
- [OpenJDK `java.util.LinkedList` source](https://github.com/openjdk/jdk/blob/master/src/java.base/share/classes/java/util/LinkedList.java) is a production **doubly** linked comparison, not the implementation copied here; it corroborates traversal-based indexed operations and explicit structural-mutation concerns.
- References were rechecked on **2026-12-20 ET**. The requirements, examples, proof, diagram and executable harness are study-guide additions.

> **MEMORY TRICK —** A node stores data plus one road sign. `head` tells you where the road starts; `null` tells you where it ends.

### Interview follow-ups

1. What must change to maintain both `head` and `tail`, and which operations become O(1)?
2. Why can duplicate values not identify an intersection or cycle?
3. What breaks if `tail = node` executes before `tail.next = node`?
4. How would a dummy/sentinel node simplify insertion code, and what must the public empty-list contract say?
5. How would you detect a cycle before calling a traversal that assumes null termination?

[↑ Back to Index](#navigation-and-index)

---
<a id="ll-2-insertion-at-the-head-of-a-singly-linked-list"></a>
## LL-2. Insertion at the Head of a Singly Linked List

[← LL-1](#ll-1-introduction-to-singly-linked-list) · [Index](#navigation-and-index) · [LL-3 →](#ll-3-deletion-of-the-head-of-a-singly-linked-list)

### Exact contract

Given `head`, either `null` or the first node of a proper finite acyclic singly linked list, and one `int value`, return the head of a list whose first node is a **fresh object** storing `value` and whose remaining suffix is exactly the original list **by node identity**.

- `null` is a valid empty input and becomes a one-node list.
- No original node or original `next` edge may be changed.
- The operation allocates exactly one node and does not scan, copy or evaluate the suffix.
- Duplicate and extreme integer values are ordinary data; they do not affect identity or topology.
- Proper finite topology is a precondition. Validating an untrusted chain is a separate O(n) operation and must not be hidden inside an O(1) prepend claim.

### Four requirement-clarifying examples

| # | Before | Insert | After | Requirement exercised |
|---:|---|---:|---|---|
| 1 | `head = null` | `5` | `5 → null` | empty input becomes a singleton |
| 2 | `10 → 20 → null` | `7` | `7 → 10 → 20 → null` | ordinary prepend; old suffix is retained |
| 3 | two distinct nodes `4A → 4B → null` | `4` | `4N → 4A → 4B → null` | equal values do not merge node identities |
| 4 | `Integer.MAX_VALUE → null` | `Integer.MIN_VALUE` | `MIN_VALUE → MAX_VALUE → null` | values are stored, not arithmetically transformed |

### Pattern recognition and baseline

**Trigger:** “insert before the first node” when the caller already owns the `head` reference.

A wasteful baseline copies every old value into a newly allocated list after the new value. That takes O(n) time and O(n) extra nodes, destroys suffix identity, and breaks any alias that expected to observe the original nodes. Traversing to the tail is also irrelevant: the splice happens before the current first node.

The direct operation needs two facts only:

1. the new node must point to the old head;
2. the caller must adopt the new node as the returned head.

~~~mermaid
flowchart LR
  subgraph Before
    H1["head"] --> A["A: 10"]
    A --> B["B: 20"]
    B --> Z1["null"]
  end
  subgraph After
    H2["returned head"] --> N["N: 7 (fresh)"]
    N --> A2["same A: 10"]
    A2 --> B2["same B: 20"]
    B2 --> Z2["null"]
  end
~~~

### Two-write invariant

Before the operation, `oldHead` is the sole reference needed to preserve the complete old suffix. After allocation and before return:

> `newHead` is fresh, `newHead.value == value`, `newHead.next == oldHead`, and every edge reachable from `oldHead` is unchanged.

The constructor can establish both node fields at once:

~~~mermaid
flowchart TD
  A["Input: oldHead, value"] --> B["Allocate fresh Node(value, oldHead)"]
  B --> C["newHead.next is oldHead"]
  C --> D["Return newHead"]
  D --> E["Caller replaces its head reference"]
~~~

If written as two explicit assignments, link before publishing:

~~~mermaid
flowchart LR
  A["newHead = new Node(value)"] --> B["newHead.next = oldHead"]
  B --> C["head = newHead / return newHead"]
~~~

Publishing `newHead` before assigning its `next` would temporarily expose a truncated one-node list in a mutable wrapper or concurrent setting. The pure returning method avoids mutating caller state and makes the required order explicit.

### Exact pointer trace: insert `7` before `10 → 20`

| Step | `oldHead` | `newHead` | Pointer write | Reachable result from `newHead` | Old suffix changed? |
|---:|---|---|---|---|---|
| 0 | A=`10` | — | none | — | no |
| 1 | A=`10` | N=`7`, `next=null` | allocate N | `7 → null` | no |
| 2 | A=`10` | N=`7` | `N.next = A` | `7 → 10 → 20 → null` | no |
| 3 | A=`10` | N=`7` | return N | caller adopts N as head | no |

The key identity checks are `N != A`, `N.next == A`, and `A.next` still refers to the original node B.

### Java implementation

The core operation is intentionally small:

~~~java
public static Node prepend(Node head, int value) {
    return new Node(value, head);
}
~~~

A complete executable companion is [`InsertAtHead.java`](../java/InsertAtHead.java). Its node and contract are:

~~~java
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

/**
 * Returns a fresh head whose suffix is exactly the original list by identity.
 * The caller must supply null or the head of a proper finite acyclic list.
 */
public static Node prepend(Node head, int value) {
    return new Node(value, head);
}
~~~

The harness covers the four documented shapes plus alias preservation, 10,000 seeded arrays with exact old-node link checks, and a 250,001-node iterative boundary. Its cycle-detecting snapshot is test machinery, not hidden work inside `prepend`.

### Correctness proof

Let the original reachable sequence be `S`.

**Freshness.** Java class-instance creation produces a fresh node N, so N is not any node in S.

**Value.** The constructor stores the requested `value` in N.

**Suffix preservation.** The constructor assigns `N.next = oldHead`. Therefore following `next` once from N reaches the first node of S. The method writes no field of any node in S, so every original edge and node identity remains unchanged.

**Termination.** Returning N makes N the first node, followed by exactly S and then the same terminal null. Thus the result is precisely `[value] + S`, with one new node and the original suffix preserved.

The empty case is the same proof with `S = []` and `oldHead = null`; N becomes a singleton.

### Complexity and allocation accounting

| Work | Time | Auxiliary space | Output allocation |
|---|---:|---:|---:|
| `prepend(head, value)` | O(1) worst case | O(1) | exactly one node |
| validate an untrusted `n`-node topology first | O(n) | O(n) with identity tracking, or O(1) with Floyd cycle detection | none |
| snapshot the returned `n+1` values | O(n) | O(n) output | list of values |

The O(1) claim is independent of old-list length because `prepend` performs one allocation and initializes two fields. It neither follows nor rewrites an old edge.

### Boundaries, ownership and follow-ups

- **Empty/singleton:** `null` works without a branch; a singleton becomes the unchanged suffix of a two-node result.
- **Duplicates/extremes:** topology uses references, not values; no integer arithmetic occurs.
- **Aliasing:** other variables that refer to the old head continue to see the old list. They do not automatically see the new first node.
- **Shared mutable suffix:** because the result reuses old nodes, later mutation through either alias is visible through both views. Copying would require a different contract and O(n) work.
- **Maintained tail/size:** a wrapper must set `tail = newHead` only when the old list was empty and increment `size` exactly once.
- **Untrusted cycle:** either reject it in a separately named checked API or document the proper-list precondition; silently scanning would change the complexity contract.
- **Concurrency:** returning a new head does not make later shared-node mutation thread-safe. Publish the new head using the wrapper's synchronization/volatile/atomic policy when multiple threads participate.
- **Removal symmetry:** LL-3 deletes the head by returning `head.next`; unlike prepend, it creates no node and must define what happens to the removed node's link.

> **Memory trick:** **NEW POINTS TO OLD; RETURN NEW.** Never walk to the tail for a head insertion.

### Current primary references

- [Java Language Specification 25 §4.3.1 — Objects and reference identity](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.3.1)
- [Java Language Specification 25 §15.9 — Class instance creation](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.9)
- [OpenJDK `LinkedList.linkFirst`](https://github.com/openjdk/jdk/blob/master/src/java.base/share/classes/java/util/LinkedList.java) — a production doubly linked comparison that also links a fresh node before the former first node
- [C++ working draft `[forward.list]`](https://eel.is/c++draft/forward.list) — standard forward-list front insertion and constant-time known-position modification

### Source provenance

- **Selected source:** repository canonical Markdown Git blob `a236e4b3f3644e870751693fa9a10d1777a54055`.
- **Processed boundary:** original LL-2 lines 252–346, 4,899 UTF-8 bytes, SHA-256 `db1b2b68008094dfd0021c58484be14450cdae87b9c5866678bcb5136faa1bf1`.
- A fresh Library content search found no matching Linked List source; unrelated Stack/Queue, Tree and master-instruction results were not treated as content sources.
- Only LL-2 was replaced. LL-1 and LL-3 onward were preserved, so no duplicate or historical guide was created.
- References were rechecked on **2026-12-20 ET**. Requirements, examples, traces, diagrams, proof and executable harness are study-guide additions.

### Interview follow-ups

1. How does the operation change when a wrapper also stores `tail` and `size`?
2. When would a sentinel/dummy head be preferable, and what does the public `head` mean then?
3. How would an immutable persistent-list node remove the shared-mutation risk?
4. What would a checked prepend API validate, and why is its complexity no longer O(1)?
5. Why is `newHead.next = oldHead` an identity-preserving link rather than a copy?

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-3-deletion-of-the-head-of-a-singly-linked-list"></a>
## LL-3. Deletion of the Head of a Singly Linked List

[← LL-2](#ll-2-insertion-at-the-head-of-a-singly-linked-list) · [Index](#navigation-and-index) · [LL-4 →](#ll-4-find-the-length-of-a-linked-list)

### Exact contract

Given `head`, a reference to the first node of a proper finite singly linked list, return the head of the list after removing its first node.

- If `head == null`, return `null`.
- If the list has one node, return `null`.
- Otherwise return the **same node object** that was `head.next` before the call.
- Every node in the suffix keeps its value, identity, order and `next` reference.
- The primary Java contract is non-owning: it changes no node field. The old head is excluded because callers continue from the returned reference.
- Values—including duplicates and integer extremes—do not affect the operation.

The caller must assign or otherwise use the return value. Calling `deleteHead(head)` and discarding its result cannot change the caller's local `head` variable.

### Four requirement-clarifying examples

| # | Input / aliases | Returned list | Requirement exercised |
|---:|---|---|---|
| 1 | `head = null` | `null` | empty-list extension |
| 2 | `42 → null` | `null` | removing the only reachable node |
| 3 | `10 → 20 → 30 → null` | the original `20` node: `20 → 30 → null` | identity-preserving suffix |
| 4 | `MAX → MAX → MIN → null` | the second original node: `MAX → MIN → null` | values and duplicates are irrelevant |

The fourth example deletes one node, not “the first occurrence of a value.” This operation is positional.

### Pointer picture and ownership boundary

Before:

~~~mermaid
flowchart LR
  H["caller head"] --> A["A: 10"]
  A --> B["B: 20"]
  B --> C["C: 30"]
  C --> N["null"]
~~~

Evaluate `successor = head.next`, then return that reference:

~~~mermaid
flowchart LR
  R["returned head"] --> B["B: 20"]
  B --> C["C: 30"]
  C --> N["null"]
  O["old-head alias, if retained"] --> A["A: 10"]
  A -. "unchanged next" .-> B
~~~

The logical list is defined by reachability from the returned head, so `A` is no longer in that list. If some other variable still refers to `A`, Java object identity makes that alias observable; the non-owning API therefore does not mutate `A.next`.

### Pattern recognition: replace the entry reference

The first node is already known. There is no predecessor to find and no scan to perform.

~~~mermaid
flowchart TD
  S{"head == null?"} -->|"yes"| E["return null"]
  S -->|"no"| R["return head.next"]
  R --> I["suffix identities and links are unchanged"]
~~~

> **Invariant:** the returned reference is exactly the first node of the original suffix, and every link reachable from that reference is unchanged.

A traversal, dummy node, stack, recursion or value comparison adds work without changing the answer.

### Baseline versus direct operation

A mistaken baseline may copy values into a new list or traverse from the second node to rebuild the suffix. That costs O(n), destroys node identity, and can break external aliases.

The direct solution reads one field and returns one reference. It is O(1), preserves all suffix nodes, and makes no partial mutation that could leave the list corrupted.

### Exact trace

For `10 → 20 → 30 → null`:

| Step | `head` | Expression / state | Why |
|---:|---|---|---|
| 0 | node `A(10)` | `A.next == B(20)` | establish the original first edge |
| 1 | `A` | evaluate `head == null` as false | safe before dereferencing |
| 2 | `A` | evaluate `head.next` as reference `B` | identify the entire retained suffix |
| 3 | unchanged | return `B` | caller's new traversal starts at the old second node |
| 4 | `B` at caller | `B.next == C` and `C.next == null` | prove suffix links were preserved |

There is no pointer write. The only required caller transition is `head = deleteHead(head)`.

### Interview-ready Java

~~~java
static Node deleteHead(Node head) {
    return head == null ? null : head.next;
}

// Caller:
head = deleteHead(head);
~~~

The executable companion is [`DeleteHead.java`](../java/DeleteHead.java). Its tests compare references with `==`, not node values, and snapshot every original `next` link before the call.

### Optional owning/detaching variant

Some APIs promise that a removed node is detached before it is handed to an object pool or returned separately:

~~~java
static Node deleteHeadAndDetach(Node head) {
    if (head == null) {
        return null;
    }
    Node successor = head.next; // save reachability first
    head.next = null;           // detach only under an owning contract
    return successor;
}
~~~

This variant has the same returned list but a different alias-visible side effect. Do not detach implicitly when callers may retain or share the old head. Java also has no C++-style `delete` statement; unlinking and object reclamation are separate concerns.

### Correctness proof

Consider the two possible input states.

**Empty list.** `head == null`, so the method returns `null`. Removing the first node from an empty list leaves the empty list.

**Non-empty list.** Let the original list be `head = v0 → v1 → ... → vk`, where `v1` is `null` when `k = 0`. Removing `v0` leaves exactly the suffix beginning at `v1`. The method returns `head.next`, which is that exact reference. Because it writes no node field, every value, identity and link in the suffix is unchanged.

Both cases satisfy the contract; therefore `deleteHead` is correct.

### Complexity and resource accounting

| Operation | Time | Auxiliary space | Node allocation | Link writes |
|---|---:|---:|---:|---:|
| direct non-owning deletion | O(1) | O(1) | 0 | 0 |
| explicit detaching variant | O(1) | O(1) | 0 | 1 |
| copy/rebuild mistake | O(n) | O(n) | n−1 | n−2 |

The O(1) result depends on having the head reference. Deleting a node at an unknown position first requires locating its predecessor, which can take O(n).

### Boundaries, traps and follow-ups

- Check `head` before reading `head.next`.
- Store or assign the returned reference; Java passes the reference value into the method, not the caller's variable itself.
- A singleton's successor is `null`, so no special traversal is needed.
- Compare node references when proving identity preservation; equal values can belong to different nodes.
- Do not copy the suffix: deletion should preserve existing node objects.
- Decide whether the removed node stays linked for aliases or is explicitly detached; document that ownership policy.
- A circular list uses the same local successor step, but “the returned finite suffix” and reclamation contracts no longer apply without additional cycle policy.
- In concurrent code, changing a shared head requires synchronization or an atomic compare-and-set loop; this local method alone is not a thread-safe container operation.
- A persistent/immutable list naturally returns the tail and retains the old version; a uniquely owned mutable list may detach the old node.
- Deleting the tail or a value is a different problem because the predecessor is not directly available in a singly linked list.

> **Memory trick:** **HEAD OUT, NEXT IN. RETURN THE ORIGINAL SUFFIX.**

### Current primary references

- [Take U Forward — Deletion of the head of LL](https://takeuforward.org/practice/dsa/deletion-of-the-head-of-ll) — current judge contract and canonical examples.
- [Take U Forward — Singly Linked List: Structure and Basic Operations](https://takeuforward.org/blogs/data-structure-and-algorithm/singly-linked-list) — head-deletion algorithm, empty/singleton handling and O(1) bounds.
- [Java Language Specification `4.3.1 — Objects](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.3.1) — multiple references may denote the same object.
- [Java Language Specification `15.21.3 — Reference Equality](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.21.3) — `==` is true when references denote the same object or are both null.

### Source provenance

- **Selected source:** repository canonical `study-guides/striver-dsa/linked-list/markdown/Striver_LinkedList_FINAL_Deep_Dive.md` at Git blob `117b70f40dadc0f42de38f6fa311acf4aad7b36d`. A fresh Library content search found no matching Linked List study source; unrelated Stack/Queue, Tree, Graph and instruction files were not treated as sources.
- **Processed boundary:** only original LL-3 lines 441–534, 4,894 UTF-8 bytes, SHA-256 `32a6e28555e19ecb13fc63dccb9cfec8a6264ffa030d0a041c43b7d2a30daee2`.
- The original card was a generic placeholder. Its useful O(1) head-splice direction was retained; unrelated graph/queue wording, generic repeated-work advice and the empty Java template were replaced.
- LL-1, LL-2 and LL-4 onward remain intact. No duplicate guide was created.
- References were rechecked on **2026-12-21 ET**. Examples, traces, diagrams, alias policy, proof and the adversarial harness are repository enrichment.

### Interview follow-ups

1. Why must the caller use the returned reference?
2. When should the old head's `next` field be cleared?
3. Why is value equality insufficient to verify this operation?
4. What changes for a doubly linked, circular or persistent list?
5. How would an atomic shared-head deletion handle compare-and-set failure?

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-4-find-the-length-of-a-linked-list"></a>
## LL-4. Find the Length of a Linked List

[← LL-3](#ll-3-deletion-of-the-head-of-a-singly-linked-list) · [Index](#navigation-and-index) · [LL-5 →](#ll-5-search-an-element-in-a-linked-list)

### Exact contract

Given a reference to the head of a stable, acyclic singly linked list, return the number of node objects reached by following `next` until `null`. Return 0 for a null head. Count the starting node and the tail, but not the null terminator. Values are irrelevant: distinct nodes with equal values count separately. Do not change any node or link. If the supplied reference points into a larger chain, count only the suffix reachable from it.

| Supplied head | Count | What it tests |
|---|---:|---|
| `null` | 0 | no node to count |
| `[8]` | 1 | the tail itself counts |
| `[4,4,9]` | 3 | repeated values still occupy separate nodes |
| node `B` in `A(1) → B(5) → C(6)` | 2 | only the reachable suffix counts |

~~~mermaid
flowchart LR
  A["A: 1"] --> B["B: 5 (supplied head)"]
  B --> C["C: 6"]
  C --> N["null"]
~~~

Starting at B never reaches A. Null is a stopping condition, not a fourth node.

### Pattern recognition and baseline

**Trigger:** “how many nodes?” and only a head reference, with no stored size. Walk once using a cursor and a counter. No rewiring is needed. A recursive baseline returns `1 + length(node.next)` with null as the base case; it visits the same nodes but consumes linear call-stack space. The iterative version retains only the current reference and the count.

~~~mermaid
flowchart TD
  I["cursor = head, count = 0"] --> C{"cursor is null?"}
  C -->|yes| R["return count"]
  C -->|no| S["count this node"]
  S --> N["advance cursor to next"]
  N --> C
~~~

### Exact trace for repeated values

Let distinct objects A, B, and C hold values 4, 4, and 9 respectively.

| Before the test | Count | Action | Next state |
|---|---:|---|---|
| A | 0 | count A | B, 1 |
| B | 1 | count B even though its value equals A's | C, 2 |
| C | 2 | count the tail | null, 3 |
| null | 3 | stop | return 3 |

Checking `current.next != null` instead would skip C and can dereference null on an empty input.

### Java implementation and cycle boundary

~~~java
static int length(Node head) {
    int count = 0;
    for (Node current = head; current != null; current = current.next) {
        count = Math.incrementExact(count);
    }
    return count;
}
~~~

`Node` has a `Node next` field; the value field is not needed by this method. The increment counts the current non-null node, and the update expression advances once. The judge's size bound fits in an `int`; the companion uses `Math.incrementExact` so a larger caller cannot get a silently wrapped result.

The runnable [LinkedListLength.java](../java/LinkedListLength.java) also provides `checkedLength` for callers that cannot guarantee acyclicity. It runs Floyd's identity-based cycle check first, then counts only if the check succeeds. A reachable cycle is rejected with `IllegalArgumentException`; the judge method assumes it cannot occur. Both methods require stable links during the call, even when checked.

~~~mermaid
flowchart LR
  A["A"] --> B["B"]
  B --> C["C"]
  C --> D["D"]
  D --> B
~~~

For this malformed chain, the slow/fast identities after the first three moves are `(B,C)`, `(C,B)`, and `(D,D)`. The meeting rejects the cycle before the count pass. Compare references, not values: two equal-valued nodes at different positions do not constitute a meeting. Once both pointers are inside a cycle, the fast pointer closes the modular gap by one node per iteration, guaranteeing a meeting.

### Correctness and complexity

**Invariant:** at the loop test, `count` equals the number of nodes already visited and `current` is the first uncounted node, or null if there is none. Initially no nodes are visited and the cursor is at the head. A non-null iteration counts exactly that node and advances to the next; acyclicity ensures it was not already counted. When the cursor reaches null, the entire reachable chain has been counted.

| Method | Time | Extra space | Input boundary |
|---|---|---|---|
| Recursive count | O(n) | O(n) stack | acyclic; deep chains risk stack exhaustion |
| Iterative count | Θ(n) for nonempty inputs | O(1) | caller guarantees a null-terminated chain |
| Checked count | O(n) | O(1) | rejects a reachable cycle; no link changes |

Without cached size, an exact count must inspect the tail link: two chains can look identical up to that link but differ by an additional node. Repeated size queries can be O(1) in a list wrapper that owns all mutations and maintains its size; that metadata does not give the size of an arbitrary interior reference.

### Primary references and source provenance

- [Take U Forward — Find the length of the Linked List](https://takeuforward.org/practice/dsa/find-the-length-of-the-linked-list): head-only input and node-count contract, including zero-node inputs.
- [Java SE 25 JLS §15.21.3](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.21.3): reference equality for the cycle check.
- [Java SE 25 Math.incrementExact](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Math.html#incrementExact(int)): counter overflow behavior.
- Selected canonical Markdown Git blob `289102e75de7501bfd1b23c8f99c22dbaebd450d`; replaced only LL-4 lines 622–716 (4,860 UTF-8 bytes, SHA-256 `cdc7d02e733ad93f9c69f90696b2ef7e9f84e1840a7fae430d431f46076af2be`). A fresh Library search did not surface a comparable lesson; unrelated workbooks and authoring instructions were not substituted. The examples, traces, diagrams and checked API are repository enrichment. References checked 2026-12-25 ET.

### Interview follow-ups

1. Why does testing `current.next` undercount the chain?
2. When does a maintained size field outperform traversal, and who must own mutations?
3. How would the contract change if asked to count distinct reachable nodes in a cyclic list instead of rejecting cycles?

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-5-search-an-element-in-a-linked-list"></a>
## LL-5. Search an Element in a Linked List

[← LL-4](#ll-4-find-the-length-of-a-linked-list) · [Index](#navigation-and-index) · [LL-6 →](#ll-6-introduction-to-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Search an Element in a Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-6-introduction-to-doubly-linked-list"></a>
## LL-6. Introduction to Doubly Linked List

[← LL-5](#ll-5-search-an-element-in-a-linked-list) · [Index](#navigation-and-index) · [LL-7 →](#ll-7-insert-before-head-in-a-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Introduction to Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-7-insert-before-head-in-a-doubly-linked-list"></a>
## LL-7. Insert Before Head in a Doubly Linked List

[← LL-6](#ll-6-introduction-to-doubly-linked-list) · [Index](#navigation-and-index) · [LL-8 →](#ll-8-delete-head-of-a-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Insert Before Head in a Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-8-delete-head-of-a-doubly-linked-list"></a>
## LL-8. Delete Head of a Doubly Linked List

[← LL-7](#ll-7-insert-before-head-in-a-doubly-linked-list) · [Index](#navigation-and-index) · [LL-9 →](#ll-9-reverse-a-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Delete Head of a Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-9-reverse-a-doubly-linked-list"></a>
## LL-9. Reverse a Doubly Linked List

[← LL-8](#ll-8-delete-head-of-a-doubly-linked-list) · [Index](#navigation-and-index) · [LL-10 →](#ll-10-middle-of-a-linked-list-tortoise-hare)

### Detailed question understanding

**What is the problem/lesson asking?** Reverse a Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer reversal

> **KEY INTUITION —** Save next before overwriting cur.next; then flip and advance.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) iterative auxiliary space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE → FLIP → ADVANCE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-10-middle-of-a-linked-list-tortoise-hare"></a>
## LL-10. Middle of a Linked List — Tortoise/Hare

[← LL-9](#ll-9-reverse-a-doubly-linked-list) · [Index](#navigation-and-index) · [LL-11 →](#ll-11-reverse-a-linked-list-iterative)

### Detailed question understanding

**What is the problem/lesson asking?** Middle of a Linked List — Tortoise/Hare. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `1→2→3→4→5` | `3` | odd length |
| 2 | `1→2→3→4→5→6` | `4` | second-middle convention |
| 3 | `1` | `1` | single |

### Pattern recognition

**Primary pattern:** Two pointers

> **KEY INTUITION —** Use a speed ratio or fixed gap so position is inferred without a preliminary length pass.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
static Node middle(Node head){
    Node slow=head, fast=head;
    while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
    }
    return slow;
}
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DISTANCE INVARIANT REPLACES A LENGTH ARRAY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-11-reverse-a-linked-list-iterative"></a>
## LL-11. Reverse a Linked List — Iterative

[← LL-10](#ll-10-middle-of-a-linked-list-tortoise-hare) · [Index](#navigation-and-index) · [LL-12 →](#ll-12-reverse-a-linked-list-recursive)

### Detailed question understanding

**What is the problem/lesson asking?** Reverse a Linked List — Iterative. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer reversal

> **KEY INTUITION —** Save next before overwriting cur.next; then flip and advance.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
static Node reverse(Node head){
    Node prev=null, cur=head;
    while(cur!=null){
        Node next=cur.next; // save suffix
        cur.next=prev;      // flip
        prev=cur;
        cur=next;           // advance
    }
    return prev;
}
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) iterative auxiliary space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE → FLIP → ADVANCE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-12-reverse-a-linked-list-recursive"></a>
## LL-12. Reverse a Linked List — Recursive

[← LL-11](#ll-11-reverse-a-linked-list-iterative) · [Index](#navigation-and-index) · [LL-13 →](#ll-13-detect-a-loop-in-a-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Reverse a Linked List — Recursive. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer reversal

> **KEY INTUITION —** Save next before overwriting cur.next; then flip and advance.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) iterative auxiliary space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE → FLIP → ADVANCE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-13-detect-a-loop-in-a-linked-list"></a>
## LL-13. Detect a Loop in a Linked List

[← LL-12](#ll-12-reverse-a-linked-list-recursive) · [Index](#navigation-and-index) · [LL-14 →](#ll-14-find-the-starting-point-of-a-loop)

### Detailed question understanding

**What is the problem/lesson asking?** Detect a Loop in a Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Floyd cycle reasoning

> **KEY INTUITION —** Inside a cycle, fast gains one position per round relative to slow, making a meeting inevitable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** RELATIVE SPEED REVEALS PERIODIC STRUCTURE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-14-find-the-starting-point-of-a-loop"></a>
## LL-14. Find the Starting Point of a Loop

[← LL-13](#ll-13-detect-a-loop-in-a-linked-list) · [Index](#navigation-and-index) · [LL-15 →](#ll-15-find-the-length-of-a-loop)

### Detailed question understanding

**What is the problem/lesson asking?** Find the Starting Point of a Loop. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Floyd cycle reasoning

> **KEY INTUITION —** Inside a cycle, fast gains one position per round relative to slow, making a meeting inevitable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** RELATIVE SPEED REVEALS PERIODIC STRUCTURE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-15-find-the-length-of-a-loop"></a>
## LL-15. Find the Length of a Loop

[← LL-14](#ll-14-find-the-starting-point-of-a-loop) · [Index](#navigation-and-index) · [LL-16 →](#ll-16-check-if-a-linked-list-is-a-palindrome)

### Detailed question understanding

**What is the problem/lesson asking?** Find the Length of a Loop. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Floyd cycle reasoning

> **KEY INTUITION —** Inside a cycle, fast gains one position per round relative to slow, making a meeting inevitable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** RELATIVE SPEED REVEALS PERIODIC STRUCTURE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-16-check-if-a-linked-list-is-a-palindrome"></a>
## LL-16. Check if a Linked List is a Palindrome

[← LL-15](#ll-15-find-the-length-of-a-loop) · [Index](#navigation-and-index) · [LL-17 →](#ll-17-segregate-odd-and-even-indexed-nodes)

### Detailed question understanding

**What is the problem/lesson asking?** Check if a Linked List is a Palindrome. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Middle + reverse half

> **KEY INTUITION —** Find the midpoint, reverse only the second half, compare, then restore if the caller expects the original list.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) auxiliary space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** MIDDLE → REVERSE HALF → COMPARE → RESTORE.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-17-segregate-odd-and-even-indexed-nodes"></a>
## LL-17. Segregate Odd and Even Indexed Nodes

[← LL-16](#ll-16-check-if-a-linked-list-is-a-palindrome) · [Index](#navigation-and-index) · [LL-18 →](#ll-18-remove-the-n-th-node-from-the-end)

### Detailed question understanding

**What is the problem/lesson asking?** Segregate Odd and Even Indexed Nodes. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-18-remove-the-n-th-node-from-the-end"></a>
## LL-18. Remove the N-th Node from the End

[← LL-17](#ll-17-segregate-odd-and-even-indexed-nodes) · [Index](#navigation-and-index) · [LL-19 →](#ll-19-delete-the-middle-node)

### Detailed question understanding

**What is the problem/lesson asking?** Remove the N-th Node from the End. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Two pointers

> **KEY INTUITION —** Use a speed ratio or fixed gap so position is inferred without a preliminary length pass.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DISTANCE INVARIANT REPLACES A LENGTH ARRAY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-19-delete-the-middle-node"></a>
## LL-19. Delete the Middle Node

[← LL-18](#ll-18-remove-the-n-th-node-from-the-end) · [Index](#navigation-and-index) · [LL-20 →](#ll-20-sort-a-linked-list-merge-sort)

### Detailed question understanding

**What is the problem/lesson asking?** Delete the Middle Node. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Two pointers

> **KEY INTUITION —** Use a speed ratio or fixed gap so position is inferred without a preliminary length pass.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
static Node middle(Node head){
    Node slow=head, fast=head;
    while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
    }
    return slow;
}
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(1) space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DISTANCE INVARIANT REPLACES A LENGTH ARRAY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-20-sort-a-linked-list-merge-sort"></a>
## LL-20. Sort a Linked List — Merge Sort

[← LL-19](#ll-19-delete-the-middle-node) · [Index](#navigation-and-index) · [LL-21 →](#ll-21-sort-a-linked-list-of-0s-1s-and-2s-by-changing-links)

### Detailed question understanding

**What is the problem/lesson asking?** Sort a Linked List — Merge Sort. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Divide and merge

> **KEY INTUITION —** Linked lists split with slow/fast and merge by pointer splicing without array-style shifting.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n log n) time; O(log n) balanced recursion.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** LINKED LIST SORT → MERGE SORT.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-21-sort-a-linked-list-of-0s-1s-and-2s-by-changing-links"></a>
## LL-21. Sort a Linked List of 0s, 1s and 2s by Changing Links

[← LL-20](#ll-20-sort-a-linked-list-merge-sort) · [Index](#navigation-and-index) · [LL-22 →](#ll-22-intersection-point-of-two-y-shaped-linked-lists)

### Detailed question understanding

**What is the problem/lesson asking?** Sort a Linked List of 0s, 1s and 2s by Changing Links. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-22-intersection-point-of-two-y-shaped-linked-lists"></a>
## LL-22. Intersection Point of Two Y-Shaped Linked Lists

[← LL-21](#ll-21-sort-a-linked-list-of-0s-1s-and-2s-by-changing-links) · [Index](#navigation-and-index) · [LL-23 →](#ll-23-add-1-to-a-number-represented-by-a-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Intersection Point of Two Y-Shaped Linked Lists. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-23-add-1-to-a-number-represented-by-a-linked-list"></a>
## LL-23. Add 1 to a Number Represented by a Linked List

[← LL-22](#ll-22-intersection-point-of-two-y-shaped-linked-lists) · [Index](#navigation-and-index) · [LL-24 →](#ll-24-add-two-numbers-represented-by-linked-lists)

### Detailed question understanding

**What is the problem/lesson asking?** Add 1 to a Number Represented by a Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-24-add-two-numbers-represented-by-linked-lists"></a>
## LL-24. Add Two Numbers Represented by Linked Lists

[← LL-23](#ll-23-add-1-to-a-number-represented-by-a-linked-list) · [Index](#navigation-and-index) · [LL-25 →](#ll-25-delete-all-occurrences-of-a-key-in-a-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Add Two Numbers Represented by Linked Lists. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-25-delete-all-occurrences-of-a-key-in-a-doubly-linked-list"></a>
## LL-25. Delete All Occurrences of a Key in a Doubly Linked List

[← LL-24](#ll-24-add-two-numbers-represented-by-linked-lists) · [Index](#navigation-and-index) · [LL-26 →](#ll-26-find-pairs-with-a-given-sum-in-a-sorted-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Delete All Occurrences of a Key in a Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-26-find-pairs-with-a-given-sum-in-a-sorted-doubly-linked-list"></a>
## LL-26. Find Pairs with a Given Sum in a Sorted Doubly Linked List

[← LL-25](#ll-25-delete-all-occurrences-of-a-key-in-a-doubly-linked-list) · [Index](#navigation-and-index) · [LL-27 →](#ll-27-remove-duplicates-from-a-sorted-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Find Pairs with a Given Sum in a Sorted Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-27-remove-duplicates-from-a-sorted-doubly-linked-list"></a>
## LL-27. Remove Duplicates from a Sorted Doubly Linked List

[← LL-26](#ll-26-find-pairs-with-a-given-sum-in-a-sorted-doubly-linked-list) · [Index](#navigation-and-index) · [LL-28 →](#ll-28-reverse-nodes-in-groups-of-k)

### Detailed question understanding

**What is the problem/lesson asking?** Remove Duplicates from a Sorted Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-28-reverse-nodes-in-groups-of-k"></a>
## LL-28. Reverse Nodes in Groups of K

### Requirement and examples

Reverse the **nodes** in each complete consecutive block of `k`. Preserve a final incomplete block. Values stay inside their original node objects; reconnect `next` links. Assume an acyclic singly linked list; reject `k <= 0`.

| List | k | Result |
|---|---:|---|
| `1 → 2 → 3 → 4 → 5` | 2 | `2 → 1 → 4 → 3 → 5` |
| `1 → 2 → 3 → 4 → 5` | 3 | `3 → 2 → 1 → 4 → 5` |
| `1 → 2 → … → 10` | 4 | `4 → 3 → 2 → 1 → 8 → 7 → 6 → 5 → 9 → 10` |
| empty or singleton | 1 | unchanged |

Some platforms reverse the incomplete block too. That is a different contract; this code follows the canonical k-group statement.

### Baseline and optimized pointer invariant

Collecting node references in an array makes reversal easy but costs `O(n)` extra space. Instead use a dummy head and three boundaries: `before` precedes the group, `last` is its kth node, and `after = last.next`. Locate `last` **before modifying links**; if fewer than k nodes remain, stop.

Reverse until `curr == after`, initializing `prev = after` so the old first node already connects to the suffix. Once reversal finishes, connect `before.next` to `last`; the old first node becomes `before` for the next group. The processed prefix consists of complete reversed blocks and is connected to the untouched suffix. Temporary reversal may detach nodes from the original head, but `curr` and saved `next` keep all remaining nodes reachable by local references.

### Dry run: ten nodes, k=4

For the first group: `before=dummy`, `last=4`, `after=5`, `prev=5`, `curr=1`.

| Step | Saved next | Link written | prev / curr afterwards |
|---:|---:|---|---|
| 1 | 2 | `1.next=5` | 1 / 2 |
| 2 | 3 | `2.next=1` | 2 / 3 |
| 3 | 4 | `3.next=2` | 3 / 4 |
| 4 | 5 | `4.next=3` | 4 / 5 |

Now `dummy.next=4` and `before=1`. Find four nodes after 1: `5,6,7,8`. Reverse them with `after=9`; reconnect `1.next=8`, then `before=5`. Only `9,10` remain, so the completeness scan returns null and leaves both unchanged.

### Complete Java implementation

```java
public final class ReverseGroups {
    public static final class Node {
        public final int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }
    public static Node reverseKGroup(Node head, int k) {
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
        if (head == null || k == 1) return head;
        Node dummy = new Node(0);
        dummy.next = head;
        Node before = dummy;
        while (true) {
            Node last = before;
            for (int i = 0; i < k && last != null; i++) last = last.next;
            if (last == null) return dummy.next;
            Node after = last.next;
            Node oldFirst = before.next;
            Node prev = after, curr = oldFirst;
            while (curr != after) {
                Node next = curr.next; // save before overwriting
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            before.next = last;
            before = oldFirst;
        }
    }
}
```

### Correctness and operation count

Each inner iteration reverses exactly one original group edge while retaining the next unreversed node. After k iterations, `prev=last` and the group's old head points to `after`. Splicing restores the outer invariant. A failed completeness check writes nothing, which proves the suffix rule. Each node participates in at most a group scan and a reversal, with one final suffix scan: `O(n)` time and `O(1)` auxiliary space.

### Mistakes, boundaries, and follow-ups

Saving `next` after overwriting `curr.next` loses the remaining list. Moving `before` to the new head skips the wrong number of nodes; move it to the **old** head, now the tail. Check null input, k=1, k greater than length, exact multiples, duplicates, and identity preservation. Memoization has no overlapping subproblems here. Follow-ups: reverse every alternate group, reverse only `[left,right]`, and reverse incomplete groups under a changed contract. Memory cue: **prove k exist, save after, reverse, splice, move to old head**.

Source: [canonical problem and remainder semantics](https://leetcode.com/problems/reverse-nodes-in-k-group/). Pointer proof and ten-node dry run are added explanations.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-29-rotate-a-linked-list"></a>
## LL-29. Rotate a Linked List

[← LL-28](#ll-28-reverse-nodes-in-groups-of-k) · [Index](#navigation-and-index) · [LL-30 →](#ll-30-flatten-a-multi-level-sorted-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Rotate a Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-30-flatten-a-multi-level-sorted-linked-list"></a>
## LL-30. Flatten a Multi-Level Sorted Linked List

[← LL-29](#ll-29-rotate-a-linked-list) · [Index](#navigation-and-index) · [LL-31 →](#ll-31-clone-a-linked-list-with-next-and-random-pointers)

### Detailed question understanding

**What is the problem/lesson asking?** Flatten a Multi-Level Sorted Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Pointer invariant

> **KEY INTUITION —** Before overwriting a link, preserve any suffix that would otherwise become unreachable.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**Finding position can be O(n); splicing a known node is O(1).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** SAVE THE LINK YOU ARE ABOUT TO DESTROY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="ll-31-clone-a-linked-list-with-next-and-random-pointers"></a>
## LL-31. Clone a Linked List with Next and Random Pointers

[← LL-30](#ll-30-flatten-a-multi-level-sorted-linked-list) · [Index](#navigation-and-index)

### Detailed question understanding

**What is the problem/lesson asking?** Clone a Linked List with Next and Random Pointers. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Object correspondence

> **KEY INTUITION —** A deep copy needs a stable original→copy relation, stored in a map or encoded temporarily by interleaving.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Draw node objects and arrows. Before every pointer write, record the suffix/reference that would be lost if you had not saved it.

For interview practice, include at least four snapshots: initial state, first nontrivial state change, the state where the central invariant does real work, and final state. Explain **why each mutation occurred**, not merely what the values became.

### Java implementation / template

```java
// Card-specific Java implementation is expanded during the scheduled deepening pass.
// Interview discipline:
// 1) define the state/invariant,
// 2) implement exactly one valid transition,
// 3) test empty/single/duplicate/extreme cases,
// 4) use long for sums/distances when constraints can overflow int.
```

### Key line to highlight

Find the line that changes the invariant: the monotonic `while`, a graph relaxation `if`, a pointer splice, a recursive return combination, or a HashMap lookup/update. Explain what would break if its comparison or ordering changed.

### Correctness checklist

1. State the invariant before the loop/recursion.
2. Show it is true initially.
3. Show every transition preserves it.
4. Explain why the terminal state implies the requested answer.
5. For greedy algorithms, identify the exchange/cut/monotonic argument that makes the local choice safe.

### Boundary conditions

- empty/null input when the platform permits it;
- one element/node/state;
- duplicates and strict-versus-nonstrict comparisons;
- monotone/skewed/disconnected shape where relevant;
- overflow in sums, products, distances and path counts—prefer `long` when needed;
- value vs index vs node identity;
- online/streaming input versus offline preprocessing;
- repeated queries may justify preprocessing that a one-shot query does not.

### Complexity — derive it instead of memorizing it

**O(n) time; O(n) map or O(1) interleaving auxiliary space.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DEEP COPY NEEDS OLD→NEW IDENTITY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

## Final Revision

### What I must be able to do without notes

1. Explain the requirement before naming the algorithm.
2. State the invariant in one sentence.
3. Produce a dry run with visible state transitions.
4. Explain exactly why brute force repeats work.
5. Derive time/space complexity from operation counts.
6. Name edge cases that change strictness, ownership or reachability.
7. Explain whether memoization is useful and what the memo key would be.
8. Give at least two related problems using the same pattern.

### Source hierarchy used for continued enrichment

1. Take U Forward / Striver A2Z and official topic pages for course spine.
2. CP-Algorithms for graph/data-structure invariants, proofs and complexity.
3. Oracle/OpenJDK for Java collection behavior.
4. Canonical problem statements (e.g. LeetCode/GFG) for variants and test semantics.
5. Clearly labeled added study explanations for intuition, memory tricks and extra dry runs.

[↑ Navigation and Index](#navigation-and-index)
