# HashMap & Hashing — Deep Study Guide

## Navigation and Index

> Use this as the home page for the book. Every card ends with a return link.

| ID | Topic | Jump |
|---|---|---|
| **H-1** | Contains Duplicate | [Jump](#h-1-contains-duplicate) |
| **H-2** | Frequency Count / Majority Element | [Jump](#h-2-frequency-count-majority-element) |
| **H-3** | Two Sum | [Jump](#h-3-two-sum) |
| **H-4** | Valid Anagram | [Jump](#h-4-valid-anagram) |
| **H-5** | Intersection of Two Arrays | [Jump](#h-5-intersection-of-two-arrays) |
| **H-6** | First Unique Character | [Jump](#h-6-first-unique-character) |
| **H-7** | Isomorphic Strings | [Jump](#h-7-isomorphic-strings) |
| **H-8** | Group Anagrams | [Jump](#h-8-group-anagrams) |
| **H-9** | Longest Consecutive Sequence | [Jump](#h-9-longest-consecutive-sequence) |
| **H-10** | Subarray Sum Equals K | [Jump](#h-10-subarray-sum-equals-k) |
| **H-11** | Longest Subarray with Sum Zero | [Jump](#h-11-longest-subarray-with-sum-zero) |
| **H-12** | Count Subarrays with XOR K | [Jump](#h-12-count-subarrays-with-xor-k) |
| **H-13** | 4Sum II — Meet in the Middle with HashMap | [Jump](#h-13-4sum-ii-meet-in-the-middle-with-hashmap) |
| **H-14** | Top K Frequent Elements | [Jump](#h-14-top-k-frequent-elements) |
| **H-15** | Longest Substring Without Repeating Characters | [Jump](#h-15-longest-substring-without-repeating-characters) |
| **H-16** | Minimum Window Substring | [Jump](#h-16-minimum-window-substring) |
| **H-17** | Valid Sudoku | [Jump](#h-17-valid-sudoku) |
| **H-18** | Insert Delete GetRandom O(1) — RandomizedSet | [Jump](#h-18-insert-delete-getrandom-o-1-randomizedset) |
| **H-19** | LRU Cache — HashMap + Doubly Linked List | [Jump](#h-19-lru-cache-hashmap-doubly-linked-list) |
| **H-20** | Path Sum III — HashMap Inside a Tree DFS | [Jump](#h-20-path-sum-iii-hashmap-inside-a-tree-dfs) |
| **H-21** | Copy List with Random Pointer — HashMap Object Mapping | [Jump](#h-21-copy-list-with-random-pointer-hashmap-object-mapping) |
| **H-22** | All O(1) Data Structure — HashMap + Frequency Bucket List | [Jump](#h-22-all-o-1-data-structure-hashmap-frequency-bucket-list) |
| **H-23** | Longest Subarray with Sum K | [Jump](#h-23-longest-subarray-with-sum-k) |
| **H-24** | Contiguous Array — Equal 0s and 1s | [Jump](#h-24-contiguous-array-equal-0s-and-1s) |
| **H-25** | Count Distinct Elements in Every Window | [Jump](#h-25-count-distinct-elements-in-every-window) |
| **H-26** | Happy Number — HashSet Cycle Detection | [Jump](#h-26-happy-number-hashset-cycle-detection) |
| **H-27** | Word Pattern — Bijection | [Jump](#h-27-word-pattern-bijection) |
| **H-28** | Clone Graph — Original Node to Copied Node | [Jump](#h-28-clone-graph-original-node-to-copied-node) |
| **H-29** | Time-Based Key-Value Store | [Jump](#h-29-time-based-key-value-store) |
| **H-30** | RandomizedCollection — Duplicates Allowed | [Jump](#h-30-randomizedcollection-duplicates-allowed) |

## How to study this book

Do not stop at “use a HashMap.” Write key → what?: membership, frequency, earliest index, latest index, prefix frequency, canonical group, or object reference. The payload is usually the actual algorithm.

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

<a id="h-1-contains-duplicate"></a>
## H-1. Contains Duplicate

[Index](#navigation-and-index) · [H-2 →](#h-2-frequency-count-majority-element)

### Exact requirement

Given a non-null `int[] values`, return `true` if there exist **two different indices** `i != j` such that `values[i] == values[j]`; otherwise return `false`. This card uses primitive integer **value equality**, leaves the input unchanged, and may stop as soon as the first repeated value is proved.

That wording excludes three common misunderstandings:

- equal values at different indices are a duplicate even though the boxed `Integer` objects need not be identical;
- seeing one value once is not enough—there must be a prior equal value at another index;
- the answer is only a boolean, so storing counts or every duplicate pair is unnecessary work.

### Four requirement-clarifying examples

| # | Input | Answer | Reason |
|---:|---|---:|---|
| 1 | `[]` | `false` | No pair of distinct indices exists. |
| 2 | `[7]` | `false` | One occurrence is not a duplicate. |
| 3 | `[3, 1, 4, 1]` | `true` | Indices 1 and 3 both hold `1`; stop at index 3. |
| 4 | `[-5, 0, 2147483647, -5]` | `true` | Negative and extreme values use the same equality rule. |

For Java collections, each `int` is boxed to `Integer`. Correctness still depends on value equality through `HashSet.add`, not reference identity or the small-integer cache.

### Baseline: compare every pair

For each right index, scan every earlier left index. This mirrors the requirement directly and makes an excellent oracle:

```java
for (int right = 1; right < values.length; right++) {
    for (int left = 0; left < right; left++) {
        if (values[left] == values[right]) return true;
    }
}
return false;
```

The baseline performs `n(n-1)/2` comparisons when all values are distinct: Θ(n²) time and O(1) auxiliary space. Its repeated work is the rescan of the entire processed prefix.

### Hash payload design and invariant

The smallest reusable fact is **membership**: “Has this value appeared earlier?” A `HashSet<Integer>` is therefore a better payload than a `HashMap<Integer,Integer>` frequency table.

> Before processing index `i`, `seen` contains exactly the distinct values from indices `[0, i)`, and no value from the unprocessed suffix has been added.

Java’s `Set.add(x)` returns `false` when an equal element is already present. One operation therefore performs both the membership test and the insertion without a second lookup.

```mermaid
flowchart TD
    A["Read next value x"] --> B{"seen.add(x)?"}
    B -- "true: first occurrence" --> C["Advance"]
    C --> A
    B -- "false: already present" --> D["Return true"]
```

If the loop finishes, every add succeeded and no equal earlier value existed, so return `false`.

### Exact trace for `[4, 7, 2, 7, 9]`

| Index `i` | `x` | `seen` before | `seen.add(x)` | State after / decision |
|---:|---:|---|---:|---|
| 0 | 4 | `{}` | `true` | `{4}`; continue |
| 1 | 7 | `{4}` | `true` | `{4,7}`; continue |
| 2 | 2 | `{4,7}` | `true` | `{2,4,7}`; continue |
| 3 | 7 | `{2,4,7}` | `false` | unchanged; return `true` |
| 4 | 9 | — | — | never examined because the answer is already proved |

Set display order is irrelevant and not guaranteed. The trace writes values in sorted visual order only so the membership state is easy to read.

### Java implementation

```java
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class ContainsDuplicate {
    private ContainsDuplicate() {}

    public static boolean containsDuplicate(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();

        for (int value : values) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }
}
```

The checked repository companion is [`ContainsDuplicate.java`](../java/ContainsDuplicate.java). Its harness covers the four requirement shapes, values outside the `Integer` identity cache, null rejection, 20,000 seeded arrays against the quadratic oracle and a 500,001-element late-duplicate boundary.

### Key line

```java
if (!seen.add(value)) return true;
```

Replacing this with `seen.contains(value)` alone breaks the invariant because first occurrences are never recorded. Using `contains` and then `add` is correct but performs two hash-table operations on every new value.

### Correctness proof

**Initialization.** Before index 0, no value has been processed and `seen` is empty, so the invariant holds.

**Preservation.** At index `i`, if `seen.add(values[i])` succeeds, the value was absent from the processed-prefix set. Adding it makes `seen` exactly the distinct values from `[0, i]`, which is the invariant for the next index.

**Early return.** If `add` returns `false`, the set already contains a value equal to `values[i]`. By the invariant that equal value came from some earlier index `j < i`, so the required pair of distinct indices exists.

**Termination without a hit.** If every insertion succeeds, no value equaled any earlier value. Therefore no duplicate pair exists and `false` is correct.

### Complexity and alternatives

| Approach | Time | Auxiliary space | Input mutation | Best use |
|---|---:|---:|---:|---|
| Pair scan | Θ(n²) | O(1) | no | tiny input or independent oracle |
| HashSet membership | expected O(n) | O(n) | no | general one-pass solution |
| Sort a defensive copy | O(n log n) | O(n) for copy | no | deterministic comparison-based fallback |
| Sort in place | O(n log n) | algorithm-dependent | **yes** | only when mutation is explicitly allowed |
| Boolean/bit table | O(n + R) or O(n) | O(R) | no | small, known value range `R` |

Oracle’s `HashSet` contract describes constant-time basic operations only when hashes disperse elements properly. Therefore “expected O(n)” is the honest aggregate claim; do not present hashing as an unconditional worst-case O(n) proof. This `int` solution also pays boxing/object-table overhead that a primitive-specialized set could avoid.

### Boundary and API conditions

- `null` is rejected explicitly; it is not treated as an empty array.
- Empty and singleton arrays return `false`.
- Negative values, zero, `Integer.MIN_VALUE` and `Integer.MAX_VALUE` need no special cases.
- The input is read-only; early return does not alter it.
- Hash-set iteration order must never affect the result.
- For mutable object keys, changing fields used by `equals`/`hashCode` while stored can invalidate lookups; primitive `int` values boxed to immutable `Integer` avoid that risk.
- For online input, keep the set across arrivals and emit the first repeat; for an unbounded stream, memory remains proportional to distinct values seen.

### Source and verification notes

- **Confirmed repository source:** canonical Markdown Git blob `8ecb6ead28563a1a1a7e245e98ea0295d3869e9a`; this pass replaces only its generic H-1 card and preserves H-2 onward.
- [Java SE 25 `HashSet`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashSet.html) specifies the `add` return value, equality rule and conditional constant-time performance.
- [Java SE 25 `Set`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Set.html) defines duplicate exclusion and warns about mutable equality-relevant state.
- [Java Language Specification 25 §5.1.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.7) defines boxing from `int` to `Integer` and explains why wrapper identity must not be assumed outside the required cache range.
- References were rechecked on **2026-12-20 ET**. The examples, invariant, trace, proof, diagram and executable oracle harness are study-guide additions.

> **MEMORY TRICK —** `add` returning false means the past already owns that value.

### Interview follow-ups

1. Return the first duplicate value or its two indices instead of a boolean.
2. Find all values that repeat and decide whether output order matters.
3. Handle a known bounded domain with a bit set and derive the memory break-even point.
4. Work under O(1) extra space when mutation is allowed: sort, then scan adjacent values.
5. Generalize from primitive values to objects: state the `equals`/`hashCode` contract and mutation policy.

[↑ Back to Index](#navigation-and-index)

---
<a id="h-2-frequency-count-majority-element"></a>
## H-2. Frequency Count / Majority Element

[← H-1](#h-1-contains-duplicate) · [Index](#navigation-and-index) · [H-3 →](#h-3-two-sum)

### Exact contract

Given a non-null `int[] values`, return the unique value whose frequency is **strictly greater than** `floor(values.length / 2)`, or `OptionalInt.empty()` if no such value exists.

- A majority is **not guaranteed**; a candidate must be verified.
- The empty array has no majority. A one-element array's value is its majority.
- Duplicate, negative and extreme `int` values are ordinary keys.
- The input order and contents must remain unchanged.
- `frequencyTable(values)` is the general hashing tool: it returns every value's exact occurrence count, and those counts sum to `values.length`.
- `null` is rejected with `NullPointerException`; it is not treated as an empty array.

Strictly greater matters. In an array of length four, frequency two is a mode or tie, **not** a majority.

### Four requirement-clarifying examples

| # | Input | Result | Requirement exercised |
|---:|---|---|---|
| 1 | `[]` | empty | no candidate may escape from empty input |
| 2 | `[Integer.MIN_VALUE]` | `MIN_VALUE` | singleton and extreme values |
| 3 | `[2, 2, 1, 1, 1, 2, 2]` | `2` | frequency 4 is strictly greater than `floor(7/2)=3` |
| 4 | `[1, 2, 3, 2]` | empty | `2` is the mode, but frequency 2 is not greater than 2 |

### Pattern selection: count, sort or cancel?

~~~mermaid
flowchart TD
  A["Need exact frequency data?"] -->|yes| B["HashMap value → count"]
  A -->|only > n/2 majority| C{"Majority guaranteed?"}
  C -->|yes| D["Boyer–Moore candidate pass"]
  C -->|no| E["Candidate pass + verification pass"]
  B --> F["Expected O(n), O(k) keys"]
  D --> G["O(n), O(1) auxiliary"]
  E --> G
~~~

| Approach | Reusable fact | Time | Auxiliary space | Important trade-off |
|---|---|---:|---:|---|
| repeated full count | recount each distinct candidate | O(n²) | O(1) | simple oracle; repeats scans |
| frequency map | value → exact count | expected O(n) | O(k) | answers more questions; hash costs and boxing |
| sort then inspect middle | order statistics | O(n log n) | depends on copy/sort | mutates input unless copied; still verify without guarantee |
| Boyer–Moore + verify | one unpaired candidate | deterministic O(n) | O(1) | specialized to the `> n/2` threshold |

`k` is the number of distinct values. A hash map is not automatically “more optimal”: use it when exact counts are required. For one majority query, cancellation stores less state.

### Frequency-map invariant

After processing indices `[0, i)`, `counts.getOrDefault(x, 0)` equals the number of occurrences of `x` in exactly that prefix.

For `[2, 2, 1, 2]`:

| Index/value | Map before | Update | Map after |
|---|---|---|---|
| `0 / 2` | `{}` | `merge(2, 1, sum)` | `{2=1}` |
| `1 / 2` | `{2=1}` | increment key 2 | `{2=2}` |
| `2 / 1` | `{2=2}` | create key 1 | `{2=2, 1=1}` |
| `3 / 2` | `{2=2, 1=1}` | increment key 2 | `{2=3, 1=1}` |

The payload is a **count**, not mere presence. A `Set` can answer “seen?” but cannot distinguish frequency 1 from frequency 3.

### Boyer–Moore cancellation invariant

Process the prefix while repeatedly cancelling one occurrence of the current candidate with one different value. `balance` is the number of currently unpaired copies of `candidate` in that reduced prefix.

~~~mermaid
flowchart LR
  A["same as candidate"] --> B["balance + 1"]
  C["different value"] --> D["cancel pair: balance − 1"]
  E["balance = 0"] --> F["adopt current value; balance = 1"]
~~~

If a strict majority exists, deleting different-value pairs cannot delete all of its occurrences: the majority count exceeds the total count of every other value combined. Therefore the majority must be the final candidate. If no majority exists, the final candidate has no promise—hence the second pass.

### Exact candidate trace

Input: `[2, 2, 1, 1, 1, 2, 2]`.

| Step | Value | Candidate before | Balance before | Transition | Candidate after | Balance after |
|---:|---:|---:|---:|---|---:|---:|
| 0 | 2 | — | 0 | adopt 2 | 2 | 1 |
| 1 | 2 | 2 | 1 | same, increment | 2 | 2 |
| 2 | 1 | 2 | 2 | different, cancel | 2 | 1 |
| 3 | 1 | 2 | 1 | different, cancel | 2 | 0 |
| 4 | 1 | 2 | 0 | adopt 1 | 1 | 1 |
| 5 | 2 | 1 | 1 | different, cancel | 1 | 0 |
| 6 | 2 | 1 | 0 | adopt 2 | 2 | 1 |

Candidate pass produces `2`. Verification counts four occurrences; `4 > floor(7/2)=3`, so return `OptionalInt.of(2)`.

~~~mermaid
flowchart TD
  A["Pass 1: cancel unequal pairs"] --> B["candidate = 2"]
  B --> C["Pass 2: count candidate"]
  C --> D{"occurrences > n / 2?"}
  D -->|4 > 3| E["OptionalInt.of(2)"]
  D -->|false| F["OptionalInt.empty()"]
~~~

### Java implementation

The complete executable companion is [`MajorityElement.java`](../java/MajorityElement.java). The core verified API is:

~~~java
public static OptionalInt majorityOrEmpty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) {
        return OptionalInt.empty();
    }

    int candidate = 0;
    int balance = 0;
    for (int value : values) {
        if (balance == 0) {
            candidate = value;
            balance = 1;
        } else if (value == candidate) {
            balance++;
        } else {
            balance--;
        }
    }

    int occurrences = 0;
    for (int value : values) {
        if (value == candidate) {
            occurrences++;
        }
    }
    return occurrences > values.length / 2
            ? OptionalInt.of(candidate)
            : OptionalInt.empty();
}
~~~

The companion also provides:

~~~java
public static Map<Integer, Integer> frequencyTable(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = HashMap.newHashMap(values.length);
    for (int value : values) {
        counts.merge(value, 1, Integer::sum);
    }
    return Map.copyOf(counts);
}
~~~

### Correctness proof

**Frequency table.** Initially every prefix count is zero. At each element `x`, `merge(x, 1, Integer::sum)` increases only `x`'s count by one, so the invariant holds for the extended prefix. At termination the prefix is the whole array, so every stored frequency is exact.

**Candidate lemma.** A decrement cancels one candidate occurrence with one different occurrence. Removing such unequal pairs preserves whether an element can exceed half of the original sequence: a true majority has more occurrences than all non-majority values combined and therefore cannot be fully cancelled. Thus, if a majority exists, it is the final candidate.

**Verification.** The second pass counts the candidate exactly. The method returns it only when `occurrences > floor(n/2)`; otherwise it returns empty. Therefore it never reports a plurality, mode or arbitrary survivor as a majority.

### Complexity and boundary accounting

| Operation | Time | Auxiliary space | Mutation |
|---|---:|---:|---|
| `frequencyTable` | expected O(n) | O(k) entries | none |
| Boyer–Moore candidate pass | O(n) worst case | O(1) | none |
| verification pass | O(n) worst case | O(1) | none |
| complete `majorityOrEmpty` | O(n) worst case | O(1) | none |

The two linear passes are `2n` element comparisons, still O(n). For ordinary `HashMap` counting, expected constant-time basic operations assume keys disperse properly; do not describe that as an unconditional worst-case guarantee.

### Boundaries, mistakes and follow-ups

- **No guarantee:** returning the first-pass candidate without verification is wrong for `[1,2,3,2]`.
- **Strict threshold:** use `>`, not `>=`. At most one value can exceed half.
- **Empty input:** return empty before reading a candidate.
- **Null input:** reject it explicitly; do not silently reinterpret caller error.
- **Mode vs majority:** the most frequent value can still have frequency at most `n/2`.
- **Input ownership:** neither API sorts nor writes the array.
- **Streaming:** the candidate pass is one-pass, but an unguaranteed stream needs replay, retained counts, or another exact verification source.
- **Threshold `> n/3`:** keep at most two candidates, then verify both; the one-candidate proof no longer applies.
- **General top-k/frequencies:** use a frequency map or a bounded heap because cancellation alone discards exact counts.

> **Memory trick:** **CANCEL TO NOMINATE; COUNT TO CERTIFY.**

### Current primary references

- [Boyer and Moore, *A Fast Majority Vote Algorithm*](https://www.cs.utexas.edu/ftp/boyer/ics-reports/cmp32.pdf) — original algorithm and mechanically checked proof lineage.
- [Java SE 25 `Map.merge`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Map.html#merge(K,V,java.util.function.BiFunction)) — exact frequency-update semantics.
- [Java SE 25 `HashMap`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashMap.html) — basic-operation performance conditions and unordered-map contract.
- [Java SE 25 `OptionalInt`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/OptionalInt.html) — explicit present/empty result semantics.

### Source provenance

- **Canonical source:** repository Markdown Git blob `a9add8d38eaa7bdf0e290b0557f0c2c7e26013a9`; original H-2 lines 223–317, SHA-256 `cd3eed173d691cd3176e9c56b1999bdec195dde512dfe416819e7fcc704db510`.
- **Compared Library source:** `DSA_Arrays_FAANG_Mermaid_Question_Workbook.md` (`libfile_ec0215b953208191b254acfc4fc39f1a`), lines 547–634, SHA-256 `036190c48222d7b55c8f714a98d2b664f3e92903b60ab2da7d95b8054df1cdc1`.
- The Arrays source was already promoted and exhausted in its canonical topic. Its useful cancellation idea was compared, but its thinner guaranteed-majority API and erroneous generic “graph state transition” comment were not copied.
- Only H-2 was replaced. H-1 and H-3 onward remain intact; no duplicate guide was created.
- References were rechecked on **2026-12-20 ET**. The stricter no-guarantee contract, four examples, traces, diagrams, proof and executable oracle harness are study-guide enrichment.

### Interview follow-ups

1. Why is the verification pass mandatory when the problem removes the majority guarantee?
2. Why can there be at most one value occurring more than `n/2` times?
3. When is the frequency map preferable even though Boyer–Moore uses less space?
4. How would you find every value occurring more than `n/3` times?
5. What must change when the input is a non-replayable stream?

[↑ Back to Index](#navigation-and-index)

---

<a id="h-3-two-sum"></a>
## H-3. Two Sum

[← H-2](#h-2-frequency-count-majority-element) · [Index](#navigation-and-index) · [H-4 →](#h-4-valid-anagram)

### Exact contract

Given a non-null `int[] input` and a mathematical `long target`, return two distinct zero-based indices `[left, right]` such that:

`left < right` and `(long) input[left] + input[right] == target`.

This reusable contract is slightly stronger than the usual judge statement:

- scan `right` from left to right and return the first finishing pair;
- for that `right`, retain the earliest legal `left` for each value;
- return an empty array when no pair exists;
- reject `null` instead of confusing it with “no pair”;
- do not mutate or sort the input;
- calculate sums and complements in `long` so the full `int` value domain is mathematical.

LeetCode's standard version guarantees one answer and permits either output order. The deterministic rules above make tests and downstream callers stable even without that guarantee.

### Four requirement-clarifying examples

| # | Input and target | Result | Requirement exercised |
|---:|---|---|---|
| 1 | `[2,7,11,15]`, `9` | `[0,1]` | standard complement hit |
| 2 | `[3,3]`, `6` | `[0,1]` | equal values still require distinct indices |
| 3 | `[8,-2,5]`, `100` | `[]` | explicit no-solution behavior |
| 4 | `[MAX,MIN,MAX]`, `4_294_967_294L` | `[0,2]` | target and pair sum exceed `int` |

Two Sum returns indices, not values. Example 2 is legal because the two occurrences are different array positions.

### Hashing model: index only the legal prefix

Before reading `input[right]`, the map means:

> `value → earliest index` for exactly the already-scanned prefix `input[0..right)`.

~~~mermaid
flowchart LR
  P["prefix map: legal left indices only"] --> L["lookup target − current"]
  C["current input[right]"] --> L
  L --> H{"complement mapped?"}
  H -->|"yes"| R["return [earlier, right]"]
  H -->|"no"| I["putIfAbsent(current, right)"]
~~~

Because `right` is not inserted until after the lookup, any hit is automatically a different index. Because `putIfAbsent` keeps the first occurrence, duplicates have deterministic earliest-left behavior.

### Baseline and why it repeats work

The direct baseline tests every `left < right` pair.

| Approach | State | Time | Auxiliary space | Original indices |
|---|---|---:|---:|---|
| nested loops | none | O(n²) | O(1) | preserved |
| sort + two pointers | sorted value/index records | O(n log n) | depends on mutation/copy | must be carried explicitly |
| one-pass HashMap | earlier value → earliest index | expected O(n) | O(n) | preserved directly |

Sorting can be a good choice when input is already sorted or O(1) extra space matters more than original positions. It is not a drop-in replacement when mutation is forbidden and the result must name original indices.

### Derive the one-pass transition

At `right` with value `x`, a pair can end here only if an earlier value equals `target - x`.

~~~mermaid
flowchart TD
  A["read x = input[right]"] --> B["need = target − (long) x"]
  B --> C{"firstIndex.get(need)"}
  C -->|"hit left"| D["return [left,right]"]
  C -->|"miss"| E["record x only if absent"]
  E --> F["advance right"]
~~~

The order is essential. Inserting first could let `[3]` with target `6` reuse index 0. Lookup-first makes the map a certificate that every stored index is strictly less than `right`.

Use a `Map<Long,Integer>` rather than `Map<Integer,Integer>`. The input values are `int`, but the complement can lie outside that range when `target` is a `long`.

### Exact trace

For `input=[3,2,4]` and `target=6`:

| `right` | current | `need` | map before | lookup | update / answer |
|---:|---:|---:|---|---|---|
| 0 | 3 | 3 | `{}` | miss | store `3→0` |
| 1 | 2 | 4 | `{3=0}` | miss | store `2→1` |
| 2 | 4 | 2 | `{3=0,2=1}` | hit index 1 | return `[1,2]` |

Duplicate trace for `[3,3]`, target `6`:

| `right` | map before | action |
|---:|---|---|
| 0 | `{}` | lookup 3 misses; store `3→0` |
| 1 | `{3=0}` | lookup 3 hits index 0; return `[0,1]` |

### Interview-ready Java

~~~java
static int[] twoSumIndices(int[] input, long target) {
    if (input == null) {
        throw new IllegalArgumentException("input must not be null");
    }

    Map<Long, Integer> firstIndex = new HashMap<>();
    for (int right = 0; right < input.length; right++) {
        long need = target - (long) input[right];
        Integer left = firstIndex.get(need);
        if (left != null) {
            return new int[] {left, right};
        }
        firstIndex.putIfAbsent((long) input[right], right);
    }
    return new int[0];
}
~~~

The complete executable companion is [`TwoSum.java`](../java/TwoSum.java). It compares the optimized result with an independent quadratic oracle in deterministic `right`-then-`left` order.

### Collision behavior is not key equality

A hash narrows the search to a bucket; it does not decide that keys are equal. Java's `HashMap` still uses key equality inside collision handling.

~~~mermaid
flowchart LR
  K1["key 0L, hash 0"] --> B["same bucket"]
  K2["key −1L, hash 0"] --> B
  B --> E{"key equality"}
  E --> V1["mapping for 0L"]
  E --> V2["mapping for −1L"]
~~~

The companion deliberately scans `[0,-1,4]` for target `3`. `0L` and `-1L` have the same `Long.hashCode`, yet the map must retrieve index 1 for complement `-1L` and return `[1,2]`. A collision may affect performance; it must not change the answer.

### Correctness proof

Maintain the invariant that before iteration `right`, `firstIndex` maps every distinct value in `input[0..right)` to its earliest index in that prefix and maps no later index.

**Initialization.** Before `right=0`, the legal prefix is empty and so is the map.

**Hit.** If `firstIndex.get(need)` returns `left`, the invariant gives `left < right` and `input[left] == need`. Therefore `input[left] + input[right] == target` in `long` arithmetic. The returned indices are legal. Since `right` increases and each key retains its earliest index, this is the deterministic first-finishing, earliest-left pair.

**Miss and preservation.** If lookup misses, no earlier value can pair with `input[right]`. `putIfAbsent(input[right], right)` adds the value only when it has no earlier representative, so the map becomes exactly the earliest-index map for `input[0..right]`.

**Termination.** If the loop ends, every possible pair has some larger index that was processed as `right`. Each such iteration found no complement in its entire legal prefix, so no pair exists and `[]` is correct.

### Complexity and capacity notes

The scan performs at most one `get` and one `putIfAbsent` per element.

- Expected time: O(n), under the documented assumption that hashes disperse keys properly.
- Auxiliary space: O(n), with at most one mapping per distinct earlier value.
- Input mutation: none.
- Arithmetic: exact for any two `int` values and any `long` target.

Do not claim unconditional constant-time lookup: collisions and resizing affect actual cost. For a known large input, a suitable initial capacity can reduce rehashing, but over-allocation also costs memory. Correctness never depends on iteration order because the algorithm never iterates over the map.

### Boundaries, traps and variants

- **Check before insert:** prevents reuse of the current index.
- **Keep indices:** a set of values cannot produce the requested positions.
- **Retain the earliest duplicate:** `putIfAbsent` makes multiple-solution behavior deterministic.
- **Widen before subtracting:** `target - (long) input[right]` avoids `int` overflow.
- **No answer:** define `[]`, an optional result, or an exception; do not leave it implicit.
- **Null:** distinguish invalid input from a valid array with no pair.
- **Sorted input:** opposite-end two pointers use O(1) auxiliary space.
- **All pairs:** store lists/counts of indices and define duplicate suppression/output order.
- **Many targets on one immutable array:** preprocessing can help, but a single value→one-index map is insufficient to enumerate every pair.
- **Streaming input:** the same prefix-map invariant works online and emits the first pair when its right endpoint arrives.
- **Concurrent access:** this method owns its local map; a shared mutable input still requires an external consistency policy.

> **Memory trick:** **LOOK BACK FOR THE COMPLEMENT; STORE ONLY AFTER THE MISS.**

### Current primary references

- [LeetCode 1 — Two Sum](https://leetcode.com/problems/two-sum/) — current distinct-index, exactly-one-solution judge contract and examples.
- [LeetCode Two Sum editorial](https://leetcode.com/problems/two-sum/editorial/) — one-pass hash-table approach and complexity discussion.
- [Java SE 25 `HashMap`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashMap.html) — `get`/`put` performance assumptions, capacity, load factor and collision notes.
- [Java SE 25 `Map.putIfAbsent`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Map.html#putIfAbsent%28K,V%29) — retain an existing mapping or install the supplied value when absent.

### Source provenance

- **Selected canonical source:** repository `study-guides/striver-dsa/hashmap-hashing/markdown/HashMap_Hashing_FINAL_Deep_Dive.md` at Git blob `a4d3d9c200a7e4dca5f5db30bba3b5787e712c07`.
- **Processed boundary:** only original H-3 lines 434–530, 4,591 UTF-8 bytes, SHA-256 `21631cd18cc6647e9d516280d6e75b202b47cf7e1f5d404d6b99027b6d9d2271`.
- **Library comparison:** `DSA_Arrays_FAANG_Mermaid_Question_Workbook.md` (`libfile_ec0215b953208191b254acfc4fc39f1a`), lines 259–356, 4,158 bytes including the final newline, SHA-256 `b890fd6a533ea77eb24318a35c533c1e9cde720917daa3d58d82d80b54631289`.
- That Library lesson was already promoted and exhausted in the canonical Arrays guide (repository blob `a8fa9ab2803fcdd6f1e171a084897916fe9b6af2`, Two Sum lines 794–831). Its complement-prefix insight was compared, while its thinner `int` arithmetic and erroneous generic graph-state comment were not copied.
- The new H-3 keeps the Arrays guide's stronger full-width contract and adds HashMap-specific collision, capacity, duplicate and deterministic-output reasoning. No duplicate guide was created.
- H-1, H-2 and H-4 onward remain intact.
- References were rechecked on **2026-12-21 ET**. The examples, traces, diagrams, proof and adversarial harness are repository enrichment.

### Interview follow-ups

1. Why does lookup-before-insert prove distinct indices?
2. Why is `Map<Long,Integer>` necessary for a `long` target?
3. What does a hash collision change—and what must it never change?
4. How would the API change to return all index pairs exactly once?
5. When is sorting plus two pointers preferable?

[↑ Back to Index](#navigation-and-index)

---

<a id="h-4-valid-anagram"></a>
## H-4. Valid Anagram

[← H-3](#h-3-two-sum) · [Index](#navigation-and-index) · [H-5 →](#h-5-intersection-of-two-arrays)

### Exact contract

Return whether one string can be reordered into the other without adding or removing symbols. Every symbol must have the same **multiplicity** in both strings; order is irrelevant. The judge supplies non-null strings of lowercase English letters. The Java companion also accepts two empty strings as equal multisets. For the Unicode follow-up, define a symbol as a value emitted by Java's `String.codePoints()`, with no case folding or normalization.

| First string | Second string | Result | Why |
|---|---|---:|---|
| `anagram` | `nagaram` | true | a reorder with all multiplicities preserved |
| `aab` | `abb` | false | same distinct letters, different counts |
| `ab` | `a` | false | different lengths |
| `😀a` | `a😀` | true | Unicode variant counts two code points, not three UTF-16 units |

### Baseline and pattern recognition

Sort both symbol sequences and compare the sorted results. Sorting gives a canonical signature: equal multisets sort to identical sequences. But for a fixed alphabet there is no need to establish any order. “Rearrange the same symbols” is a cue to use their frequency vector; “same distinct symbols” alone would only need a set.

~~~mermaid
flowchart LR
  A["aab"] --> F["a: 2, b: 1"]
  B["abb"] --> G["a: 1, b: 2"]
  F --> X["different counts"]
  G --> X
~~~

### Trace and invariant

Count all of `s` into `remaining`, then consume `t` left to right. For `s = aab` and `t = aba`:

| Consumed prefix of t | Remaining a | Remaining b | Decision |
|---|---:|---:|---|
| empty | 2 | 1 | start |
| a | 1 | 1 | continue |
| ab | 1 | 0 | continue |
| aba | 0 | 0 | true |

For `t = abb` the state after `ab` is still `a:1, b:0`; the next b takes its count to −1, so there is no possible matching occurrence. The invariant before each decrement is that the counters represent the occurrences in `s` not yet used by the accepted prefix of `t`.

~~~mermaid
flowchart TD
  A["count all symbols in s"] --> B{"more symbols in t?"}
  B -->|yes| C{"one occurrence available?"}
  C -->|yes| D["consume one occurrence"]
  D --> B
  C -->|no| F["return false"]
  B -->|no| E["accept iff none remain"]
~~~

### Java: fixed alphabet and Unicode

~~~java
static boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) return false;
    int[] remaining = new int[26];
    for (int i = 0; i < s.length(); i++) {
        remaining[s.charAt(i) - 'a']++;
    }
    for (int i = 0; i < t.length(); i++) {
        if (--remaining[t.charAt(i) - 'a'] < 0) return false;
    }
    return true;
}
~~~

Use this array only when callers guarantee `a` through `z`. The decrement consumes exactly one occurrence; checking the sign after that decrement catches oversupply immediately. Build the entire inventory before applying this early check: interleaving counts from the two strings could make a temporary deficit even when the completed strings are anagrams.

The runnable [ValidAnagram.java](../java/ValidAnagram.java) also implements the Unicode variant using `HashMap<Integer,Integer>`: count code points from the first string, then look up and consume each code point from the second, removing entries when their counts reach zero. Reject a missing key and accept only an empty map. Equal code-point multisets imply equal UTF-16 lengths, so differing UTF-16 lengths can be rejected early; equal UTF-16 lengths alone are not proof.

~~~mermaid
flowchart LR
  A["String: 😀a"] --> B["UTF-16 units: D83D, DE00, 0061"]
  B --> C["codePoints: U+1F600, U+0061"]
~~~

Sorting `char[]` can give false positives for code points: `D800 DC00 D801 DC01` and `D800 DC01 D801 DC00` have the same individual UTF-16 units but form different surrogate pairs. Java's stream combines valid pairs, and emits an unpaired surrogate as its own integer value. The implementation follows that API; it is not input validation, grapheme matching, accent stripping, or a normalization policy. For canonical equivalence, agree on a normalization form such as NFC and normalize both inputs **before** counting; for instance, raw `é` and `e` plus U+0301 are not exact code-point anagrams.

### Proof and cost

Initialization gives exactly one available token per occurrence in `s`. A successful decrement matches one symbol in `t` to one such token, preserving the invariant. A missing token proves a count mismatch. If every symbol in a same-length lowercase input is matched, exactly as many tokens were used as created, so none remain. The Unicode version checks explicitly for leftover tokens.

| Approach | Time | Extra space |
|---|---|---|
| Sort symbol arrays | O(n log n + m log m) | O(n + m) copied symbols |
| Lowercase array | O(n + m) | O(1), exactly 26 counters |
| Code-point map | O(n + m) expected | O(k), distinct code points in the first input |

Here n and m measure the two input lengths; UTF-16 scanning and code-point iteration differ by at most a factor of two. For batches such as Group Anagrams, store a canonical signature that preserves all counts; do not use just a sum, XOR, or a bare hash value as an equality test.

### Primary references and provenance

- [LeetCode 242 — Valid Anagram](https://leetcode.com/problems/valid-anagram/): lowercase judge contract and Unicode follow-up.
- [Java SE 25 String.codePoints](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html#codePoints()) and [Normalizer](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/text/Normalizer.html): decoding and normalization are separate choices.
- Verified 2026-12-25 ET. Deepened only H-4 lines 636–730 of canonical blob `b2f8faa82657a6a73f323d2f3932d8594399dfc2` (4,748 bytes, SHA-256 `d9e360cb830f0d3e5a2b92d61d886ec1fe34796a6110aa86c270c54175a40036`). Library search did not surface a matching lesson; the Arrays workbook index and exact-term search did not identify an anagram section. Kept the canonical signature intuition and added the contracts, trace, diagrams, proof and Java in place.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-5-intersection-of-two-arrays"></a>
## H-5. Intersection of Two Arrays

[← H-4](#h-4-valid-anagram) · [Index](#navigation-and-index) · [H-6 →](#h-6-first-unique-character)

### Detailed question understanding

**What is the problem/lesson asking?** Intersection of Two Arrays. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-6-first-unique-character"></a>
## H-6. First Unique Character

[← H-5](#h-5-intersection-of-two-arrays) · [Index](#navigation-and-index) · [H-7 →](#h-7-isomorphic-strings)

### Detailed question understanding

**What is the problem/lesson asking?** First Unique Character. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-7-isomorphic-strings"></a>
## H-7. Isomorphic Strings

[← H-6](#h-6-first-unique-character) · [Index](#navigation-and-index) · [H-8 →](#h-8-group-anagrams)

### Detailed question understanding

**What is the problem/lesson asking?** Isomorphic Strings. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-8-group-anagrams"></a>
## H-8. Group Anagrams

[← H-7](#h-7-isomorphic-strings) · [Index](#navigation-and-index) · [H-9 →](#h-9-longest-consecutive-sequence)

### Detailed question understanding

**What is the problem/lesson asking?** Group Anagrams. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Canonical signature

> **KEY INTUITION —** Equivalent strings must produce the same stable signature: sorted form or fixed-alphabet count vector.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**O(total characters) with fixed alphabet; group storage O(input).**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** EQUIVALENCE GROUPING → CANONICAL KEY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-9-longest-consecutive-sequence"></a>
## H-9. Longest Consecutive Sequence

[← H-8](#h-8-group-anagrams) · [Index](#navigation-and-index) · [H-10 →](#h-10-subarray-sum-equals-k)

### Detailed question understanding

**What is the problem/lesson asking?** Longest Consecutive Sequence. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Start-only expansion

> **KEY INTUITION —** Walk a sequence only from x when x−1 is absent; this prevents repeated traversal of the same run.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n); O(n) set.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** ONLY WALK FROM A TRUE SEQUENCE START.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-10-subarray-sum-equals-k"></a>
## H-10. Subarray Sum Equals K

### Requirement and examples

Count all **nonempty contiguous** subarrays whose sum equals k. Count different start/end positions separately, even when they contain equal values. Integers may be positive, zero, or negative. Return a long count; null input is rejected and an empty array returns zero.

| Array | k | Count | Valid ranges, using zero-based inclusive indices |
|---|---:|---:|---|
| `[1,1,1]` | 2 | 2 | `[0,1]`, `[1,2]` |
| `[1,-1,0]` | 0 | 3 | `[0,1]`, `[0,2]`, `[2,2]` |
| `[0,0,0]` | 0 | 6 | Every nonempty subarray |
| `[3,-2,5]` | 3 | 2 | `[0,0]`, `[1,2]` |

### Derive the lookup instead of memorizing it

Let `P[j]` be the sum of the first j elements, including `P[0]=0`. The range from i through j-1 sums to `P[j]-P[i]`. To obtain k, earlier prefixes must equal `P[j]-k`.

A running-sum brute force checks all start/end pairs in `O(n²)`. Prefix sums alone make each range query constant time but still leave quadratically many pairs. A frequency map counts matching earlier prefixes in one lookup. A set loses multiplicity; a map storing only the latest index answers a different question. Ordinary sliding windows cannot safely shrink by comparing sums when negative values are allowed.

### Invariant and dry run

Immediately before querying prefix `P[j]`, the map contains frequencies of **only** `P[0]` through `P[j-1]`. Seed `{0:1}` for ranges starting at index zero. Query first and insert the current prefix second; reversing this order counts an empty range when k=0.

For `[1,-1,0]`, k=0:

| Element / j | P[j] | Needed prefix | Prior frequency | Total | Map after insertion |
|---|---:|---:|---:|---:|---|
| before input | 0 | — | — | 0 | `{0:1}` |
| 1 / 1 | 1 | 1 | 0 | 0 | `{0:1,1:1}` |
| -1 / 2 | 0 | 0 | 1 | 1 | `{0:2,1:1}` |
| 0 / 3 | 0 | 0 | 2 | 3 | `{0:3,1:1}` |

At j=3, the two matching earlier zeros mean starts at indices 0 and 2. The latest zero must not count itself.

### Complete Java implementation

```java
import java.util.HashMap;
import java.util.Map;

public final class SubarrayCounter {
    public static long countSum(int[] a, long k) {
        if (a == null) throw new IllegalArgumentException("Array required");
        Map<Long, Long> frequency = new HashMap<>();
        frequency.put(0L, 1L);
        long prefix = 0, result = 0;
        for (int value : a) {
            prefix += value;
            // Prefix sums of a Java int[] fit long. Protect subtraction
            // when callers supply an extreme long target.
            boolean underflow = k > 0 && prefix < Long.MIN_VALUE + k;
            boolean overflow = k < 0 && prefix > Long.MAX_VALUE + k;
            if (!underflow && !overflow)
                result += frequency.getOrDefault(prefix - k, 0L);
            frequency.merge(prefix, 1L, Long::sum);
        }
        return result;
    }
}
```

### Correctness and complexity

Each earlier matching prefix gives exactly one valid start position for the current end. Conversely every valid range satisfies the prefix equation. Query-before-insert excludes empty ranges, and each range is counted once at its end. The frequency map is the reused history; recursive memoization is unnecessary.

Expected `O(n)` time under well-distributed hashes and `O(n)` map space; HashMap lookup is not an unconditional worst-case O(1) guarantee. Prefixes and counts use long: all-zero length n produces `n(n+1)/2`, which can exceed int. For a Java int[] even the largest possible total sum and range count fit long; an arbitrary long k requires guarding subtraction as above.

### Common mistakes and interview variations

Do not omit `{0:1}`, replace frequencies with booleans, insert before querying, or use an ordinary positive-only sliding window. Test empty input, all zeros, repeated prefixes, negative k, large int elements, and extreme long targets. For **longest** sum-k range, store each prefix's earliest index. For count of XOR-k ranges, replace subtraction by XOR. For sums divisible by m, count equal normalized remainders with m>0. Memory cue: **count previous prefix minus target, then record current prefix**.

Sources: [canonical problem](https://leetcode.com/problems/subarray-sum-equals-k/), [Oracle HashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html). Algebra, extra cases, and overflow policy are added explanations.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-11-longest-subarray-with-sum-zero"></a>
## H-11. Longest Subarray with Sum Zero

[← H-10](#h-10-subarray-sum-equals-k) · [Index](#navigation-and-index) · [H-12 →](#h-12-count-subarrays-with-xor-k)

### Detailed question understanding

**What is the problem/lesson asking?** Longest Subarray with Sum Zero. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Prefix-state hashing

> **KEY INTUITION —** Translate the subarray relation into the earlier prefix state required. Count problems store frequency; longest problems store earliest index.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n) time; O(n) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** COUNT NEEDS HOW MANY; LONGEST NEEDS HOW EARLY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-12-count-subarrays-with-xor-k"></a>
## H-12. Count Subarrays with XOR K

[← H-11](#h-11-longest-subarray-with-sum-zero) · [Index](#navigation-and-index) · [H-13 →](#h-13-4sum-ii-meet-in-the-middle-with-hashmap)

### Detailed question understanding

**What is the problem/lesson asking?** Count Subarrays with XOR K. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Prefix-state hashing

> **KEY INTUITION —** Translate the subarray relation into the earlier prefix state required. Count problems store frequency; longest problems store earliest index.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n) time; O(n) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** COUNT NEEDS HOW MANY; LONGEST NEEDS HOW EARLY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-13-4sum-ii-meet-in-the-middle-with-hashmap"></a>
## H-13. 4Sum II — Meet in the Middle with HashMap

[← H-12](#h-12-count-subarrays-with-xor-k) · [Index](#navigation-and-index) · [H-14 →](#h-14-top-k-frequent-elements)

### Detailed question understanding

**What is the problem/lesson asking?** 4Sum II — Meet in the Middle with HashMap. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-14-top-k-frequent-elements"></a>
## H-14. Top K Frequent Elements

[← H-13](#h-13-4sum-ii-meet-in-the-middle-with-hashmap) · [Index](#navigation-and-index) · [H-15 →](#h-15-longest-substring-without-repeating-characters)

### Detailed question understanding

**What is the problem/lesson asking?** Top K Frequent Elements. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-15-longest-substring-without-repeating-characters"></a>
## H-15. Longest Substring Without Repeating Characters

[← H-14](#h-14-top-k-frequent-elements) · [Index](#navigation-and-index) · [H-16 →](#h-16-minimum-window-substring)

### Detailed question understanding

**What is the problem/lesson asking?** Longest Substring Without Repeating Characters. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Latest-index window

> **KEY INTUITION —** The last occurrence of a conflicting character tells exactly how far the left boundary may jump.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n); O(k) distinct characters.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** LATEST INDEX TELLS HOW FAR TO JUMP.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-16-minimum-window-substring"></a>
## H-16. Minimum Window Substring

[← H-15](#h-15-longest-substring-without-repeating-characters) · [Index](#navigation-and-index) · [H-17 →](#h-17-valid-sudoku)

### Detailed question understanding

Given strings `s` and `t`, return the **shortest contiguous substring of s** that contains **every character of t with at least the required multiplicity**.

Important words:

- **substring** -> contiguous;
- **contains t** does **not** mean t must appear in order;
- duplicates in t matter;
- uppercase and lowercase are distinct in the canonical problem;
- if no valid window exists, return `""`.

For example:

```text
t = "AABC"
```

A valid window must contain:

```text
A at least 2 times
B at least 1 time
C at least 1 time
```

A plain set is therefore insufficient.

### Four clarifying examples

| # | s | t | Output | Why |
|---:|---|---|---|---|
| 1 | `ADOBECODEBANC` | `ABC` | `BANC` | shortest substring containing A,B,C |
| 2 | `a` | `a` | `a` | whole source is the minimum valid window |
| 3 | `a` | `aa` | `""` | multiplicity matters; one a cannot satisfy two required a's |
| 4 | `AAABBC` | `AABC` | `AABBC` | requires two A's, one B, one C |

The canonical LeetCode formulation guarantees a unique answer for its generated test cases, but the sliding-window technique does not depend on uniqueness.

### Pattern recognition

This is a **variable-size sliding window with frequency constraints**.

Clues:

- "smallest / minimum substring";
- "contains all required characters";
- required elements may repeat;
- validity can be updated when one character enters or leaves the window.

> **KEY INTUITION —** Expand the right boundary until the window is valid. Once valid, shrink the left boundary **as much as possible**. Every valid state reached during shrinking is a candidate answer.

This differs from many **longest** sliding-window problems, where you often shrink only when the window becomes invalid.

### Why brute force is expensive

A direct method can enumerate every substring:

```text
start = 0..m-1
end   = start..m-1
```

There are O(m^2) substrings.

If each candidate rescans its characters or all requirements, the cost can become O(m^3) or O(m^2 * alphabet).

The repeated work is:

```text
Window [L..R] knows almost everything
Window [L..R+1] needs.

Brute force throws those counts away and recomputes them.
```

Sliding window preserves the counts incrementally.

### State design

Use:

```text
need[c]   = required frequency of c in t
window[c] = current frequency of c in s[left..right]

requiredKinds = number of distinct characters required
formed        = number of required characters whose current count is sufficient
```

Window validity is exactly:

```java
formed == requiredKinds
```

Why track **kinds**, not total matched characters?

Because a character should become "satisfied" only when its count first reaches the required count. Extra copies do not create extra satisfied categories.

### Detailed dry run — ADOBECODEBANC / ABC

Requirements:

```text
A:1, B:1, C:1
requiredKinds = 3
```

| right | char | left before shrink | formed | Current important counts | Valid? | Action / best |
|---:|:---:|---:|---:|---|---|---|
| 0 | A | 0 | 1 | A1 B0 C0 | no | expand |
| 1 | D | 0 | 1 | A1 B0 C0 | no | expand |
| 2 | O | 0 | 1 | A1 B0 C0 | no | expand |
| 3 | B | 0 | 2 | A1 B1 C0 | no | expand |
| 4 | E | 0 | 2 | A1 B1 C0 | no | expand |
| 5 | C | 0 | 3 | A1 B1 C1 | yes | record `ADOBEC` length 6 |
| 5 | — | 1 | 2 | A0 B1 C1 | no | removing A breaks validity; resume expand |
| 9 | B | 1 | 2 | A0 B2 C1 | no | still missing A |
| 10 | A | 1 | 3 | A1 B2 C1 | yes | shrink left repeatedly through D,O,B,E,C... |
| 10 | — | 6 | 2 | A1 B1 C0 | no | removal of old C breaks validity |
| 12 | C | 6 | 3 | A1 B1 C1 | yes | window `ODEBANC`; shrink |
| 12 | — | 9 | 3 | A1 B1 C1 | yes | `BANC` length 4 becomes best |
| 12 | — | 10 | 2 | A1 B0 C1 | no | removing B breaks validity; stop shrinking |

Final answer:

```text
BANC
```

### Why the left pointer never needs to move backward

When `right` is fixed and the window is valid, moving `left` rightward is the only way to make that window shorter.

Once removing `s[left]` makes the window invalid, any even larger left boundary with the same right boundary would also be missing at least that required occurrence.

So we must expand `right` again.

This monotonic movement is what gives linear time.

### Java — HashMap version

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> need = new HashMap<>();

        for (char c : t.toCharArray()) {
            need.merge(c, 1, Integer::sum);
        }

        Map<Character, Integer> window = new HashMap<>();

        int requiredKinds = need.size();
        int formed = 0;

        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;

        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);

            if (need.containsKey(added)) {
                int newCount = window.getOrDefault(added, 0) + 1;
                window.put(added, newCount);

                if (newCount == need.get(added)) {
                    formed++;
                }
            }

            while (formed == requiredKinds) {
                int length = right - left + 1;

                if (length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }

                char removed = s.charAt(left);
                left++;

                if (need.containsKey(removed)) {
                    int oldCount = window.get(removed);

                    if (oldCount == need.get(removed)) {
                        formed--;
                    }

                    window.put(removed, oldCount - 1);
                }
            }
        }

        return bestLength == Integer.MAX_VALUE
                ? ""
                : s.substring(bestStart, bestStart + bestLength);
    }
}
```

### Key lines to highlight

When expanding:

```java
if (newCount == need.get(added)) {
    formed++;
}
```

Use equality, not `>=`.

If a required A count is 2:

```text
window A count 1 -> not satisfied
window A count 2 -> becomes satisfied exactly here
window A count 3 -> still one satisfied kind, not two
```

When shrinking:

```java
if (oldCount == need.get(removed)) {
    formed--;
}
```

The check occurs **before decrementing**.

If we currently have exactly the required number and remove one, that category becomes unsatisfied.

### Correctness reasoning

Maintain the invariant that `window` contains the exact frequencies of required characters inside `s[left..right]`, and `formed` counts how many required character categories currently meet their required frequency.

1. Expanding `right` updates exactly one character count.
2. When every category is satisfied, the current window is valid.
3. While valid, shrinking `left` enumerates progressively smaller valid windows with this fixed right endpoint.
4. The first removal that makes the window invalid proves there is no even smaller valid window ending at this same right endpoint.
5. Since right visits every source index, every possible optimal right endpoint is considered.
6. Therefore the globally smallest recorded valid window is optimal.

### Complexity — derive it

Building `need` scans t once:

```text
O(n)
```

The right pointer advances from 0 to m-1 once.

The left pointer also advances from 0 to at most m once.

Even though there is a nested `while`, left never moves backward:

```text
right increments <= m times
left increments  <= m times
```

With expected O(1) HashMap operations:

```text
Time  = O(m + n) expected
Space = O(k)
```

where k is the number of distinct required characters (plus their current counts).

For the canonical uppercase/lowercase-English constraint, k is bounded by the alphabet, so an `int[128]` implementation can replace the maps and make auxiliary counting storage constant with a smaller constant factor.

### Boundary conditions

- `s.length() < t.length()` -> impossible;
- `t = ""` -> this implementation returns `""`; state the convention;
- required character absent from s -> no valid window, return `""`;
- duplicate requirements such as `AABC`;
- mixed case: `A` and `a` are different;
- irrelevant characters in s should not disturb `formed`;
- many extra copies of a required character must not over-increment `formed`;
- best window may begin at index 0 or end at the final character.

### Common wrong approaches

1. **Use a HashSet instead of counts.**  
   Fails for duplicate requirements such as t = `AA`.

2. **Track total matching characters carelessly.**  
   Extra duplicates can make the counter lie unless updates are precisely bounded.

3. **Update the answer only after the shrink loop.**  
   The best window is discovered **during** shrinking.

4. **Decrement formed after decrementing without checking the old exact count.**  
   Easy off-by-one bug.

5. **Reset counts for every left position.**  
   Destroys the incremental advantage and returns toward quadratic work.

### Direct-address array variation

Because the canonical constraints use English letters, an array can replace HashMaps.

The algorithm does not change—only the representation of frequency state changes.

Use this when:
- alphabet is small and fixed;
- maximum raw performance matters;
- you do not need general Unicode/object keys.

Use HashMap when:
- character/key domain is dynamic or large;
- you want the technique to generalize to arbitrary tokens.

### Pattern transfer

The same variable-window framework appears in:

- Longest Substring Without Repeating Characters;
- Longest Substring with At Most K Distinct Characters;
- Permutation in String;
- Find All Anagrams in a String;
- Smallest Window Containing Required Tokens;
- Minimum Size Subarray Sum — but that version relies on positivity for monotone sum behavior.

Do **not** confuse Minimum Window Substring with **Minimum Window Subsequence**: the latter requires t's characters to appear in order and generally needs different reasoning.

### Memory trick

> **EXPAND TO BECOME VALID. SHRINK TO BECOME MINIMAL.**

And for the map:

> **need says what the target demands; window says what the current substring owns.**

[↑ Back to Index](#navigation-and-index)

---

<a id="h-17-valid-sudoku"></a>
## H-17. Valid Sudoku

[← H-16](#h-16-minimum-window-substring) · [Index](#navigation-and-index) · [H-18 →](#h-18-insert-delete-getrandom-o-1-randomizedset)

### Detailed question understanding

**What is the problem/lesson asking?** Valid Sudoku. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-18-insert-delete-getrandom-o-1-randomizedset"></a>
## H-18. Insert Delete GetRandom O(1) — RandomizedSet

[← H-17](#h-17-valid-sudoku) · [Index](#navigation-and-index) · [H-19 →](#h-19-lru-cache-hashmap-doubly-linked-list)

### Detailed question understanding

**What is the problem/lesson asking?** Insert Delete GetRandom O(1) — RandomizedSet. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Map + array

> **KEY INTUITION —** Map locates indices, ArrayList supplies uniform random index, swap-delete avoids O(n) shifting.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) operations; O(n) storage.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** MAP LOCATES; ARRAY RANDOMIZES.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-19-lru-cache-hashmap-doubly-linked-list"></a>
## H-19. LRU Cache — HashMap + Doubly Linked List

[← H-18](#h-18-insert-delete-getrandom-o-1-randomizedset) · [Index](#navigation-and-index) · [H-20 →](#h-20-path-sum-iii-hashmap-inside-a-tree-dfs)

### Detailed question understanding

**What is the problem/lesson asking?** LRU Cache — HashMap + Doubly Linked List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Multi-index design

> **KEY INTUITION —** HashMap supplies direct identity; linked/frequency structures supply mutable order.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) operations; O(n) storage.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** ONE STRUCTURE LOCATES; ANOTHER ORDERS.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-20-path-sum-iii-hashmap-inside-a-tree-dfs"></a>
## H-20. Path Sum III — HashMap Inside a Tree DFS

[← H-19](#h-19-lru-cache-hashmap-doubly-linked-list) · [Index](#navigation-and-index) · [H-21 →](#h-21-copy-list-with-random-pointer-hashmap-object-mapping)

### Detailed question understanding

**What is the problem/lesson asking?** Path Sum III — HashMap Inside a Tree DFS. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-21-copy-list-with-random-pointer-hashmap-object-mapping"></a>
## H-21. Copy List with Random Pointer — HashMap Object Mapping

[← H-20](#h-20-path-sum-iii-hashmap-inside-a-tree-dfs) · [Index](#navigation-and-index) · [H-22 →](#h-22-all-o-1-data-structure-hashmap-frequency-bucket-list)

### Detailed question understanding

**What is the problem/lesson asking?** Copy List with Random Pointer — HashMap Object Mapping. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Object mapping

> **KEY INTUITION —** Memoize original→copy so cycles/shared references reuse the same clone.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(V+E) or O(n); O(number of originals) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DEEP COPY NEEDS OLD→NEW MAP.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-22-all-o-1-data-structure-hashmap-frequency-bucket-list"></a>
## H-22. All O(1) Data Structure — HashMap + Frequency Bucket List

[← H-21](#h-21-copy-list-with-random-pointer-hashmap-object-mapping) · [Index](#navigation-and-index) · [H-23 →](#h-23-longest-subarray-with-sum-k)

### Detailed question understanding

**What is the problem/lesson asking?** All O(1) Data Structure — HashMap + Frequency Bucket List. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-23-longest-subarray-with-sum-k"></a>
## H-23. Longest Subarray with Sum K

[← H-22](#h-22-all-o-1-data-structure-hashmap-frequency-bucket-list) · [Index](#navigation-and-index) · [H-24 →](#h-24-contiguous-array-equal-0s-and-1s)

### Detailed question understanding

**What is the problem/lesson asking?** Longest Subarray with Sum K. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Prefix-state hashing

> **KEY INTUITION —** Translate the subarray relation into the earlier prefix state required. Count problems store frequency; longest problems store earliest index.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n) time; O(n) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** COUNT NEEDS HOW MANY; LONGEST NEEDS HOW EARLY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-24-contiguous-array-equal-0s-and-1s"></a>
## H-24. Contiguous Array — Equal 0s and 1s

[← H-23](#h-23-longest-subarray-with-sum-k) · [Index](#navigation-and-index) · [H-25 →](#h-25-count-distinct-elements-in-every-window)

### Detailed question understanding

**What is the problem/lesson asking?** Contiguous Array — Equal 0s and 1s. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Prefix-state hashing

> **KEY INTUITION —** Translate the subarray relation into the earlier prefix state required. Count problems store frequency; longest problems store earliest index.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(n) time; O(n) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** COUNT NEEDS HOW MANY; LONGEST NEEDS HOW EARLY.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-25-count-distinct-elements-in-every-window"></a>
## H-25. Count Distinct Elements in Every Window

[← H-24](#h-24-contiguous-array-equal-0s-and-1s) · [Index](#navigation-and-index) · [H-26 →](#h-26-happy-number-hashset-cycle-detection)

### Detailed question understanding

**What is the problem/lesson asking?** Count Distinct Elements in Every Window. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-26-happy-number-hashset-cycle-detection"></a>
## H-26. Happy Number — HashSet Cycle Detection

[← H-25](#h-25-count-distinct-elements-in-every-window) · [Index](#navigation-and-index) · [H-27 →](#h-27-word-pattern-bijection)

### Detailed question understanding

**What is the problem/lesson asking?** Happy Number — HashSet Cycle Detection. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-27-word-pattern-bijection"></a>
## H-27. Word Pattern — Bijection

[← H-26](#h-26-happy-number-hashset-cycle-detection) · [Index](#navigation-and-index) · [H-28 →](#h-28-clone-graph-original-node-to-copied-node)

### Detailed question understanding

**What is the problem/lesson asking?** Word Pattern — Bijection. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-28-clone-graph-original-node-to-copied-node"></a>
## H-28. Clone Graph — Original Node to Copied Node

[← H-27](#h-27-word-pattern-bijection) · [Index](#navigation-and-index) · [H-29 →](#h-29-time-based-key-value-store)

### Detailed question understanding

**What is the problem/lesson asking?** Clone Graph — Original Node to Copied Node. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Object mapping

> **KEY INTUITION —** Memoize original→copy so cycles/shared references reuse the same clone.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(V+E) or O(n); O(number of originals) map.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** DEEP COPY NEEDS OLD→NEW MAP.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-29-time-based-key-value-store"></a>
## H-29. Time-Based Key-Value Store

[← H-28](#h-28-clone-graph-original-node-to-copied-node) · [Index](#navigation-and-index) · [H-30 →](#h-30-randomizedcollection-duplicates-allowed)

### Detailed question understanding

**What is the problem/lesson asking?** Time-Based Key-Value Store. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Hash payload design

> **KEY INTUITION —** The real decision is not “HashMap?” but key→what exact reusable fact?

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) per ordinary hash operation; total depends on surrounding algorithm.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** STORE THE MINIMUM FACT THAT PREVENTS A RESCAN.

### Interview follow-ups and variations

1. Can auxiliary space be reduced, and what invariant replaces it?
2. What changes if equality/duplicate semantics change?
3. What changes if input arrives online?
4. What changes for many repeated queries?
5. Name two related problems that reuse this invariant with only one comparison or one state dimension changed.

[↑ Back to Index](#navigation-and-index)

---

<a id="h-30-randomizedcollection-duplicates-allowed"></a>
## H-30. RandomizedCollection — Duplicates Allowed

[← H-29](#h-29-time-based-key-value-store) · [Index](#navigation-and-index)

### Detailed question understanding

**What is the problem/lesson asking?** RandomizedCollection — Duplicates Allowed. Rewrite the exact input state, legal operation/relationship, and requested output before choosing a technique. Similar titles often hide materially different variants—for example nearest greater versus count of all greater values, four-direction versus eight-direction grid adjacency, or node identity versus equal node values.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `smallest valid input` | `trace base state` | base/boundary semantics |
| 2 | `typical nontrivial input` | `trace expected result` | core invariant |
| 3 | `boundary-shaped input` | `verify edge behavior` | protect implementation |

### Pattern recognition

**Primary pattern:** Map + array

> **KEY INTUITION —** Map locates indices, ArrayList supplies uniform random index, swap-delete avoids O(n) shifting.

### Brute-force / straightforward baseline

Start with the direct simulation/repeated scan that mirrors the statement. It is valuable because it exposes **what is being recomputed**. Then ask: *what exact fact from earlier work would make the next decision immediate?*

### Optimized reasoning

Name the invariant before code. The optimized solution for this family is derived from the intuition above. Every state change must preserve the invariant; if you cannot say what the working structure means after processing the first *i* items/nodes/states, the implementation is not ready.

### Detailed dry run

Show the derived lookup key, map before lookup, hit/miss, map after update, and answer after every step.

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

**Expected O(1) operations; O(n) storage.**

Count how many times each element/node/edge can enter and leave the working structure, then multiply by the operation cost: array/index O(1), expected hash O(1), balanced tree/heap O(log n), full edge scan O(E).

### Memoization / repeated-work note

Memoization is useful only when the same logical state can be solved repeatedly. In many one-pass stack/list/tree problems there are no overlapping subproblems; the data structure itself stores the minimal reusable history. In graph, prefix-hash, and repeated-query problems, `visited`, `dist`, prefix maps, parent maps, or cached subtree metadata play the “do not recompute solved state” role.

> **MEMORY TRICK —** MAP LOCATES; ARRAY RANDOMIZES.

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
