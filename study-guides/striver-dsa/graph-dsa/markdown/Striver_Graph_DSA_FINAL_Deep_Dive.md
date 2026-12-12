# Striver / Take U Forward — Graph DSA Deep Study Guide

## Navigation and Index

> Use this as the home page for the book. Every card ends with a return link.

| ID | Topic | Jump |
|---|---|---|
| **G-1** | Introduction to Graph — Types & Conventions | [Jump](#g-1-introduction-to-graph-types-and-conventions) |
| **G-2** | Graph Representation — Adjacency Matrix vs List | [Jump](#g-2-graph-representation-adjacency-matrix-vs-list) |
| **G-3** | Java Graph Representation | [Jump](#g-3-java-graph-representation) |
| **G-4** | Connected Components — Core Idea | [Jump](#g-4-connected-components-core-idea) |
| **G-5** | Breadth-First Search | [Jump](#g-5-breadth-first-search) |
| **G-6** | Depth-First Search | [Jump](#g-6-depth-first-search) |
| **G-7** | Number of Provinces | [Jump](#g-7-number-of-provinces) |
| **G-8** | Number of Islands | [Jump](#g-8-number-of-islands) |
| **G-9** | Flood Fill | [Jump](#g-9-flood-fill) |
| **G-10** | Rotten Oranges | [Jump](#g-10-rotten-oranges) |
| **G-11** | Undirected Cycle Detection — BFS | [Jump](#g-11-undirected-cycle-detection-bfs) |
| **G-12** | Undirected Cycle Detection — DFS | [Jump](#g-12-undirected-cycle-detection-dfs) |
| **G-13** | Distance to Nearest 1 — Multi-Source BFS | [Jump](#g-13-distance-to-nearest-1-multi-source-bfs) |
| **G-14** | Surrounded Regions | [Jump](#g-14-surrounded-regions) |
| **G-15** | Number of Enclaves | [Jump](#g-15-number-of-enclaves) |
| **G-16** | Number of Distinct Islands | [Jump](#g-16-number-of-distinct-islands) |
| **G-17** | Bipartite Graph — BFS | [Jump](#g-17-bipartite-graph-bfs) |
| **G-18** | Bipartite Graph — DFS | [Jump](#g-18-bipartite-graph-dfs) |
| **G-19** | Directed Cycle Detection — DFS State | [Jump](#g-19-directed-cycle-detection-dfs-state) |
| **G-20** | Eventual Safe States — DFS | [Jump](#g-20-eventual-safe-states-dfs) |
| **G-21** | Topological Sort — DFS | [Jump](#g-21-topological-sort-dfs) |
| **G-22** | Topological Sort — Kahn BFS | [Jump](#g-22-topological-sort-kahn-bfs) |
| **G-23** | Directed Cycle via Kahn | [Jump](#g-23-directed-cycle-via-kahn) |
| **G-24** | Course Schedule I & II | [Jump](#g-24-course-schedule-i-and-ii) |
| **G-25** | Eventual Safe States — Reverse Graph/Kahn | [Jump](#g-25-eventual-safe-states-reverse-graph-kahn) |
| **G-26** | Alien Dictionary | [Jump](#g-26-alien-dictionary) |
| **G-27** | Shortest Path in a DAG | [Jump](#g-27-shortest-path-in-a-dag) |
| **G-28** | Shortest Path in Unit-Weight Graph | [Jump](#g-28-shortest-path-in-unit-weight-graph) |
| **G-29** | Word Ladder I | [Jump](#g-29-word-ladder-i) |
| **G-30** | Word Ladder II | [Jump](#g-30-word-ladder-ii) |
| **G-31** | Optimized Word Ladder II | [Jump](#g-31-optimized-word-ladder-ii) |
| **G-32** | Dijkstra — Priority Queue | [Jump](#g-32-dijkstra-priority-queue) |
| **G-33** | Dijkstra — Ordered Set Variant | [Jump](#g-33-dijkstra-ordered-set-variant) |
| **G-34** | Why Ordinary Queue Fails for Weighted Shortest Path | [Jump](#g-34-why-ordinary-queue-fails-for-weighted-shortest-path) |
| **G-35** | Shortest Path with Path Reconstruction | [Jump](#g-35-shortest-path-with-path-reconstruction) |
| **G-36** | Shortest Path in Binary Maze | [Jump](#g-36-shortest-path-in-binary-maze) |
| **G-37** | Path With Minimum Effort | [Jump](#g-37-path-with-minimum-effort) |
| **G-38** | Cheapest Flights Within K Stops | [Jump](#g-38-cheapest-flights-within-k-stops) |
| **G-39** | Minimum Multiplications to Reach End | [Jump](#g-39-minimum-multiplications-to-reach-end) |
| **G-40** | Number of Ways to Arrive at Destination | [Jump](#g-40-number-of-ways-to-arrive-at-destination) |
| **G-41** | Bellman-Ford | [Jump](#g-41-bellman-ford) |
| **G-42** | Floyd-Warshall | [Jump](#g-42-floyd-warshall) |
| **G-43** | Find the City With Smallest Reachable Count | [Jump](#g-43-find-the-city-with-smallest-reachable-count) |
| **G-44** | Minimum Spanning Tree — Theory | [Jump](#g-44-minimum-spanning-tree-theory) |
| **G-45** | Prim Algorithm | [Jump](#g-45-prim-algorithm) |
| **G-46** | Disjoint Set Union | [Jump](#g-46-disjoint-set-union) |
| **G-47** | Kruskal Algorithm | [Jump](#g-47-kruskal-algorithm) |
| **G-48** | Number of Provinces — DSU | [Jump](#g-48-number-of-provinces-dsu) |
| **G-49** | Make Network Connected | [Jump](#g-49-make-network-connected) |
| **G-50** | Accounts Merge | [Jump](#g-50-accounts-merge) |
| **G-51** | Number of Islands II | [Jump](#g-51-number-of-islands-ii) |
| **G-52** | Making a Large Island | [Jump](#g-52-making-a-large-island) |
| **G-53** | Most Stones Removed | [Jump](#g-53-most-stones-removed) |
| **G-54** | Kosaraju — Strongly Connected Components | [Jump](#g-54-kosaraju-strongly-connected-components) |
| **G-55** | Bridges / Critical Connections — Tarjan Low-Link | [Jump](#g-55-bridges-critical-connections-tarjan-low-link) |
| **G-56** | Articulation Points | [Jump](#g-56-articulation-points) |

## How to study this book

Before naming an algorithm write five lines: NODE, EDGE, DIRECTION, COST, GOAL. Many graph bugs are modeling errors. Only after the model is explicit should you choose traversal, ordering, shortest-path, MST/DSU, SCC or low-link machinery.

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

<a id="g-1-introduction-to-graph-types-and-conventions"></a>
## G-1. Introduction to Graph — Types & Conventions

[Index](#navigation-and-index) · [G-2 →](#g-2-graph-representation-adjacency-matrix-vs-list)

### Detailed question understanding

Before selecting BFS, Dijkstra, DSU, or any other algorithm, translate the statement into a **graph contract**:

| Contract field | Question that must have one explicit answer |
|---|---|
| vertices | What is one vertex, how many exist, and are labels `0..V-1`, `1..V`, strings, or objects? |
| edges | What relationship creates an edge, and may a self-loop or a parallel edge exist? |
| direction | Is `(u,v)` ordered (`u → v`) or unordered (`u — v`)? |
| weight | Is there a cost/capacity/probability? Is weight `0` different from “no edge”? |
| scope | Must every component be processed, or only vertices reachable from a given start? |
| goal | Reachability, ordering, shortest path, minimum connection cost, or something else? |

This guide and the executable companion use vertices `0..V-1`. Their model permits self-loops and parallel edges only when the `GraphSpec` says so, stores weights as `long`, and never silently assumes that the graph is connected.

> **KEY INTUITION — MODEL FIRST; ALGORITHM SECOND.** A fast algorithm over the wrong direction, label domain, or edge policy is still wrong.

**Verified source note (accessed 2026-11-25).** NIST defines a graph as a vertex set plus an edge relation and distinguishes ordered directed edges from unordered undirected edges. Princeton's current `Graph` and `Digraph` APIs number vertices `0..V-1`, permit parallel edges and self-loops, and count an undirected self-loop twice in its vertex degree. Take U Forward's current introduction likewise separates directed, undirected, weighted, and unweighted models. The four examples, explicit contract, diagrams, Java implementation, validation rules, and proofs below are study-guide additions.

### Four requirement-clarifying examples

| # | Input contract | Derived state | Lesson |
|---:|---|---|---|
| 1 | undirected, `V=3`, edges `0—1, 1—2` | degree `[1,2,1]`; sum `4 = 2E` | one undirected edge contributes at both endpoints |
| 2 | directed, `V=3`, edges `0→1, 1→2` | indegree `[0,1,1]`; outdegree `[1,1,0]` | reversing an edge changes the model and often the answer |
| 3 | weighted directed, `V=4`, edges `(0,1,0)`, `(1,2,7)` | vertex `3` is isolated; `0→1` exists with weight zero | “no edge” needs a separate representation from weight `0` |
| 4 | undirected multigraph, `V=2`, edges `0—1`, `0—1`, `1—1` | degree `[2,4]`; adjacency has six arcs | parallel edges stay distinct; a self-loop contributes two to degree |

### One edge list, two different graphs

```mermaid
flowchart TB
    E["pairs: (0,1), (1,2)"]
    E --> U["undirected: 0 — 1 — 2"]
    E --> D["directed: 0 → 1 → 2"]
    U --> UD["degree = [1,2,1]"]
    D --> DD["in = [0,1,1]; out = [1,1,0]"]
```

The input numbers alone do not determine direction. A problem statement, API contract, or schema must do that.

### Model-first decision flow

```mermaid
flowchart TD
    A["Name vertices and label domain"] --> B["Define edge and direction"]
    B --> C["Define weight / absence semantics"]
    C --> D["Choose loop and parallel-edge policy"]
    D --> E["State component scope and goal"]
    E --> F["Only now select representation and algorithm"]
```

### Detailed build trace

Build Example 4 as an undirected adjacency list. Each undirected edge creates two stored arcs, including a self-loop.

| Step | source edge | adjacency after insertion | degree |
|---:|---|---|---|
| 0 | — | `0: []`, `1: []` | `[0,0]` |
| 1 | edge 0: `0—1` | `0: [(1,e0)]`, `1: [(0,e0)]` | `[1,1]` |
| 2 | edge 1: `0—1` | `0: [(1,e0),(1,e1)]`, `1: [(0,e0),(0,e1)]` | `[2,2]` |
| 3 | edge 2: `1—1` | vertex `1` receives `(1,e2)` twice | `[2,4]` |

The edge ID matters: if an algorithm later skips “the parent vertex” rather than the exact parent **edge**, it can mishandle parallel edges. The same identity convention is used in the bridge and articulation-point cards.

### Java — validated graph contract and adjacency builder

The repository companion [`GraphModelContracts.java`](../java/GraphModelContracts.java) contains the full executable checks. The core builder is:

```java
static BuiltGraph build(GraphSpec spec, List<Edge> edges) {
    Objects.requireNonNull(spec, "spec");
    Objects.requireNonNull(edges, "edges");
    if (spec.vertices() < 0) throw new IllegalArgumentException("negative V");

    List<List<Arc>> adjacency = new ArrayList<>(spec.vertices());
    for (int v = 0; v < spec.vertices(); v++) adjacency.add(new ArrayList<>());
    int[] indegree = new int[spec.vertices()];
    int[] outdegree = new int[spec.vertices()];
    int[] degree = new int[spec.vertices()];
    Set<Long> seen = new HashSet<>();

    for (int edgeId = 0; edgeId < edges.size(); edgeId++) {
        Edge edge = Objects.requireNonNull(edges.get(edgeId), "null edge");
        validateVertex(edge.from(), spec.vertices());
        validateVertex(edge.to(), spec.vertices());
        if (edge.from() == edge.to() && !spec.allowSelfLoops())
            throw new IllegalArgumentException("self-loop rejected");

        long key = edgeKey(edge.from(), edge.to(), spec.direction());
        if (!spec.allowParallelEdges() && !seen.add(key))
            throw new IllegalArgumentException("parallel edge rejected");

        adjacency.get(edge.from()).add(new Arc(edge.to(), edge.weight(), edgeId));
        if (spec.direction() == Direction.DIRECTED) {
            outdegree[edge.from()]++;
            indegree[edge.to()]++;
        } else {
            adjacency.get(edge.to()).add(new Arc(edge.from(), edge.weight(), edgeId));
            degree[edge.from()]++;
            degree[edge.to()]++; // same cell increments twice for a self-loop
        }
    }
    return freeze(spec, adjacency, indegree, outdegree, degree, edges.size());
}
```

The key correctness line for an undirected graph is the second adjacency insertion. Without it, a traversal started at `v` could not follow an edge supplied as `(u,v)` back to `u`; the representation would accidentally become directed.

### Safe adapter for the compact `int[][]` pattern

The selected source's shared Java pattern at lines 3073–3090 is intentionally compact: allocate one bucket per vertex, then insert both orientations. That shape is useful for an unweighted judge signature, but copying it as a competing implementation would discard the canonical builder's validation, edge IDs, weights, policy flags and immutable ownership boundary. The executable companion therefore projects the richer model through one narrow adapter:

```java
static List<List<Integer>> buildUndirected(int vertices, int[][] edgeRows) {
    if (edgeRows == null) throw new IllegalArgumentException("null edge table");
    List<Edge> edges = new ArrayList<>(edgeRows.length);
    for (int[] row : edgeRows) {
        if (row == null || row.length != 2) {
            throw new IllegalArgumentException("each edge row needs two endpoints");
        }
        edges.add(new Edge(row[0], row[1], 1));
    }
    BuiltGraph graph = build(
            new GraphSpec(vertices, Direction.UNDIRECTED, true, true), edges);
    return graph.adjacency().stream()
            .map(bucket -> bucket.stream().map(Arc::to).toList())
            .toList();
}
```

For `V=4` and rows `[[0,1],[0,2],[1,2]]`, the exact result is `[[1,2],[0,2],[0,1],[]]`: vertex 3 keeps its empty bucket. For rows `[[0,1],[0,1],[1,1]]`, the result is `[[1,1],[0,0,1,1]]`: parallel occurrences remain distinct and the self-loop contributes two adjacency entries. Invalid row shapes or endpoints fail closed, the input table is not mutated, and the returned nested lists are unmodifiable snapshots.

The randomized adapter law is stronger than checking one sample: for 20,000 seeded edge tables, projecting the typed undirected builder to destination integers must equal `buildUndirected`, including loops, parallel edges and isolated vertices. This keeps one graph-construction authority while still supporting the common compact signature.

### Correctness argument

Maintain this loop invariant after processing the first `k` source edges:

1. every processed directed edge has exactly one adjacency arc, from its source to its destination;
2. every processed undirected edge has exactly two adjacency arcs with the same edge ID, one per orientation—even for a self-loop;
3. each degree array equals the number of incident processed edge ends under that graph's convention; and
4. no unprocessed edge appears.

The invariant is true before the loop because all lists and counts are empty. One legal directed insertion adds exactly its source arc and increments exactly one outdegree and one indegree. One legal undirected insertion adds both orientations and increments both endpoints; when the endpoints are equal, the same cell is intentionally incremented twice. No other state changes, so the invariant is preserved. At termination `k=E`, the representation and degree summaries describe exactly the entire input edge multiset.

### Boundary conditions and contract failures

- `V=0` is a legal empty graph only when the edge list is empty.
- Reject endpoints outside `0..V-1`; do not “fix” one-based labels by guessing.
- Preserve an isolated vertex with an empty adjacency list.
- Decide whether self-loops and parallel edges are legal before building. A **simple graph** rejects both; a multigraph may keep them.
- Preserve zero and negative weights as data. Whether an algorithm supports them is a later choice (for example, ordinary Dijkstra does not support negative edges).
- Store an edge ID when edge identity matters; endpoint pairs alone cannot distinguish parallel edges.
- A disconnected graph requires a traversal start from every unvisited vertex when the goal covers the whole graph.

### Complexity — derive it from stored arcs

Validation plus construction takes **O(V+E)** expected time with the hash-set duplicate check. Space is **O(V+E)**: `V` adjacency buckets and either `E` directed arcs or `2E` undirected arcs, plus degree arrays and at most `E` duplicate keys. Iterating one adjacency bucket costs time proportional to its stored degree/outdegree; traversing all buckets visits every stored arc once.

There is no dynamic-programming memoization here. The adjacency list is the normalized reusable model that prevents every later algorithm from repeatedly rescanning the raw edge list.

### Primary references

- [NIST Dictionary of Algorithms and Data Structures — graph](https://xlinux.nist.gov/dads/HTML/graph.html)
- [NIST DADS — directed graph](https://xlinux.nist.gov/dads/HTML/directedGraph.html)
- [Princeton Algorithms 4/e — undirected `Graph`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Graph.html)
- [Princeton Algorithms 4/e — `Digraph`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Digraph.html)
- [Oracle Java 21 — `List`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) and [`ArrayList`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) — unmodifiable snapshots and amortized append cost used by the adapter/build accounting.
- [Take U Forward — Introduction to Graph](https://takeuforward.org/blogs/data-structure-and-algorithm/introduction-to-graph)
- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, Java pattern-library Graph construction lines 3073–3090. Its two-orientation loop was retained through the validated adapter; its mutable, unchecked surface was not copied.

Oracle Java 21 `List.copyOf`/unmodifiable-list semantics, `ArrayList.add` amortized cost and Princeton's adjacency-list/self-loop convention were reverified on 2026-12-11 before this adapter was promoted.

> **MEMORY TRICK — V-E-D-W-S-G:** vertices, edges, direction, weight, scope, goal.

### Interview follow-ups and variations

1. How would one-based or string labels be normalized without losing the original identity?
2. When is an adjacency matrix preferable despite `O(V²)` space?
3. How do parallel edges change bridge detection, minimum spanning trees, or edge removal?
4. Which shortest-path algorithms remain valid after adding zero or negative weights?
5. How would immutable, streaming, or dynamically deleted edges change ownership and representation?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-2-graph-representation-adjacency-matrix-vs-list"></a>
## G-2. Graph Representation — Adjacency Matrix vs List

[← G-1](#g-1-introduction-to-graph-types-and-conventions) · [Index](#navigation-and-index) · [G-3 →](#g-3-java-graph-representation)

### Detailed question understanding

The same graph contract can have several physical representations. Choose by the operations and density the problem actually needs—not by habit.

| Requirement | Adjacency matrix | Adjacency list |
|---|---|---|
| stored state | one cell for every ordered vertex pair | one bucket per vertex plus real outgoing arcs |
| space | `Θ(V²)` | `Θ(V+E)` |
| test whether `u→v` exists | `Θ(1)` | `Θ(outdegree(u))` with a plain list |
| iterate neighbors of `u` | `Θ(V)` row scan | `Θ(outdegree(u))` |
| initialize/build | `Θ(V²+E)` | `Θ(V+E)` |
| natural fit | dense graphs; many arbitrary edge-existence queries | sparse graphs; traversals and edge scans |

These costs assume a boolean matrix and a plain list. A bit matrix changes constants; a per-vertex hash set gives expected constant-time membership but uses more memory; weighted or parallel edges require richer cell/bucket values.

> **KEY INTUITION — STORE WHAT THE NEXT OPERATION MUST ENUMERATE.** Traversals enumerate real neighbors, so sparse graphs usually want adjacency lists. Constant-time arbitrary pair queries may justify a matrix.

**Verified source note (accessed 2026-11-25).** Princeton Algorithms 4/e presents a vertex-indexed adjacency-list `Graph` and a separate boolean-matrix implementation; its list representation uses `Θ(V+E)` space, while the matrix has one boolean per pair. Oracle's Java 21 `ArrayList` contract gives constant-time `get` and amortized constant-time `add`, supporting the list-build accounting used here. The bounded Take U Forward lesson explicitly compares the two representations and requires both orientations for an undirected edge. The examples, parity contract, diagrams, Java oracle and proofs below are study-guide additions.

### Four requirement-clarifying examples

| # | Graph contract | Matrix observation | List observation |
|---:|---|---|---|
| 1 | undirected `V=4`, edges `0—1, 0—2, 1—2`; vertex `3` isolated | symmetric `1` cells; row 3 all false | `[[1,2],[0,2],[0,1],[]]` |
| 2 | directed `V=3`, edges `0→1, 1→2` | `M[0][1]` and `M[1][2]` only | `[[1],[2],[]]` |
| 3 | complete undirected `K4` | 16 cells represent 6 edges; row scan cost 4 | 12 stored arcs; every list length 3 |
| 4 | weighted parallel edges `(0,1,7)` and `(0,1,3)` | one boolean loses weight/identity; a cost matrix must define aggregation such as `min` | two `Arc` records preserve both edge IDs and weights |

### Sparse versus dense storage picture

```mermaid
flowchart LR
    S["Sparse: V=6, E=4"] --> SM["matrix: 36 cells"]
    S --> SL["list: 6 buckets + 8 undirected arcs"]
    D["Dense K6: E=15"] --> DM["matrix: 36 cells"]
    D --> DL["list: 6 buckets + 30 undirected arcs"]
```

Do not compare only `E` with `V²`: the matrix is simple and predictable, while the list exposes only real neighbors. The required operations decide whether that memory trade is worthwhile.

### Detailed build trace

Build Example 1 from the edge stream. The matrix and list must answer the same simple-graph membership queries after every step.

| Step | input edge | new matrix cells | adjacency buckets | parity check |
|---:|---|---|---|---|
| 0 | — | all false | `[[],[],[],[]]` | every pair absent |
| 1 | `0—1` | `[0][1]`, `[1][0]` | `[[1],[0],[],[]]` | `has(0,1)=has(1,0)=true` |
| 2 | `0—2` | `[0][2]`, `[2][0]` | `[[1,2],[0],[0],[]]` | row 0 and bucket 0 both expose `{1,2}` |
| 3 | `1—2` | `[1][2]`, `[2][1]` | `[[1,2],[0,2],[0,1],[]]` | all 16 pair queries agree |

Vertex `3` is never mentioned by an edge, yet both representations retain it: an all-false row and an empty bucket.

### Representation selection flow

```mermaid
flowchart TD
    A["Exact contract: simple, weighted, or multigraph?"] --> B{"Enumerate real neighbors often?"}
    B -->|yes| L["adjacency list"]
    B -->|no| C{"Many arbitrary pair queries and V² fits?"}
    C -->|yes| M["adjacency matrix / bit matrix"]
    C -->|no| H["list plus set/index, chosen from measured operations"]
```

### Java — build both and cross-check the contract

The full executable companion is [`GraphRepresentationContracts.java`](../java/GraphRepresentationContracts.java). It models a **simple unweighted graph**: duplicate input edges are idempotent, and both representations expose the same membership and neighbor sets.

```java
static Pair buildBoth(int vertices, boolean directed, List<Edge> edges) {
    validateVertexCount(vertices);
    boolean[][] matrix = new boolean[vertices][vertices];
    List<Set<Integer>> sets = new ArrayList<>(vertices);
    for (int u = 0; u < vertices; u++) sets.add(new LinkedHashSet<>());

    for (Edge edge : edges) {
        validateVertex(edge.from(), vertices);
        validateVertex(edge.to(), vertices);
        matrix[edge.from()][edge.to()] = true;
        sets.get(edge.from()).add(edge.to());

        if (!directed) {
            matrix[edge.to()][edge.from()] = true;
            sets.get(edge.to()).add(edge.from());
        }
    }

    List<List<Integer>> adjacency = sets.stream()
            .map(set -> List.copyOf(set))
            .toList();
    return new Pair(new MatrixGraph(matrix), new ListGraph(adjacency));
}
```

For a production multigraph, do **not** use this boolean/idempotent contract. Store an `Arc(to, weight, edgeId)` per occurrence as G‑1 does, or define exactly what a matrix cell aggregates.

### Correctness argument

After processing the first `k` input edges, maintain:

1. `matrix[u][v]` is true iff at least one processed edge permits `u→v`;
2. list bucket `u` contains `v` iff that same permitted relation exists; and
3. every vertex has one row and one bucket, even if isolated.

All cells and buckets are empty initially, so the invariant holds. A directed edge sets and inserts exactly `(u,v)`. An undirected edge additionally sets and inserts `(v,u)`. Set insertion makes duplicates idempotent in both representations. No unrelated pair changes, so the invariant is preserved. At termination, every pair query and neighbor set therefore agrees.

### Complexity — include initialization, not only edge insertion

- **Matrix:** allocating/clearing `V×V` cells costs `Θ(V²)` time and space; processing the edge stream adds `Θ(E)` time. One membership query is `Θ(1)` and a neighbor scan is `Θ(V)`.
- **List:** creating `V` buckets and inserting the arcs costs expected `Θ(V+E)` with hash-backed deduplication in this companion; the final plain lists use `Θ(V+E)` space. Plain-list membership is `Θ(degree(u))`; neighbor iteration is `Θ(degree(u))`.
- **Undirected storage:** a non-loop edge appears in both endpoint buckets. A self-loop may appear once or twice depending on the declared degree/iteration contract; G‑1 uses the Princeton convention of two stored arcs.

No memoization is involved. Representation is preprocessing: pay once to make later membership or neighbor operations match the algorithm's access pattern.

### Boundary conditions and failure modes

- Keep all `V` rows/buckets, including isolated vertices.
- Reject labels outside `0..V-1`; never infer one-based conversion.
- A boolean matrix collapses parallel edges and cannot preserve edge identity.
- A numeric matrix needs a separate absence sentinel; weight `0` may be a real edge.
- `V²` can overflow an `int` capacity calculation before allocation; check using `long` and a memory budget.
- For immutable consumers, freeze buckets so callers cannot corrupt shared graph state.
- Matrix/list iteration order is not a graph property; sort only when the required output order demands it.

### Primary references

- [Princeton Algorithms 4/e — Undirected Graphs and representations](https://algs4.cs.princeton.edu/41graph/)
- [Princeton Algorithms 4/e — adjacency-matrix implementation](https://algs4.cs.princeton.edu/41graph/AdjMatrixGraph.java.html)
- [Princeton Algorithms 4/e — adjacency-list `Graph`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Graph.html)
- [Oracle Java 21 — `ArrayList`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)
- [Take U Forward — Graph representation in C++ lesson](https://takeuforward.org/graph/graph-representation-in-c)

> **MEMORY TRICK — MATRIX SCANS POSSIBILITIES; LIST SCANS REALITY.**

### Interview follow-ups and variations

1. What changes for a bit-packed matrix, a per-vertex hash set, or compressed sparse row (CSR)?
2. How should a matrix cell represent the lightest of several parallel weighted edges?
3. Which representation supports dynamic insertion/deletion with the required latency?
4. When can `Θ(V²)` memory still be faster in practice because of locality and bit operations?
5. How would you preserve deterministic neighbor order without making every insertion expensive?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-3-java-graph-representation"></a>
## G-3. Java Graph Representation

[← G-2](#g-2-graph-representation-adjacency-matrix-vs-list) · [Index](#navigation-and-index) · [G-4 →](#g-4-connected-components-core-idea)

### Detailed question understanding

Build a Java adjacency list from a declared vertex count and edge stream. The contract must say whether the graph is directed, whether weights and parallel edges matter, and who may mutate the result.

This card assumes vertices `0..V-1`, preserves every input edge occurrence, assigns its input index as `edgeId`, and stores `Arc(to, weight, edgeId)`. For an undirected graph, every input edge creates two oriented arcs—even a self-loop. That convention makes degree equal the bucket size and retains edge identity for later low-link or removal algorithms.

> **KEY INTUITION — AN ADJACENCY LIST IS AN OWNED, TYPED INDEX OVER THE EDGE STREAM.** Keep empty buckets for isolated vertices, retain the fields future algorithms need, and freeze the finished structure when callers should only read it.

**Verified source note (accessed 2026-11-25).** Princeton Algorithms 4/e models an undirected graph as a vertex-indexed array of adjacency bags, permits parallel edges and self-loops, and stores a self-loop twice. Oracle Java 21 documents amortized constant-time `ArrayList.add`; `List.copyOf` creates an unmodifiable snapshot in encounter order. The bounded Take U Forward lesson requires Java adjacency lists for weighted and unweighted input. The typed ownership contract, diagrams, traces, proofs and executable oracle below are study-guide additions.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | undirected `V=4`, `(0,1,4)`, `(0,2,7)` | `adj[0]=[(1,4,#0),(2,7,#1)]`; `adj[3]=[]` | reverse arcs plus isolated bucket |
| 2 | directed `V=3`, `(0,1,5)`, `(1,2,-2)` | only `0→1` and `1→2`; negative weight is preserved | direction and data are representation facts |
| 3 | undirected parallel edges `(0,1,9)`, `(0,1,3)` | both buckets retain edge IDs `#0` and `#1` | endpoint pairs alone are not edge identity |
| 4 | undirected self-loop `(1,1,6)` | bucket 1 contains two arcs with edge ID `#0` | degree contribution is two under this convention |

### Java ownership model

```mermaid
flowchart TD
    E["InputEdge(from, to, weight)"] --> B["validate endpoints"]
    B --> F["append forward Arc"]
    F --> D{"directed?"}
    D -->|yes| Z["freeze every bucket"]
    D -->|no| R["append reverse Arc"]
    R --> Z
```

Use a typed record instead of `int[]`: `arc.to()` and `arc.weight()` cannot be accidentally swapped. Build with mutable `ArrayList` buckets, then snapshot every inner list and the outer list. Returning only an unmodifiable outer list is insufficient because callers could still mutate its buckets.

### Detailed build trace

Trace Example 1. The input position becomes the stable edge ID.

| Step | input | mutation | adjacency after step |
|---:|---|---|---|
| 0 | — | allocate four buckets | `[[],[],[],[]]` |
| 1a | edge `#0=(0,1,4)` | append forward `(1,4,#0)` to bucket 0 | `[[(1,4,#0)],[],[],[]]` |
| 1b | undirected reverse | append `(0,4,#0)` to bucket 1 | `[[(1,4,#0)],[(0,4,#0)],[],[]]` |
| 2a | edge `#1=(0,2,7)` | append forward `(2,7,#1)` to bucket 0 | `[[(1,4,#0),(2,7,#1)],[(0,4,#0)],[],[]]` |
| 2b | undirected reverse | append `(0,7,#1)` to bucket 2, then freeze | `[[(1,4,#0),(2,7,#1)],[(0,4,#0)],[(0,7,#1)],[]]` |

Vertex `3` survives because buckets are allocated from `V`, not discovered from edges.

### Java — typed, immutable adjacency list

The full executable companion is [`GraphAdjacencyListContracts.java`](../java/GraphAdjacencyListContracts.java).

```java
record InputEdge(int from, int to, long weight) {}
record Arc(int to, long weight, int edgeId) {}

static Graph build(int vertices, boolean directed, List<InputEdge> edges) {
    if (vertices < 0) throw new IllegalArgumentException("negative V");
    Objects.requireNonNull(edges, "edges");

    List<List<Arc>> mutable = new ArrayList<>(vertices);
    for (int v = 0; v < vertices; v++) mutable.add(new ArrayList<>());

    for (int edgeId = 0; edgeId < edges.size(); edgeId++) {
        InputEdge edge = Objects.requireNonNull(edges.get(edgeId), "null edge");
        validateVertex(edge.from(), vertices);
        validateVertex(edge.to(), vertices);
        mutable.get(edge.from()).add(new Arc(edge.to(), edge.weight(), edgeId));
        if (!directed) {
            mutable.get(edge.to()).add(new Arc(edge.from(), edge.weight(), edgeId));
        }
    }

    List<List<Arc>> frozen = mutable.stream().map(List::copyOf).toList();
    return new Graph(vertices, directed, edges.size(), frozen);
}
```

The returned `Graph` owns an immutable snapshot of the adjacency structure. `long weight` prevents representation-level truncation; whether a later algorithm accepts negative weights is a separate algorithm contract.

### Correctness argument

After processing the first `k` input edges:

1. every vertex owns exactly one bucket, including isolated vertices;
2. for each processed edge `i=(u,v,w)`, bucket `u` contains exactly one arc `(v,w,i)`;
3. if the graph is undirected, bucket `v` additionally contains exactly one arc `(u,w,i)`; and
4. no arc refers to an unprocessed edge ID.

The invariant is true for `k=0` because all `V` buckets are empty. Processing edge `k` validates both endpoints, appends exactly its required forward arc and, only for an undirected graph, its required reverse arc. No earlier bucket entry changes. Therefore the invariant holds for `k+1`; at `k=E`, the adjacency list represents the complete input multiset. Freezing copies changes mutability, not content.

### Complexity and ownership costs

Creating `V` buckets costs `Θ(V)`. Each directed input creates one arc; each undirected input creates two, so construction and freezing cost `Θ(V+E)` time and space. Iterating bucket `u` costs `Θ(outdegree(u))` for directed graphs or `Θ(degree(u))` under the declared undirected convention. `ArrayList.add` is amortized `O(1)`; freezing is deliberately linear because it establishes ownership.

There is no memoization: the representation is a reusable index that prevents later algorithms from rescanning all `E` raw edges to discover one vertex's neighbors.

### Boundary conditions and contract failures

- `V=0` is valid only with an empty edge list; any endpoint is out of range.
- Reject negative `V`, null edge lists, null edge records and endpoints outside `0..V-1`.
- Do not discard negative or zero weights at representation time.
- Preserve parallel edges when edge multiplicity or identity can matter.
- Decide the self-loop convention explicitly; this card stores two arcs for an undirected loop.
- `List.copyOf` is shallow: using immutable `Arc` records makes that sufficient here.
- Encounter order is deterministic in this builder but is not an intrinsic graph property.
- For concurrent mutation, publish a new immutable graph snapshot or add explicit synchronization; fail-fast iterators are not a correctness mechanism.

### Primary references

- [Oracle Java 21 — `ArrayList`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)
- [Oracle Java 21 — `List.copyOf`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection))
- [Oracle Java 21 — records](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Record.html)
- [Princeton Algorithms 4/e — adjacency-list `Graph`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Graph.html)
- [Take U Forward — Graph representation in Java](https://takeuforward.org/graph/graph-representation-in-java)

> **MEMORY TRICK — ALLOCATE, VALIDATE, EXPAND, FREEZE.**

### Interview follow-ups and variations

1. When is `List<List<Integer>>` sufficient, and when is an `Arc` record required?
2. How would a simple-graph contract reject or deduplicate parallel edges?
3. What changes if vertices use strings or sparse external IDs?
4. How would compressed sparse row trade build cost for locality and lower overhead?
5. How would dynamic insertion/deletion change the immutable ownership design?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-4-connected-components-core-idea"></a>
## G-4. Connected Components — Core Idea

[← G-3](#g-3-java-graph-representation) · [Index](#navigation-and-index) · [G-5 →](#g-5-breadth-first-search)

### Detailed question understanding

Given an **undirected** graph with vertices `0..V-1`, partition every vertex into its maximal connected component. Return a dense component ID for each vertex and, when requested, the component members.

A traversal from one root reaches exactly that root's component—not the whole graph. Therefore the essential structure is an outer loop over every vertex plus one BFS/DFS from each still-unassigned vertex.

> **KEY INTUITION — ONE NEW ROOT MEANS ONE NEW COMPONENT.** Mark a vertex when it enters the queue so cycles, self-loops and parallel edges cannot enqueue it repeatedly.

**Verified source note (accessed 2026-11-26).** NIST defines connected components as maximal connected subgraphs that partition the vertices. Princeton Algorithms 4/e exposes dense component IDs `0..k-1`, connectivity and count queries, and gives `Θ(V+E)` preprocessing with `Θ(V)` extra space. Oracle Java 21 documents amortized constant-time deque operations used by the iterative BFS. The deterministic ID contract, traces, Java implementation, diagrams and independent union-find oracle below are study-guide additions.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `V=6`, edges `0—1, 1—2, 3—4` | members `[[0,1,2],[3,4],[5]]`, IDs `[0,0,0,1,1,2]` | disconnected graph plus isolated vertex |
| 2 | `V=3`, triangle `0—1—2—0` | one component | cycles do not create extra components |
| 3 | `V=3`, no edges | three singleton components | every vertex must be an outer-loop candidate |
| 4 | `V=2`, loop `0—0` and two copies of `0—1` | one component | loops/parallel edges do not change reachability |

Component IDs here are deterministic: scan roots in ascending vertex order, and assign the next ID to the first unassigned root. Member order is BFS encounter order and depends on adjacency order; connectivity does not.

### Why one start is insufficient

```mermaid
flowchart TD
    O["scan vertex v = 0..V-1"] --> A{"already assigned?"}
    A -->|yes| O
    A -->|no| N["create next component ID"]
    N --> B["BFS from v; assign every reached vertex"]
    B --> O
```

The outer loop supplies completeness across components. The inner traversal supplies closure within one component.

### Detailed trace — Example 1

| Step | outer/root or queue action | queue | component IDs | members completed/in progress |
|---:|---|---|---|---|
| 0 | initialize | `[]` | `[-1,-1,-1,-1,-1,-1]` | `[]` |
| 1 | root `0` → ID `0` | `[0]` | `[0,-1,-1,-1,-1,-1]` | `[0]` |
| 2 | pop `0`, accept `1` | `[1]` | `[0,0,-1,-1,-1,-1]` | `[0,1]` |
| 3 | pop `1`, reject seen `0`, accept `2` | `[2]` | `[0,0,0,-1,-1,-1]` | `[0,1,2]` |
| 4 | root `3` → ID `1`, then accept `4` | `[4]` | `[0,0,0,1,1,-1]` | `[[0,1,2],[3,4]]` |
| 5 | root `5` → ID `2` | `[5]` | `[0,0,0,1,1,2]` | `[[0,1,2],[3,4],[5]]` |

### Java — outer loop plus iterative BFS

The full executable companion is [`GraphComponentsContracts.java`](../java/GraphComponentsContracts.java).

```java
static Components findComponents(int vertices, List<Edge> edges) {
    List<List<Integer>> graph = buildUndirected(vertices, edges);
    int[] id = new int[vertices];
    Arrays.fill(id, -1);
    List<List<Integer>> members = new ArrayList<>();

    for (int root = 0; root < vertices; root++) {
        if (id[root] != -1) continue;
        int component = members.size();
        List<Integer> current = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        id[root] = component;              // mark when enqueued
        queue.addLast(root);

        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            current.add(vertex);
            for (int next : graph.get(vertex)) {
                if (id[next] == -1) {
                    id[next] = component;  // prevents duplicate enqueue
                    queue.addLast(next);
                }
            }
        }
        members.add(List.copyOf(current));
    }
    return freezeResult(id, members);
}
```

### Correctness argument

Before each outer-loop iteration at vertex `v`, every earlier vertex is assigned to exactly its true connected component, and every assigned component is complete. If `v` is already assigned, it belongs to one of those complete components. Otherwise `v` is the smallest vertex in a not-yet-discovered component.

The BFS invariant is: queued or processed vertices are exactly the discovered vertices reachable from the root, all have the new component ID, and no vertex is enqueued twice. Mark-on-enqueue preserves uniqueness. Every accepted neighbor is reachable; conversely, along any path from the root, induction on path length ensures the next vertex is eventually accepted. Thus BFS assigns exactly the root's maximal connected component. When the outer loop ends, every vertex has been considered, so the returned components are disjoint and cover all vertices.

### Complexity — count vertices and stored arcs

Building the undirected adjacency list costs `Θ(V+E)` time and space. Each vertex is enqueued once, and each of the `2E` stored arcs is inspected once, so component discovery is `Θ(V+E)` time with `Θ(V)` auxiliary queue/ID space. Returning all members uses `Θ(V)` output space. After preprocessing, checking whether two vertices share an ID is `O(1)`.

The `id` array is the reusable solved-state table: it prevents repeated traversal of an already classified component.

### Boundary conditions and contract failures

- `V=0` returns zero components and empty outputs.
- With `V>0` and no edges, return `V` singleton components.
- Reject null edges, null edge records and endpoints outside `0..V-1`.
- Self-loops and parallel edges do not alter the partition; visited state absorbs them safely.
- This contract is for **undirected** connectivity. Directed graphs require weak components (ignore direction) or strongly connected components—state which one.
- Recursive DFS may overflow the call stack on a long chain; iterative BFS/DFS avoids that risk.
- Mark when enqueueing/pushing, not when removing, to bound duplicate frontier entries.

### Primary references

- [NIST DADS — connected components](https://xlinux.nist.gov/dads/HTML/connectedComponents.html)
- [Princeton Algorithms 4/e — connected-components API](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/CC.html)
- [Princeton Algorithms 4/e — undirected graph applications](https://algs4.cs.princeton.edu/41graph/)
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html)
- [Take U Forward — Connected components](https://takeuforward.org/graph/connected-components-in-graphs)

> **MEMORY TRICK — OUTER LOOP FINDS ROOTS; INNER LOOP CLOSES COMPONENTS.**

### Interview follow-ups and variations

1. How would you return only the component count, sizes, or largest component?
2. When is union-find preferable to traversal for incremental edge additions?
3. How do weak and strong components differ for directed graphs?
4. How would a grid's four- versus eight-neighbor rule change the components?
5. Can component IDs remain stable after dynamic edge insertion or deletion?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-5-breadth-first-search"></a>
## G-5. Breadth-First Search

[← G-4](#g-4-connected-components-core-idea) · [Index](#navigation-and-index) · [G-6 →](#g-6-depth-first-search)

### Detailed question understanding

Given a directed or undirected adjacency list and a valid source, return the vertices reachable from that source in breadth-first order. This contract also returns minimum **edge-count** distance and one parent certificate per reached vertex.

BFS explores a frontier in nondecreasing distance layers. Traversal order within a layer depends on adjacency encounter order; it is not a unique graph property.

> **KEY INTUITION — THE QUEUE HOLDS THE NEXT DISTANCE FRONTIER.** Mark when enqueueing, not when dequeueing, so each vertex enters the queue once and its first parent already proves a shortest path.

**Verified source note (accessed 2026-11-26).** Princeton Algorithms 4/e proves that BFS computes shortest paths by number of edges and runs in `Θ(V+E)` worst-case time. Oracle Java 21 documents amortized constant-time `ArrayDeque` operations. The bounded Take U Forward lesson stresses adjacency-order output and mark-on-enqueue. The distance/parent contract, traces, diagrams, validation and executable all-pairs oracle below are study-guide additions.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | edges `0→1,0→2,1→3,2→4`, source `0` | order `[0,1,2,3,4]`, distances `[0,1,1,2,2]` | canonical layers |
| 2 | same graph, source `3` | order `[3]`; others distance `-1` | source-scoped traversal |
| 3 | adjacency of `0` changed from `[1,2]` to `[2,1]` | order begins `[0,2,1,…]`; distances unchanged | order is representation-dependent |
| 4 | cycle `0→1→2→0` plus two copies of `0→1` | each vertex appears once | mark-on-enqueue absorbs cycles/duplicates |

### Queue and layer model

```mermaid
flowchart LR
    L0["distance 0: source"] --> L1["distance 1: source neighbors"]
    L1 --> L2["distance 2: first unseen neighbors"]
    L2 --> LX["continue until queue empty"]
```

### Detailed trace — Example 1

| Step | remove | newly enqueue | queue after step | order | distances fixed |
|---:|---:|---|---|---|---|
| 0 | — | `0` | `[0]` | `[]` | `d[0]=0` |
| 1 | `0` | `1,2` | `[1,2]` | `[0]` | `d[1]=d[2]=1` |
| 2 | `1` | `3` | `[2,3]` | `[0,1]` | `d[3]=2` |
| 3 | `2` | `4` | `[3,4]` | `[0,1,2]` | `d[4]=2` |
| 4–5 | `3,4` | — | `[]` | `[0,1,2,3,4]` | final |

If marking were delayed until removal, the same vertex could be enqueued by multiple parents. The distances might survive, but queue size and chosen parent would no longer obey this contract.

### Java — traversal, distance and parent certificate

The full executable companion is [`GraphBfsContracts.java`](../java/GraphBfsContracts.java).

```java
static BfsResult bfs(List<List<Integer>> graph, int source) {
    int[] distance = new int[graph.size()];
    int[] parent = new int[graph.size()];
    Arrays.fill(distance, -1);
    Arrays.fill(parent, -1);
    Deque<Integer> queue = new ArrayDeque<>();
    List<Integer> order = new ArrayList<>();

    distance[source] = 0;
    queue.addLast(source);
    while (!queue.isEmpty()) {
        int vertex = queue.removeFirst();
        order.add(vertex);
        for (int next : graph.get(vertex)) {
            if (distance[next] == -1) {
                distance[next] = distance[vertex] + 1;
                parent[next] = vertex;
                queue.addLast(next);
            }
        }
    }
    return freeze(order, distance, parent);
}
```

### Correctness argument

Maintain that every queued vertex is reached, has its minimum edge-count distance fixed, and appears in the queue exactly once; queue order is nondecreasing by distance. This is true initially for the source. When removing a vertex at distance `d`, every unseen neighbor receives distance `d+1`. Any path to that neighbor must first reach some predecessor; because BFS removes all layers below `d+1` first, no shorter path can appear later. Mark-on-enqueue prevents a second insertion. When the queue empties, precisely the reachable vertices have finite distance, and following parent links decreases distance by one until the source.

### Complexity and boundaries

Each reached vertex enters and leaves the queue once, and each outgoing arc of a reached vertex is inspected once: `O(V+E)` worst-case time and `O(V)` auxiliary/output state. `ArrayDeque` endpoint operations are amortized `O(1)`.

- Reject null graphs, null buckets, invalid neighbor labels and an invalid source.
- An empty graph has no valid source; a singleton returns `[0]` from source `0`.
- Unreachable vertices retain distance and parent `-1`.
- BFS minimizes edge count, not weighted cost; use an appropriate shortest-path algorithm for weights.
- To traverse every component, use the G-4 outer-loop pattern; do not silently change a source-scoped contract.
- Parent choice and within-layer order depend on adjacency order.

### Primary references

- [Princeton Algorithms 4/e — undirected graphs and BFS proposition](https://algs4.cs.princeton.edu/41graph/)
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html)
- [Take U Forward — Breadth-first search](https://takeuforward.org/graph/breadth-first-search-bfs-level-order-traversal)

> **MEMORY TRICK — ENQUEUE ONCE; DISTANCE IS DONE.**

### Interview follow-ups and variations

1. How do you reconstruct one shortest path from the parent array?
2. What changes for multi-source BFS?
3. Why does ordinary BFS fail for arbitrary positive weights?
4. When can bidirectional BFS reduce explored state?
5. How do adjacency sorting costs affect deterministic output?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-6-depth-first-search"></a>
## G-6. Depth-First Search

[← G-5](#g-5-breadth-first-search) · [Index](#navigation-and-index) · [G-7 →](#g-7-number-of-provinces)

### Detailed question understanding

Given a validated adjacency list and source `s`, return the **DFS preorder of exactly the vertices reachable from `s`**, following each adjacency bucket in stored order. Retain the first-discovery parent of every reached non-source vertex as a DFS-tree certificate.

This is source-scoped traversal, not a whole-graph forest. Unreachable vertices do not appear. Output is deterministic only relative to the supplied adjacency order; DFS promises neither lexicographically smallest order nor a shortest path.

> **KEY INTUITION — CLAIM, DESCEND, RESUME.** Claim a vertex before following any edge, fully explore the first unseen neighbor, then resume the suspended parent at its next neighbor.

**Verified source note (accessed 2026-11-26).** The selected verified Graph guide and four earlier workbooks agree on mark-before-recursing, adjacency-order preorder and `O(V+E)` traversal. One older Markdown workbook accidentally commented out its `seen[u] = true` statement; the canonical code below does not copy that defect. Princeton Algorithms 4/e states that DFS marks source-reachable vertices and first-discovery edges form a parent-link tree. Oracle Java 21 recommends `Deque` instead of legacy `Stack` for LIFO work. The explicit frame machine, validation, examples, proof and executable oracle suite below are study-guide additions.

### Four requirement-clarifying examples

| # | Input / setup | DFS preorder from source | Why it matters |
|---:|---|---|---|
| 1 | undirected buckets `[[1,2],[0,3],[0,4],[1],[2]]`, `s=0` | `[0,1,3,2,4]` | canonical adjacency-order traversal |
| 2 | three isolated vertices, `s=2` | `[2]` | traversal is source-scoped |
| 3 | Example 1 but bucket `0=[2,1]` | `[0,2,4,1,3]` | neighbor order changes a valid DFS preorder |
| 4 | buckets `[[0,1,1],[0,2],[1]]`, `s=0` | `[0,1,2]` | loops, parallel edges and a cycle still visit once |

The same implementation handles directed or undirected buckets. Direction is already encoded by the adjacency list; traversal must not invent reverse edges.

### Recursive meaning and explicit frames

```mermaid
flowchart TD
    A["claim source; emit preorder"] --> B{"top frame has next neighbor?"}
    B -->|no| C["pop finished frame"]
    C --> B
    B -->|yes| D["advance parent cursor"]
    D --> E{"neighbor already seen?"}
    E -->|yes| B
    E -->|no| F["claim child; set parent; emit"]
    F --> G["push child frame"]
    G --> B
```

A frame `(vertex, nextNeighborIndex)` is a suspended recursive call: earlier neighbors were examined and the indexed neighbor is next. It preserves recursive adjacency order without using the JVM call stack.

A shorter iterative variant pushes every neighbor onto a vertex stack. It must push in reverse order to imitate recursive preorder, and duplicate pending vertices complicate its state. Frames encode the recursive control state directly and keep at most one live frame per reached vertex.

### Exact frame trace for Example 1

Frame notation is `vertex:nextIndex`; the active frame is leftmost.

| Step | stack before | inspected edge / action | order | parent update |
|---:|---|---|---|---|
| 0 | `[]` | claim `0`; push `0:0` | `[0]` | — |
| 1 | `[0:0]` | `0→1` unseen; claim/push `1` | `[0,1]` | `parent[1]=0` |
| 2 | `[1:0,0:1]` | `1→0` already seen | `[0,1]` | — |
| 3 | `[1:1,0:1]` | `1→3` unseen; claim/push `3` | `[0,1,3]` | `parent[3]=1` |
| 4 | `[3:0,1:2,0:1]` | skip `3→1`; finish `3`, then `1` | `[0,1,3]` | — |
| 5 | `[0:1]` | `0→2` unseen; claim/push `2` | `[0,1,3,2]` | `parent[2]=0` |
| 6 | `[2:0,0:2]` | skip `2→0`; take `2→4`; finish | `[0,1,3,2,4]` | `parent[4]=2` |

The parent certificate is `[-1,0,0,1,2]`. Following parents from a reached vertex ends at source `0`, but that tree path is not promised shortest.

### Java — iterative preorder with exact recursion frames

The complete executable companion is [`GraphDfsContracts.java`](../java/GraphDfsContracts.java).

```java
static Result dfs(int source, List<List<Integer>> graph) {
    validate(graph);
    if (source < 0 || source >= graph.size())
        throw new IllegalArgumentException("source outside 0..V-1");

    boolean[] seen = new boolean[graph.size()];
    int[] parent = new int[graph.size()];
    Arrays.fill(parent, -1);
    List<Integer> order = new ArrayList<>();
    Deque<Frame> stack = new ArrayDeque<>();

    seen[source] = true;
    order.add(source);
    stack.push(new Frame(source));

    while (!stack.isEmpty()) {
        Frame frame = stack.peek();
        List<Integer> neighbors = graph.get(frame.vertex);
        if (frame.nextNeighbor == neighbors.size()) {
            stack.pop();
            continue;
        }
        int neighbor = neighbors.get(frame.nextNeighbor++);
        if (seen[neighbor]) continue;

        seen[neighbor] = true;
        parent[neighbor] = frame.vertex;
        order.add(neighbor);
        stack.push(new Frame(neighbor));
    }
    return immutableResult(order, parent);
}
```

The pivotal order is: advance the parent cursor, mark the child, record parent/preorder, then push the child frame. Marking after the push would allow a cycle edge to rediscover an active vertex.

### Order-only compatibility adapters — project, do not fork

The selected source's Java pattern library asks only for a BFS/DFS visit order. That narrower return type is useful for judge APIs, but copying a second traversal would also copy validation, cycle handling and ordering rules—and eventually let the two implementations drift. The canonical rule is therefore:

> **Run the certificate-producing traversal once, then return its already-immutable `order`.** The adapter preserves the original source scope and adjacency order; it does not weaken BFS into “any order” or replace the stack-safe DFS frame machine with recursion.

These four checks reuse the established examples rather than inventing duplicate graph cases; the new requirement is exact projection parity:

| # | Graph / source | `bfsOrder` | `dfsOrder` | Adapter property |
|---:|---|---|---|---|
| 1 | `[[1,2],[3],[4],[],[]]`, `s=0` | `[0,1,2,3,4]` | `[0,1,3,2,4]` | FIFO layers and depth-first preorder remain distinct |
| 2 | same graph, `s=3` | `[3]` | `[3]` | both remain source-scoped |
| 3 | first bucket changed to `[2,1]` | `[0,2,1,4,3]` | `[0,2,4,1,3]` | both preserve stored neighbor order |
| 4 | `[[1,1],[2],[0]]`, `s=0` | `[0,1,2]` | `[0,1,2]` | cycles and parallel entries still emit once |

```mermaid
flowchart TD
    A["validated graph + source"] --> B["G-5 BFS result: order + distance + parent"]
    A --> C["G-6 DFS result: order + parent"]
    B --> D["immutable BFS order projection"]
    C --> E["immutable DFS order projection"]
```

For Example 1, the adapters expose these already-computed orders without running a second algorithm:

| Step | BFS queue / emitted | DFS active path / emitted |
|---:|---|---|
| 0 | `[0]` / `[]` | `[0]` / `[0]` |
| 1 | `[1,2]` / `[0]` | `[0,1]` / `[0,1]` |
| 2 | `[2,3]` / `[0,1]` | `[0,1,3]` / `[0,1,3]` |
| 3 | `[3,4]` / `[0,1,2]` | resume `0`, then `[0,2]` / `[0,1,3,2]` |
| final | `[]` / `[0,1,2,3,4]` | `[]` / `[0,1,3,2,4]` |

```java
// In GraphBfsContracts: source-first shape expected by the compact judge API.
static List<Integer> bfsOrder(int source, List<List<Integer>> graph) {
    return bfs(graph, source).order();
}

// In GraphDfsContracts: keep the validated explicit-frame implementation.
static List<Integer> dfsOrder(int source, List<List<Integer>> graph) {
    return dfs(source, graph).order();
}
```

Because each rich traversal validates before searching and freezes its result, the adapter has the same `Θ(V+E)` worst-case time, `Θ(V)` traversal state and failure behavior; projection itself is `Θ(1)` and the returned list rejects mutation. The adapter deliberately does not accept a caller-owned `visited` array: external reusable state makes source scope and stale marks ambiguous. If a platform requires that exact signature, keep it at the platform boundary and delegate to one validated core.

**Primary references rechecked 2026-12-11.** Princeton distinguishes DFS “some path” from BFS minimum-edge paths and describes the mark-before-following / mark-on-queue disciplines. Oracle Java 21 defines `Deque`'s FIFO and LIFO endpoint mappings and recommends it over legacy `Stack`; `ArrayDeque` supplies amortized constant-time endpoint operations. The current Take U Forward traversal exercise requests both source-0 orders from the same graph, which motivates the paired adapters rather than a second canonical implementation.

- [Princeton Algorithms 4/e — DFS and BFS graph traversals](https://algs4.cs.princeton.edu/41graph/)
- [Oracle Java 21 — `Deque` FIFO/LIFO mappings](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html)
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html)
- [Take U Forward — traversal techniques](https://takeuforward.org/practice/dsa/traversal-techniques?tab=editorial)

### Correctness argument

At every loop header:

1. `seen[v]` is true exactly for vertices already emitted in `order`;
2. each seen non-source vertex has one first-discovery parent edge from an earlier emitted vertex;
3. the stack, bottom to top, is the current DFS-tree path; and
4. each frame cursor separates examined neighbors from neighbors still to examine.

Initially only the source is seen/emitted and its frame cursor is zero. Popping an exhausted frame returns to its parent without changing reachability state. Skipping a seen neighbor records that edge as examined without duplicating a visit. For an unseen neighbor, claiming/emitting it, recording the discovery edge and pushing a zero-cursor frame is exactly the next recursive DFS call. The invariant is preserved.

When the stack empties, every edge leaving every seen vertex was examined. If a reachable vertex were unseen, the first source-path edge from a seen tail to an unseen head would have claimed its head—a contradiction. Thus the output contains every and only source-reachable vertex, once, in recursive adjacency-order preorder.

### Complexity and stack-safety boundary

Validation scans all `V` buckets and stored entries. DFS emits each reachable vertex once and examines each outgoing entry of every reached vertex once: `Θ(V+E)` worst-case time for a validated graph, `Θ(V)` visited/parent/frame state, plus output. An undirected logical edge normally contributes two adjacency entries, still `Θ(E)`.

The explicit deque prevents call-stack overflow on a long chain; the companion verifies a 50,000-vertex chain. It does **not** make memory constant: depth `V` still needs `Θ(V)` frames. Recursive DFS is appropriate only when maximum depth is safely bounded.

### Boundary conditions and contract failures

- Reject null graphs, buckets or neighbors, invalid endpoints, and a source outside `0..V-1` before traversal.
- An empty graph has no valid source; an API that returns empty without a source is a different contract.
- Mark on discovery before descending; marking on return can recurse forever around a cycle.
- Self-loops and parallel edges are legal when the graph model permits them; `seen` preserves uniqueness.
- Unreachable vertices and the source both have parent `-1`; membership in `order` distinguishes them.
- DFS finds a path, not an unweighted shortest path; use BFS when minimum edge count is required.
- Mutation during traversal invalidates frame cursors. Traverse an immutable snapshot or synchronize explicitly.
- Whole-graph DFS needs an outer loop that starts a new root after each component; that is a different result.

### Primary references

- [Princeton Algorithms 4/e — undirected graphs and DFS propositions](https://algs4.cs.princeton.edu/41graph/)
- [Princeton Algorithms 4/e — `DepthFirstSearch`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/DepthFirstSearch.html)
- [Oracle Java 21 — `Deque` as a LIFO stack](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html)
- [Take U Forward — Depth-first search](https://takeuforward.org/graph/depth-first-search-dfs)

> **MEMORY TRICK — CLAIM, DESCEND, RESUME.**

### Interview follow-ups and variations

1. How do you return a whole DFS forest for a disconnected graph?
2. Why can two valid DFS orders differ on the same abstract graph?
3. How would discovery and finish timestamps classify edges?
4. When is reverse-neighbor push equivalent to frame-based DFS?
5. Which later algorithms need active-path state in addition to ordinary `seen`?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-7-number-of-provinces"></a>
## G-7. Number of Provinces

[← G-6](#g-6-depth-first-search) · [Index](#navigation-and-index) · [G-8 →](#g-8-number-of-islands)

### Detailed question understanding

Given an `n × n` binary symmetric matrix `isConnected`, city `i` and city `j` share an undirected edge exactly when `isConnected[i][j] == 1`. Return the number of connected components, including singleton cities. A province is therefore a **maximal transitive connectivity group**, not merely one direct row-neighborhood.

The platform contract requires `1 <= n`, square rows, binary entries, diagonal ones and symmetry. The reusable companion validates square/binary/symmetric input before traversal, accepts `n=0` as the natural empty extension, and deliberately ignores whether diagonal entries are zero or one because self-connectivity cannot merge different cities. State that extension instead of silently changing a judge contract.

> **KEY INTUITION — ONE UNSEEN ROOT = ONE WHOLE PROVINCE.** The first unseen city starts a traversal that claims its entire component. No later city in that component can start another province.

**Verified source note (accessed 2026-11-26).** The selected G-7 source specifies an undirected connectivity matrix and transitive groups. Four earlier Library workbooks instead teach the equivalent DSU view: start with `n` components and decrement only after a successful upper-triangle union. That is retained as an independent executable oracle, while their generic `O(V+E)` wording is not copied: scanning rows of an `n × n` matrix is `Θ(n²)`. Take U Forward's current problem contract and LeetCode 547 both require square binary symmetric input with diagonal ones. The validation policy, diagonal-zero extension, proof and cross-oracle suite below are study-guide additions.

### Four requirement-clarifying examples

| # | `isConnected` | Result | Requirement exposed |
|---:|---|---:|---|
| 1 | `[[1,1,0],[1,1,0],[0,0,1]]` | `2` | `{0,1}` and singleton `{2}` are maximal groups |
| 2 | `[[1,1,0,0],[1,1,1,0],[0,1,1,1],[0,0,1,1]]` | `1` | indirect chain connections are transitive |
| 3 | `[[1,0,0],[0,1,0],[0,0,1]]` | `3` | every isolated city is a province |
| 4 | `[[0,1,0],[1,0,0],[0,0,0]]` | `2` under the reusable extension | diagonal values do not change connectivity |

Reject a null, ragged, nonbinary or asymmetric matrix rather than returning a plausible count for a different graph.

### Matrix rows become traversal closure

```mermaid
flowchart TD
    A["scan city roots in order"] --> B{"root already seen?"}
    B -->|yes| A
    B -->|no| C["increment provinces; claim root"]
    C --> D["pop city; scan all n columns"]
    D --> E{"unseen direct neighbor?"}
    E -->|yes| F["claim neighbor; push once"]
    F --> D
    E -->|no / row done| G{"stack empty?"}
    G -->|no| D
    G -->|yes| A
```

Mark when pushing, not when popping. In a dense cyclic matrix, delayed marking can schedule the same city many times even though the final count may accidentally remain correct.

### Exact trace for Example 1

The stack is shown with its top on the left. Diagonal ones are skipped because the current city is already seen.

| Step | outer root / stack before | row evidence and action | `seen` | provinces |
|---:|---|---|---|---:|
| 0 | root `0`, `[]` | unseen root: count and push `0` | `{0}` | 1 |
| 1 | `[0]` | row 0 discovers `1`; push once | `{0,1}` | 1 |
| 2 | `[1]` | row 1 reaches only already-seen `0,1` | `{0,1}` | 1 |
| 3 | root `1`, `[]` | already seen: no new traversal | `{0,1}` | 1 |
| 4 | root `2`, `[]` | unseen root: count and push `2` | `{0,1,2}` | 2 |
| 5 | `[2]` | row 2 has no unseen neighbor; finish | `{0,1,2}` | 2 |

### Java — iterative matrix DFS

The complete executable companion is [`GraphProvincesContracts.java`](../java/GraphProvincesContracts.java).

```java
static int countProvinces(int[][] isConnected) {
    validate(isConnected);                 // square, binary, symmetric
    int n = isConnected.length;
    boolean[] seen = new boolean[n];
    Deque<Integer> stack = new ArrayDeque<>();
    int provinces = 0;

    for (int root = 0; root < n; root++) {
        if (seen[root]) continue;
        provinces++;                       // exactly one new component root
        seen[root] = true;
        stack.push(root);

        while (!stack.isEmpty()) {
            int city = stack.pop();
            for (int next = 0; next < n; next++) {
                if (isConnected[city][next] == 1 && !seen[next]) {
                    seen[next] = true;      // claim before scheduling
                    stack.push(next);
                }
            }
        }
    }
    return provinces;
}
```

The key line is `provinces++` immediately before traversing an unseen root. The inner traversal must claim that root's entire reachable set; otherwise a later member could be counted twice.

### Correctness argument

Before outer iteration `root`, `seen` is exactly the union of the provinces already counted, and every city with index below `root` is seen. If `root` is seen, it belongs to a counted province and skipping it preserves the invariant. If it is unseen, it cannot belong to a counted province. Incrementing begins one new component; the inner traversal marks exactly the cities reachable from `root`: every pushed city is connected through a discovered matrix edge, and when the stack empties every row of every reached city has been scanned, so no reachable city remains unseen. Thus one and only one count is added for that province. Induction through all roots yields exactly the number of connected components.

The DSU proof is equivalent: inspect only `i < j` to avoid symmetric duplicates; every successful union joins two formerly distinct components and decreases the count exactly once. It is a useful oracle, not a reason to duplicate the G-48 DSU card here.

### Complexity and representation boundary

Validation and traversal each inspect at most all `n²` matrix cells, so time is `Θ(n²)` even when the graph has few logical edges. `seen` and the explicit stack use `Θ(n)` auxiliary space. The input itself already occupies `Θ(n²)` space.

Converting first to an adjacency list still costs `Θ(n²)` to inspect the matrix, then `Θ(n+e)` to traverse and `Θ(n+e)` extra storage. Conversion helps only when the same sparse graph will support enough later neighbor scans to repay that cost; it does not improve this one-shot asymptotic bound.

### Boundary conditions and contract failures

- The judge's legal minimum is one city; the companion's documented empty extension returns `0`.
- A singleton is one province whether its diagonal is `0` or `1` under the extension.
- Diagonal entries never connect distinct cities; toggling them preserves the answer.
- Symmetry is part of the undirected model. If asymmetric matrices are meaningful, define directed reachability or strongly connected components instead.
- Traversal does not mutate the matrix. Validate completely before starting so invalid input cannot produce a partial result.
- Label order can change traversal order but not the component count.
- Recursive DFS is concise but can overflow on deep components; the deque keeps control state on the heap.

### Validation strategy

The companion runs 20 deterministic groups plus 20,000 seeded symmetric matrices. Each trial checks four independent properties: parity with an upper-triangle union-find oracle, parity with a reverse-order BFS oracle, invariance under a random label permutation, and invariance when every diagonal bit is toggled—80,000 randomized checks total.

### Primary references

- [Take U Forward — Number of Provinces matrix contract](https://takeuforward.org/practice/dsa/number-of-provinces?subject=graphs)
- [LeetCode 547 — Number of Provinces](https://leetcode.com/problems/number-of-provinces/)
- [Princeton Algorithms 4/e — connected components](https://algs4.cs.princeton.edu/41graph/)
- [Princeton Algorithms 4/e — `CC`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/CC.html)
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html)

> **MEMORY TRICK — UNSEEN ROOT, ONE PROVINCE; ROW CLOSURE, MARK ON PUSH.**

### Interview follow-ups and variations

1. Why is matrix traversal `Θ(n²)` while adjacency-list traversal is `Θ(V+E)`?
2. How does the DSU upper-triangle solution avoid double-processing symmetric edges?
3. What changes if the matrix is asymmetric?
4. When is conversion to an adjacency list worthwhile?
5. How would you return stable component IDs or member lists instead of only the count?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-8-number-of-islands"></a>
## G-8. Number of Islands

[← G-7](#g-7-number-of-provinces) · [Index](#navigation-and-index) · [G-9 →](#g-9-flood-fill)

### Detailed question understanding

Given a rectangular grid of `'0'` water and `'1'` land, return the number of maximal land components when cells connect **horizontally, vertically, or diagonally**. Each land cell is an implicit graph vertex. Its legal neighbors are the eight cells whose row and column offsets are both in `{-1,0,1}`, excluding offset `(0,0)`.

This is the Take U Forward / GeeksforGeeks **eight-direction** contract. It is not LeetCode 200, whose islands use only four directions. The connectivity rule is part of the input contract; changing it changes the graph and can change the answer.

> **KEY INTUITION — SCAN FOR A ROOT; FLOOD ALL EIGHT DIRECTIONS.** Every unvisited land cell encountered by the outer scan starts exactly one island. Mark its entire eight-connected closure before scanning for another root.

**Verified source note (refreshed 2026-12-11).** The selected G-8 source and its supplemental worked dry run explicitly join corner-touching land. All four earlier Library workbooks instead implement the four-direction variant and even state that diagonal land is separate; copying that older code would be wrong for this lesson. Their useful shared idea—model the grid implicitly and claim a cell before scheduling it—is retained. Current Take U Forward and GeeksforGeeks contracts still specify eight directions, while LeetCode 200 still specifies horizontal/vertical adjacency only. The immutable input contract, differential adapter, validation, proof and executable cross-oracle suite below are study-guide additions.

| Current surface | Symbols and bounds | Connectivity | No-land result |
|---|---|---|---:|
| Take U Forward practice | `'0'/'1'`, `1 <= N,M <= 300` | 8 directions | `0` |
| GeeksforGeeks practice | `'W'/'L'`, `1 <= n,m <= 500` | 8 directions | `0` |
| LeetCode 200 | `'0'/'1'`, `1 <= m,n <= 300` | 4 directions | `0` |
| Repository companion | `'0'/'1'`, rectangular grid; documents empty-grid extension | explicit `FOUR` or `EIGHT`, default `EIGHT` | `0` |

An adapter may translate `W/L` to `0/1`, but it must not silently change the neighbor set. Encoding and connectivity are independent contract choices.

### Four requirement-clarifying examples

| # | Grid | Eight-direction result | Requirement exposed |
|---:|---|---:|---|
| 1 | `[[1,0],[0,1]]` | `1` | a corner touch connects; four-direction code would return `2` |
| 2 | `[[1,0,1],[0,0,0],[1,0,1]]` | `4` | separated corners do not connect across a two-cell gap |
| 3 | `[[1,1,1,0,1],[1,0,0,0,0],[1,1,1,0,1],[0,0,0,1,1]]` | `2` | the lower-right diagonal merges into one island |
| 4 | `[[0,0,0],[0,0,0]]` | `0` | water is not a graph vertex |

The reusable companion accepts an empty outer grid or a rectangular zero-column grid as returning `0`. It rejects null rows, ragged shapes, and symbols other than `'0'` and `'1'` before traversal.

### Connectivity differential: same cells, different graph

The supplemental source's two-cell diagonal is the smallest **contract oracle**: it returns different answers without changing the algorithm family. Four useful differential cases are:

| Grid | Four-direction islands | Eight-direction islands | What it proves |
|---|---:|---:|---|
| `[[1,0],[0,1]]` | `2` | `1` | one legal diagonal edge merges two components |
| `[[1,0,1],[0,1,0],[1,0,1]]` | `5` | `1` | a diagonal chain can merge repeatedly |
| `[[0,1,0],[1,1,1],[0,1,0]]` | `1` | `1` | side connectivity already joins every land cell |
| `[[1,0,1],[0,0,0],[1,0,1]]` | `4` | `4` | a full water gap defeats either neighbor rule |

Adding diagonal edges can merge existing components but cannot split one. Therefore, for the same grid:

```text
eightDirectionCount <= fourDirectionCount
```

This monotonicity is stronger than four examples: the executable suite checks it on every seeded grid.

### Implicit-grid traversal

```mermaid
flowchart TD
    A["row-major scan"] --> B{"unseen land?"}
    B -->|no| A
    B -->|yes| C["count island; mark and enqueue root"]
    C --> D["dequeue one land cell"]
    D --> E["try all dr,dc in -1..1 except 0,0"]
    E --> F{"in bounds, land, unseen?"}
    F -->|yes| G["mark before enqueue"]
    G --> D
    F -->|no / offsets done| H{"queue empty?"}
    H -->|no| D
    H -->|yes| A
```

Bounds, land eligibility and unseen state are three separate gates. Checking a coordinate after indexing can throw; omitting the land check crosses water; marking after dequeue allows several neighbors to enqueue the same cell.

### Exact queue trace

Trace `[[1,0,1,0],[0,1,0,0],[0,0,0,1]]`. Queue order is not part of the return contract; the count is.

| Step | scan / queue before | Accepted eight-direction evidence | Seen land | islands |
|---:|---|---|---|---:|
| 0 | scan `(0,0)`, `[]` | new root; mark/enqueue `(0,0)` | `{(0,0)}` | 1 |
| 1 | `[(0,0)]` | diagonal `(1,1)` is land; claim it | `{(0,0),(1,1)}` | 1 |
| 2 | `[(1,1)]` | diagonal `(0,2)` is land; claim it | `{(0,0),(1,1),(0,2)}` | 1 |
| 3 | scan reaches `(0,2)` | already seen; do not recount | same | 1 |
| 4 | scan `(2,3)`, `[]` | no seen path reaches it; new root | add `(2,3)` | 2 |
| 5 | `[(2,3)]` | all legal neighbors are water/outside | all four land cells | 2 |

### Java — nonmutating eight-direction BFS

The complete executable companion is [`GraphEightDirectionIslandsContracts.java`](../java/GraphEightDirectionIslandsContracts.java).

```java
static int countIslands(char[][] grid) {
    int columns = validate(grid);              // rectangular, binary characters
    int rows = grid.length;
    boolean[][] seen = new boolean[rows][columns];
    Deque<Cell> queue = new ArrayDeque<>();
    int islands = 0;

    for (int row = 0; row < rows; row++) {
        for (int column = 0; column < columns; column++) {
            if (grid[row][column] != '1' || seen[row][column]) continue;
            islands++;
            seen[row][column] = true;
            queue.addLast(new Cell(row, column));

            while (!queue.isEmpty()) {
                Cell cell = queue.removeFirst();
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        int nr = cell.row() + dr, nc = cell.column() + dc;
                        if (nr < 0 || nr >= rows || nc < 0 || nc >= columns
                                || grid[nr][nc] != '1' || seen[nr][nc]) continue;
                        seen[nr][nc] = true;    // claim before scheduling
                        queue.addLast(new Cell(nr, nc));
                    }
                }
            }
        }
    }
    return islands;
}
```

Nested `dr/dc` loops make the neighborhood definition auditable: nine offset pairs minus `(0,0)` equals eight moves. A fixed direction table is equally correct if it contains exactly those pairs once.

The companion exposes the contract fork without duplicating traversal logic:

```java
enum Connectivity {
    FOUR(new int[][]{{-1,0}, {0,-1}, {0,1}, {1,0}}),
    EIGHT(new int[][]{
        {-1,-1}, {-1,0}, {-1,1},
        { 0,-1},          { 0,1},
        { 1,-1}, { 1,0},  { 1,1}
    });
    final int[][] offsets;
    Connectivity(int[][] offsets) { this.offsets = offsets; }
}

static int countIslands(char[][] grid) {
    return countIslands(grid, Connectivity.EIGHT); // selected G-8 contract
}
```

The generic overload validates once and iterates only `connectivity.offsets`. Selecting `FOUR` is an explicit adapter for a different problem; the default cannot drift away from G-8.

### Correctness argument

Before each outer-scan position, `seen` contains exactly the land cells belonging to islands already counted, and any earlier unvisited land would contradict completion of its flood fill. Water never enters the queue. If the current land cell is seen, it belongs to a counted island. If it is unseen, no previously counted island can reach it, so incrementing is necessary.

During BFS, every queued cell is land and is eight-connected to the root. Mark-before-enqueue admits each cell at most once. When the queue empties, suppose a root-connected land cell remained unseen. On a shortest eight-direction path to it, the first unseen cell follows a seen predecessor whose eight offsets were all examined, so it would have been claimed—a contradiction. Thus one BFS marks exactly one maximal island. Induction over the row-major scan proves the returned count.

### Complexity and ownership boundary

The outer scan examines `R×C` cells. Each land cell enters and leaves the queue once and checks eight constant-size offsets, so time is `Θ(RC)`. The visited matrix and worst-case queue use `Θ(RC)` auxiliary space.

Mutating land to water can remove the visited matrix, but it changes caller-owned input and still needs up to `Θ(RC)` queue or recursion depth. This card chooses nonmutation and explicit ownership. Recursive DFS is concise but can overflow the JVM stack on a large single island; iterative BFS avoids call-stack dependence.

### Boundary conditions and common failures

- Validate the complete shape/content before traversal; do not accept a partial result from a ragged grid.
- Do not read `grid[0]` before handling an empty outer grid.
- A single land cell is one island; a single water cell is zero.
- Diagonal chains are connected here. If the interviewer says four directions, change the direction set and examples before coding.
- Mark a neighbor when it is enqueued, not when removed.
- Keep row and column bounds separate for rectangular grids.
- Reusing `seen` across separate calls is a state leak; allocate it per input or clear it explicitly.
- If input uses `'L'/'W'` instead of `'1'/'0'`, adapt validation and eligibility consistently rather than mixing encodings.

### Validation strategy

The companion runs 24 deterministic groups plus 20,000 seeded rectangular grids. Every random trial checks both contracts against independent DSU and reverse-scan recursive-DFS oracles, both contracts under 180-degree rotation, the `eight <= four` monotonicity law, and exact input preservation—160,000 randomized checks total.

### Source consolidation and provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`.
- The original G-8 card at source lines 522–570 was already promoted. This pass reconciles only the supplemental “diagonal connection changes the answer” dry run at lines 3031–3036 into the same canonical card.
- The supplemental diagonal example was already present as the canonical card's first example and trace boundary, so it was not duplicated. The four-case differential table, explicit connectivity adapter, monotonicity property and dual-contract oracle coverage are repository additions.
- Earlier accessible Graph workbooks use the four-direction problem. Their traversal pattern was compared, but their incompatible contract/code was not copied into this eight-direction lesson.

### Primary references

- [Take U Forward — Number of Islands using eight directions](https://takeuforward.org/blogs/data-structure-and-algorithm/number-of-islands-8-directions)
- [Take U Forward practice — Number of Islands](https://takeuforward.org/practice/dsa/number-of-islands)
- [GeeksforGeeks practice — Count Islands](https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1)
- [GeeksforGeeks — DFS/BFS with eight-direction neighbors](https://www.geeksforgeeks.org/dsa/find-the-number-of-islands-using-dfs/)
- [LeetCode 200 — Number of Islands](https://leetcode.com/problems/number-of-islands/) — official four-direction comparison contract
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html)

> **MEMORY TRICK — EIGHT OFFSETS, MARK ON ENTRY, ONE ROOT PER ISLAND.**

### Interview follow-ups and variations

1. Which exact examples distinguish four-direction from eight-direction connectivity?
2. How would you return each island's area or the largest area?
3. What ownership trade-off permits in-place marking?
4. How would a streaming grid change the memory strategy?
5. Can DSU count islands online as land cells are added?

[↑ Back to Index](#navigation-and-index)

---

<a id="g-9-flood-fill"></a>
## G-9. Flood Fill

[← G-8](#g-8-number-of-islands) · [Index](#navigation-and-index) · [G-10 →](#g-10-rotten-oranges)

### Detailed question understanding

Given a non-empty rectangular integer image, a valid starting cell `(sr, sc)`, and `newColor`, recolor exactly the cells in the start cell's **four-direction connected component** whose original value equals `image[sr][sc]`.

This card uses the platform-style ownership contract: `floodFillInPlace` **mutates the supplied rows and returns the same top-level array reference**. A separate `floodFillCopy` wrapper is appropriate when the caller requires preservation. Diagonal cells do not share an edge, and equality is always tested against the captured **original** color.

| Requirement | Contract used here |
|---|---|
| adjacency | up, down, left, right only |
| eligibility | cell value equals the source's original color |
| ownership | core method may mutate; copy wrapper must not alias any row |
| equal colors | if `oldColor == newColor`, return immediately |
| invalid reusable input | reject null, empty, ragged, null-row, or out-of-range start |

Do not inherit G-8's eight-direction rule: the diagonally touching bottom-right `1` in the standard example must remain unchanged.

### Four requirement-clarifying examples

| # | Image, start, new color | Result | Contract exposed |
|---:|---|---|---|
| 1 | `[[1,1,1],[1,1,0],[1,0,1]]`, `(1,1)`, `2` | `[[2,2,2],[2,2,0],[2,0,1]]` | standard four-direction region; diagonal corner excluded |
| 2 | `[[1,0],[0,1]]`, `(0,0)`, `7` | `[[7,0],[0,1]]` | diagonal equality does not imply connectivity |
| 3 | `[[4,4],[4,3]]`, `(0,0)`, `4` | unchanged | equal-color early return avoids losing the visited marker |
| 4 | `[[-2,-2],[-1,-2]]`, `(0,0)`, `9` | `[[9,9],[-1,9]]` | colors are ordinary integers; only equality matters |

### Pattern recognition

**Primary pattern:** implicit-grid traversal from one source.

> **KEY INTUITION —** A pixel is claimed exactly once by recoloring it **before** enqueueing it.

The image is already an implicit graph: each cell is a vertex and each legal same-original-color side contact is an edge. Building adjacency lists would store information that row/column arithmetic can recover in constant time.

### Brute-force / straightforward baseline

A repeated whole-image scan can recolor the source, then repeatedly recolor any old-color cell adjacent to the growing new-color region until a pass changes nothing. It can be made correct, but a one-cell-wide region may advance only one step per pass. On an `R × C` image, up to `RC` passes each scan `RC` cells: `O((RC)²)` work.

DFS/BFS follows only edges leaving the discovered component. No global pass is needed.

### Optimized reasoning

Capture `oldColor` before any write. If it equals `newColor`, return: recoloring cannot serve as the discovered marker in that case. Otherwise:

1. recolor the source and enqueue it;
2. remove one claimed cell;
3. for each of four neighbors, accept it only if it is in bounds and still equals `oldColor`;
4. recolor that neighbor **before** enqueueing it.

**Queue invariant:** every queued cell belongs to the source component and is already `newColor`; every accepted cell enters the queue once. A separate `visited[][]` is therefore unnecessary for the mutating method.

```mermaid
flowchart TD
    A["Validate and capture old color"] --> B{"old equals new?"}
    B -->|yes| C["Return same image"]
    B -->|no| D["Recolor and enqueue source"]
    D --> E["Poll; claim eligible 4-neighbors before enqueue"]
    E -->|queue nonempty| E
    E -->|empty| C
```

### Detailed dry run

Use Example 1 and the direction order up, down, left, right. The source `(1,1)` has `oldColor=1`; it is changed to `2` before entering the queue.

| Step | Polled | Accepted and recolored before enqueue | Queue after step | Image state |
|---:|---|---|---|---|
| seed | — | `(1,1)` | `[(1,1)]` | `[[1,1,1],[1,2,0],[1,0,1]]` |
| 1 | `(1,1)` | `(0,1)`, `(1,0)` | `[(0,1),(1,0)]` | `[[1,2,1],[2,2,0],[1,0,1]]` |
| 2 | `(0,1)` | `(0,0)`, `(0,2)` | `[(1,0),(0,0),(0,2)]` | `[[2,2,2],[2,2,0],[1,0,1]]` |
| 3 | `(1,0)` | `(2,0)` | `[(0,0),(0,2),(2,0)]` | `[[2,2,2],[2,2,0],[2,0,1]]` |
| 4–6 | remaining cells | none | `[]` | unchanged final image |

The final `(2,2)` stays `1`: its only same-color contacts with the filled region are diagonal, which this contract forbids.

### Java implementation / template

```java
static int[][] floodFillInPlace(int[][] image, int sr, int sc, int newColor) {
    int cols = validate(image, sr, sc); // rejects empty/ragged/out-of-range input
    int oldColor = image[sr][sc];
    if (oldColor == newColor) return image;

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};
    Deque<Integer> queue = new ArrayDeque<>();

    image[sr][sc] = newColor;
    queue.addLast(sr * cols + sc);

    while (!queue.isEmpty()) {
        int cell = queue.removeFirst();
        int row = cell / cols, col = cell % cols;
        for (int direction = 0; direction < 4; direction++) {
            int nextRow = row + dr[direction];
            int nextCol = col + dc[direction];
            if (nextRow >= 0 && nextRow < image.length
                    && nextCol >= 0 && nextCol < cols
                    && image[nextRow][nextCol] == oldColor) {
                image[nextRow][nextCol] = newColor; // claim before scheduling
                queue.addLast(nextRow * cols + nextCol);
            }
        }
    }
    return image;
}
```

The complete executable companion includes validation, a copy-preserving wrapper, a reverse-mechanism recursive oracle, a disjoint-set oracle, ownership checks, and seeded randomized tests: [`GraphFloodFillContracts.java`](../java/GraphFloodFillContracts.java).

### Key line to highlight

```java
image[nextRow][nextCol] = newColor; // before queue.addLast(...)
```

If marking is delayed until dequeue, two already-processed neighbors can enqueue the same cell. Recolor-before-enqueue is both the visited record and the duplicate-suppression rule.

### Correctness checklist

Let `S` be the source's four-direction component in the original image.

1. **Soundness:** the source is in `S`. A neighbor is accepted only from an already accepted cell, through a legal side edge, while its value is still `oldColor`; therefore every recolored cell lies in `S`.
2. **No duplicates:** an accepted cell is immediately changed away from `oldColor`, so no later edge can accept it again.
3. **Completeness:** take any cell `x` in `S`. Along an original-color path from the source to `x`, the source is processed. Inductively, when each predecessor is polled, its not-yet-accepted successor still has `oldColor`, so it is accepted. Thus `x` is eventually recolored.
4. **Preservation:** cells outside `S` either are never side-reachable from an accepted cell or fail the original-color test, so they are unchanged.

When the queue is empty, soundness and completeness imply that exactly `S` has the new color.

### Boundary conditions

- `oldColor == newColor`: required early return for color-as-visited implementations;
- a diagonal-only equal cell is excluded;
- singleton, one-row, one-column, and all-one-color images;
- negative or large integer colors: equality, not a special palette, defines membership;
- mutation permission: call the copy wrapper when the input must survive unchanged;
- rectangularity and valid coordinates in reusable code; platform constraints may guarantee them;
- flattened `row * cols + col` uses `int` safely under the referenced platform's small bounds; production-scale matrices may require `long` or coordinate records;
- iterative BFS avoids recursive-stack overflow on a snake-shaped component.

### Complexity — derive it instead of memorizing it

There are `RC` implicit vertices and at most four inspected directions per accepted cell. Recolor-before-enqueue permits at most one enqueue and dequeue per cell.

- **Time:** `Θ(RC)` in the worst case.
- **Auxiliary space:** `O(RC)` for the queue in the worst case; no explicit visited matrix.
- **Copy wrapper:** additionally allocates `Θ(RC)` output storage and preserves the caller's rows.
- **In-place core:** returns the same array reference; the image itself is output, not auxiliary space.

### Memoization / repeated-work note

This is reachability, not overlapping-subproblem dynamic programming. The changed color is the one-bit discovered memo. For many fills on an immutable image, preprocessing same-color components can help only if updates do not change component structure; ordinary flood fill mutates colors, so such cached components quickly become stale.

> **MEMORY TRICK —** CAPTURE OLD; IF SAME, STOP; PAINT BEFORE QUEUE.

### Validation strategy

The companion program checks 20 deterministic contract groups and 20,000 seeded rectangular images. Each trial compares iterative BFS with both a recursive traversal and an independently constructed disjoint-set component, verifies copy-wrapper nonmutation, and checks fill idempotence: 80,000 randomized oracle/preservation checks.

The older workbooks agree on the four-direction rule and equal-color early return, but their terse recursive implementation was not copied. This version makes ownership and validation explicit and uses iterative BFS while preserving the source's claim-before-schedule invariant.

### Current primary references

- [Take U Forward — Flood Fill Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/flood-fill-algorithm) — four directions, recolor-before-enqueue/recursion, equal-color early return, BFS/DFS complexity.
- [Take U Forward practice — Flood Fill](https://takeuforward.org/practice/dsa/flood-fill-algorithm) — exact connected-region contract.
- [LeetCode 733 — Flood Fill](https://leetcode.com/problems/flood-fill/) — canonical examples, constraints, and modified-image return.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque and amortized constant-time queue-end operations.
- [Oracle Java 21 `Arrays`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html) — row copying and deep-content comparison used by preservation tests.

### Interview follow-ups and variations

1. Switch to DFS: what risk moves from the explicit queue to the call stack?
2. Permit eight directions: which two arrays change, and which cells join Example 2?
3. Preserve the input: deep-copy every row or use a separate result/visited matrix?
4. Return the filled area or bounding box while traversing.
5. Add a tolerance predicate for image colors instead of exact equality.
6. Generalize to multi-source recoloring with conflicting colors: define ownership and tie rules before choosing BFS.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-10-rotten-oranges"></a>
## G-10. Rotten Oranges

[← G-9](#g-9-flood-fill) · [Index](#navigation-and-index) · [G-11 →](#g-11-undirected-cycle-detection-bfs)

### Detailed question understanding

Given a non-empty rectangular grid, each cell is empty (`0`), fresh (`1`), or rotten (`2`). At the end of every minute, each fresh orange that shared a side with a rotten orange **at the start of that minute** becomes rotten. Return the minimum minutes until no fresh orange remains, or `-1` if that state is impossible.

This is simultaneous, four-direction spread. Diagonals do not count, `0` cells are barriers, and every initially rotten orange acts at minute `0`. The reusable method here validates the whole grid and **does not mutate the caller's rows**; it deep-copies before using cell value `2` as its visited/rotten marker.

| Requirement | Contract used here |
|---|---|
| adjacency | up, down, left, right only |
| timing | all initial `2` cells are sources at time `0`; one complete BFS layer is one minute |
| success | return the greatest first-infection time among fresh oranges; no fresh initially means `0` |
| impossibility | return `-1` when the queue empties while fresh oranges remain |
| ownership | `minutesToRot` preserves the input by traversing a deep copy |
| invalid reusable input | reject null, empty, ragged, null-row, empty-row, or values outside `0..2` |

### Four requirement-clarifying examples

| # | Grid | Result | Contract exposed |
|---:|---|---|---|
| 1 | `[[2,1,1],[1,1,0],[0,1,1]]` | `4` | the canonical wave needs four BFS layers |
| 2 | `[[2,1,1],[0,1,1],[1,0,1]]` | `-1` | the bottom-left fresh orange is isolated by empty cells |
| 3 | `[[0,2]]` | `0` | no fresh orange exists at minute `0` |
| 4 | `[[2,1,1],[1,1,1],[1,1,2]]` | `2` | both time-zero sources must spread simultaneously |

### Pattern recognition

**Primary pattern:** multi-source BFS on an implicit grid.

> **KEY INTUITION —** Put every initially rotten orange in the queue before traversal; then BFS layer `d` contains exactly the oranges rotten by minute `d`.

Model every non-empty cell as a vertex with side-adjacency edges. Initial rotten cells form a virtual super-source connected by zero-time starts. The first BFS discovery time of a fresh cell is its shortest path length from any source, which is exactly its earliest possible rotting minute.

### Brute-force / straightforward baseline

Copy the grid, then repeat full synchronous scans. During each pass, inspect the previous minute's snapshot and rot every fresh cell adjacent to a rotten cell. This mirrors the statement and is a useful oracle, but a one-cell-wide chain of `RC` oranges can require `Θ(RC)` scans of `Θ(RC)` cells: `Θ((RC)²)` time, plus snapshot storage.

The repeated scan keeps rediscovering which rotten cells can act next. A queue retains exactly that frontier.

### Optimized reasoning

First scan once: enqueue **all** initial `2` cells and count every `1`. If the fresh count is zero, return `0`. Otherwise, process the queue in fixed-size layers:

1. snapshot `layerSize = queue.size()`;
2. process exactly those cells—the oranges already rotten at the start of this minute;
3. when a neighboring cell is `1`, change it to `2` **before** enqueueing and decrement `fresh` once;
4. after the whole layer, increment `minutes` once.

**Layer invariant:** before a layer begins, the queue prefix of `layerSize` cells is precisely the current minute's active frontier. Every newly enqueued cell has minimum infection time one greater and belongs to the next layer. Mark-at-enqueue prevents two rotten neighbors from scheduling the same fresh orange twice.

```mermaid
flowchart TD
    A["Validate; copy; enqueue every initial 2"] --> B{"fresh equals 0?"}
    B -->|yes| C["Return 0"]
    B -->|no| D["Freeze layer size"]
    D --> E["Rot fresh 4-neighbors before enqueue"]
    E --> F["Increment one minute after full layer"]
    F -->|fresh remains and queue nonempty| D
    F -->|fresh equals 0| G["Return minutes"]
    F -->|queue empty with fresh remaining| H["Return -1"]
```

### Detailed dry run

Trace Example 1. Coordinates are zero-based. `fresh` starts at `6`; `(0,0)` is the only time-zero source.

| Minute just completed | Layer processed | Newly rotten, marked before enqueue | Fresh left | Next frontier |
|---:|---|---|---:|---|
| 0 (seed) | — | initial `(0,0)` | 6 | `[(0,0)]` |
| 1 | `(0,0)` | `(1,0)`, `(0,1)` | 4 | `[(1,0),(0,1)]` |
| 2 | `(1,0)`, `(0,1)` | `(1,1)`, `(0,2)` | 2 | `[(1,1),(0,2)]` |
| 3 | `(1,1)`, `(0,2)` | `(2,1)` | 1 | `[(2,1)]` |
| 4 | `(2,1)` | `(2,2)` | 0 | `[(2,2)]` |

The method returns `4` immediately after the layer that makes `fresh == 0`; it need not process `(2,2)` again because the requested state has already been reached.

### Java implementation / template

```java
static int minutesToRot(int[][] grid) {
    validate(grid);                         // rectangular and values in 0..2
    int[][] work = deepCopy(grid);          // explicit preservation contract
    Deque<Cell> queue = new ArrayDeque<>();
    int fresh = 0;

    for (int row = 0; row < work.length; row++) {
        for (int col = 0; col < work[0].length; col++) {
            if (work[row][col] == 2) queue.addLast(new Cell(row, col));
            else if (work[row][col] == 1) fresh++;
        }
    }
    if (fresh == 0) return 0;

    int minutes = 0;
    while (!queue.isEmpty() && fresh > 0) {
        int layerSize = queue.size();
        for (int item = 0; item < layerSize; item++) {
            Cell cell = queue.removeFirst();
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = cell.row() + DR[direction];
                int nextCol = cell.col() + DC[direction];
                if (inBounds(work, nextRow, nextCol)
                        && work[nextRow][nextCol] == 1) {
                    work[nextRow][nextCol] = 2; // claim before scheduling
                    fresh--;
                    queue.addLast(new Cell(nextRow, nextCol));
                }
            }
        }
        minutes++;                           // one complete wave elapsed
    }
    return fresh == 0 ? minutes : -1;
}
```

The executable companion supplies the omitted helpers, validation, two independent oracles, preservation checks, and seeded randomized tests: [`GraphRottingOrangesContracts.java`](../java/GraphRottingOrangesContracts.java).

### Key line to highlight

```java
work[nextRow][nextCol] = 2; // before queue.addLast(...)
```

This is both the state transition and visited mark. Delaying it until dequeue would allow several current-layer parents to enqueue the same orange, corrupting the fresh count and wasting work. Incrementing `minutes` inside this neighbor block would also be wrong: many oranges rot simultaneously during one layer.

### Correctness checklist

Let `d(x)` be the shortest number of side edges from any initially rotten orange to fresh orange `x`, using only non-empty cells.

1. **Initialization:** all and only time-zero sources enter the queue before BFS, so the first frontier has distance `0`.
2. **Layer order:** if a processed cell has distance `d`, every newly claimed fresh neighbor has a path of length `d+1`. FIFO layer processing finishes all distance-`d` cells before any distance-`d+1` cell acts.
3. **Minimum discovery:** if a claimed neighbor had a shorter source path, its predecessor on that path would have been processed in an earlier layer and would already have claimed it. Thus first discovery time equals its shortest distance.
4. **Uniqueness:** changing `1` to `2` before enqueue means each fresh orange is claimed, decremented, and queued at most once.
5. **Termination:** `fresh == 0` after layer `t` means every original fresh cell has `d(x) <= t`, and some cell first reached in the final necessary layer has distance `t`; therefore `t` is minimum. If the queue empties with fresh cells left, those cells have no source path, so success is impossible.

### Boundary conditions

- no fresh orange initially: return `0`, even if the grid contains rotten oranges or only empties;
- fresh oranges but no initial rotten source: return `-1`;
- isolated fresh region behind `0` barriers: return `-1`;
- multiple initial sources: enqueue all before the first layer, not one BFS after another;
- four directions only; a diagonal source cannot infect a fresh orange;
- one row, one column, singleton, all-fresh, and all-rotten grids;
- ownership: deep-copy for preservation, or document and test an in-place variant;
- reusable API validation versus judge-guaranteed dimensions and values;
- minute counting: count completed nonempty frontier layers, not queue operations or individual infections.

### Complexity — derive it instead of memorizing it

The initial scan visits `RC` cells. Mark-at-enqueue permits at most one queue insertion and removal per non-empty cell, and each removed cell checks four directions.

- **Time:** `Θ(RC)`—the validation/copy/initial scan already establishes the lower bound.
- **Auxiliary space:** `O(RC)` for the copied grid and worst-case frontier.
- **In-place variant:** can avoid the copy but still needs `O(RC)` worst-case queue space.
- **Repeated-scan baseline:** `O((RC)²)` worst-case time because one new layer may require another whole-grid pass.

### Memoization / repeated-work note

Dynamic programming is unnecessary: each cell's first BFS discovery already memoizes its minimum infection time implicitly through layer membership. If explicit per-cell times or infection paths are requested, store `time[row][col]` and optional parent coordinates at first discovery. For many hypothetical source sets on the same barriers, precomputation is useful only when the source set is fixed; changing sources changes all nearest-source distances.

> **MEMORY TRICK —** ALL SOURCES AT ZERO; ONE QUEUE LAYER, ONE MINUTE.

### Validation strategy

The companion checks 20 deterministic contract groups and 20,000 seeded rectangular grids. Every trial compares multi-source BFS with (1) a snapshot-based synchronous simulation and (2) a queue-free repeated shortest-path relaxation, verifies that the input is unchanged, and checks 180-degree rotation invariance: 80,000 randomized oracle/preservation/metamorphic checks.

The earlier workbooks agree on multi-source BFS, time-zero seeding and the unreachable `-1` result. Their useful layer invariant was retained, but their terse mutating snippets were not copied; this version adds explicit ownership, complete reusable-input validation and independent validation mechanisms.

### Current primary references

- [Take U Forward practice — Rotten Oranges](https://takeuforward.org/practice/dsa/rotten-oranges) — current four-direction statement, result contract, examples and constraints.
- [LeetCode 994 — Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) — canonical four-minute, impossible and zero-minute examples.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque with amortized constant-time queue-end operations.

### Interview follow-ups and variations

1. Return each cell's rotting minute, not just the maximum: store an explicit distance matrix.
2. Permit diagonal spread: replace the four direction vectors with eight and re-evaluate reachability.
3. Give edges different transmission delays: unit-layer BFS no longer suffices; use multi-source Dijkstra.
4. Add walls that disappear over time: the state must include time because adjacency is no longer static.
5. Return one infection chain to the last orange: save a parent at first discovery.
6. Mutate in place to save the copy: document aliasing and test that the returned timing remains identical.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-11-undirected-cycle-detection-bfs"></a>
## G-11. Undirected Cycle Detection — BFS

[← G-10](#g-10-rotten-oranges) · [Index](#navigation-and-index) · [G-12 →](#g-12-undirected-cycle-detection-dfs)

### Detailed question understanding

Given `V` labeled vertices and undirected edges, return whether **any connected component** contains a cycle. This card uses an edge-list API and supports an undirected multigraph: a self-loop is a one-edge cycle and two parallel edges form a two-edge cycle. The input edge rows are validated and never mutated.

BFS needs more state than ordinary reachability. Every undirected edge is encountered from both endpoints, so a visited neighbor can merely be the endpoint just used to reach the current vertex. The queue must remember the exact **parent edge**, not merely whether a neighbor was seen.

| Requirement | Contract used here |
|---|---|
| graph | undirected, possibly disconnected, with vertices `0..V-1` |
| cycle | a closed edge-distinct walk; self-loops and parallel-edge pairs count |
| BFS state | `(vertex, parentEdgeId)` |
| discovery | mark a vertex visited before enqueueing it |
| detection | a scanned edge to a visited endpoint is a cycle iff it is not the state's parent edge |
| ownership | the edge list is read-only |
| reusable validation | reject negative `V`, null/malformed rows, or endpoints outside `0..V-1` |

For a judge that explicitly guarantees a simple graph, `(vertex,parentVertex)` is sufficient. Edge identity is the stronger reusable contract: it also distinguishes two separate edges joining the same endpoints.

### Four requirement-clarifying examples

| # | Vertices and edges | Result | Contract exposed |
|---:|---|---|---|
| 1 | `V=3`, `[[0,1],[1,2],[2,0]]` | `true` | triangle closes through a non-parent edge |
| 2 | `V=4`, `[[0,1],[1,2],[2,3]]` | `false` | every revisit is only the exact parent edge |
| 3 | `V=6`, `[[0,1],[2,3],[3,4],[4,2]]` | `true` | the outer root loop must inspect every component |
| 4 | `V=2`, `[[0,1],[0,1]]` | `true` | parallel edges require parent **edge** identity |

### Pattern recognition

**Primary pattern:** BFS forest plus parent-edge tracking.

> **KEY INTUITION —** In an undirected BFS, the exact edge that discovered a vertex is the only visited-edge encounter that must be excused.

The accepted discovery edges form a BFS forest. Any other edge whose endpoint is already in that forest supplies a second connection and therefore closes a cycle.

### Brute-force / straightforward baseline

For each edge `e=(u,v)`, temporarily ignore that exact edge and run a fresh reachability search from `u` to `v`; a self-loop is an immediate cycle. If `v` remains reachable, another path plus `e` forms a cycle. This handles parallel edges when removal is by edge identity, but performs up to `E` traversals: `O(E(V+E))` time.

One traversal can retain the same decisive fact—the edge by which each vertex first entered the forest—and avoid every repeated search.

### Optimized reasoning

Build two adjacency arcs for every undirected edge, both carrying the same edge ID. For each unseen vertex, start a BFS component:

1. mark the root before enqueueing `(root,-1)`;
2. dequeue `(u,parentEdge)` and scan every incident arc `(u,v,edgeId)`;
3. if `v` is unseen, mark it immediately and enqueue `(v,edgeId)`;
4. otherwise, if `edgeId != parentEdge`, return `true`;
5. return `false` only after every component is exhausted.

**Forest invariant:** every visited vertex has been claimed exactly once. Except for component roots, its queued parent edge is the unique discovery edge connecting it to the current BFS forest. Thus only that exact reverse arc is harmless.

```mermaid
graph TD
    v0((0)) ---|e0 tree| v1((1))
    v1 ---|e1 non-tree| v2((2))
    v2 ---|e2 tree| v0
    v2 ---|e3 tail| v3((3))
```

Starting at `0`, edges `e0` and `e2` claim `1` and `2`. When `1` later scans `e1` to already visited `2`, `e1` is not `1`'s parent edge, so the triangle is certified.

### Detailed dry run

Use Example 1 with input edge IDs `e0=(0,1)`, `e1=(1,2)`, `e2=(2,0)` and adjacency order inherited from that edge list.

| Step | Dequeued state | Arc examined | Decision | Queue after decision | Visited |
|---:|---|---|---|---|---|
| seed | — | — | claim root | `[(0,-1)]` | `{0}` |
| 1 | `(0,-1)` | `e0: 0→1` | claim `1`; parent edge is `e0` | `[(1,e0)]` | `{0,1}` |
| 2 | `(0,-1)` | `e2: 0→2` | claim `2`; parent edge is `e2` | `[(1,e0),(2,e2)]` | `{0,1,2}` |
| 3 | `(1,e0)` | `e0: 1→0` | exact parent edge; ignore | `[(2,e2)]` | unchanged |
| 4 | `(1,e0)` | `e1: 1→2` | visited endpoint via non-parent `e1`; cycle | — | return `true` |

The result is independent of which two triangle edges become tree edges; the remaining edge will be a non-tree edge.

### Java implementation / template

```java
static boolean hasCycle(int vertices, int[][] edges) {
    validate(vertices, edges);
    List<List<Arc>> graph = buildGraph(vertices, edges); // arcs retain edgeId
    boolean[] visited = new boolean[vertices];
    Deque<State> queue = new ArrayDeque<>();

    for (int start = 0; start < vertices; start++) {
        if (visited[start]) continue;
        visited[start] = true;
        queue.addLast(new State(start, -1));

        while (!queue.isEmpty()) {
            State state = queue.removeFirst();
            for (Arc arc : graph.get(state.vertex())) {
                if (!visited[arc.to()]) {
                    visited[arc.to()] = true; // claim before enqueue
                    queue.addLast(new State(arc.to(), arc.edgeId()));
                } else if (arc.edgeId() != state.parentEdgeId()) {
                    return true;
                }
            }
        }
    }
    return false;
}
```

The complete executable companion includes edge-list construction, full validation, multigraph semantics, recursive and disjoint-set oracles, metamorphic checks, and a 50,000-vertex nonrecursive stress case: [`GraphUndirectedCycleBfsContracts.java`](../java/GraphUndirectedCycleBfsContracts.java).

### Key line to highlight

```java
} else if (arc.edgeId() != state.parentEdgeId()) {
    return true;
}
```

Using `arc.to() != parentVertex` is correct only for a simple graph. With two parallel `u—v` edges, both arcs point to the parent vertex, but only the exact discovery edge is the harmless reverse traversal; the second edge completes a two-edge cycle.

### Correctness checklist

1. **Discovery forest:** a root starts a tree; every other vertex is first claimed through one parent edge. Mark-before-enqueue gives each vertex exactly one such discovery.
2. **Soundness:** when BFS reports edge `e=(u,v)`, `v` is already in the forest and `e` is not `u`'s parent edge. The forest path connecting `u` and `v`, together with distinct edge `e`, contains a cycle. This also covers loops and parallel edges.
3. **No false parent report:** the reverse arc of the discovery edge has the same ID as `parentEdgeId` and is skipped exactly once for that state.
4. **Completeness:** suppose a component contains a cycle. The discovery forest cannot contain all cycle edges because a forest is acyclic. When any non-tree cycle edge is scanned, both endpoints have been or will be claimed; its scan from the later state reaches a visited endpoint through a non-parent edge and reports `true`.
5. **Disconnected coverage:** the outer loop starts BFS at every unseen root, so a cycle in any component is examined.

Therefore the method returns `true` exactly when the undirected multigraph contains a cycle.

### Boundary conditions

- `V=0` with no edges and isolated vertices: acyclic under this reusable extension;
- self-loop: cycle immediately;
- two parallel edges: a length-two multigraph cycle, requiring edge identity;
- one ordinary edge: its reverse adjacency arc is not a cycle;
- disconnected graph: scan every unseen root;
- mark visited at enqueue, not dequeue, to prevent duplicate queue states;
- malformed edge rows, negative `V`, and endpoints outside `0..V-1`;
- adjacency-list judge input: confirm whether duplicate edges are excluded before using parent vertex alone;
- directed input: this rule is invalid; use active-path state or a topological method instead;
- a long chain: iterative BFS avoids call-stack overflow.

### Complexity — derive it instead of memorizing it

Building the adjacency list creates two arcs per undirected edge. Mark-before-enqueue permits one queue insertion and removal per vertex, and every arc is scanned once.

- **Time:** `Θ(V+E)`.
- **Auxiliary traversal state:** `O(V)` for visited and the queue.
- **Edge-list adapter:** `Θ(V+E)` additional adjacency storage; if adjacency is supplied, it is input storage.
- **Early return:** may finish sooner on a detected cycle, but does not change the worst-case bound.

### Memoization / repeated-work note

This is not dynamic programming. `visited` memoizes membership in the BFS forest, while `parentEdgeId` supplies the one exception needed to interpret an undirected revisit. For an incremental stream of edge insertions, rebuilding BFS after every edge repeats work; a disjoint-set structure can report whether each new edge joins vertices already connected. Deletions require a different dynamic-connectivity design.

> **MEMORY TRICK —** UNDIRECTED BFS: VISITED + NOT THE ARRIVAL EDGE = CYCLE.

### Validation strategy

The companion checks 20 deterministic groups, including loops, parallel edges, disconnected graphs, malformed input, nonmutation and a 50,000-vertex chain. It then runs 20,000 seeded multigraph trials. Every trial compares BFS with recursive parent-edge DFS and a disjoint-set oracle, then verifies edge-order and vertex-relabeling invariance: 80,000 randomized oracle/metamorphic checks.

The earlier workbooks correctly emphasize ignoring the parent relationship, but their detailed section implements DFS and uses parent vertex identity. That code was not copied. This section implements the selected BFS lesson and strengthens the reusable contract with parent edge identity.

### Current primary references

- [Take U Forward practice — Cycle Detection in Undirected Graph (BFS)](https://takeuforward.org/practice/dsa/cycle-detection-in-undirected-graph) — current lesson identity and judge entry point.
- [GeeksforGeeks practice — Undirected Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1) — current disconnected edge-list contract, examples and expected complexity.
- [Princeton Algorithms 4/e — `Cycle`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Cycle.html) — explicit undirected-cycle, self-loop and parallel-edge semantics and `Θ(V+E)` bounds.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque and amortized constant-time queue-end operations.

### Interview follow-ups and variations

1. Return an actual cycle: store parent vertex and edge, then reconstruct when a non-tree edge appears.
2. Simple-graph-only API: replace parent edge with parent vertex and state the lost multigraph support.
3. Use DFS instead: the same parent-edge exception applies, but the working structure becomes recursion or explicit frames.
4. Directed cycle detection: parent is insufficient; distinguish active from finished vertices or use Kahn's algorithm.
5. Online edge insertions: use DSU; an edge whose endpoints already share a root closes a cycle.
6. Dynamic deletions: ordinary DSU cannot undo arbitrary edges; discuss offline rollback or dynamic connectivity.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-12-undirected-cycle-detection-dfs"></a>
## G-12. Undirected Cycle Detection — DFS

[← G-11](#g-11-undirected-cycle-detection-bfs) · [Index](#navigation-and-index) · [G-13 →](#g-13-distance-to-nearest-1-multi-source-bfs)

### Detailed question understanding

Given `V` labeled vertices and undirected edges, return whether **any connected component** contains a cycle. This card uses a read-only edge-list API and supports an undirected multigraph: a self-loop is a one-edge cycle and two parallel edges form a two-edge cycle.

The familiar rule “visited neighbor other than parent” is correct for a simple graph. A reusable multigraph implementation must remember the exact **parent edge**: with parallel `u—v` edges, both edges reach the parent vertex, but only the edge used to enter the child is harmless.

| Requirement | Contract used here |
|---|---|
| graph | undirected, possibly disconnected, vertices `0..V-1` |
| cycle | closed edge-distinct walk; loops and parallel-edge pairs count |
| DFS state | explicit frame `(vertex, parentEdgeId, nextArcIndex)` |
| discovery | mark a vertex before pushing its frame |
| detection | after skipping the exact parent edge, any arc to a visited endpoint closes a cycle |
| ownership | never mutate the edge list |
| reusable validation | reject negative `V`, null/malformed rows, and out-of-range endpoints |

The explicit frame machine produces the same depth-first order as recursive DFS but does not depend on the Java call stack.

### Four requirement-clarifying examples

| # | Vertices and edges | Result | Contract exposed |
|---:|---|---|---|
| 1 | `V=3`, `[[0,1],[1,2],[2,0]]` | `true` | triangle reaches a visited endpoint by a non-parent edge |
| 2 | `V=4`, `[[0,1],[1,2],[2,3]]` | `false` | every reverse encounter is the exact parent edge |
| 3 | `V=6`, `[[0,1],[2,3],[3,4],[4,2]]` | `true` | a root loop must start DFS in every unseen component |
| 4 | `V=2`, `[[0,1],[0,1]]` | `true` | parallel edges require parent **edge** identity |

### Pattern recognition

**Primary pattern:** DFS forest plus parent-edge tracking.

> **KEY INTUITION —** In undirected DFS, the exact edge used to enter the current vertex is the only visited-edge encounter that must be excused.

This is not the directed-cycle three-color rule. In an undirected graph, a completed vertex reached through a non-parent edge still proves that two distinct routes connect the endpoints.

### Brute-force / straightforward baseline

For every edge `e=(u,v)`, ignore that exact edge and run a fresh reachability search from `u` to `v`; a self-loop is immediate. If `v` remains reachable, that alternate path plus `e` contains a cycle. Removal must be by edge identity so parallel edges remain distinct.

The baseline is correct but performs up to `E` traversals: `O(E(V+E))` time. One DFS can instead retain its discovery forest and decide every edge during its first scan.

### Optimized reasoning

Build two adjacency arcs for each undirected edge, both carrying the same edge ID. For each unseen vertex:

1. mark the root and push `(root,-1,0)`;
2. inspect the top frame without removing it;
3. if all of its arcs are consumed, pop it—the recursive call would now return;
4. otherwise advance `nextArcIndex` before processing the selected arc;
5. skip the arc only when its edge ID equals `parentEdgeId`;
6. if the endpoint is already visited, return `true`;
7. otherwise mark the endpoint and push its child frame.

**Frame invariant:** every stack frame represents an active DFS call. Arcs before `nextArcIndex` have been completely handled; arcs from that index onward have not. Every visited vertex has exactly one discovery edge except a component root.

```mermaid
graph TD
    v0((0)) ---|e0 tree| v1((1))
    v1 ---|e1 tree| v2((2))
    v2 ---|e2 back| v0
    v2 ---|e3 tail| v3((3))
```

On path `0 → 1 → 2`, scanning `e1` back to `1` is harmless because `e1` is `2`'s parent edge. Scanning `e2` to visited `0` uses a different edge and certifies the triangle.

### Detailed dry run

Use Example 1 with edge IDs `e0=(0,1)`, `e1=(1,2)`, `e2=(2,0)` and input-order adjacency.

| Step | Stack, top first | Arc examined | Decision | Visited |
|---:|---|---|---|---|
| seed | `[(0,-1,next=0)]` | — | claim root `0` | `{0}` |
| 1 | `[(0,-1,next=1)]` | `e0: 0→1` | advance parent frame; claim and push `1` | `{0,1}` |
| 2 | `[(1,e0,next=1),(0,-1,next=1)]` | `e0: 1→0` | exact parent edge; skip | unchanged |
| 3 | `[(1,e0,next=2),(0,-1,next=1)]` | `e1: 1→2` | claim and push `2` | `{0,1,2}` |
| 4 | `[(2,e1,next=1),(1,e0,next=2),(0,-1,next=1)]` | `e1: 2→1` | exact parent edge; skip | unchanged |
| 5 | same frames, `2.next=2` | `e2: 2→0` | visited endpoint via non-parent edge; cycle | return `true` |

Advancing the parent's adjacency index **before** pushing the child is what makes the explicit frame resume exactly where recursion would resume.

### Java implementation / template

```java
static boolean hasCycle(int vertices, int[][] edges) {
    validate(vertices, edges);
    List<List<Arc>> graph = buildGraph(vertices, edges); // arcs retain edgeId
    boolean[] visited = new boolean[vertices];
    Deque<Frame> stack = new ArrayDeque<>();

    for (int start = 0; start < vertices; start++) {
        if (visited[start]) continue;
        visited[start] = true;
        stack.push(new Frame(start, -1));

        while (!stack.isEmpty()) {
            Frame frame = stack.peek();
            List<Arc> arcs = graph.get(frame.vertex);
            if (frame.nextArcIndex == arcs.size()) {
                stack.pop();
                continue;
            }

            Arc arc = arcs.get(frame.nextArcIndex++); // resume after child returns
            if (arc.edgeId() == frame.parentEdgeId) continue;
            if (visited[arc.to()]) return true;

            visited[arc.to()] = true;
            stack.push(new Frame(arc.to(), arc.edgeId()));
        }
    }
    return false;
}
```

The complete executable companion adds input validation, edge-list construction, multigraph semantics, independent BFS and disjoint-set oracles, metamorphic checks, and a 50,000-vertex nonrecursive stress case: [`GraphUndirectedCycleDfsContracts.java`](../java/GraphUndirectedCycleDfsContracts.java).

### Key line to highlight

```java
Arc arc = arcs.get(frame.nextArcIndex++);
if (arc.edgeId() == frame.parentEdgeId) continue;
if (visited[arc.to()]) return true;
```

The first line preserves recursive-resume state. The second skips only the exact arrival edge. Skipping every edge to the parent vertex would miss a parallel-edge cycle; failing to skip the arrival edge would falsely classify every ordinary tree edge.

### Correctness checklist

1. **DFS simulation:** the frame stack is exactly a recursive DFS call stack; `nextArcIndex` partitions handled and unhandled arcs.
2. **Discovery forest:** mark-before-push claims every vertex once. Each non-root has one discovery edge, stored as its parent edge.
3. **No false parent report:** the reverse arc of a discovery edge has the same edge ID and is skipped by the child frame.
4. **Soundness:** if a different edge reaches visited `v` from `u`, the discovery forest already connects `u` and `v`; adding this distinct edge creates a cycle. The argument includes loops and parallel edges.
5. **Completeness:** a cycle cannot consist only of discovery-forest edges. When DFS scans any remaining cycle edge, it connects vertices already related by the forest and is not the current frame's parent edge, so the algorithm reports it.
6. **Disconnected coverage:** the outer loop starts a new DFS at every unseen vertex.

Therefore the method returns `true` exactly when the undirected multigraph contains a cycle.

### Boundary conditions

- `V=0` with no edges and isolated vertices: acyclic under this reusable extension;
- one self-loop: cycle immediately;
- two parallel edges: length-two multigraph cycle, so parent edge ID matters;
- one ordinary edge: its reverse adjacency arc is not a cycle;
- disconnected graph: launch DFS from every unseen root;
- deep chain: explicit frames avoid Java call-stack overflow;
- malformed edge rows, negative `V`, and endpoints outside `0..V-1`;
- input ownership: adjacency construction must not sort or rewrite edge rows;
- a judge that guarantees a simple graph may track parent vertex instead;
- directed input: this rule is invalid; use active-path state or a topological method.

### Complexity — derive it instead of memorizing it

Building adjacency creates two arcs per undirected edge. Each vertex is marked and pushed at most once. Each frame advances across each incident arc once, so the total arc scans are `2E`.

- **Time:** `Θ(V+E)`.
- **Auxiliary traversal state:** `O(V)` for visited and the explicit frame stack.
- **Edge-list adapter:** `Θ(V+E)` adjacency storage; this is input storage when adjacency is supplied.
- **Early return:** can reduce actual work but not the worst-case bound.

### Memoization / repeated-work note

This is not dynamic programming: DFS subproblems do not overlap. `visited` prevents re-expanding solved vertices, while the frame stores the minimum continuation state needed after a child returns.

For a stream containing only edge insertions, rerunning DFS repeats work. A disjoint-set structure can report whether each inserted edge joins endpoints already connected. Arbitrary deletions require a different dynamic-connectivity design.

> **MEMORY TRICK —** UNDIRECTED DFS: SKIP THE ARRIVAL EDGE; ANY OTHER VISITED EDGE CLOSES A CYCLE.

### Validation strategy

The companion runs 20 deterministic groups covering empty/isolated graphs, loops, parallel edges, disconnected graphs, malformed input, nonmutation and a 50,000-vertex chain. It then runs 20,000 seeded undirected-multigraph trials. Every trial checks parity with an independently structured BFS oracle and a disjoint-set oracle, followed by edge-order and vertex-relabeling invariance: 80,000 randomized oracle/metamorphic checks.

The older Graph editions correctly retain the parent exception and a useful triangle trace, but their terse recursive implementation uses parent vertex identity. That code is not copied. This card implements the selected G-12 DFS lesson, preserves the stronger multigraph contract established in G-11, and uses explicit resumable frames.

### Current primary references

- [Take U Forward — Detect a Cycle in an Undirected Graph](https://takeuforward.org/blogs/data-structure-and-algorithm/detect-a-cycle-in-an-undirected-graph) — current disconnected DFS contract, parent rule, examples and `O(V+E)` analysis.
- [GeeksforGeeks practice — Undirected Graph Cycle](https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1) — current edge-list judge contract, multiple components and expected bounds.
- [Princeton Algorithms 4/e — `Cycle`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Cycle.html) — DFS cycle detection plus explicit self-loop and parallel-edge semantics.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — stack operations used by the explicit DFS frame machine.

### Interview follow-ups and variations

1. Return an actual cycle: retain parent vertex and edge, then reconstruct at the non-tree edge.
2. Recursive version: pass `parentEdgeId`; discuss when Java recursion depth is safe.
3. Simple-graph-only input: replace edge identity with parent vertex and state the lost loop/parallel guarantees.
4. Directed cycle detection: parent is insufficient; use active/finished state or Kahn's algorithm.
5. Online insertions: use DSU; an edge inside one existing set closes a cycle.
6. Arbitrary updates: ordinary DSU cannot undo deletions; discuss rollback/offline or dynamic connectivity.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-13-distance-to-nearest-1-multi-source-bfs"></a>
## G-13. Distance to Nearest 1 — Multi-Source BFS

[← G-12](#g-12-undirected-cycle-detection-dfs) · [Index](#navigation-and-index) · [G-14 →](#g-14-surrounded-regions)

### Detailed question understanding

Given a nonempty rectangular binary grid containing at least one `1`, return a same-sized matrix in which `answer[r][c]` is the minimum number of **four-direction** moves from `(r,c)` to any cell containing `1`. A source cell therefore has distance `0`; diagonals are not moves.

This is the nearest-**1** contract used by the selected lesson and current Take U Forward / GeeksforGeeks problem. Do not silently substitute LeetCode 542's similarly named nearest-**0** contract—the algorithm is symmetric, but the seeded cell value is reversed.

| Requirement | Contract used here |
|---|---|
| input | non-null, nonempty, rectangular `int[][]` containing only `0` and `1` |
| source guarantee | at least one `1`; reusable method rejects a source-free grid |
| movement | up, right, down, left; every move costs one |
| output | new matrix of nearest-`1` Manhattan distances |
| ownership | input grid is read-only |
| discovery | all `1` cells enter the queue at distance `0`; set a zero cell's distance before enqueueing it |

### Four requirement-clarifying examples

| # | Grid | Distance matrix | Contract exposed |
|---:|---|---|---|
| 1 | `[[0,0,0],[0,1,0],[0,0,0]]` | `[[2,1,2],[1,0,1],[2,1,2]]` | one source creates Manhattan-distance rings |
| 2 | `[[1,1],[1,1]]` | `[[0,0],[0,0]]` | every source starts at distance zero |
| 3 | `[[0,1,1,0],[1,1,0,0],[0,0,1,1]]` | `[[1,0,0,1],[0,0,1,1],[1,1,0,0]]` | all sources must be seeded before expansion |
| 4 | `[[1,0],[0,0]]` | `[[0,1],[1,2]]` | a diagonal cell is two four-direction moves away |

### Pattern recognition

**Primary pattern:** multi-source BFS on an implicit unweighted grid graph.

> **KEY INTUITION —** Put every `1` in the distance-zero frontier. One BFS then grows all shortest-path waves simultaneously, so the first wave to claim a cell is its nearest source.

Use this pattern whenever the question asks for distance to the nearest member of a set under unit-cost moves: nearest gate, nearest zero/one, fire spread time, or distance from several starting states.

### Brute-force / straightforward baseline

For each of the `R*C` cells, scan every `1` and take the smallest Manhattan distance. With `S` source cells this costs `Θ(R*C*S)`, which becomes `Θ((R*C)²)` when `S` is proportional to the grid size. A BFS launched independently from every zero has the same quadratic worst case and repeatedly traverses overlapping regions.

The repeated fact is proximity to the **set** of sources. Reverse the search: start once from the entire source set.

### Optimized reasoning

Initialize `distance` to `-1`, then scan the grid once. For every `1`, set its distance to `0` and enqueue its coordinates. Next, repeatedly remove the queue's front cell and inspect its four neighbors. An in-bounds neighbor with distance `-1` is unclaimed: assign `currentDistance + 1` **before** enqueueing it.

**Layer invariant:** when a cell is removed from the queue, its recorded value is the minimum distance from that cell to any source. The queue order is nondecreasing by distance, and each cell is enqueued exactly once.

```mermaid
graph TD
    a00["(0,0) d=2"] --- a01["(0,1) d=1"] --- a02["(0,2) d=2"]
    a10["(1,0) d=1"] --- a11["(1,1) source d=0"] --- a12["(1,2) d=1"]
    a20["(2,0) d=2"] --- a21["(2,1) d=1"] --- a22["(2,2) d=2"]
    a00 --- a10 --- a20
    a01 --- a11 --- a21
    a02 --- a12 --- a22
```

The center enters first at layer `0`, its orthogonal neighbors form layer `1`, and the corners form layer `2`. Diagonal adjacency is absent.

### Detailed dry run

Use Example 1 and direction order up, right, down, left.

| Stage | Cell processed | New assignments | Queue after stage | Distance state |
|---:|---|---|---|---|
| seed | — | `(1,1)=0` | `[(1,1)]` | only center known |
| 1 | `(1,1)` | `(0,1),(1,2),(2,1),(1,0)=1` | four layer-1 cells | center plus cross |
| 2 | `(0,1)` | `(0,2),(0,0)=2` | remaining layer 1, then two corners | top row final |
| 3 | `(1,2)` | `(2,2)=2` | two layer-1 cells, then three corners | right side final |
| 4 | `(2,1)` | `(2,0)=2` | last layer-1 cell, then four corners | all cells assigned |
| finish | remaining queue | none; every neighbor already claimed or outside | `[]` | `[[2,1,2],[1,0,1],[2,1,2]]` |

If a corner is adjacent to two layer-1 cells, only the first scan claims it. The second sees a non-`-1` distance and skips it; equal shortest alternatives do not require duplicate queue entries.

### Java implementation / template

```java
static int[][] nearestOne(int[][] grid) {
    Dimensions size = validate(grid); // rectangular, binary, at least one 1
    int[][] distance = new int[size.rows()][size.columns()];
    Deque<Cell> queue = new ArrayDeque<>();

    for (int row = 0; row < size.rows(); row++) {
        Arrays.fill(distance[row], -1);
        for (int column = 0; column < size.columns(); column++) {
            if (grid[row][column] == 1) {
                distance[row][column] = 0;
                queue.addLast(new Cell(row, column));
            }
        }
    }

    while (!queue.isEmpty()) {
        Cell current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            int nextRow = current.row() + direction[0];
            int nextColumn = current.column() + direction[1];
            if (nextRow < 0 || nextRow >= size.rows()
                    || nextColumn < 0 || nextColumn >= size.columns()
                    || distance[nextRow][nextColumn] != -1) continue;

            distance[nextRow][nextColumn] =
                    distance[current.row()][current.column()] + 1;
            queue.addLast(new Cell(nextRow, nextColumn));
        }
    }
    return distance;
}
```

The executable companion includes complete validation, an exhaustive Manhattan-distance oracle, nonmutation checks, reflection/transpose metamorphic checks, and a 50,000-cell stress line: [`GraphNearestOneDistancesContracts.java`](../java/GraphNearestOneDistancesContracts.java).

### Nearest-source ownership with a deterministic tie rule

The selected pattern-library snippet at source lines 3131–3166 is equivalent to the distance-only implementation above: seed every `1`, claim with `distance != -1`, and expand in FIFO layers. Copying it would create a weaker duplicate. A useful extension is to answer the natural follow-up, **“which source is nearest?”**, without another search.

The enriched contract returns three fresh matrices: minimum distance, owner row, and owner column. A source owns itself. When several sources are equally near, choose the lexicographically smallest coordinate `(row,column)`—the first source in row-major order. The input remains unchanged.

| # | Input / queried cell | Distance | Chosen owner | Requirement exposed |
|---:|---|---:|---|---|
| 1 | `[[1]]`, cell `(0,0)` | `0` | `(0,0)` | a source owns itself |
| 2 | `[[1,0,1]]`, cell `(0,1)` | `1` | `(0,0)` | horizontal tie uses row-major source order |
| 3 | `[[1,0],[0,1]]`, cell `(1,0)` | `1` | `(0,0)` | diagonal sources do not create diagonal movement |
| 4 | `[[0,1],[1,0]]`, cell `(1,1)` | `1` | `(0,1)` | the same rule is stable across different seed layouts |

```mermaid
flowchart TD
    A["scan sources in row-major order"] --> B["enqueue every source at distance 0"]
    B --> C["FIFO processes one distance layer at a time"]
    C --> D["first claim copies distance + source owner"]
    D --> E["return distance and owner matrices"]
```

Trace the one-row grid `[[1,0,0,0,1]]`. Queue entries carry an inherited owner even though only coordinates are stored explicitly in the queue.

| Step | remove | newly claimed `(distance, owner)` | queue after step |
|---:|---|---|---|
| seed | — | `(0,0)=(0,(0,0))`; `(0,4)=(0,(0,4))` | `[(0,0),(0,4)]` |
| 1 | `(0,0)` | `(0,1)=(1,(0,0))` | `[(0,4),(0,1)]` |
| 2 | `(0,4)` | `(0,3)=(1,(0,4))` | `[(0,1),(0,3)]` |
| 3 | `(0,1)` | `(0,2)=(2,(0,0))` | `[(0,3),(0,2)]` |
| 4 | `(0,3)` | `(0,2)` already claimed; no rewrite | `[(0,2)]` |

The middle cell is equidistant from both sources. Row-major seed `(0,0)` owns the earlier same-layer frontier and therefore claims the tie first.

```java
static NearestResult nearestOneWithOwner(int[][] grid) {
    Dimensions size = validate(grid);
    int[][] distance = filled(size, -1);
    int[][] ownerRow = filled(size, -1);
    int[][] ownerColumn = filled(size, -1);
    Deque<Cell> queue = new ArrayDeque<>();

    for (int row = 0; row < size.rows(); row++) {
        for (int column = 0; column < size.columns(); column++) {
            if (grid[row][column] != 1) continue;
            distance[row][column] = 0;
            ownerRow[row][column] = row;
            ownerColumn[row][column] = column;
            queue.addLast(new Cell(row, column));
        }
    }

    while (!queue.isEmpty()) {
        Cell current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            int nextRow = current.row() + direction[0];
            int nextColumn = current.column() + direction[1];
            if (!unclaimed(nextRow, nextColumn, size, distance)) continue;
            distance[nextRow][nextColumn] = distance[current.row()][current.column()] + 1;
            ownerRow[nextRow][nextColumn] = ownerRow[current.row()][current.column()];
            ownerColumn[nextRow][nextColumn] = ownerColumn[current.row()][current.column()];
            queue.addLast(new Cell(nextRow, nextColumn));
        }
    }
    return new NearestResult(distance, ownerRow, ownerColumn);
}
```

The companion contains the directly compilable version; `filled` and `unclaimed` above abbreviate its initialization and boundary checks. `nearestOne` delegates to this one core and projects only `distance`, avoiding two implementations.

**Tie-proof.** All sources enter the initial queue in ascending coordinate order. Suppose one distance layer is grouped by ascending owner. Processing the entire group for owner `a` enqueues every still-unclaimed next-layer cell that `a` can reach before any later owner `b` processes its group. Thus the next layer is also grouped by ascending owner. By induction, the first claimant among equal-distance sources is the lexicographically smallest source. Different-distance claims are already ordered by the ordinary BFS shortest-path proof.

The extension remains `Θ(R*C)` time. It adds two required `R*C` owner matrices; the queue and distance matrix retain their existing bounds. The returned matrices are fresh caller-owned outputs, and no input cell is modified.

**Primary references rechecked 2026-12-11.** The current Take U Forward and GeeksforGeeks contracts define four-direction Manhattan distance and guarantee at least one source. Princeton's multi-source `BreadthFirstPaths` computes a shortest edge-count path from any source, and Oracle Java 21 documents amortized constant-time `ArrayDeque` endpoint operations. The deterministic owner/tie contract and executable oracle are repository additions.

### Key line to highlight

```java
distance[nextRow][nextColumn] = distance[current.row()][current.column()] + 1;
queue.addLast(new Cell(nextRow, nextColumn));
```

Assign before enqueue. That single write is both the shortest-distance finalization and the visited mark. Marking only when dequeued could enqueue the same cell from several sources, wasting work and obscuring the one-claim invariant.

### Correctness checklist

1. **Initialization:** every source has true nearest-source distance `0`, and all sources are in the initial queue.
2. **Queue order:** all edges cost one, so FIFO processing removes all distance-`d` cells before any distance-`d+1` cell.
3. **Sound assignment:** when processing a finalized distance-`d` cell, an unclaimed neighbor has a source path of length `d+1`, so the assigned value is achievable.
4. **Minimality:** if that neighbor had a shorter source path, its predecessor on that path would have distance at most `d-1` and would already have claimed it. Therefore `d+1` is minimal.
5. **Unique work:** assignment before enqueue changes `-1` exactly once, so every cell enters the queue at most once.
6. **Coverage:** with at least one source and no blocked cells, the rectangular four-neighbor grid is connected; repeated expansion reaches every cell.

Thus every returned entry is exactly the Manhattan distance to a nearest `1`.

### Boundary conditions

- a single `1` returns `[[0]]`;
- all ones return an all-zero distance matrix;
- a single row or column becomes ordinary one-dimensional distance;
- diagonal cells require two moves unless an orthogonal source is closer;
- multiple equidistant sources need no tie-breaking because only distance is returned;
- null, empty, ragged, or nonbinary input is rejected by the reusable API;
- the current judge guarantees at least one `1`; this API rejects a source-free grid instead of inventing a sentinel;
- input remains unchanged; visited state lives in the new distance matrix;
- with blocked cells, Manhattan distance alone is insufficient, but multi-source BFS still works after excluding blocked transitions;
- for weighted moves, ordinary BFS is invalid; use multi-source Dijkstra.

### Complexity — derive it instead of memorizing it

Let the grid have `R*C` cells. Validation and source seeding each scan the grid once. Every cell is enqueued and removed at most once, and each removal tests four directions.

- **Time:** `Θ(R*C)`.
- **Returned matrix:** `Θ(R*C)` required output storage.
- **Auxiliary queue:** `O(R*C)` in the worst case, for example when every cell is a source.
- **Separate visited matrix:** none; `distance == -1` is the unvisited marker.
- **Input mutation:** none.

### Memoization / repeated-work note

This is not top-down memoization. The distance matrix is a finalized shortest-path label set: once a cell changes from `-1`, FIFO layer order proves that no later wave can improve it.

For a static obstacle-free binary grid, a two-pass dynamic-programming transform is another `Θ(R*C)` option. Multi-source BFS generalizes more directly to obstacles, arbitrary source sets, and explicit path reconstruction. If sources change repeatedly, recomputing from scratch is simple; fully dynamic nearest-source maintenance needs a more specialized design.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Validation strategy

The companion runs 20 deterministic groups, covering a single source, all sources, the current practice sample, diagonal exclusion, one-dimensional grids, nonmutation, malformed inputs, a missing source, and a 50,000-cell line. It then runs 20,000 seeded rectangular binary grids. Every trial checks an exhaustive Manhattan-distance oracle, nonmutation, horizontal-reflection invariance and transpose invariance: 80,000 randomized oracle/metamorphic checks.

The four older Graph editions contain only the drill cue “01 Matrix → multi-source BFS”; they provide no competing implementation, examples or proof to merge. The selected G-13 source supplies the nearest-`1` contract and seed rule. The richer repository section adds explicit validation, ownership, proof and executable evidence rather than copying a weaker duplicate.

### Current primary references

- [Take U Forward practice — Distance of nearest cell having one](https://takeuforward.org/practice/dsa/distance-of-nearest-cell-having-one) — current nearest-`1`, Manhattan-distance and at-least-one-source contract.
- [GeeksforGeeks practice — Distance of nearest cell having 1](https://www.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1) — current binary-grid examples, constraints and `O(R*C)` expectation.
- [Princeton Algorithms 4/e — `BreadthFirstPaths`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/BreadthFirstPaths.html) — shortest edge-count paths from one source or a set of sources in an unweighted graph.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque with amortized constant-time queue-end operations.

### Interview follow-ups and variations

1. Nearest zero instead of nearest one: reverse only the seed predicate.
2. Blocked cells: leave them unclaimed and define the unreachable output sentinel explicitly.
3. Weighted moves or terrain: replace FIFO BFS with multi-source Dijkstra.
4. Return a nearest source coordinate or path: store a source owner and parent when a cell is first claimed; define tie rules if needed.
5. Eight-direction movement: add diagonals; unit diagonal cost changes the metric from Manhattan to Chebyshev distance.
6. Two-pass DP: explain why forward/backward sweeps suffice only for the obstacle-free Manhattan transform.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-14-surrounded-regions"></a>
## G-14. Surrounded Regions

[← G-13](#g-13-distance-to-nearest-1-multi-source-bfs) · [Index](#navigation-and-index) · [G-15 →](#g-15-number-of-enclaves)

### Detailed question understanding

Given a nonempty rectangular board containing only `X` and `O`, mutate it **in place** so that every `O` in a four-direction connected region that does **not** touch the border becomes `X`. Preserve every `O` whose region reaches any border cell. Diagonal contact does not connect regions.

| Requirement | Contract used here |
|---|---|
| input | non-null, nonempty, rectangular `char[][]` containing only `X` and `O` |
| connection | up, right, down, left only |
| capture rule | flip an `O` iff its entire connected component is disjoint from the border |
| output | mutate the supplied board; no replacement board is required by the judge |
| reusable API | rejects malformed/nonbinary boards before mutation |
| temporary state | `S` marks proven-safe cells because valid input excludes `S` |

### Four requirement-clarifying examples

| # | Board before | Board after | Contract exposed |
|---:|---|---|---|
| 1 | `[[X,X,X,X],[X,O,O,X],[X,X,O,X],[X,O,X,X]]` | `[[X,X,X,X],[X,X,X,X],[X,X,X,X],[X,O,X,X]]` | enclosed component flips; border `O` survives |
| 2 | `[[X,X,X],[X,O,X],[X,X,X]]` | all `X` | one enclosed cell is captured |
| 3 | `[[O,X,X],[X,O,X],[X,X,X]]` | `[[O,X,X],[X,X,X],[X,X,X]]` | diagonal contact with a border `O` is not protection |
| 4 | `[[O,O,O],[O,O,O]]` | unchanged | every `O` is connected to the border |

### Pattern recognition

**Primary pattern:** boundary-connected complement using multi-source BFS/DFS on an implicit grid graph.

> **KEY INTUITION —** Proving every enclosed component separately is unnecessary. First mark the complement—every `O` reachable from the border. Exactly the unmarked `O` cells are capturable.

Trigger this pattern when the statement says “enclosed,” “cannot escape,” “surrounded,” or “not connected to the boundary.” G-15 Number of Enclaves reuses the same complement with `1`/`0` cells and a counting output.

### Brute-force / straightforward baseline

For each `O`, launch a fresh traversal to ask whether its component reaches the border. This repeats the same component search from many cells and can cost `Θ((R*C)²)`.

A better component-by-component baseline keeps `visited`, collects each component, records whether it touches the border, and flips the collected cells only if it does not. That is already `Θ(R*C)`, but it needs a visited matrix plus a component list and delays the key simplification: only border-connected components survive.

### Optimized reasoning

1. Validate the board before any write.
2. Seed every border `O`: change it to `S` and enqueue it. Mark **before** enqueueing so corners and duplicate border scans cannot schedule a cell twice.
3. Run four-direction BFS. Whenever an adjacent `O` is discovered, change it to `S` before enqueueing it.
4. Sweep the board once: remaining `O → X`, `S → O`, and existing `X` stays `X`.

**Safe-set invariant:** at every point in BFS, each `S` cell is an original `O` with a four-direction path of original `O` cells to the border; every discovered safe cell is already marked and scheduled at most once.

```mermaid
graph TD
    a["(1,1) enclosed O"] --- b["(1,2) enclosed O"]
    b --- c["(2,2) enclosed O"]
    d["(3,1) border O → safe S"]
```

The three-node component has no edge to the border component, so it remains `O` during marking and is captured in the final sweep. The isolated border node becomes `S` immediately and is restored.

### Detailed dry run

Use Example 1. The only border `O` is `(3,1)`.

| Stage | Queue/frontier | Mutation | Board state summary |
|---:|---|---|---|
| initial | `[]` | none | enclosed component `{(1,1),(1,2),(2,2)}` plus border `(3,1)` |
| seed | `[(3,1)]` | `(3,1): O → S` | exactly one cell is proven border-reachable |
| expand | process `(3,1)` | none; all four neighbors are `X` or outside | safe component is complete |
| capture sweep | `[]` | three remaining `O → X` | enclosed component captured |
| restore sweep | `[]` | `(3,1): S → O` | required final board produced |

The tempting but wrong move is to flip `(1,1)` while exploring before the whole component classification is known. Starting from the border removes that ambiguity: BFS only marks cells that must survive.

### Java implementation / template

```java
static void captureInPlace(char[][] board) {
    Dimensions size = validate(board); // rectangular; only X/O
    Deque<Cell> queue = new ArrayDeque<>();

    for (int row = 0; row < size.rows(); row++) {
        markSafe(board, row, 0, queue);
        markSafe(board, row, size.columns() - 1, queue);
    }
    for (int column = 0; column < size.columns(); column++) {
        markSafe(board, 0, column, queue);
        markSafe(board, size.rows() - 1, column, queue);
    }

    while (!queue.isEmpty()) {
        Cell current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            markSafe(board, current.row() + direction[0],
                    current.column() + direction[1], queue);
        }
    }

    for (int row = 0; row < size.rows(); row++) {
        for (int column = 0; column < size.columns(); column++) {
            if (board[row][column] == 'O') board[row][column] = 'X';
            else if (board[row][column] == 'S') board[row][column] = 'O';
        }
    }
}

private static void markSafe(char[][] board, int row, int column,
        Deque<Cell> queue) {
    if (row < 0 || row >= board.length || column < 0
            || column >= board[0].length || board[row][column] != 'O') return;
    board[row][column] = 'S';       // claim before scheduling
    queue.addLast(new Cell(row, column));
}
```

The executable companion adds atomic validation, a copy-preserving wrapper, two independent oracles, metamorphic checks, and a 50,000-cell stack-safety stress case: [`GraphSurroundedRegionsContracts.java`](../java/GraphSurroundedRegionsContracts.java).

### Key line to highlight

```java
board[row][column] = 'S';
queue.addLast(new Cell(row, column));
```

Mark before enqueue. A corner is visited by both row-border and column-border loops, and a safe cell may be adjacent to several safe cells. The marker makes every later attempt a no-op, guaranteeing one queue entry per cell.

### Correctness checklist

1. **Seed soundness:** every seeded cell is an original border `O`, so it must be preserved.
2. **Expansion soundness:** BFS marks only an `O` adjacent to an already safe cell; appending that edge gives it an all-`O` path to the border.
3. **Safe-set completeness:** any original `O` with a path to the border begins at a seeded border `O`; BFS follows every four-direction edge on that path, so the cell eventually becomes `S`.
4. **Capture exactness:** after BFS, an original `O` is still `O` iff it has no path to the border. Those and only those cells belong to surrounded regions, so changing them to `X` is correct.
5. **Restoration:** every `S` is restored to `O`, and an original `X` is never changed.

Therefore the final in-place board captures exactly the surrounded regions.

### Boundary conditions

- a one-cell `O` is a border cell and remains `O`; a one-cell `X` remains `X`;
- every cell in a one-row or one-column board lies on the border, so no `O` is captured;
- all `O` remains all `O`; all `X` remains all `X`;
- diagonal contact does not protect a region;
- several border seeds may reach the same component, but mark-before-enqueue prevents duplicates;
- input is mutated by contract; use a deep-copy wrapper when callers require preservation;
- null, empty, ragged, null-row, or non-`X`/`O` input is rejected before mutation;
- using the input-only marker `S` is safe only because validation excludes it;
- recursive DFS can overflow on a long component; the iterative queue avoids call-stack growth;
- if eight-direction connectivity is requested, add diagonals and revisit every example/proof claim.

### Complexity — derive it instead of memorizing it

For an `R*C` board, border seeding is `Θ(R+C)`. Mark-before-enqueue schedules each safe cell at most once, and each removal examines four neighbors. The final sweep visits every cell.

- **Time:** `Θ(R*C)`.
- **Auxiliary queue:** `O(R*C)` worst case.
- **Visited matrix:** none; `S` is the temporary visited/safe state.
- **Call stack:** `O(1)` algorithmic recursion depth because traversal is iterative.
- **Output storage:** none beyond the required in-place board; a preservation wrapper costs `Θ(R*C)` for its copy.

### Memoization / repeated-work note

This is graph reachability, not dynamic-programming memoization. The temporary `S` label is the minimal reusable fact: “this cell has already been proved border-connected.” It prevents repeated searches and supplies exactly the classification needed by the sweep.

> **MEMORY TRICK —** SAVE THE BORDER; CAPTURE THE REST.

### Validation strategy

The companion runs 20 deterministic groups covering the canonical example, isolated and diagonal regions, all-one-symbol boards, single rows/columns, in-place/copy ownership, idempotence, invalid shapes/values and a 50,000-cell line. It then runs 20,000 seeded rectangular boards. Every trial checks parity with an independent component classifier and a virtual-border disjoint-set oracle, copy nonmutation, and horizontal-reflection invariance: 80,000 randomized checks.

The older Graph editions agree on the complement idea, `S` marker, and three-phase sweep. Their recursive implementation is not copied because it lacks reusable validation and can overflow on a long component. The selected G-14 source remains the governing 56-section continuation; the canonical card retains the useful complement insight while adding exact ownership, proof, iterative code and executable evidence.

### Current primary references

- [Take U Forward practice — Surrounded Regions](https://takeuforward.org/practice/dsa/surrounded-regions) — current `X`/`O`, four-direction and border-preservation contract.
- [LeetCode 130 — Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) — current in-place mutation requirement and edge-based definition of a surrounded region.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque whose ordinary end operations are amortized constant time.

### Interview follow-ups and variations

1. Return a new board: deep-copy first, then run the same in-place core.
2. Avoid temporary characters: use a `boolean[][] safe` matrix at `Θ(R*C)` extra space.
3. Use DFS: iterative DFS changes only which deque end removes cells; recursive DFS adds worst-case `Θ(R*C)` call-stack depth.
4. Eight-direction regions: add four diagonal transitions; diagonal border contact then protects a component.
5. Count rather than flip: after boundary marking, count remaining `O` cells or components.
6. Union-Find: connect adjacent `O` cells plus a virtual border node, then flip cells not connected to that node.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-15-number-of-enclaves"></a>
## G-15. Number of Enclaves

[← G-14](#g-14-surrounded-regions) · [Index](#navigation-and-index) · [G-16 →](#g-16-number-of-distinct-islands)

### Detailed question understanding

Given a nonempty rectangular binary grid, return the **number of land cells** (`1`) from which no sequence of four-direction moves through land can reach a boundary cell. A boundary land cell can immediately walk off the grid, so its whole land component is non-enclave. Diagonal contact does not create a path.

| Requirement | Contract used here |
|---|---|
| input | non-null, nonempty, rectangular `int[][]` containing only `0` and `1` |
| land graph | every `1` is a vertex; orthogonally adjacent `1` cells share an undirected edge |
| escape | a land cell escapes iff its component contains a boundary cell |
| output | count cells, **not** connected components |
| ownership | reusable API leaves the input unchanged; judge solutions may mutate only if explicitly allowed |
| validation | reject malformed or nonbinary input before traversal |

### Four requirement-clarifying examples

| # | Grid | Output | Contract exposed |
|---:|---|---|---|
| 1 | `[[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]` | `3` | three interior cells form one enclave; boundary `(1,0)` does not count |
| 2 | `[[1,1],[1,1]]` | `0` | every cell lies on the boundary |
| 3 | `[[1,0,0],[0,1,0],[0,0,0]]` | `1` | diagonal contact with boundary land is not escape |
| 4 | `[[0,1,0,0,0,0],[0,1,0,1,1,0],[0,0,0,1,0,0],[0,1,0,0,1,0],[0,0,0,0,0,0]]` | `5` | count cells across three enclave components, not components |

### Pattern recognition

**Primary pattern:** boundary-connected complement using multi-source BFS/DFS on an implicit grid.

> **KEY INTUITION —** Mark every land cell that can escape from the boundary. The answer is `totalLand - boundaryReachableLand`.

This is the counting twin of G-14 Surrounded Regions. Both find the boundary-connected complement; G-14 flips the unmarked cells, while G-15 counts them.

### Brute-force / straightforward baseline

From every land cell, run a fresh BFS/DFS and ask whether some path reaches the boundary. A component of `k` land cells may be traversed `k` times, giving `O((R*C)^2)` time in the worst case.

A component-by-component baseline is already linear: maintain global `visited`, traverse each unseen land component once, record its size and whether it touches the boundary, and add the size only when it does not. The boundary-complement form is simpler because it explores only cells known **not** to contribute.

### Optimized reasoning

1. Validate the whole grid before traversal and count all land cells.
2. Seed every boundary `1` into one queue. Mark it in `escaping` **before** enqueueing; this prevents duplicate corner and multi-parent scheduling.
3. Run four-direction BFS. Every newly claimed land neighbor belongs to a boundary-connected component, so increment `escapingLand`.
4. Return `totalLand - escapingLand`.

**Escape-set invariant:** every claimed cell is land with a four-direction land path to the boundary, every claimed cell is scheduled at most once, and every queued cell has already been counted exactly once.

```mermaid
graph TD
    b["(1,0) boundary land"]
    a["outside / escape"]
    x["(1,2) enclave"] --- y["(2,2) enclave"]
    y --- z["(2,1) enclave"]
    b --- a
```

The three-node component has no four-direction edge to the boundary component. Only `(1,0)` enters the escape set; the three unclaimed land cells are the answer.

### Detailed dry run

Use Example 1. `totalLand = 4`.

| Stage | Queue | Newly claimed | `escapingLand` | Consequence |
|---:|---|---|---:|---|
| before seeding | `[]` | none | `0` | four land cells are not yet classified |
| boundary scan | `[(1,0)]` | `(1,0)` | `1` | this cell can walk off the left edge |
| expand `(1,0)` | `[]` | none | `1` | all orthogonal neighbors are water/outside |
| remaining cells | `[]` | none | `1` | `(1,2),(2,2),(2,1)` are not boundary-reachable |
| return | `[]` | none | `1` | `totalLand - escapingLand = 4 - 1 = 3` |

If diagonal moves were accidentally allowed, `(2,1)` would connect diagonally to `(1,0)` and the answer would be corrupted. The direction array is part of the contract, not an implementation detail.

### Java implementation / template

```java
static int countEnclaves(int[][] grid) {
    Dimensions size = validate(grid); // rectangular; only 0/1
    boolean[][] escaping = new boolean[size.rows()][size.columns()];
    Deque<Cell> queue = new ArrayDeque<>();
    int totalLand = 0;
    for (int[] row : grid) for (int value : row) totalLand += value;

    int escapingLand = 0;
    for (int row = 0; row < size.rows(); row++) {
        if (claim(grid, escaping, row, 0, queue)) escapingLand++;
        if (claim(grid, escaping, row, size.columns() - 1, queue)) escapingLand++;
    }
    for (int column = 0; column < size.columns(); column++) {
        if (claim(grid, escaping, 0, column, queue)) escapingLand++;
        if (claim(grid, escaping, size.rows() - 1, column, queue)) escapingLand++;
    }

    while (!queue.isEmpty()) {
        Cell current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            if (claim(grid, escaping, current.row() + direction[0],
                    current.column() + direction[1], queue)) escapingLand++;
        }
    }
    return totalLand - escapingLand;
}

private static boolean claim(int[][] grid, boolean[][] escaping,
        int row, int column, Deque<Cell> queue) {
    if (row < 0 || row >= grid.length || column < 0 || column >= grid[0].length
            || grid[row][column] == 0 || escaping[row][column]) return false;
    escaping[row][column] = true;  // claim before scheduling and counting
    queue.addLast(new Cell(row, column));
    return true;
}
```

The executable companion includes atomic validation, two independent oracles, mutation checks, metamorphic checks, and a 50,000-cell stack-safety case: [`GraphEnclavesContracts.java`](../java/GraphEnclavesContracts.java).

### Key line to highlight

```java
escaping[row][column] = true;
queue.addLast(new Cell(row, column));
```

Claim before enqueue. Corners appear in both border loops and a land cell may have multiple escaping parents. Delaying the mark permits duplicate queue entries and double-counts `escapingLand`.

### Correctness checklist

1. **Seed soundness:** every seeded cell is boundary land, so it can walk off the grid.
2. **Expansion soundness:** a claimed neighbor is land adjacent to a boundary-reachable land cell; appending that edge gives the neighbor a land path to the boundary.
3. **Completeness:** every escaping land cell has a land path ending at some boundary land cell. That endpoint is seeded, and BFS follows every edge on the reversed path, so the cell is eventually claimed.
4. **Unique counting:** claim-before-enqueue changes `escaping` once; therefore `escapingLand` counts each and only each boundary-reachable land cell once.
5. **Subtraction:** all land cells partition into boundary-reachable and non-boundary-reachable cells. By definition, the second set is exactly the enclave cells, so `totalLand - escapingLand` is the requested count.

### Boundary conditions

- one land cell is on the boundary, so the answer is `0`; one water cell is also `0`;
- every cell of a one-row or one-column grid is boundary-reachable;
- all water returns `0`; all land returns `0` because the rectangular land component reaches the border;
- diagonal land does not connect;
- multiple enclave components contribute their **cell counts**, not one count per component;
- duplicate border visits are harmless only because cells are marked before enqueue;
- null, empty, null-row, ragged or nonbinary input is rejected;
- the reusable API does not mutate input; a destructive judge solution may erase boundary land to save the `boolean[][]`;
- recursive DFS can overflow on a 500-by-500 all-land grid; iterative BFS avoids call-stack growth;
- for eight-direction movement, add diagonals and revise the proof/examples.

### Complexity — derive it instead of memorizing it

For an `R*C` grid, validation and total-land counting are linear. Border seeding costs `Θ(R+C)`. Every escaping cell is enqueued once and each removal tests four neighbors.

- **Time:** `Θ(R*C)`.
- **Escaping matrix:** `Θ(R*C)` auxiliary storage.
- **Queue:** `O(R*C)` worst case.
- **Input mutation:** none.
- **Destructive alternative:** erase boundary-connected `1` cells in place, reducing separate visited storage to the queue/stack only.

### Memoization / repeated-work note

This is reachability, not top-down dynamic programming. `escaping[row][column]` stores the reusable classification “already proved to reach the boundary.” It prevents repeated component searches and duplicate scheduling.

> **MEMORY TRICK —** FLOOD FROM FREEDOM; COUNT WHAT THE WAVE CANNOT REACH.

### Validation strategy

The companion runs 20 deterministic groups covering the canonical example, all land/water, diagonal exclusion, multiple enclaves, singleton and one-dimensional grids, nonmutation, reflection/transpose behavior, repeated calls, malformed input, and a 50,000-cell line. It then runs 20,000 seeded rectangular binary grids. Each trial checks an independent component-classification oracle, a virtual-exterior disjoint-set oracle, input nonmutation and horizontal-reflection invariance: 80,000 randomized checks.

The four older Graph editions agree on the boundary-connected complement and count-after-erasure approach. Their recursive, mutating snippet is not copied because it omits reusable validation, silently owns the input and can overflow on a long land component. The selected G-15 source remains the governing continuation; the canonical card adds exact ownership, proof, iterative code and executable evidence.

### Current primary references

- [Take U Forward practice — Number of Enclaves](https://takeuforward.org/practice/dsa/number-of-enclaves?subject=graphs) — current binary-grid, four-direction, cell-count contract and `1 <= N,M <= 500` constraints.
- [LeetCode 1020 — Number of Enclaves](https://leetcode.com/problems/number-of-enclaves/) — current walk-off-boundary definition and virtual-exterior graph hint.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque whose ordinary end operations are amortized constant time.

### Interview follow-ups and variations

1. Count enclave components: after boundary marking, traverse each remaining unseen land component and increment once per root.
2. Return enclave coordinates: collect every unmarked land cell during the final scan.
3. Mutate in place: erase boundary-reachable land, then sum remaining `1` values.
4. Union-Find: connect boundary land to a virtual exterior node and count land not connected to it.
5. Eight-direction movement: include diagonals; Example 3 changes from `1` to `0`.
6. Surrounded Regions: replace `1/0` with `O/X` and flip rather than count the complement.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-16-number-of-distinct-islands"></a>
## G-16. Number of Distinct Islands

[← G-15](#g-15-number-of-enclaves) · [Index](#navigation-and-index) · [G-17 →](#g-17-bipartite-graph-bfs)

### Detailed question understanding

Given a nonempty rectangular binary grid, an island is a maximal four-direction connected component of `1` cells. Return the number of **different island shapes under translation only**. Moving every cell by the same row/column offset preserves a shape; rotation and reflection do not.

| Requirement | Contract used here |
|---|---|
| input | non-null, nonempty, rectangular `int[][]` containing only `0` and `1` |
| connectivity | up, right, down and left; diagonal contact does not join islands |
| equality | two cell sets are equal after one translation vector is applied to every cell |
| not equal | rotation or reflection alone does not make shapes equal |
| output | number of distinct shape classes, not number of islands |
| ownership | reusable API leaves the grid unchanged and rejects malformed input |

### Four requirement-clarifying examples

| # | Grid / setup | Output | Contract exposed |
|---:|---|---|---|
| 1 | `[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]` | `1` | the two `2x2` islands differ only by translation |
| 2 | `[[1,1,0,0,1,0],[1,0,0,0,1,1]]` | `2` | an L and its rotation are distinct |
| 3 | three separated single cells | `1` | island count can be three while shape count is one |
| 4 | one three-cell horizontal line and one three-cell L | `2` | equal area does not imply equal shape |

### Pattern recognition

**Primary pattern:** component traversal plus translation-invariant canonicalization.

> **KEY INTUITION —** Replace absolute coordinates with offsets from a reproducible island anchor, then put immutable shape signatures in a set.

The graph traversal finds which cells belong together. Canonicalization answers the separate equivalence question: “Would these same occupied offsets appear if the island moved elsewhere?”

### Brute-force / straightforward baseline

Traverse every island and retain its absolute cell list. For each new island, compare it with every earlier island by trying the translation implied by their first row-major cells. With many islands this repeats pairwise shape comparisons and can cost `O(K²*S)`, where `K` is island count and `S` is shape size.

Using a hash set removes pairwise comparison, but only after each island has a representation whose equality means exactly “same under translation.” Absolute coordinates fail that requirement; traversal order alone is also fragile unless the direction order and backtracking encoding are rigorously fixed.

### Optimized reasoning

1. Scan cells in row-major order. The first unseen land cell is the island's reproducible anchor.
2. Run iterative four-direction BFS, marking each land cell before enqueueing it.
3. For cell `(r,c)`, store offset `(r-anchorRow, c-anchorColumn)` in the current shape.
4. Freeze the offset set with `Set.copyOf` before inserting it into the outer `HashSet`.
5. Return the outer set size.

**Traversal invariant:** every queued cell belongs to the current island and is already marked exactly once; the current offset set contains exactly the processed cells translated so the anchor is `(0,0)`.

```mermaid
flowchart LR
    subgraph A["shape A"]
        a00["(0,0)"] --- a01["(0,1)"]
        a00 --- a10["(1,0)"]
    end
    subgraph B["shape B: rotated"]
        b00["(0,0)"] --- b10["(1,0)"]
        b10 --- b11["(1,1)"]
    end
```

Their offset sets differ, so the shapes remain distinct even though both contain three cells.

### Detailed dry run

Use Example 1.

| Stage | Anchor / queue | Offset added | Frozen signature / result |
|---:|---|---|---|
| first root | anchor `(0,0)`, queue `[(0,0)]` | `(0,0)` | current shape `{(0,0)}` |
| first expansion | queue receives `(0,1),(1,0)` | `(0,1),(1,0)` | three cells claimed |
| first complete | process `(1,1)` | `(1,1)` | insert `{(0,0),(0,1),(1,0),(1,1)}`; distinct=`1` |
| second root | anchor `(2,3)` | absolute `(2,3)` becomes `(0,0)` | translation disappears |
| second complete | all four offsets match | same set | insertion changes nothing; distinct=`1` |

Offsets may be discovered in a different order without changing the signature because the inner representation is a set. The source lesson's deterministic-traversal list is valid when direction order is fixed; the order-independent set makes that dependency explicit and unnecessary.

### Java implementation / template

```java
static int countDistinctIslands(int[][] grid) {
    Dimensions size = validate(grid); // rectangular; only 0/1
    boolean[][] visited = new boolean[size.rows()][size.columns()];
    Set<Set<Offset>> shapes = new HashSet<>();
    Deque<Cell> queue = new ArrayDeque<>();

    for (int startRow = 0; startRow < size.rows(); startRow++) {
        for (int startColumn = 0; startColumn < size.columns(); startColumn++) {
            if (grid[startRow][startColumn] == 0 || visited[startRow][startColumn]) continue;
            Set<Offset> shape = new HashSet<>();
            visited[startRow][startColumn] = true;
            queue.addLast(new Cell(startRow, startColumn));
            while (!queue.isEmpty()) {
                Cell current = queue.removeFirst();
                shape.add(new Offset(current.row() - startRow,
                        current.column() - startColumn));
                for (int[] direction : DIRECTIONS) {
                    int nextRow = current.row() + direction[0];
                    int nextColumn = current.column() + direction[1];
                    if (nextRow >= 0 && nextRow < size.rows() && nextColumn >= 0
                            && nextColumn < size.columns() && grid[nextRow][nextColumn] == 1
                            && !visited[nextRow][nextColumn]) {
                        visited[nextRow][nextColumn] = true; // claim before enqueue
                        queue.addLast(new Cell(nextRow, nextColumn));
                    }
                }
            }
            shapes.add(Set.copyOf(shape)); // immutable value signature
        }
    }
    return shapes.size();
}
```

The executable companion adds atomic validation, two independent canonicalization oracles, metamorphic checks and a 50,000-cell stack-safety case: [`GraphDistinctIslandsContracts.java`](../java/GraphDistinctIslandsContracts.java).

### Key line to highlight

```java
shape.add(new Offset(current.row() - startRow,
        current.column() - startColumn));
```

Subtract the same anchor from every cell. Using absolute coordinates would count translated copies as different. Normalizing each cell against a changing parent or previous cell would encode traversal history rather than the island's geometry.

### Correctness checklist

1. **Component completeness:** BFS starts once from every unseen land component and follows every four-direction land edge, so it visits exactly that island.
2. **Unique cells:** marking before enqueue ensures each land cell contributes one offset to one island.
3. **Translation invariance:** translating an island and its row-major anchor by the same vector leaves every `(cell-anchor)` offset unchanged.
4. **Signature exactness:** equal offset sets reconstruct identical occupied cell sets after aligning anchors; unequal sets cannot be made equal by translation.
5. **Counting:** the outer `HashSet` keeps exactly one immutable signature for each translation-equivalence class, so its size is the requested answer.

### Boundary conditions

- all water has zero island shapes; all land has one;
- every isolated land cell has the same singleton shape, regardless of location;
- diagonal land cells are separate islands under four-direction connectivity;
- equal cell counts or bounding-box dimensions do not guarantee equal shapes;
- rotation and reflection remain distinct; only translation is normalized;
- a one-row or one-column island is valid and its length is part of the signature;
- the input remains unchanged; visited state is separate;
- freeze a signature before storing it—mutating a hash key after insertion breaks lookup semantics;
- null, empty, null-row, ragged or nonbinary input is rejected before traversal;
- iterative BFS avoids recursive stack overflow on a 500-by-500 island.

### Complexity — derive it instead of memorizing it

Every cell is scanned once. Every land cell is enqueued once and tests four neighbors. Creating, freezing and hashing offset sets touches each island cell a constant expected number of times across the whole grid.

- **Expected time:** `Θ(R*C)` under ordinary `HashSet` assumptions.
- **Visited matrix and queue:** `O(R*C)` auxiliary space.
- **Stored distinct signatures:** `O(R*C)` total cells in the worst case.
- **Input mutation:** none.
- **Deterministic sorted-list alternative:** `O(R*C log(R*C))` worst-case time if every island's offsets are sorted before insertion.

### Memoization / repeated-work note

`visited` prevents recomputing components; the outer shape set memoizes which canonical geometries have already appeared. Neither is top-down DP because no state recurrence is being solved repeatedly.

> **MEMORY TRICK —** MOVE THE ORIGIN, NOT THE SHAPE.

### Validation strategy

The companion runs 20 deterministic groups covering translated copies, rotations, reflections, singleton islands, equal-area unequal shapes, all-water/all-land, one-dimensional grids, nonmutation, repeated calls, invalid grids and a 50,000-cell line. It then runs 20,000 seeded rectangular grids. Every trial checks a pairwise absolute-coordinate translation oracle, a bounding-box bitmap oracle, input nonmutation and transpose invariance: 80,000 randomized checks.

Exact and broader searches found no competing distinct-island section in the four older Graph editions, so no weaker historical snippet was copied. The selected G-16 source supplies the translation-only contract and relative-coordinate cue; the canonical card adds order-independent immutable signatures, ownership, proof and executable evidence.

### Current primary references

- [Take U Forward practice — Number of distinct islands](https://takeuforward.org/practice/dsa/number-of-distinct-islands?tab=editorial) — current binary-grid, four-direction and no-rotation/no-reflection contract with `1 <= N,M <= 500`.
- [GeeksforGeeks practice — Number of Distinct Islands](https://www.geeksforgeeks.org/problems/number-of-distinct-islands/1) — current translation-only shape definition and representative examples.
- [Oracle Java 21 `HashSet`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) — hash-table-backed set with expected constant-time basic operations under suitable hashing.
- [Oracle Java 21 `Set`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Set.html) — value-based set equality and hash-code contract used by immutable offset signatures.

### Interview follow-ups and variations

1. Rotations also equivalent: generate all four rotated offset sets, translate each to its own origin and choose the lexicographically minimal signature.
2. Rotations and reflections equivalent: canonicalize all eight dihedral transforms.
3. Eight-direction islands: add diagonal edges; the signature machinery is unchanged.
4. Destructive traversal: turn visited land to water to remove the separate visited matrix if input ownership permits.
5. Return frequencies: replace the outer set with `Map<Shape,Integer>`.
6. Streaming rows: exact component and shape finalization needs a frontier/union structure because an island may continue in later rows.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-17-bipartite-graph-bfs"></a>
## G-17. Bipartite Graph — BFS

[← G-16](#g-16-number-of-distinct-islands) · [Index](#navigation-and-index) · [G-18 →](#g-18-bipartite-graph-dfs)

### Detailed question understanding

Given a simple undirected graph in adjacency-list form, return `true` exactly when its vertices can be split into two sets so every edge crosses between the sets. Equivalently, assign each vertex color `0` or `1` so adjacent vertices always have different colors.

| Requirement | Contract used here |
|---|---|
| vertices | row indices `0..V-1`; the reusable companion also accepts `V=0` and returns `true` |
| edges | adjacency is non-null, in range, duplicate-free, self-loop-free and symmetric |
| scope | every connected component, not merely the component containing vertex `0` |
| output | one boolean; no partition ordering is promised |
| ownership | input rows are read-only; coloring lives in a separate array |

LeetCode's current judge contract has `1 <= V <= 100`, no self-edges or parallel edges, symmetric adjacency and possibly disconnected input. The empty-graph result is a documented mathematical API extension rather than a claim about that judge input.

### Four requirement-clarifying examples

| # | Adjacency / graph | Output | Why |
|---:|---|---|---|
| 1 | `[[1,3],[0,2],[1,3],[0,2]]` (4-cycle) | `true` | partition `{0,2}` and `{1,3}` satisfies every edge |
| 2 | `[[1,2],[0,2],[0,1]]` (triangle) | `false` | the third edge forces two equal colors to meet |
| 3 | component `0—1` plus triangle `2—3—4—2` | `false` | one bad disconnected component makes the whole graph non-bipartite |
| 4 | isolated vertices plus path `1—2—3` | `true` | isolated vertices impose no constraint; a path alternates colors |

### Pattern recognition

**Primary pattern:** 2-coloring

> **KEY INTUITION —** Every edge imposes opposite colors. An odd cycle creates an unavoidable contradiction.

### Brute-force / straightforward baseline

Try all `2^V` color assignments and scan every edge until one assignment satisfies all opposite-color constraints. This is a useful independent oracle for small tests, but costs `O(2^V * (V+E))` and repeats the same forced choices.

Once one vertex's color is chosen, every path from it forces alternating colors. BFS propagates those constraints once instead of guessing them repeatedly.

### Optimized reasoning

1. Keep `color[v] = -1` for uncolored, otherwise `0` or `1`.
2. Scan every vertex. If it is uncolored, start a new BFS component with color `0`.
3. When edge `u—v` reaches an uncolored `v`, assign `color[v] = color[u] ^ 1` **before enqueueing**.
4. If `v` is already colored exactly like `u`, return `false`.
5. If every adjacency entry passes, return `true`.

**Queue invariant:** every queued vertex is colored, and every processed edge whose endpoints are already colored joins opposite colors. Claim-before-enqueue prevents competing queue entries from assigning the same vertex twice.

```mermaid
flowchart LR
    subgraph L["color 0"]
        v0["0"]
        v2["2"]
    end
    subgraph R["color 1"]
        v1["1"]
        v3["3"]
    end
    v0 --- v1
    v1 --- v2
    v2 --- v3
    v3 --- v0
```

Every 4-cycle edge crosses the partition. A triangle cannot be drawn this way: after `0` forces both `1` and `2` to color `1`, edge `1—2` exposes the conflict.

### Detailed dry run

Run Example 2 with adjacency order `0:[1,2]`, `1:[0,2]`, `2:[0,1]`.

| Step | Queue before | Edge examined | Colors after | Conclusion |
|---:|---|---|---|---|
| 0 | `[0]` | — | `[0,-1,-1]` | root `0` begins this component |
| 1 | `[0]` | `0—1` | `[0,1,-1]` | neighbor gets opposite color and is enqueued |
| 2 | `[0,1]` | `0—2` | `[0,1,1]` | vertex `2` is also one edge from root |
| 3 | `[1,2]` | `1—0` | unchanged | colors differ, so constraint holds |
| 4 | `[1,2]` | `1—2` | unchanged | both are color `1` → return `false` |

The outer vertex scan is still necessary: a clean component cannot certify a separate odd-cycle component.

### Java implementation / template

```java
static boolean isBipartite(int[][] graph) {
    validate(graph); // non-null simple undirected adjacency
    int[] color = new int[graph.length];
    Arrays.fill(color, -1);
    Deque<Integer> queue = new ArrayDeque<>();

    for (int start = 0; start < graph.length; start++) {
        if (color[start] != -1) continue;
        color[start] = 0;
        queue.addLast(start);
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            for (int neighbor : graph[vertex]) {
                if (color[neighbor] == -1) {
                    color[neighbor] = color[vertex] ^ 1;
                    queue.addLast(neighbor);
                } else if (color[neighbor] == color[vertex]) {
                    return false;
                }
            }
        }
    }
    return true;
}
```

The complete companion validates atomically, preserves input, and checks two independent oracles: [`GraphBipartiteBfsContracts.java`](../java/GraphBipartiteBfsContracts.java).

### Key line to highlight

```java
color[neighbor] = color[vertex] ^ 1;
```

XOR with `1` flips `0 ↔ 1`, recording the edge's opposite-color constraint. Coloring before enqueue matters: queue membership then means “already claimed,” so each vertex is scheduled once. The second essential line rejects an already colored same-color neighbor; ignoring that case would accept odd cycles.

### Correctness checklist

1. **Component coverage:** the outer scan starts BFS at every still-uncolored vertex, so every component and vertex is processed.
2. **Forced propagation:** when BFS traverses `u—v` to an uncolored `v`, any valid partition must put `v` opposite `u`; the assignment does exactly that.
3. **Conflict soundness:** same-colored adjacent vertices directly violate the definition, so returning `false` is correct.
4. **Odd-cycle completeness:** colors alternate with path-length parity from the root. An odd cycle returns to an endpoint with incompatible parity, so some scanned cycle edge has equal-colored endpoints and is rejected.
5. **Successful termination:** if no edge conflicts, sets `{v | color[v]=0}` and `{v | color[v]=1}` form a valid bipartition because every edge was checked and crosses the sets.

### Boundary conditions

- empty graph and isolated vertices are bipartite because they contain no violating edge;
- one edge and every tree are bipartite; even cycles are bipartite, odd cycles are not;
- every disconnected component must pass;
- a self-loop is an immediate odd cycle of length one, but the simple-graph judge contract excludes it;
- parallel undirected edges do not change bipartiteness, but this companion rejects duplicates to match the declared simple representation;
- adjacency-list rows may have different lengths, but must be non-null, in range and symmetric;
- neighbor order changes BFS order, not the boolean answer;
- input is not mutated; repeat calls are deterministic;
- iterative BFS avoids recursion-stack failure on a long path.

### Complexity — derive it instead of memorizing it

Validation and traversal each scan `V` rows and `2E` adjacency entries. Every vertex is colored/enqueued at most once, and ordinary `ArrayDeque` end operations are amortized constant time.

- **Expected time:** `O(V+E)`, including hash-backed simple-undirected validation.
- **Auxiliary traversal space:** `O(V)` for colors and queue.
- **Validation space:** `O(E)` directed-arc keys in the reusable companion; omit it when the judge guarantees valid input.
- **Input mutation:** none.

### Memoization / repeated-work note

`color[]` combines visited state with the only reusable fact later edges need: which side of the partition owns a vertex. This is traversal state, not top-down DP; each vertex's forced parity is established once.

> **MEMORY TRICK —** BIPARTITE = SATISFY ALL OPPOSITE-COLOR CONSTRAINTS.

### Validation strategy and source comparison

The companion runs 20 deterministic groups covering the empty extension, singleton, edge, paths, even and odd cycles, disconnected graphs, `K3,4`, isolated vertices, validation failures, nonmutation, relabeling and a 50,000-vertex path. It then runs 20,000 seeded simple undirected graphs. Every trial compares an exhaustive two-color assignment oracle, a parity-DSU oracle, input nonmutation and vertex-relabeling invariance: 80,000 randomized checks.

The three older Markdown editions and the parsed DOCX contain the same useful two-color rule and triangle conflict trace. That trace is retained, while their compressed snippet is not copied because it does not validate symmetry/range/duplicates, specify input ownership, prove disconnected coverage or provide independent executable evidence. The selected G-17 source supplies the exact continuation and disconnected-component warning.

### Current primary references

- [Take U Forward practice — Bipartite graph](https://takeuforward.org/practice/dsa/bipartite-graph) — current two-independent-set definition and BFS/DFS framing.
- [LeetCode 785 — Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) — current simple undirected adjacency-list, disconnected-input and boolean-return contract.
- [Princeton Algorithms 4/e — `BipartiteX`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/BipartiteX.html) — bipartition-or-odd-cycle BFS certificate framing.
- [Oracle Java 21 `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque with amortized constant-time ordinary end operations.

### Interview follow-ups and variations

1. DFS version: preserve the same color invariant but replace the queue with recursive or explicit frames; this is G-18.
2. Return the partition: collect vertices by final color after successful validation.
3. Return an odd-cycle witness: store BFS parents and reconstruct the conflict paths to the same-colored edge.
4. Possible Bipartition: build the undirected graph from one-based dislike pairs, then run the same component coloring.
5. Online edge additions: parity DSU can reject an insertion that contradicts existing opposite-color constraints.
6. Multigraph contract: parallel edges are harmless, while a self-loop immediately makes the graph non-bipartite.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-18-bipartite-graph-dfs"></a>
## G-18. Bipartite Graph — DFS

[← G-17](#g-17-bipartite-graph-bfs) · [Index](#navigation-and-index) · [G-19 →](#g-19-directed-cycle-detection-dfs-state)

### Detailed question understanding

Given `graph`, where `graph[u]` lists the neighbors of vertex `u`, return `true` exactly when **every connected component** of the simple undirected graph admits two colors such that each edge joins opposite colors. The input may be disconnected. Under the LeetCode contract, rows are non-null, neighbor IDs are in `0..V-1`, every undirected edge appears in both rows, and self-loops and duplicate neighbors do not occur.

The reusable companion validates that contract atomically and does not mutate the adjacency rows. It accepts an empty outer array as a documented extension returning `true`. If a platform instead permits self-loops, the answer is immediately `false`; parallel edges do not change bipartiteness, but this simple-graph API rejects both conditions rather than silently changing the judge contract.

G-17 and G-18 solve the same mathematical problem. This card preserves **DFS enter/resume order** with explicit frames. A frame stores `(vertex, nextNeighborIndex)`, exactly the state a recursive call would keep on the call stack, but it remains safe on a long path.

> **KEY INTUITION — COLOR ON DESCENT; RESUME THE PARENT.** Along any DFS-tree path, color is forced by depth parity. An already colored neighbor with the current color proves that the opposite-color constraints are inconsistent.

### Four requirement-clarifying examples

| # | Adjacency list | Output | Requirement exposed |
|---:|---|---|---|
| 1 | `[[1,3],[0,2],[1,3],[0,2]]` | `true` | a four-cycle alternates `0,1,0,1` |
| 2 | `[[1,2],[0,2],[0,1]]` | `false` | the triangle forces the closing edge to join equal colors |
| 3 | `[[1],[0],[3,4],[2,4],[2,3],[]]` | `false` | the outer loop must reach the odd component rooted at `2` |
| 4 | `[[],[2],[1,3],[2],[]]` | `true` | isolated vertices and a path are valid components |

### Pattern recognition

Choose this pattern when the question says two groups, enemies/opposites, no same-side edge, or asks whether every cycle is even. Model each undirected edge as an XOR constraint: `color[u] ^ color[v] = 1`.

- `color[v] == -1`: undiscovered.
- `color[v]` in `{0,1}`: discovered and permanently assigned.
- stack top `(v,i)`: DFS is paused at `v`; neighbors before `i` have been fully handled.
- outer vertex scan: starts DFS in every still-uncolored component.

> **KEY INTUITION —** Every edge imposes opposite colors. An odd cycle creates an unavoidable contradiction.

### Brute-force / straightforward baseline

Enumerate all `2^V` color assignments and scan all adjacency entries for each one. Accept if any assignment makes every edge cross colors. This directly matches the definition and is useful as a small-graph oracle, but costs `O(2^V(V+E))` time.

DFS removes the repeated work: once a component root is assigned either color, every reachable vertex's color is forced by path parity. The algorithm therefore needs only one assignment per vertex and one check per adjacency entry.

### Optimized reasoning

For each uncolored root, assign color `0` and push frame `(root,0)`. Repeatedly inspect the top frame:

1. If all of its neighbors have been examined, pop it; this is the iterative equivalent of returning from the recursive call.
2. Otherwise advance the frame's neighbor index once and inspect that neighbor.
3. If the neighbor is uncolored, assign the opposite color **before** pushing its new frame.
4. If it is already colored the same as the current vertex, return `false`.

The frame index matters. Popping a vertex immediately and pushing all neighbors produces a valid stack traversal, but it no longer models recursive DFS enter/resume semantics and makes exact traces and later DFS-state extensions harder to reason about.

```mermaid
flowchart TD
    A["peek frame (v,i)"] --> B{"i == degree(v)?"}
    B -->|yes| C["pop: return to parent"]
    B -->|no| D["advance i; inspect neighbor w"]
    D --> E{"color[w]?"}
    E -->|uncolored| F["assign opposite; push (w,0)"]
    E -->|same| G["conflict: false"]
    E -->|opposite| A
    C --> A
    F --> A
```

The color assignment happens before the child frame is pushed. Therefore no later edge can schedule the same vertex as an uncolored child.

### Detailed dry run

Trace the triangle `0—1—2—0` with adjacency `[[1,2],[0,2],[0,1]]`. Stack top is shown on the left, and a frame is `vertex:nextNeighborIndex`.

| Step | stack before | inspected edge / action | colors after |
|---:|---|---|---|
| 0 | `[]` | root `0`: color `0`, push `0:0` | `[0,-1,-1]` |
| 1 | `[0:0]` | `0→1`: advance `0` to index 1; color `1`, push `1:0` | `[0,1,-1]` |
| 2 | `[1:0,0:1]` | `1→0`: colors are opposite; resume `1` | `[0,1,-1]` |
| 3 | `[1:1,0:1]` | `1→2`: color `2` as `0`; push `2:0` | `[0,1,0]` |
| 4 | `[2:0,1:2,0:1]` | `2→0`: both are color `0`; return `false` | `[0,1,0]` |

The conflict is not caused by revisiting a vertex—revisits are normal in an undirected adjacency list. It is caused specifically by an edge whose endpoints have equal colors.

### Java — explicit recursive-DFS frames

The full executable companion is [`GraphBipartiteDfsContracts.java`](../java/GraphBipartiteDfsContracts.java).

```java
static boolean isBipartite(int[][] graph) {
    validate(graph);                         // atomic simple-undirected contract
    int[] color = new int[graph.length];
    Arrays.fill(color, -1);
    Deque<Frame> stack = new ArrayDeque<>();

    for (int start = 0; start < graph.length; start++) {
        if (color[start] != -1) continue;
        color[start] = 0;
        stack.push(new Frame(start));

        while (!stack.isEmpty()) {
            Frame frame = stack.peek();
            if (frame.nextNeighbor == graph[frame.vertex].length) {
                stack.pop();                 // recursive return
                continue;
            }

            int neighbor = graph[frame.vertex][frame.nextNeighbor++];
            if (color[neighbor] == -1) {
                color[neighbor] = color[frame.vertex] ^ 1;
                stack.push(new Frame(neighbor));
            } else if (color[neighbor] == color[frame.vertex]) {
                return false;
            }
        }
    }
    return true;
}
```

### Key line to highlight

`color[neighbor] = color[frame.vertex] ^ 1` must happen before pushing the child. It both claims the vertex and records the parity constraint that every later incident edge must respect. Delaying the assignment permits multiple parents to push the same vertex and destroys the one-frame-per-discovery invariant.

### Correctness argument

**Invariant.** For every colored vertex, its color equals the root color XOR the parity of its DFS-tree path length. Every fully examined edge between colored vertices joins opposite colors; a frame `(v,i)` has already checked exactly the first `i` neighbors of `v`.

The invariant holds when a component root receives color `0`. On an edge to an uncolored neighbor, assigning the opposite color extends the DFS-tree path by one edge, so path parity and the edge constraint both hold before the child is pushed. On an edge to an already colored opposite neighbor, no state changes and the invariant remains true. Equal colors violate that edge's opposite-color constraint, so returning `false` is sound.

If the algorithm finishes, the outer loop has started a traversal in every component and every adjacency entry has been checked without conflict. Thus all edges cross the two color classes, proving the graph bipartite. Conversely, if a conflict edge `(u,v)` is found, the two DFS-tree paths force equal parity for `u` and `v`; adding `(u,v)` closes an odd cycle. No valid two-coloring can satisfy it, so returning `false` is complete.

### Boundary conditions

- Empty graph extension and isolated vertices are bipartite; no edge constraint exists.
- A disconnected graph is bipartite only if every component is bipartite; never launch DFS from only vertex `0`.
- A self-loop constrains one vertex to be opposite itself and is therefore an immediate contradiction under a multigraph contract.
- Parallel edges repeat the same constraint and do not change the mathematical answer; the companion rejects duplicates because its API promises a simple graph.
- Validate range, row non-nullness, duplicate entries and symmetry before coloring so failures cannot leave partially observed state.
- The method is read-only and repeatable. If mutation is allowed, storing color in a copied array is still clearer than overwriting neighbor IDs.
- Recursive DFS is concise but can overflow the JVM call stack on a long path; explicit frames preserve DFS order with `O(V)` heap storage.

### Complexity — derive it instead of memorizing it

After validation, each vertex receives one color and one frame; each directed adjacency entry advances one frame index exactly once. An undirected edge contributes two entries.

- **Expected time:** `O(V+E)`, including hash-backed simple-undirected validation.
- **Auxiliary traversal space:** `O(V)` for colors and at most one active frame per DFS depth.
- **Validation space:** `O(E)` directed-arc keys in the reusable companion; omit it when the judge guarantees valid input.
- **Input mutation:** none.

### Memoization / repeated-work note

`color[]` is both visited state and the minimal reusable parity fact. The frame's neighbor index prevents rescanning a parent's prefix after a child returns. This is traversal bookkeeping, not dynamic programming: there are no overlapping optimization subproblems.

> **MEMORY TRICK —** BIPARTITE = SATISFY ALL OPPOSITE-COLOR CONSTRAINTS.

### DFS versus BFS and validation evidence

DFS and BFS use the same forced-color invariant and both run in `O(V+E)`. BFS processes a queue layer at a time and is often convenient when also building shortest conflict paths. DFS follows one path and resumes parents, which aligns naturally with other recursive graph lessons. Traversal order changes; the boolean answer does not.

The companion runs 20 deterministic groups covering the empty extension, singleton, edge, paths, even and odd cycles, disconnected graphs, `K3,4`, isolated vertices, validation failures, nonmutation, relabeling and a 50,000-vertex path. It then runs 20,000 seeded simple-undirected graph trials. Each trial checks exhaustive assignment parity, independent parity-DSU parity, input nonmutation and vertex-relabeling invariance: 80,000 randomized checks.

The three earlier Markdown editions and parsed DOCX all compress this topic into the same BFS code and triangle trace. The useful odd-cycle/equal-color insight is retained, but their snippet is not copied because it is not DFS, does not validate the input contract, does not define ownership, and provides no independent executable evidence. The selected G-18 source identifies the DFS continuation but supplies only a path and an out-of-contract self-loop example; the four examples and explicit-frame implementation above replace that weaker material.

### Current primary references

- [Take U Forward — Bipartite check using DFS](https://takeuforward.org/data-structure/bipartite-check-using-dfs-if-graph-is-bipartite) — current DFS lesson and component-coloring formulation.
- [LeetCode 785 — Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) — current simple-undirected adjacency-list, disconnected-input and boolean-return contract.
- [Princeton Algorithms 4/e — `Bipartite`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/Bipartite.html) — DFS implementation, odd-cycle equivalence and `Θ(V+E)` bound.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque recommended over legacy `Stack`, with amortized constant-time ordinary end operations.

### Interview follow-ups and variations

1. Replace explicit frames with recursion: what input depth can the runtime safely support?
2. Return the partition by collecting vertices according to the final color array.
3. Return an odd-cycle witness by retaining DFS parents and reconstructing the two tree paths around a conflict edge.
4. For one-based dislike pairs, first build a symmetric adjacency list, then apply the same component coloring.
5. For online edge insertions, maintain opposite constraints with parity DSU instead of rerunning a traversal after every edge.
6. Explain why the same two colors do not solve directed-cycle detection; G-19 needs active-versus-finished DFS state.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-19-directed-cycle-detection-dfs-state"></a>
## G-19. Directed Cycle Detection — DFS State

[← G-18](#g-18-bipartite-graph-dfs) · [Index](#navigation-and-index) · [G-20 →](#g-20-eventual-safe-states-dfs)

### Detailed question understanding

Given a directed graph as `graph[u] =` the destinations of outgoing arcs from vertex `u`, return `true` exactly when some nonempty directed path starts and ends at the same vertex. Follow arrow direction: an undirected-looking connection or an edge back to any previously seen vertex is not enough.

The reusable companion validates non-null rows and destination IDs before traversal, does not mutate the adjacency list, permits self-loops and parallel arcs, and accepts an empty graph as a documented extension returning `false`. The graph may be disconnected, so the outer loop must start DFS from every still-unseen vertex.

> **KEY INTUITION — ACTIVE IS NOT THE SAME AS SEEN.** An edge to an `ACTIVE` ancestor closes a directed cycle. An edge to a `FINISHED` vertex merely joins a branch whose outgoing consequences were already proved acyclic.

### Four requirement-clarifying examples

| # | Directed adjacency list | Output | Requirement exposed |
|---:|---|---|---|
| 1 | `[[1],[2],[0,3],[]]` | `true` | `0→1→2→0` returns to an active ancestor |
| 2 | `[[1,2],[3],[1],[]]` | `false` | `2→1` reaches a completed branch, not the active path |
| 3 | `[[1],[],[3],[4],[2]]` | `true` | a disconnected component contains `2→3→4→2` |
| 4 | `[[0]]` | `true` | a self-loop is a one-edge directed cycle |

### Pattern recognition

Think three-state DFS when the question says directed cycle, circular dependency, prerequisite deadlock, or whether a topological ordering exists. One boolean `visited[]` loses the fact needed to interpret a revisit.

- `UNSEEN (0)`: no DFS has entered this vertex.
- `ACTIVE (1)`: entered but not exited; its frame is on the current DFS stack.
- `FINISHED (2)`: every outgoing arc has been checked without finding a cycle.
- frame `(vertex,nextNeighbor)`: neighbors before the index have already been handled; the frame resumes exactly where recursive DFS would return.

> **KEY INTUITION —** Visited alone is not enough: a directed cycle is an edge to a node that is still active on the recursion path.

### Brute-force / straightforward baseline

Start a path search from every vertex and enumerate directed walks, rejecting a branch when it repeats a vertex already on that candidate path. Without reusable global state, the same acyclic suffix can be explored from many starts; unrestricted walk enumeration can also continue forever around a cycle. In the worst case, the number of simple paths is exponential.

The missing reusable fact is whether a vertex is still on the current path or has been completely discharged. Three-state DFS records that fact once and scans every outgoing arc only once.

### Optimized reasoning

For every unseen outer-loop root, mark it active and push frame `(root,0)`. Repeatedly inspect the top frame:

1. If its next-neighbor index equals its outdegree, mark the vertex finished and pop the frame.
2. Otherwise advance the index once and inspect that outgoing neighbor.
3. An `ACTIVE` neighbor proves a cycle immediately.
4. An `UNSEEN` neighbor becomes active before its frame is pushed.
5. A `FINISHED` neighbor is ignored because all paths from it have already terminated without a cycle.

```mermaid
stateDiagram-v2
    [*] --> UNSEEN
    UNSEEN --> ACTIVE: enter / push frame
    ACTIVE --> ACTIVE: edge to ACTIVE = cycle
    ACTIVE --> FINISHED: all outgoing arcs checked
    FINISHED --> FINISHED: later edge is harmless
```

The active-to-finished transition must occur only when the frame is exhausted. Marking a vertex finished when first encountered would erase the evidence needed to recognize a back edge.

### Detailed dry run

Trace `[[1,2],[3],[1],[]]`. Stack top is on the left; `v:i` means the next outgoing entry for `v` is index `i`.

| Step | stack before | arc / transition | states `(0,1,2,3)` |
|---:|---|---|---|
| 0 | `[]` | enter root `0`; push `0:0` | `(A,U,U,U)` |
| 1 | `[0:0]` | inspect `0→1`; advance `0`, enter `1` | `(A,A,U,U)` |
| 2 | `[1:0,0:1]` | inspect `1→3`; enter `3` | `(A,A,U,A)` |
| 3 | `[3:0,1:1,0:1]` | `3` exhausted, then `1` exhausted | `(A,F,U,F)` |
| 4 | `[0:1]` | inspect `0→2`; enter `2` | `(A,F,A,F)` |
| 5 | `[2:0,0:2]` | inspect `2→1`; state `1` is `F`, so no cycle | `(A,F,A,F)` |
| 6 | `[2:1,0:2]` | finish `2`, then finish `0` | `(F,F,F,F)` |

If the final arc were `2→0`, step 5 would see state `0 == ACTIVE` and return `true`. That one comparison is the semantic difference between a converging DAG and a cycle.

### Java — stack-safe three-state DFS

The complete executable companion is [`GraphDirectedCycleDfsContracts.java`](../java/GraphDirectedCycleDfsContracts.java).

```java
static boolean hasCycle(int[][] graph) {
    validate(graph);
    byte[] state = new byte[graph.length];
    Deque<Frame> stack = new ArrayDeque<>();

    for (int start = 0; start < graph.length; start++) {
        if (state[start] != UNSEEN) continue;
        state[start] = ACTIVE;
        stack.push(new Frame(start));

        while (!stack.isEmpty()) {
            Frame frame = stack.peek();
            if (frame.nextNeighbor == graph[frame.vertex].length) {
                state[frame.vertex] = FINISHED;
                stack.pop();
                continue;
            }

            int neighbor = graph[frame.vertex][frame.nextNeighbor++];
            if (state[neighbor] == ACTIVE) return true;
            if (state[neighbor] == UNSEEN) {
                state[neighbor] = ACTIVE;
                stack.push(new Frame(neighbor));
            }
        }
    }
    return false;
}
```

### Key line to highlight

`state[frame.vertex] = FINISHED` belongs in the frame-exhausted branch immediately before pop. It certifies that all outgoing arcs and descendant paths have been discharged. Clearing active state earlier can miss a cycle; never clearing it can turn a harmless cross-edge into a false cycle.

### Correctness argument

**Invariant.** The explicit stack lists exactly one active directed DFS path together with suspended ancestors; a vertex is `ACTIVE` exactly while its frame is present, and a `FINISHED` vertex has had every outgoing arc completely explored without detecting a cycle.

Entering an unseen neighbor extends the active path by a real directed arc and preserves the invariant. Exhausting a frame proves all of its outgoing continuations safe, so marking it finished and popping preserves the certification. If an inspected arc reaches an active vertex, the stack path from that vertex to the current vertex plus the inspected arc forms a directed cycle, so returning `true` is sound.

Conversely, consider any directed cycle. The outer loop eventually enters some first cycle vertex. DFS follows outgoing arcs, and no cycle vertex can become finished before its successor on the cycle is examined. Eventually a cycle arc reaches a vertex that is still active, so the algorithm detects it. If traversal finishes without such an arc, every vertex is finished and every arc was checked, proving the graph acyclic.

### Boundary conditions

- Empty graph and isolated vertices are acyclic; a self-loop is cyclic.
- Parallel arcs repeat evidence but do not change the boolean answer.
- A two-vertex cycle needs both directions; one directed arc is acyclic.
- A completed vertex is not active. Cross and forward edges into finished work are harmless.
- The outer loop is required because a cyclic component may be disconnected from vertex `0`.
- Validate every destination before traversal so invalid input cannot yield a partial answer.
- The method is read-only and repeatable.
- Recursive DFS can overflow on a deep chain; explicit frames preserve enter/resume/exit semantics with heap storage.

### Complexity — derive it instead of memorizing it

Each vertex changes `UNSEEN → ACTIVE → FINISHED` at most once and receives at most one frame. Each outgoing adjacency entry advances exactly one frame index once.

- **Time:** `O(V+E)`, including linear validation.
- **Auxiliary traversal space:** `O(V)` for state and the deepest explicit DFS stack.
- **Input mutation:** none.
- **Adjacency storage:** belongs to the input and is not included in auxiliary space.

### Memoization / repeated-work note

`FINISHED` is the reusable summary: every future edge into that vertex can skip its entire outgoing subgraph. The frame index stores the exact continuation point after a child returns. This is traversal state rather than classical value memoization.

> **MEMORY TRICK —** DIRECTED CYCLE = EDGE TO ACTIVE NODE.

### Validation strategy and source comparison

The companion runs 20 deterministic groups covering the empty extension, singleton, self-loop, simple arcs, cycles, converging DAGs, a cross-edge to finished work, disconnected graphs, parallel arcs, validation failures, relabeling, nonmutation, a 50,000-vertex path and a long back edge. It then runs 20,000 seeded directed multigraph trials. Every trial checks Kahn-cycle parity, transitive-closure self-reachability, input nonmutation and vertex-relabeling invariance: 80,000 randomized checks.

The three earlier Markdown editions and parsed DOCX share the useful three-state rule, active-path warning, cycle diagram and recursive snippet. The rule and warning are retained, but the snippet is not copied because it lacks reusable validation and can overflow on a deep graph. The selected G-19 source confirms the exact continuation and completed-vertex boundary but supplies only two examples and a generic trace; this card replaces those gaps with an explicit frame machine and independent executable oracles.

### Current primary references

- [Take U Forward — Detect a Cycle in a Directed Graph](https://takeuforward.org/blogs/data-structure-and-algorithm/detect-a-cycle-in-a-directed-graph) — current directed-adjacency, disconnected-component and active-path contract.
- [Princeton Algorithms 4/e — `DirectedCycle`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/DirectedCycle.html) — DFS cycle detection and `Θ(V+E)` time / `Θ(V)` auxiliary bounds.
- [Princeton Algorithms 4/e — `NonrecursiveDirectedCycle`](https://algs4.cs.princeton.edu/code/edu/princeton/cs/algs4/NonrecursiveDirectedCycle.java.html) — explicit adjacency-iterator stack and on-stack certificate.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) — LIFO deque operations and preference over legacy `Stack`.

### Interview follow-ups and variations

1. Return one directed-cycle witness by storing each newly discovered vertex's parent and reconstructing around the active back edge.
2. Use Kahn's algorithm instead: a cycle exists iff fewer than `V` vertices can be removed at indegree zero.
3. Produce a topological ordering by appending each vertex on DFS exit, but reject any active back edge first.
4. Eventual Safe States extends the state machine by distinguishing vertices whose paths can reach a cycle; that is G-20.
5. Course Schedule maps prerequisite pairs to directed arcs and asks for the negation of this cycle predicate.
6. Dynamic edge insertions require incremental reachability/topological-order machinery; rerunning `O(V+E)` is the simple baseline.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-20-eventual-safe-states-dfs"></a>
## G-20. Eventual Safe States — DFS

[← G-19](#g-19-directed-cycle-detection-dfs-state) · [Index](#navigation-and-index) · [G-21 →](#g-21-topological-sort-dfs)

### Detailed question understanding

Given a directed graph with vertices `0..V-1`, `graph[u]` lists every destination of an arc `u → v`. A vertex is **terminal** when its row is empty. Return, in ascending vertex order, exactly the vertices from which **every** possible directed path eventually reaches a terminal vertex.

Equivalently, a vertex is unsafe iff it can reach a directed cycle. Finding one terminating route is insufficient: the universal “every path” quantifier means that one outgoing route to a cycle makes the source unsafe.

**Contract used by this guide**

- `graph` and every adjacency row must be non-null; every destination must be in `0..V-1`.
- Self-loops and parallel arcs are allowed. A self-loop makes its vertex and every predecessor that can reach it unsafe.
- The method does not mutate the adjacency arrays.
- The repository extension permits `V = 0` and returns an empty array; the linked practice contracts require at least one vertex.
- The returned vertex IDs are ascending regardless of DFS discovery order.

### Four requirement-clarifying examples

| # | Directed adjacency | Safe vertices | Why it matters |
|---:|---|---|---|
| 1 | `[[1,2],[2,3],[5],[0],[5],[],[]]` | `[2,4,5,6]` | `0,1,3` can reach the cycle `0→1→3→0`; terminal `5` and isolated terminal `6` are safe. |
| 2 | `[[1,2,3,4],[1,2],[3,4],[0,4],[]]` | `[4]` | An exit to terminal `4` does not rescue a vertex that has another route into a cycle. |
| 3 | `[[1,2],[3],[1],[]]` | `[0,1,2,3]` | A cross-edge into already-proved safe work is harmless; the whole graph is a DAG. |
| 4 | `[[1],[0],[],[4],[4]]` | `[2]` | Disconnected cycles, a self-loop and a predecessor of that self-loop are unsafe; component `2` is terminal. |

### Pattern recognition

**Primary pattern:** directed DFS with memoized safety state.

> **KEY INTUITION —** A vertex is safe only after every outgoing neighbor is already certified safe. Reaching an active or known-unsafe neighbor proves the entire current DFS path unsafe.

### Brute-force / straightforward baseline

From each start, enumerate directed paths while keeping a path-local set. If a path repeats a vertex, that start is unsafe; if every branch ends, it is safe. This directly models the definition, but a branching DAG can have exponentially many distinct paths. Repeating the search from every start also re-solves the same suffixes.

The reusable fact is not merely “visited.” A completed vertex needs one of two durable summaries: **all suffixes terminate** (`SAFE`) or **some suffix reaches a cycle** (`UNSAFE`).

### Optimized reasoning

Use four states:

| State | Meaning |
|---|---|
| `UNSEEN` | No DFS has classified the vertex. |
| `ACTIVE` | Its frame is on the current explicit DFS path. |
| `SAFE` | Every outgoing continuation has been proved safe. |
| `UNSAFE` | It can reach a directed cycle. |

Each frame stores a vertex and the index of its next unexamined neighbor. On an unseen neighbor, suspend the current frame and push the child. A safe neighbor needs no work. An active neighbor closes a cycle; an unsafe neighbor reaches an already-known cycle. In either bad case, every vertex on the current stack can follow the stack path to that evidence, so mark the whole stack unsafe. A frame becomes safe only when all of its neighbors have been discharged as safe.

```mermaid
stateDiagram-v2
    [*] --> UNSEEN
    UNSEEN --> ACTIVE: push frame
    ACTIVE --> SAFE: all neighbors SAFE
    ACTIVE --> UNSAFE: edge to ACTIVE or UNSAFE
    SAFE --> SAFE: memoized reuse
    UNSAFE --> UNSAFE: memoized reuse
```

### Detailed dry run

For Example 1, DFS starts at `0`. Stack order below is bottom → top.

| Step | Stack / inspected arc | Durable state change | Reason |
|---:|---|---|---|
| 1 | `[0]`, inspect `0→1` | `0,1 = ACTIVE` | First unseen child extends the current path. |
| 2 | `[0,1]`, inspect `1→2`; then `2→5` | `2,5 = ACTIVE` | Continue through unseen suffixes. |
| 3 | `[0,1,2,5]`, row `5` exhausted | `5 = SAFE`, pop `5` | A terminal vertex has no bad continuation. |
| 4 | `[0,1,2]`, row `2` exhausted | `2 = SAFE`, pop `2` | Its only neighbor is safe. |
| 5 | `[0,1]`, inspect `1→3`; then `3→0` | `3 = ACTIVE`; then `0,1,3 = UNSAFE` | `0` is active, so `0→1→3→0` is a cycle reachable from every stacked vertex. |
| 6 | outer start `4`, inspect `4→5` | `4 = SAFE` | Reuse the durable `SAFE` result for `5`. |
| 7 | outer start `6`, empty row | `6 = SAFE` | Terminal vertex. |

Scanning states by vertex ID yields `[2,4,5,6]`. Notice that `1→2` reaches safe work, but `1→3` reaches a cycle; “at least one safe route” is not enough.

### Java implementation / template

```java
import java.util.ArrayDeque;
import java.util.Deque;

public final class SafeStatesDfs {
    private static final byte UNSEEN = 0;
    private static final byte ACTIVE = 1;
    private static final byte SAFE = 2;
    private static final byte UNSAFE = 3;

    private static final class Frame {
        final int vertex;
        int nextNeighbor;

        Frame(int vertex) {
            this.vertex = vertex;
        }
    }

    public static int[] eventualSafeNodes(int[][] graph) {
        validate(graph);
        byte[] state = new byte[graph.length];
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < graph.length; start++) {
            if (state[start] != UNSEEN) continue;
            state[start] = ACTIVE;
            stack.push(new Frame(start));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                if (frame.nextNeighbor == graph[frame.vertex].length) {
                    state[frame.vertex] = SAFE;
                    stack.pop();
                    continue;
                }

                int neighbor = graph[frame.vertex][frame.nextNeighbor++];
                if (state[neighbor] == SAFE) continue;
                if (state[neighbor] == UNSEEN) {
                    state[neighbor] = ACTIVE;
                    stack.push(new Frame(neighbor));
                    continue;
                }

                // ACTIVE closes a cycle; UNSAFE reaches a previously proved cycle.
                while (!stack.isEmpty()) state[stack.pop().vertex] = UNSAFE;
            }
        }

        int count = 0;
        for (byte value : state) if (value == SAFE) count++;
        int[] answer = new int[count];
        int next = 0;
        for (int vertex = 0; vertex < state.length; vertex++) {
            if (state[vertex] == SAFE) answer[next++] = vertex;
        }
        return answer;
    }

    private static void validate(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("graph must be non-null");
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (graph[vertex] == null) {
                throw new IllegalArgumentException("adjacency rows must be non-null");
            }
            for (int neighbor : graph[vertex]) {
                if (neighbor < 0 || neighbor >= graph.length) {
                    throw new IllegalArgumentException("neighbor outside 0..V-1");
                }
            }
        }
    }
}
```

The complete executable companion is [`GraphEventualSafeDfsContracts.java`](../java/GraphEventualSafeDfsContracts.java).

### Key line to highlight

`while (!stack.isEmpty()) state[stack.pop().vertex] = UNSAFE;` is justified because consecutive frames are connected by directed tree arcs. The top frame has a bad outgoing continuation, and every suspended ancestor can follow the stack path to it. Marking only the current vertex would leave its ancestors incorrectly eligible for `SAFE`.

### Correctness argument

**Invariant.** The explicit stack is one directed path of active vertices. Every `SAFE` vertex has only safe outgoing neighbors, and every `UNSAFE` vertex can reach a directed cycle.

Pushing an unseen neighbor extends the stack by a real arc, so the active-path invariant is preserved. If an inspected neighbor is active, the stack path plus that arc contains a directed cycle. If it is unsafe, it already reaches a cycle. In both cases every stacked vertex reaches that evidence, so marking the stack unsafe is sound. If a frame exhausts its row, every neighbor was already safe; therefore every path from the frame's vertex terminates, so marking it safe is sound.

For completeness, suppose a vertex is unsafe. It can reach a cycle. When DFS follows the first not-yet-classified suffix toward that cycle, it eventually encounters either an active cycle vertex or a vertex already classified unsafe, so the source cannot be marked safe. Conversely, any vertex left safe has only safe successors recursively and therefore every path must terminate. The final ascending scan returns exactly all and only eventual safe vertices.

### Boundary conditions

- Terminal and isolated vertices are safe; a self-loop is unsafe.
- A vertex with one terminal route and one cyclic route is unsafe.
- Parallel arcs do not change classification, though both adjacency entries are validated and scanned.
- Disconnected components require the outer loop over every vertex.
- Cross-edges into a safe vertex reuse its memoized classification; edges into unsafe work propagate unsafety.
- Validate the complete representation before traversal so malformed input cannot yield a partial result.
- The method is read-only and repeatable.
- Recursive DFS can overflow on a deep chain; explicit frames retain enter/resume/exit behavior on heap storage.

### Complexity — derive it instead of memorizing it

Validation reads every row and adjacency entry once. Each vertex is pushed at most once and receives one durable classification. Each inspected edge advances one frame index once; unsafe propagation pops each active frame once.

- **Time:** `O(V+E)`.
- **Auxiliary traversal space:** `O(V)` for states, frames and the returned membership scan.
- **Input mutation:** none.
- **Output:** up to `O(V)` vertex IDs, in ascending order.

### Memoization / repeated-work note

`SAFE` and `UNSAFE` are memoized answers to “do all paths from this vertex terminate?” An edge into either state resolves immediately. `ACTIVE` is deliberately temporary and means “this answer is currently being computed,” not “unsafe” by itself; it becomes cycle evidence only when reached by an arc from the current path.

> **MEMORY TRICK —** SAFE = ALL CHILDREN SAFE; ONE CYCLE-REACHING CHILD MAKES THE SOURCE UNSAFE.

### Validation strategy and source comparison

The companion runs 20 deterministic groups covering the empty extension, terminal singleton, self-loop, both official samples, DAGs, cycles with exits, mixed safe/unsafe branches, disconnected graphs, parallel arcs, cross-edges, validation failures, a 50,000-vertex safe path and a long reachable cycle. It then runs 20,000 seeded directed-multigraph trials. Every trial checks reverse-Kahn parity, transitive-closure reachability-to-cycle parity, input nonmutation and vertex-relabeling invariance: 80,000 randomized checks.

The three earlier Markdown editions and parsed DOCX contain useful reverse-topological elimination code and the “every path” boundary, but they teach the Kahn variant and provide only two shallow cases. This G-20 card is explicitly the DFS lesson, so that code is retained as an independent oracle rather than copied as the main implementation. The selected source confirms the official sample and `O(V+E)` target but supplies only two examples and a generic trace; this card adds the four-state proof, explicit frames and adversarial checks.

### Current primary references

- [Take U Forward — Find Eventual Safe States: DFS (G-20)](https://takeuforward.org/data-structure/find-eventual-safe-states-dfs-g-20) — official DFS lesson and cycle-reachability classification.
- [Take U Forward practice — Find eventual safe states](https://takeuforward.org/practice/dsa/find-eventual-safe-states) — exact directed-adjacency, self-loop and ascending-output contract.
- [LeetCode 802 — Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/) — canonical examples and universal-path definition.
- [Princeton Algorithms 4/e — `DirectedCycle`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/DirectedCycle.html) — DFS cycle detection and linear time/space bounds.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) — LIFO deque operations and preference over legacy `Stack`.

### Interview follow-ups and variations

1. Implement reverse Kahn elimination: start from outdegree-zero vertices in the reversed graph; removed vertices are exactly the safe set.
2. Return unsafe vertices instead, or return one reachable cycle witness using parent links around the first active back edge.
3. Count safe vertices without materializing the result, or preserve arbitrary labels by mapping indices back after classification.
4. Course Schedule asks whether *any* directed cycle exists; this problem asks which starts can reach one.
5. For repeated immutable queries, preprocess the four-state classification once. Dynamic edge updates require invalidating affected predecessors or recomputing.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-21-topological-sort-dfs"></a>
## G-21. Topological Sort — DFS

[← G-20](#g-20-eventual-safe-states-dfs) · [Index](#navigation-and-index) · [G-22 →](#g-22-topological-sort-kahn-bfs)

### Detailed question understanding

Given a directed graph with vertices `0..V-1`, return any permutation of all vertices in which every arc `u → v` places `u` before `v`. Such an order exists exactly when the graph is a DAG. This card validates the graph while performing DFS and returns an empty array when a directed cycle makes the request impossible.

**Contract used by this guide**

- `graph` and every adjacency row must be non-null; every destination must lie in `0..V-1`.
- Self-loops and longer directed cycles are rejected. Parallel arcs are allowed and do not alter the precedence relation.
- Isolated vertices and disconnected DAG components must all appear exactly once.
- Multiple answers can be correct. This implementation is deterministic for a fixed row and neighbor order, but callers must validate precedence rather than compare with one “golden” permutation.
- Input adjacency arrays are read-only. The repository extension permits `V = 0`; its valid order is empty.

### Four requirement-clarifying examples

| # | Directed adjacency | One valid result | Why it matters |
|---:|---|---|---|
| 1 | `[[],[],[3],[1],[0,1],[0,2]]` | `[5,4,2,3,1,0]` | The official six-vertex DAG has several valid orders; every listed arc points left-to-right in this result. |
| 2 | `[[1,2],[],[]]` | `[0,2,1]` | Siblings `1` and `2` have no mutual constraint, so `[0,1,2]` is equally valid. |
| 3 | `[[1],[],[3],[]]` | `[2,3,0,1]` | Disconnected components still require one global permutation containing every vertex. |
| 4 | `[[1],[2],[0]]` | `[]` | A directed cycle has no first vertex whose predecessor constraints are all satisfied. |

### Pattern recognition

**Primary pattern:** reverse DFS postorder with active-path cycle detection.

> **KEY INTUITION —** Append a vertex only after every outgoing dependent has finished. Reversing those finish events puts each prerequisite before its dependents.

### Brute-force / straightforward baseline

Enumerate all `V!` vertex permutations and scan every edge until one places each source before its destination. This is a direct definition checker and a useful tiny-graph oracle, but it ignores graph structure and becomes infeasible almost immediately.

A less extreme repeated-scan method repeatedly searches for a vertex whose prerequisites are already placed. Without maintaining indegrees it can rescan the full graph many times. DFS removes that repeated work by recording a vertex exactly at its completion moment.

### Optimized reasoning

Use explicit resumable frames and three states:

| State | Meaning |
|---|---|
| `UNSEEN` | No DFS has entered the vertex. |
| `ACTIVE` | Its frame is on the current directed DFS path. |
| `FINISHED` | Every outgoing arc has been examined and the vertex has been written into reverse-postorder storage. |

When a frame exhausts its adjacency row, write that vertex from the end of the result array toward the front. This performs the postorder reversal without a second pass. An edge to an active vertex closes a directed cycle, so reject immediately. An edge to a finished vertex needs no traversal because its suffix and result position are already final.

```mermaid
graph LR
    n5((5)) --> n0((0))
    n5 --> n2((2))
    n4((4)) --> n0
    n4 --> n1((1))
    n2 --> n3((3))
    n3 --> n1
```

For this graph, vertices finish in the sequence `0,1,3,2,4,5`; reversing it gives `[5,4,2,3,1,0]`.

### Detailed dry run

The outer loop scans starts `0..5`; the result write index begins at `5`.

| Step | DFS event | Write action | Partial result slots |
|---:|---|---|---|
| 1 | start `0`; row empty | finish `0`, write slot `5` | `[_,_,_,_,_,0]` |
| 2 | start `1`; row empty | finish `1`, write slot `4` | `[_,_,_,_,1,0]` |
| 3 | start `2`; follow `2→3`; `3→1` reaches `FINISHED` | finish `3`, then `2` | `[_,_,2,3,1,0]` |
| 4 | start `4`; both `4→0` and `4→1` reach `FINISHED` | finish `4`, write slot `1` | `[_,4,2,3,1,0]` |
| 5 | start `5`; both neighbors are finished | finish `5`, write slot `0` | `[5,4,2,3,1,0]` |

Checking positions confirms `5<0`, `5<2`, `4<0`, `4<1`, `2<3` and `3<1`. If an inspected arc reached `ACTIVE` instead, the method would return `[]` before exposing a partial order.

### Java implementation / template

```java
import java.util.ArrayDeque;
import java.util.Deque;

public final class TopologicalDfs {
    private static final byte UNSEEN = 0;
    private static final byte ACTIVE = 1;
    private static final byte FINISHED = 2;

    private static final class Frame {
        final int vertex;
        int nextNeighbor;

        Frame(int vertex) {
            this.vertex = vertex;
        }
    }

    public static int[] orderOrEmpty(int[][] graph) {
        validate(graph);
        byte[] state = new byte[graph.length];
        int[] order = new int[graph.length];
        int write = graph.length - 1;
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < graph.length; start++) {
            if (state[start] != UNSEEN) continue;
            state[start] = ACTIVE;
            stack.push(new Frame(start));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                if (frame.nextNeighbor == graph[frame.vertex].length) {
                    state[frame.vertex] = FINISHED;
                    order[write--] = frame.vertex;
                    stack.pop();
                    continue;
                }

                int neighbor = graph[frame.vertex][frame.nextNeighbor++];
                if (state[neighbor] == ACTIVE) return new int[0];
                if (state[neighbor] == UNSEEN) {
                    state[neighbor] = ACTIVE;
                    stack.push(new Frame(neighbor));
                }
            }
        }
        return order;
    }

    private static void validate(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("graph must be non-null");
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (graph[vertex] == null) {
                throw new IllegalArgumentException("adjacency rows must be non-null");
            }
            for (int neighbor : graph[vertex]) {
                if (neighbor < 0 || neighbor >= graph.length) {
                    throw new IllegalArgumentException("neighbor outside 0..V-1");
                }
            }
        }
    }
}
```

The complete executable companion is [`GraphTopologicalDfsContracts.java`](../java/GraphTopologicalDfsContracts.java).

### Key line to highlight

`order[write--] = frame.vertex` must execute only when the frame is exhausted. Writing on entry would produce DFS preorder, which does not guarantee that a prerequisite precedes every descendant reached through a different branch. Writing on exit and filling backward is exactly reverse postorder.

### Correctness argument

**Invariant.** The explicit stack is one active directed DFS path. Every finished vertex has had all outgoing arcs examined and occupies one final reverse-postorder slot. No vertex is written more than once.

Consider any arc `u → v` in a DAG. If `v` is unseen when the arc is examined, DFS finishes `v` before it can finish `u`. If `v` is already finished, it was also written before `u` in postorder. The remaining state, active, would mean the stack already contains a path `v ⇝ u`; adding `u → v` forms a cycle and is correctly rejected. Therefore every DAG arc finishes its destination before its source, so reversing finish order places `u` before `v`.

Conversely, every directed cycle eventually exposes an arc to an active ancestor while its vertices are simultaneously on the stack, so the method cannot return an order for a cyclic graph. The outer loop starts every disconnected component, and each vertex transitions once from unseen to active to finished; therefore a returned array contains every vertex exactly once and satisfies every precedence constraint.

### Boundary conditions

- A singleton with no self-loop yields `[0]`; a self-loop is rejected.
- Isolated vertices are valid and may appear anywhere relative to unrelated components.
- Parallel arcs impose the same relation repeatedly and do not invalidate a DAG.
- Multiple valid orders are normal; verify uniqueness, coverage and every edge, not array equality alone.
- A disconnected cyclic component invalidates the whole graph even if other components are DAGs.
- Validate all endpoints before DFS so malformed input cannot return a partial order.
- The method is read-only and repeatable.
- Recursive DFS can overflow on a long dependency chain; explicit frames preserve enter/resume/exit semantics on heap storage.

### Complexity — derive it instead of memorizing it

Validation reads each vertex row and adjacency entry once. Each vertex receives one frame and one output write; each edge advances one frame index once.

- **Time:** `O(V+E)`.
- **Auxiliary traversal space:** `O(V)` for state, explicit frames and the returned order.
- **Input mutation:** none.
- **Output:** exactly `V` integers for a DAG; empty on a cycle.

### Memoization / repeated-work note

`FINISHED` memoizes that a vertex's entire suffix has already been traversed and positioned. A later edge into it can skip that suffix. `ACTIVE` is temporary cycle evidence; collapsing active and finished into a single “visited” bit would miss back edges and could emit an order for a cyclic graph.

> **MEMORY TRICK —** FINISH DEPENDENTS FIRST; READ FINISHES BACKWARD.

### Validation strategy and source comparison

The companion runs 20 deterministic groups covering the empty extension, singleton, self-loop, simple and reverse arcs, a diamond DAG, the official six-vertex graph, isolated vertices, directed and disconnected cycles, parallel arcs, cross-edges, independent chains, validation failures, nonmutation, repeatability, a 50,000-vertex path and a long back edge. It then runs 20,000 seeded directed-multigraph trials. Every trial checks reverse-Kahn cycle parity plus order validity, transitive-closure self-reachability, input nonmutation and vertex-relabeling invariance: 80,000 randomized checks.

All three earlier Markdown editions and the parsed DOCX teach the Kahn BFS variant, including its useful multiple-order contract, edge-direction warning and cycle boundary. Those facts are retained, and Kahn is used as an independent oracle, but the older implementation is not copied into this explicitly DFS-focused card. The selected G-21 source confirms reverse finish order and linear bounds but supplies only two examples and a generic trace; this card adds cycle-safe explicit frames, a proof and adversarial validation.

### Current primary references

- [Take U Forward — Topological Sort Using DFS](https://takeuforward.org/data-structure/topological-sort-using-dfs) — official DFS lesson and finish-time ordering.
- [Take U Forward practice — Topological sort](https://takeuforward.org/strivers-a2z-dsa-sheet/practice/topological-sort-or-kahns-algorithm) — directed-DAG contract, multiple valid answers and current constraints.
- [Princeton Algorithms 4/e — `Topological`](https://algs4.cs.princeton.edu/code/edu/princeton/cs/algs4/Topological.java.html) — cycle validation, DFS reverse postorder and `Θ(V+E)` time / `Θ(V)` auxiliary bounds.
- [Princeton Algorithms 4/e — Directed Graphs](https://algs4.cs.princeton.edu/42digraph/) — DAG iff topological order exists and reverse-postorder proposition.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) — LIFO deque operations and preference over legacy `Stack`.

### Interview follow-ups and variations

1. Implement Kahn's algorithm instead; indegree-zero removal yields a different valid order and detects a cycle when fewer than `V` vertices are processed.
2. Return the lexicographically smallest order by using Kahn with a min-heap; ordinary DFS does not promise that tie rule.
3. Decide whether the order is unique by checking whether Kahn ever has more than one available zero-indegree vertex.
4. Use the order for single-source shortest paths in a weighted DAG, relaxing outgoing edges only after all predecessors are final.
5. Course Schedule II converts prerequisite pairs to prerequisite→course arcs and returns any topological order or empty on a cycle.
6. Dynamic edge updates require incremental topological-order maintenance or a fresh `O(V+E)` recomputation.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-22-topological-sort-kahn-bfs"></a>
## G-22. Topological Sort — Kahn BFS

[← G-21](#g-21-topological-sort-dfs) · [Index](#navigation-and-index) · [G-23 →](#g-23-directed-cycle-via-kahn)

### Detailed question understanding

Given a directed graph with vertices `0..V-1`, return any permutation containing every vertex exactly once such that each arc `u → v` places `u` before `v`. Kahn's algorithm constructs that order from the front by repeatedly removing vertices with no unresolved incoming arcs. If a directed cycle prevents full processing, return an empty array. The reusable diagnostic form in this card also exposes the safe FIFO removal prefix and the vertices still blocked when the queue empties.

**Contract used by this guide**

- `graph` and every adjacency row must be non-null; every destination must lie in `0..V-1`.
- Each row lists outgoing arcs. Indegree therefore counts unmet prerequisites of the destination.
- Self-loops and longer directed cycles are rejected. Parallel arcs are allowed: count and later decrement every stored occurrence consistently.
- Isolated vertices and disconnected DAG components must all appear exactly once.
- Multiple answers can be correct. This FIFO implementation is deterministic for a fixed vertex-label and neighbor order, but validation must check precedence rather than one golden permutation.
- Input adjacency arrays are read-only. The repository extension permits `V = 0`; its valid order is empty.
- `analyze` returns two disjoint arrays that partition `0..V-1`: `partialOrder` in FIFO removal order and `residualBlocked` in ascending label order. The residual is **cycle-affected**, not necessarily the exact set of vertices lying on cycles.

### Four requirement-clarifying examples

| # | Directed adjacency | `partialOrder`; `residualBlocked` | Public order | Why it matters |
|---:|---|---|---|---|
| 1 | `[[],[],[3],[1],[0,1],[0,2]]` | `[4,5,0,2,3,1]`; `[]` | `[4,5,0,2,3,1]` | Two initial zero-indegree vertices expose the queue tie rule; the result respects all six arcs. |
| 2 | `[[1,2],[],[]]` | `[0,1,2]`; `[]` | `[0,1,2]` | Removing `0` unlocks two siblings; their relative order is unconstrained. |
| 3 | `[[1],[2],[1,3],[]]` | `[0]`; `[1,2,3]` | `[]` | `1↔2` is a cycle, while `3` is only downstream and blocked; residual does not mean “on a cycle.” |
| 4 | `[[1],[],[3],[2,4],[]]` | `[0,1]`; `[2,3,4]` | `[]` | One component finishes, but the `2↔3` cycle blocks its tail `4`, invalidating the global order. |

### Pattern recognition

**Primary pattern:** indegree-driven dependency elimination / multi-source BFS.

> **KEY INTUITION —** Indegree zero means “nothing unresolved must come before me,” so that vertex is safe to commit next.

### Brute-force / straightforward baseline

Enumerate all `V!` permutations and scan every arc until one satisfies all precedence constraints. It directly mirrors the definition and is useful as a tiny oracle, but factorial growth makes it unusable.

A closer baseline repeatedly scans every unplaced vertex and its incoming prerequisites to discover what is ready. It makes the correct greedy choice but recomputes the same unresolved counts. Kahn's algorithm materializes those counts once and updates only the destinations of the vertex just removed.

### Optimized reasoning

Build `indegree[v]` by scanning every outgoing adjacency entry `u → v`. Seed a FIFO queue with all vertices whose count is zero, scanning labels from `0` upward. Then repeat:

1. remove one ready vertex and append it to the result;
2. conceptually delete every outgoing arc from that vertex by decrementing its destination's indegree;
3. enqueue a destination exactly when its count transitions from one to zero.

When the queue empties, copy the written prefix. Every unprocessed vertex then has positive residual indegree; scan labels once to collect that residual set deterministically. The same analysis supports three projections without rerunning Kahn: full order or empty, cycle existence, and cycle-affected diagnostics.

The invariant is precise: for every unprocessed vertex, `indegree` equals the number of incoming **edge occurrences** whose sources are also unprocessed; the queue contains exactly the discovered unprocessed vertices with count zero. A parallel pair `u → v` contributes two initially and is decremented twice when `u` is removed—no special deduplication is needed.

```mermaid
graph LR
    n5((5)) --> n0((0))
    n5 --> n2((2))
    n4((4)) --> n0
    n4 --> n1((1))
    n2 --> n3((3))
    n3 --> n1
```

The initial indegrees are `[2,2,1,1,0,0]`, so the FIFO frontier starts `[4,5]`.

### Detailed dry run

For Example 1, `indegree = [2,2,1,1,0,0]` and `ready = [4,5]` initially.

| Step | Removed | Indegree changes | Queue after updates | Order |
|---:|---:|---|---|---|
| 1 | `4` | `in[0]: 2→1`, `in[1]: 2→1` | `[5]` | `[4]` |
| 2 | `5` | `in[0]: 1→0`, `in[2]: 1→0` | `[0,2]` | `[4,5]` |
| 3 | `0` | none | `[2]` | `[4,5,0]` |
| 4 | `2` | `in[3]: 1→0` | `[3]` | `[4,5,0,2]` |
| 5 | `3` | `in[1]: 1→0` | `[1]` | `[4,5,0,2,3]` |
| 6 | `1` | none | `[]` | `[4,5,0,2,3,1]` |

All six vertices were removed, so the graph is acyclic: `partialOrder` is the full array and `residualBlocked` is empty. If the queue emptied with fewer than six results, the public order projection would return `[]` rather than a misleading partial order, while the diagnostic result would retain both the valid removal prefix and the ascending residual labels.

### Java implementation / template

```java
import java.util.*;

public final class TopologicalKahn {
    public record Analysis(int[] partialOrder, int[] residualBlocked) {
        public Analysis {
            partialOrder = Arrays.copyOf(partialOrder, partialOrder.length);
            residualBlocked = Arrays.copyOf(residualBlocked, residualBlocked.length);
        }
        @Override public int[] partialOrder() {
            return Arrays.copyOf(partialOrder, partialOrder.length);
        }
        @Override public int[] residualBlocked() {
            return Arrays.copyOf(residualBlocked, residualBlocked.length);
        }
        public boolean hasCycle() { return residualBlocked.length != 0; }
        public int[] orderOrEmpty() {
            return hasCycle() ? new int[0] : partialOrder();
        }
    }

    public static Analysis analyze(int[][] graph) {
        validate(graph);
        int[] indegree = new int[graph.length];
        for (int[] row : graph) {
            for (int neighbor : row) indegree[neighbor]++;
        }

        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] == 0) ready.addLast(vertex);
        }

        int[] prefix = new int[graph.length];
        int written = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.removeFirst();
            prefix[written++] = vertex;
            for (int neighbor : graph[vertex]) {
                if (--indegree[neighbor] == 0) ready.addLast(neighbor);
            }
        }

        int[] residual = new int[graph.length - written];
        int at = 0;
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (indegree[vertex] > 0) residual[at++] = vertex;
        }
        return new Analysis(Arrays.copyOf(prefix, written), residual);
    }

    public static int[] orderOrEmpty(int[][] graph) {
        return analyze(graph).orderOrEmpty();
    }

    private static void validate(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("graph must be non-null");
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (graph[vertex] == null) {
                throw new IllegalArgumentException("adjacency rows must be non-null");
            }
            for (int neighbor : graph[vertex]) {
                if (neighbor < 0 || neighbor >= graph.length) {
                    throw new IllegalArgumentException("neighbor outside 0..V-1");
                }
            }
        }
    }
}
```

The complete executable companion is [`GraphTopologicalKahnContracts.java`](../java/GraphTopologicalKahnContracts.java).

### Key line to highlight

`if (--indegree[neighbor] == 0) ready.addLast(neighbor);` both removes the processed edge occurrence and schedules the destination only on the exact transition to readiness. Testing before decrementing delays the vertex; using `<= 0` can enqueue it repeatedly after inconsistent updates. After queue exhaustion, `indegree[vertex] > 0` identifies the residual blocked set—not proven cycle membership.

### Correctness argument

**Invariant.** Before each queue removal, every unprocessed vertex's stored indegree is exactly the number of incoming edge occurrences from unprocessed sources, and every queued vertex has stored indegree zero.

The initial full edge scan establishes the counts, and seeding adds exactly the initially ready vertices. When vertex `u` is removed, placing it next is safe because no unprocessed vertex has an arc into `u`. Decrementing each stored `u → v` occurrence removes exactly the incoming constraints that just became satisfied. A destination is enqueued when its last such constraint disappears, preserving the invariant.

Therefore, whenever an arc `u → v` exists, `v` cannot reach indegree zero until `u` has been removed, so every returned arc points forward in the result. No vertex is enqueued twice because its count has only one transition to zero; thus processing all `V` vertices returns a permutation satisfying every arc.

Finally, every nonempty finite DAG has an indegree-zero vertex. If the queue becomes empty while vertices remain, the remaining induced graph cannot be a DAG and therefore contains a directed cycle. Conversely, a directed cycle's vertices cannot all lose their predecessor edges, so fewer than `V` vertices are processed. The removed and residual arrays are disjoint and together contain all vertices because each vertex is either dequeued once or remains with positive residual indegree. Returning empty exactly captures the impossible full-order case; retaining the partition explains where progress stopped without falsely claiming that every residual vertex lies on a cycle.

### Boundary conditions

- A singleton with no self-loop yields `[0]`; a self-loop is rejected.
- An edgeless graph seeds every vertex; this FIFO implementation returns label order.
- Disconnected components and isolated vertices all belong in the global result.
- Multiple valid answers are normal; check uniqueness, coverage and every arc rather than array equality.
- Parallel arcs are safe only when represented consistently: increment and decrement once per stored occurrence.
- A cycle in any disconnected component invalidates the whole order.
- A vertex downstream of a cycle remains in `residualBlocked` even if it belongs to no cycle; use SCCs or residual DFS when exact cycle membership or a witness is required.
- Validate all endpoints before building indegree so malformed input cannot expose a partial result.
- The input is not mutated; only the private indegree array changes.
- The record copies arrays on construction and access so callers cannot corrupt cached analysis state.
- `int` indegree is sufficient for Java arrays because the number of stored entries cannot exceed `Integer.MAX_VALUE`.

### Complexity — derive it instead of memorizing it

The first pass scans all `E` adjacency entries. Each vertex is enqueued and removed at most once; processing it scans its outgoing entries once.

- **Time:** `O(V+E)`.
- **Auxiliary working space:** `O(V)` for indegree and the queue; the diagnostic prefix plus residual partition stores exactly `V` integers.
- **Input mutation:** none.
- **Output:** `orderOrEmpty` returns exactly `V` integers for a DAG and empty on a cycle; `analyze` always returns a `V`-vertex partition.

### Memoization / repeated-work note

The indegree array is cached unresolved-work state. Without it, every round would rescan prerequisites to rediscover readiness. Counts only decrease, and the `1 → 0` transition is final for a valid representation.

> **MEMORY TRICK —** ZERO IN, SEND OUT; IF SOME STAY, A CYCLE'S IN THE WAY.

### Validation strategy and source comparison

The companion runs 24 deterministic groups covering the empty extension, singleton, self-loop, simple and reverse arcs, a diamond, the official six-vertex graph, isolated vertices, directed and disconnected cycles, consistently counted parallel arcs, cross-edges, independent chains, validation failures, nonmutation, repeatability, defensive result ownership, exact residual partitions, a 50,000-vertex path and a long back edge. It then runs 20,000 seeded directed-multigraph trials. Every trial checks three-state DFS cycle parity plus order validity, transitive-closure self-reachability, exact residual agreement with an independent repeated-rescan oracle, partition integrity, input nonmutation and vertex-relabeling validity: 120,000 randomized checks.

The selected confirmed source section, “Directed cycle and Kahn topological sort,” supplies the three-state DFS contrast, compact queue code and the comment `size < V means a directed cycle`. Three earlier Markdown editions and the parsed DOCX share the same core observation. Their correct material is retained rather than copied into a duplicate guide. This pass turns that comment into a reusable one-pass diagnostic contract, preserves the valid prefix, separates cycle-affected residual vertices from actual cycle membership, and adds exact ownership and independent residual-oracle validation. The card also retains its correction that parallel arcs are safe when counting and removal both operate per occurrence.

### Current primary references

- [A. B. Kahn, “Topological sorting of large networks,” CACM 5(11), 1962](https://doi.org/10.1145/368996.369025) — the original general topological-ordering method.
- [Take U Forward practice — Topological sort or Kahn's algorithm](https://takeuforward.org/strivers-a2z-dsa-sheet/practice/topological-sort-or-kahns-algorithm) — current lesson contract and multiple-valid-order discussion.
- [Take U Forward — Detect a Cycle in a Directed Graph](https://takeuforward.org/blogs/data-structure-and-algorithm/graphs/detect-a-cycle-in-a-directed-graph) — current Kahn cycle-detection explanation and processed-count criterion.
- [Princeton Algorithms 4/e — Directed Graphs](https://algs4.cs.princeton.edu/42digraph/) — topological-order iff DAG proposition and directed-cycle context.
- [LeetCode — Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) — prerequisite-order application and empty-on-impossible contract.
- [Oracle Java 21 — `Queue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Queue.html) — FIFO collection contract.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque used as the queue implementation.

### Interview follow-ups and variations

1. Use a min-heap instead of FIFO to return the lexicographically smallest valid order, increasing time to `O((V+E) log V)` in the worst case.
2. Determine uniqueness: the order is unique exactly when the ready frontier has size one at every removal.
3. Return only cycle feasibility via `analysis.hasCycle()`; G-23 specializes this observation.
4. Convert Course Schedule pairs carefully: `[course, prerequisite]` becomes `prerequisite → course` before running Kahn.
5. Compare with DFS reverse postorder: both are linear, but Kahn exposes ready prerequisites while DFS exposes finish times.
6. Dynamic edge insertion/deletion requires updating affected indegrees and possibly repairing the order; a stale one-shot queue cannot simply be reused.
7. Return exact cycle members or a concrete witness by running SCC or DFS on the residual induced subgraph; the residual array alone is intentionally broader.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-23-directed-cycle-via-kahn"></a>
## G-23. Directed Cycle via Kahn

[← G-22](#g-22-topological-sort-kahn-bfs) · [Index](#navigation-and-index) · [G-24 →](#g-24-course-schedule-i-and-ii)

### Detailed question understanding

Given a directed graph whose vertices are `0..V-1`, return whether **any** component contains a directed cycle. This card accepts an adjacency-array multigraph: each stored neighbor is one directed arc occurrence. Parallel arcs are legal, a self-loop is a cycle, and the input is validated but never mutated.

| Requirement | Contract used here |
|---|---|
| input | non-null `int[][]`; every row is non-null; every endpoint is in `0..V-1` |
| graph | directed and possibly disconnected; parallel arcs and self-loops are allowed |
| output | `true` iff at least one directed cycle exists |
| empty graph | acyclic, so return `false` |
| ownership | adjacency rows remain unchanged |
| decisive state | number of vertices removed by Kahn's zero-indegree process |

The result asks only for existence—not a topological order and not the vertices that form a cycle. A vertex left unprocessed may merely depend on a cycle, so the residual set is a cycle-affected region, not automatically a cycle witness.

### Four requirement-clarifying examples

| # | Adjacency array | Result | Contract exposed |
|---:|---|---|---|
| 1 | `[[], [], [3], [1], [0,1], [0,2]]` | `false`; all 6 vertices process | a DAG can have several valid zero-indegree choices |
| 2 | `[[1], [2], [0]]` | `true`; initial ready queue is empty | every vertex of a directed triangle has positive indegree |
| 3 | `[[1], [], [3], [2], [2]]` | `true`; only `0,4,1` process | a disconnected/partly processable graph still contains a cycle |
| 4 | `[[1,1], []]` | `false`; indegree of `1` falls `2→1→0` | parallel arcs are safe when counted and removed per occurrence |

### Pattern recognition

**Primary pattern:** Kahn's zero-indegree elimination plus processed-count complement.

> **KEY INTUITION —** A finite directed graph is acyclic exactly when repeatedly removing zero-indegree vertices can remove all vertices.

Choose this pattern when dependencies are naturally directed and the question asks feasibility or cycle existence. Choose three-state DFS instead when an explicit back-edge witness or recursion-stack reasoning is more natural.

### Brute-force / straightforward baseline

Repeatedly scan all unremoved vertices, recompute each current indegree by scanning every surviving arc, and remove one zero-indegree vertex. If a full scan finds none while vertices remain, report a cycle. This mirrors the theorem but can rescan `Θ(V+E)` data for each of `V` removals: `O(V(V+E))` time.

Kahn's algorithm stores the exact recomputed fact—current indegree—and updates it only along arcs leaving the vertex just removed.

### Optimized reasoning

1. Count indegree once for every stored arc occurrence.
2. Enqueue every vertex whose indegree is zero.
3. Remove one ready vertex, increment `processed`, and conceptually delete all its outgoing arcs.
4. Decrement each neighbor once per deleted arc; enqueue it exactly when its indegree becomes zero.
5. When the queue empties, return `processed != V`.

**Residual-indegree invariant:** after `processed` removals, `indegree[v]` equals the number of incoming arc occurrences to unprocessed vertex `v` whose tail is also unprocessed. The queue contains precisely the currently known unprocessed vertices with residual indegree zero.

```mermaid
graph TD
    z0((0)) --> z1((1))
    z4((4)) --> z2((2))
    z2 --> z3((3))
    z3 --> z2
```

Vertices `0` and `4` begin ready. Removing them eventually releases `1`, but `2` and `3` retain one incoming arc from each other. Queue exhaustion after three removals proves that the graph is cyclic.

### Detailed dry run

Trace Example 3, `[[1], [], [3], [2], [2]]`. Initial indegrees are `[0,1,2,1,0]` and ready vertices are queued in label order.

| Step | Removed | Arc update | Indegrees after update | Ready queue | Processed |
|---:|---:|---|---|---|---:|
| seed | — | count all five arc occurrences | `[0,1,2,1,0]` | `[0,4]` | 0 |
| 1 | `0` | `0→1`: `1→0`, so enqueue `1` | `[0,0,2,1,0]` | `[4,1]` | 1 |
| 2 | `4` | `4→2`: `2→1` | `[0,0,1,1,0]` | `[1]` | 2 |
| 3 | `1` | no outgoing arcs | unchanged | `[]` | 3 |
| stop | — | queue empty, but `3 != 5` | residual `2↔3` | `[]` | 3 |

The algorithm returns `true`. Notice that processing order does not affect the boolean: any ready choice deletes only arcs from an actually zero-indegree vertex, preserving the same theorem.

### Java implementation / template

```java
static boolean hasDirectedCycle(int[][] graph) {
    validate(graph);
    int[] indegree = new int[graph.length];
    for (int[] row : graph) {
        for (int neighbor : row) indegree[neighbor]++;
    }

    Deque<Integer> ready = new ArrayDeque<>();
    for (int vertex = 0; vertex < graph.length; vertex++) {
        if (indegree[vertex] == 0) ready.addLast(vertex);
    }

    int processed = 0;
    while (!ready.isEmpty()) {
        int vertex = ready.removeFirst();
        processed++;
        for (int neighbor : graph[vertex]) {
            if (--indegree[neighbor] == 0) ready.addLast(neighbor);
        }
    }
    return processed != graph.length;
}

private static void validate(int[][] graph) {
    if (graph == null) throw new IllegalArgumentException("graph must be non-null");
    for (int vertex = 0; vertex < graph.length; vertex++) {
        if (graph[vertex] == null) {
            throw new IllegalArgumentException("adjacency rows must be non-null");
        }
        for (int neighbor : graph[vertex]) {
            if (neighbor < 0 || neighbor >= graph.length) {
                throw new IllegalArgumentException("neighbor outside 0..V-1");
            }
        }
    }
}
```

The executable companion supplies the imports, independent oracles, long-path safety checks and seeded randomized validation: [`GraphDirectedCycleKahnContracts.java`](../java/GraphDirectedCycleKahnContracts.java).

### Key line to highlight

```java
return processed != graph.length;
```

Every DAG admits at least one zero-indegree vertex, so a DAG residual cannot strand the queue. Conversely, if vertices remain but none has residual indegree zero, following incoming residual arcs forever must repeat a vertex in this finite graph, producing a directed cycle.

### Correctness checklist

1. **Initialization:** counting every stored arc makes each indegree equal its full incoming-occurrence count; all and only zero-indegree vertices are seeded.
2. **Preservation:** removing `u` deletes exactly its outgoing occurrences, so decrementing their heads once maintains residual indegrees. A head is enqueued at the unique transition to zero.
3. **Progress:** every queued vertex is removed once; no indegree can transition to zero twice, so the loop terminates after at most `V` removals.
4. **All processed implies acyclic:** removal order places each arc tail before its head, giving a topological order; a graph with a directed cycle cannot have one.
5. **Residual implies a cycle:** if the queue empties early, every residual vertex has a residual predecessor. Repeated predecessor selection in a finite set repeats a vertex and therefore closes a directed cycle.

### Boundary conditions

- empty graph and isolated vertices: all process, so return `false`;
- singleton with no arc: acyclic; singleton with `0→0`: cyclic;
- disconnected graph: seed zero-indegree vertices in every component, not only from vertex `0`;
- parallel arcs: count and decrement every occurrence consistently;
- self-loops: contribute one indegree that can never be removed from outside;
- a DAG feeding a cycle and a cycle feeding a tail: both are cyclic, but leftover vertices need not all lie on cycles;
- malformed adjacency: reject null graph/rows and out-of-range endpoints before counting;
- input ownership: mutate the private indegree array, never adjacency rows;
- very deep graph: this iterative method avoids recursion-depth risk.

### Complexity — derive it instead of memorizing it

Validation and indegree construction each scan `V` rows and `E` arc occurrences. Each vertex is enqueued/dequeued at most once, and outgoing arcs are scanned only when their tail is removed.

- **Time:** `Θ(V+E)`; even a no-cycle answer must inspect the supplied representation.
- **Auxiliary space:** `O(V)` for indegrees and the queue.
- **Input storage:** `Θ(V+E)`, excluded from auxiliary space.
- **Parallel arcs:** already included in `E` because occurrences, not distinct endpoint pairs, are counted.

### Memoization / repeated-work note

The indegree array is the minimal cached state that replaces repeated full-graph rescans; ordinary recursive memoization adds no value. For repeated queries on an unchanged graph, cache the boolean or strongly connected components. If arcs change, cached indegrees and the answer become stale; dynamic cycle detection needs a more specialized maintenance strategy.

> **MEMORY TRICK —** PROCESSED LESS THAN `V` MEANS A DIRECTED CYCLE SURVIVED.

### Validation strategy

The companion checks 20 deterministic contract groups, including empty/singleton graphs, self-loops, parallel arcs, disconnected cycles, a 50,000-vertex path and a long back edge. It also generates 20,000 seeded directed multigraphs. Every trial cross-checks Kahn's result against (1) an independent three-state DFS oracle and (2) transitive-closure self-reachability, verifies nonmutation, and checks vertex-relabeling invariance: 80,000 randomized oracle/preservation/metamorphic checks.

The selected source contributes the core Kahn processed-count observation. Older editions embed the same observation inside their topological-sort or Course Schedule material rather than a stronger standalone card; their concise invariant was retained, while this version adds explicit multigraph semantics, a residual proof, reusable validation, adversarial traces and independent executable checks instead of duplicating a guide.

### Current primary references

- [A. B. Kahn, “Topological sorting of large networks,” CACM 5(11), 1962](https://doi.org/10.1145/368996.369025) — original zero-indegree elimination method.
- [Take U Forward practice — Detect a cycle in a directed graph using BFS](https://takeuforward.org/practice/dsa/detect-a-cycle-in-a-directed-graph-using-bfs) — current directed-cycle/Kahn problem contract.
- [LeetCode 207 — Course Schedule](https://leetcode.com/problems/course-schedule/) — canonical dependency-cycle feasibility application.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque used for the FIFO frontier.

### Interview follow-ups and variations

1. Return a cycle witness: Kahn identifies that a cycle exists but not one exact cycle; run DFS on the residual subgraph or use an SCC algorithm.
2. Return a topological order when acyclic: record each removed vertex; this is G-22.
3. Return all vertices that actually lie on cycles: leftover-after-Kahn is too broad; compute SCCs and keep nontrivial SCCs plus self-loops.
4. Find the lexicographically smallest topological order: replace FIFO with a min-heap; the cycle test remains `processed != V`.
5. Handle prerequisite pairs: normalize `[course, prerequisite]` to `prerequisite → course` before counting indegrees.
6. Compare DFS: both are `Θ(V+E)`; three-state DFS can expose a back-edge witness, while Kahn makes dependency readiness explicit and stays iterative.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-24-course-schedule-i-and-ii"></a>
## G-24. Course Schedule I & II

[← G-23](#g-23-directed-cycle-via-kahn) · [Index](#navigation-and-index) · [G-25 →](#g-25-eventual-safe-states-reverse-graph-kahn)

### Detailed question understanding

There are `numCourses` courses labeled `0..numCourses-1`. Each prerequisite row `[course, prerequisite]` means **prerequisite must come first**, so build the directed edge `prerequisite → course`.

- **Course Schedule I:** return whether every course can be completed.
- **Course Schedule II:** return one ordering containing every course, or an empty array when completion is impossible.

This card's reusable API validates the pair matrix, accepts `numCourses == 0`, permits repeated rows when counted consistently, and never mutates the input. FIFO plus ascending seed order makes its answer deterministic, although judges accept any valid topological order.

**Verified source note (refreshed 2026-12-11).** The selected supplemental G-24 dry run at source lines 3037–3058 uses the same diamond, Mermaid graph, FIFO trace and `processed == V` decision already present below, so none of that material is duplicated. Current LeetCode 207 still returns boolean feasibility and LeetCode 210 returns any valid order or `[]`; both retain `[course, prerequisite]` pair direction and public bounds of at most 2,000 courses. Current Take U Forward likewise presents the boolean and ordering forms as two views of the same prerequisite graph. This pass makes that projection relationship explicit and executable.

| Requirement | Contract used here |
|---|---|
| pair meaning | `[a,b]` becomes `b → a`, never `a → b` |
| feasibility | all `numCourses` vertices must be processed |
| ordering | every course appears exactly once and each prerequisite precedes its dependent |
| impossible case | Part I returns `false`; Part II returns `[]` |
| isolated courses | included even when absent from every pair |
| ownership | prerequisite rows are read-only |

### Four requirement-clarifying examples

| # | Input | Part I | One Part II result | Contract exposed |
|---:|---|---|---|
| 1 | `n=2`, `[[1,0]]` | `true` | `[0,1]` | pair direction is prerequisite `0` to course `1` |
| 2 | `n=4`, `[[1,0],[2,0],[3,1],[3,2]]` | `true` | `[0,1,2,3]` | a course waits for **all** prerequisites |
| 3 | `n=2`, `[[1,0],[0,1]]` | `false` | `[]` | a dependency cycle makes both contracts fail |
| 4 | `n=5`, `[[1,0],[3,2]]` | `true` | `[0,2,4,1,3]` | disconnected chains and isolated course `4` still belong in the answer |

### Pattern recognition

**Primary pattern:** normalize prerequisite pairs, then run Kahn's topological sort once for both outputs.

> **KEY INTUITION —** `indegree[course]` is the number of its still-unfinished prerequisites; zero means the course is currently legal to take.

The problem is not two unrelated algorithms. Part I asks whether a complete topological order exists; Part II asks for that order.

### Brute-force / straightforward baseline

Generate every permutation of the `V` courses and scan all `E` prerequisite pairs until one permutation places every `b` before its `a`. This is `O(V!·(V+E))` time and obscures the real structure: at each step only courses with no unresolved prerequisite are legal.

A repeated-scan improvement removes any currently legal course but recomputes unresolved prerequisites from scratch, costing up to `O(V(V+E))`. Kahn caches those counts in `indegree[]` and updates only the edges affected by the course just taken.

### Optimized reasoning

1. Validate every `[course, prerequisite]` row and create `prerequisite → course`.
2. Count each course's incoming prerequisite occurrences.
3. Seed a FIFO queue with every course whose indegree is zero, including isolated courses.
4. Remove a ready course, append it to the order, and decrement every dependent's indegree.
5. Enqueue a dependent exactly when its last unresolved prerequisite disappears.
6. If exactly `V` courses were written, Part I is `true` and Part II returns the order; otherwise Part I is `false` and Part II returns `[]`.

**Prefix invariant:** after `written` removals, `order[0..written)` contains distinct courses whose prerequisites all occur earlier in that prefix. For every unprocessed course, `indegree` equals its number of incoming edges from unprocessed prerequisites; the queue contains precisely the known zero-indegree courses.

```mermaid
graph TD
    c0["0: ready"] --> c1["1: waits for 0"]
    c0 --> c2["2: waits for 0"]
    c1 --> c3["3: waits for 1 and 2"]
    c2 --> c3
```

The two incoming edges to course `3` explain the central rule: finishing either `1` or `2` alone is insufficient.

### Detailed dry run

Trace Example 2 with pairs `[[1,0],[2,0],[3,1],[3,2]]`, which become edges `0→1`, `0→2`, `1→3`, `2→3`.

| Step | Removed | Indegree changes | Queue after changes | Order prefix |
|---:|---:|---|---|---|
| seed | — | initial `[0,1,1,2]` | `[0]` | `[]` |
| 1 | `0` | course `1: 1→0`; course `2: 1→0` | `[1,2]` | `[0]` |
| 2 | `1` | course `3: 2→1` | `[2]` | `[0,1]` |
| 3 | `2` | course `3: 1→0` | `[3]` | `[0,1,2]` |
| 4 | `3` | none | `[]` | `[0,1,2,3]` |

Because `written == 4`, Part I returns `true` and Part II returns the order. If the last pair were `[0,3]`, every course would eventually retain positive residual indegree; queue exhaustion before four writes would yield `false` and `[]`.

### One graph, two API projections

The shared `CoursePlan` is the strongest internal result. The two judge-shaped methods are projections of that result, not separate graph algorithms:

```java
static boolean canFinish(int numCourses, int[][] prerequisites) {
    return planCourses(numCourses, prerequisites).canFinish();
}

static int[] findOrder(int numCourses, int[][] prerequisites) {
    return planCourses(numCourses, prerequisites).order();
}
```

For every valid input, the following laws must hold:

```text
canFinish(n, pairs) == (findOrder(n, pairs).length == n)
planCourses(n, pairs).canFinish() == canFinish(n, pairs)
planCourses(n, pairs).order()     == findOrder(n, pairs)  // deterministic FIFO adapter
```

The first law is semantic and holds for any valid ordering implementation. The last law is specific to this companion's ascending seed scan, FIFO frontier and preserved adjacency insertion order. If callers need both outputs together, they should call `planCourses` once; invoking both judge wrappers separately deliberately recomputes the same `Θ(V+E)` plan.

### Java implementation / template

```java
record CoursePlan(boolean canFinish, int[] order) {}

static CoursePlan planCourses(int numCourses, int[][] prerequisites) {
    validate(numCourses, prerequisites);
    List<List<Integer>> dependents = new ArrayList<>(numCourses);
    for (int course = 0; course < numCourses; course++) {
        dependents.add(new ArrayList<>());
    }

    int[] indegree = new int[numCourses];
    for (int[] pair : prerequisites) {
        int course = pair[0], prerequisite = pair[1];
        dependents.get(prerequisite).add(course); // prerequisite → course
        indegree[course]++;
    }

    Deque<Integer> ready = new ArrayDeque<>();
    for (int course = 0; course < numCourses; course++) {
        if (indegree[course] == 0) ready.addLast(course);
    }

    int[] order = new int[numCourses];
    int written = 0;
    while (!ready.isEmpty()) {
        int prerequisite = ready.removeFirst();
        order[written++] = prerequisite;
        for (int course : dependents.get(prerequisite)) {
            if (--indegree[course] == 0) ready.addLast(course);
        }
    }
    boolean complete = written == numCourses;
    return new CoursePlan(complete, complete ? order : new int[0]);
}
```

The companion includes full reusable-input validation, independent cycle oracles and both output checks: [`GraphCourseScheduleContracts.java`](../java/GraphCourseScheduleContracts.java).

### Key line to highlight

```java
dependents.get(prerequisite).add(course); // pair [course, prerequisite]
```

Reversing this edge can accidentally produce plausible-looking orders that violate the input contract. Kahn's algorithm is correct only for the graph you build; pair normalization must be stated before any indegree is counted.

### Correctness checklist

1. **Initialization:** every pair contributes exactly one edge `prerequisite → course`, so indegree equals the full unresolved-prerequisite count; all and only legal first courses are seeded.
2. **Safe append:** a dequeued course has residual indegree zero, so every prerequisite is already in the prefix. Appending it preserves the prefix invariant.
3. **Exact update:** finishing course `u` resolves exactly the outgoing requirements `u→v`; decrementing those heads once preserves residual counts and queues `v` only after its final requirement clears.
4. **Complete result:** if `V` courses are written, the prefix is a permutation satisfying every pair, so both returned outputs are correct.
5. **Impossible result:** if the queue empties early, every remaining course has an incoming edge from the finite residual graph. Following those predecessors repeats a course, proving a cycle and therefore no complete ordering.

### Boundary conditions

- `numCourses == 0`: reusable API returns `true` and `[]`; LeetCode's public constraints start at one course;
- one isolated course: return `true` and `[0]`;
- courses absent from all pairs: seed them too—they must appear in Part II;
- self-dependency `[a,a]`: immediate directed cycle;
- repeated identical rows: redundant semantically but safe when counted and decremented per occurrence;
- disconnected dependency components: one cyclic component makes the whole schedule impossible;
- multiple valid orders: validate precedence rather than comparing with one hard-coded array;
- malformed pairs: reject null rows, non-two-element rows and endpoints outside `0..numCourses-1`;
- ownership: mutate private adjacency/indegree/order state, never the pair matrix;
- long chains: iterative Kahn avoids recursion-depth failure.

### Complexity — derive it instead of memorizing it

Validation and graph construction scan `V` courses and `E` pairs. Each course enters/leaves the queue at most once, and each stored dependency is decremented once.

- **Time:** `Θ(V+E)`.
- **Auxiliary space:** `O(V+E)` for adjacency, indegrees, queue and output.
- **Part I only:** still `O(V+E)` auxiliary space with this representation, though the output array can be replaced by a counter.
- **Part II output:** `Θ(V)` is required for a successful returned order.

### Memoization / repeated-work note

There are no overlapping recursive subproblems. `indegree[]` is the cached unresolved-prerequisite count that eliminates repeated scans. Cache a completed plan only while the course catalog and prerequisite set are immutable; adding or removing one requirement invalidates the affected indegrees and may change feasibility globally.

> **MEMORY TRICK —** PAIR `[COURSE, PRE]` BECOMES EDGE `PRE → COURSE`; COUNT `V` FOR YES, RETURN THE PREFIX FOR ORDER.

### Validation strategy

The companion checks 20 deterministic contract groups, including zero/one course, isolated courses, self-dependencies, duplicate rows, disconnected components, a 50,000-course chain and a long closing dependency. It then generates 20,000 seeded directed prerequisite multigraphs. Every trial compares feasibility with (1) independent three-state DFS and (2) transitive-closure self-reachability, validates the returned order or required empty result, verifies both judge projections match the shared plan, checks input preservation, and checks relabeling invariance: 120,000 randomized oracle/projection/preservation/metamorphic checks.

The selected source correctly distinguishes Part I's boolean from Part II's order and highlights pair direction. Its supplemental lines 3037–3058 are already represented by Example 2, the dependency diagram and the detailed dry run, so this pass consolidates provenance rather than repeating them. Three earlier Markdown editions and the parsed DOCX contribute the compact zero-indegree trace and `done == n` test; those facts are retained, but their Part-I-only snippet is not duplicated. This card unifies both outputs, adds isolated-course coverage, reusable validation, proof and adversarial executable checks. Selected source SHA-256: `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`.

### Current primary references

- [LeetCode 207 — Course Schedule](https://leetcode.com/problems/course-schedule/) — boolean feasibility contract and `[course, prerequisite]` pair meaning.
- [LeetCode 210 — Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) — any-valid-order and empty-on-impossible contract.
- [Take U Forward — Course Schedule I](https://takeuforward.org/blogs/data-structure-and-algorithm/course-schedule-i) — current prerequisite-cycle formulation.
- [Take U Forward practice — Course Schedule II](https://takeuforward.org/practice/dsa/course-schedule-ii) — current order-returning formulation.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque used for the FIFO ready frontier.

### Interview follow-ups and variations

1. Return the lexicographically smallest valid course order: use a min-heap instead of FIFO, increasing queue operations to `O(log V)`.
2. Determine whether the order is unique: the ready frontier must contain exactly one course before every removal.
3. Return a semester count when all currently ready courses can run in parallel: process Kahn by layers.
4. Return one cycle explaining failure: Kahn alone gives a residual region; run DFS there and reconstruct an active-path cycle.
5. Support course durations or earliest finish times: topological order remains the dependency spine, followed by DAG dynamic programming.
6. Handle online prerequisite updates: a one-shot plan is stale; dynamic topological ordering or recomputation is required.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-25-eventual-safe-states-reverse-graph-kahn"></a>
## G-25. Eventual Safe States — Reverse Graph/Kahn

[← G-24](#g-24-course-schedule-i-and-ii) · [Index](#navigation-and-index) · [G-26 →](#g-26-alien-dictionary)

### Detailed question understanding

Given a directed graph with vertices `0..V-1`, `graph[u]` lists the destinations of every arc `u → v`. A vertex is **terminal** when it has no outgoing arcs. Return, in ascending vertex order, exactly the vertices from which **every** possible directed path eventually reaches a terminal vertex.

This is the same result contract as G-20, but the proof direction is different. G-20 asks, “can a DFS from this source reach a cycle?” G-25 starts from facts already known to be safe—terminal vertices—and propagates safety backward through the reversed graph.

**Contract used by this guide**

- `graph` and every adjacency row must be non-null; every destination must lie in `0..V-1`.
- Self-loops and parallel arcs are allowed. Parallel arcs are counted and removed consistently; they do not change the final classification.
- The method never mutates the input adjacency arrays.
- The repository extension permits `V = 0` and returns an empty array; linked practice platforms require at least one vertex.
- Output is ascending, independent of the order in which safe vertices leave the queue.

### Four requirement-clarifying examples

| # | Directed adjacency | Safe vertices | Why it matters |
|---:|---|---|---|
| 1 | `[[1,2],[2,3],[5],[0],[5],[],[]]` | `[2,4,5,6]` | Official sample: `0,1,3` can reach a cycle; `2,4` flow only to terminal `5`, and `6` is terminal. |
| 2 | `[[1],[2],[0,3],[]]` | `[3]` | An exit to terminal `3` does not rescue `2`, because another possible path remains in `0→1→2→0`. |
| 3 | `[[1,2],[3],[3],[]]` | `[0,1,2,3]` | In a DAG, reverse elimination eventually removes every vertex. |
| 4 | `[[1,1],[],[2],[1,2]]` | `[0,1]` | Parallel safe arcs both disappear; a self-loop keeps `2` and predecessor `3` unsafe. |

### Pattern recognition

**Primary pattern:** reverse the graph and run Kahn on **remaining original outdegree**.

> **KEY INTUITION —** A vertex becomes certified safe exactly when every one of its original outgoing choices has already been certified safe and removed.

The usual Kahn algorithm removes original **indegree-zero** vertices to build a topological order. Here, terminal vertices have original **outdegree zero**. Reversing every arc lets a removed safe vertex notify its original predecessors.

### Brute-force / straightforward baseline

For each start vertex, enumerate all possible paths with a path-local set. A repeated vertex exposes a cycle-reaching path, while every branch ending at a terminal vertex certifies the source. This mirrors the universal-path definition but can enumerate exponentially many paths in a branching DAG and repeats the same suffix reasoning from many starts.

A repeated global scan is better: mark terminals safe, then repeatedly mark any vertex whose outgoing neighbors are all safe. It is correct, but rescanning every row for up to `V` rounds costs `O(V(V+E))`. Reverse Kahn caches the only changing fact—the number of outgoing arcs not yet discharged—in `remaining[]`.

### Optimized reasoning

1. Validate the entire adjacency representation.
2. Set `remaining[u] = graph[u].length` and, for every original arc `u → v`, append `u` to `reverse[v]`.
3. Seed a FIFO queue with all vertices whose `remaining` count is zero—the original terminal vertices.
4. Remove a safe vertex `v`. For each original predecessor `p` in `reverse[v]`, decrement `remaining[p]` once for the original arc `p → v`.
5. Enqueue `p` exactly when its final unresolved outgoing arc disappears.
6. Queue order is not the output order. Scan the `safe[]` membership array by vertex ID to produce ascending output.

**Invariant.** After any number of removals, `remaining[u]` equals the number of outgoing arc occurrences from `u` to vertices not yet removed. Every queued or removed vertex is safe, and every vertex whose count just reached zero has only safe outgoing choices.

```mermaid
flowchart LR
    u0["0 unsafe"] --> u1["1 unsafe"]
    u0 --> u2["2 safe"]
    u1 --> u2
    u1 --> u3["3 unsafe"]
    u3 --> u0
    u2 --> u5["5 terminal"]
    u4["4 safe"] --> u5
    u6["6 terminal"]
```

In the reversed graph, removal starts at `5` and `6`. It propagates to `2` and `4`, but the residual cycle `0→1→3→0` never loses all outgoing arcs.

### Detailed dry run

Trace Example 1. Initial original outdegrees are `[2,2,1,1,1,0,0]`, so the queue starts as `[5,6]`.

| Step | Removed safe vertex | Original predecessors updated | Queue afterward | Safe evidence so far |
|---:|---:|---|---|---|
| seed | — | none | `[5,6]` | terminals `5,6` |
| 1 | `5` | `2: 1→0`, `4: 1→0` | `[6,2,4]` | `2,4` now have only removed-safe successors |
| 2 | `6` | none | `[2,4]` | isolated terminal processed |
| 3 | `2` | `0: 2→1`, `1: 2→1` | `[4]` | neither predecessor is safe yet |
| 4 | `4` | none | `[]` | elimination stops |

Residual counts for `0,1,3` are positive. They are not arbitrary leftovers: each can follow a residual arc forever, and in a finite graph that implies reachability to a directed cycle. Scanning `safe[]` in ascending order returns `[2,4,5,6]`.

### Java implementation / template

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

static int[] eventualSafeNodesKahn(int[][] graph) {
    validateDirectedGraph(graph);
    int vertices = graph.length;
    List<List<Integer>> reverse = new ArrayList<>(vertices);
    for (int vertex = 0; vertex < vertices; vertex++) reverse.add(new ArrayList<>());

    int[] remaining = new int[vertices];
    for (int from = 0; from < vertices; from++) {
        remaining[from] = graph[from].length;
        for (int to : graph[from]) reverse.get(to).add(from);
    }

    Deque<Integer> ready = new ArrayDeque<>();
    for (int vertex = 0; vertex < vertices; vertex++) {
        if (remaining[vertex] == 0) ready.addLast(vertex);
    }

    boolean[] safe = new boolean[vertices];
    while (!ready.isEmpty()) {
        int removed = ready.removeFirst();
        safe[removed] = true;
        for (int predecessor : reverse.get(removed)) {
            if (--remaining[predecessor] == 0) ready.addLast(predecessor);
        }
    }

    int count = 0;
    for (boolean value : safe) if (value) count++;
    int[] answer = new int[count];
    int next = 0;
    for (int vertex = 0; vertex < vertices; vertex++) {
        if (safe[vertex]) answer[next++] = vertex;
    }
    return answer;
}

static void validateDirectedGraph(int[][] graph) {
    if (graph == null) throw new IllegalArgumentException("graph must be non-null");
    for (int vertex = 0; vertex < graph.length; vertex++) {
        if (graph[vertex] == null) {
            throw new IllegalArgumentException("adjacency rows must be non-null");
        }
        for (int neighbor : graph[vertex]) {
            if (neighbor < 0 || neighbor >= graph.length) {
                throw new IllegalArgumentException("neighbor outside 0..V-1");
            }
        }
    }
}
```

The executable companion is [`GraphEventualSafeKahnContracts.java`](../java/GraphEventualSafeKahnContracts.java).

### Key line to highlight

`if (--remaining[predecessor] == 0) ready.addLast(predecessor);`

The decrement discharges one original outgoing arc whose destination is now known safe. Enqueuing on `== 0`—not `<= 0`, and not after the first safe child—implements the universal **every outgoing choice** requirement. It also handles duplicate arcs correctly because the reversed list contains one predecessor entry per original occurrence.

### Correctness argument

**Soundness.** Initially, only terminal vertices are queued, and they are safe. Assume every previously removed vertex is safe. When `remaining[p]` becomes zero, every outgoing arc from `p` leads to a removed safe vertex. Therefore every path from `p` takes one arc to a safe vertex and eventually terminates, so enqueuing `p` is sound.

**Completeness.** Let `u` be safe. No path from `u` reaches a cycle, so the finite subgraph reachable from `u` is acyclic and every maximal path ends at a terminal vertex. Remove its terminals first. Working backward by reverse topological depth, every successor of `u` is eventually removed, so `remaining[u]` reaches zero and `u` is enqueued.

**Why leftovers are unsafe.** At termination, every unremoved vertex has at least one arc to another unremoved vertex. Repeatedly following such arcs in a finite residual graph must repeat a vertex, producing a reachable directed cycle. Thus every leftover vertex has a nonterminating possible path and is unsafe. The final ascending scan therefore returns exactly the required safe set.

### Boundary conditions

- Empty extension returns `[]`; a terminal singleton returns `[0]`; a self-loop singleton returns `[]`.
- A vertex with one terminal route and one cyclic route is unsafe—the quantifier is **every path**.
- Disconnected components require seeding every terminal vertex, not choosing one source.
- Parallel arcs must be counted in both `remaining` and `reverse`; inconsistent deduplication can enqueue too early or never enqueue.
- Queue removal order does not guarantee sorted output; scan membership by vertex ID or sort the collected list.
- Validate all endpoints before constructing `reverse`, preventing partial work from escaping on malformed input.
- The method is iterative and handles long chains without recursion depth risk.
- Input rows remain unchanged; repeated calls are deterministic in membership and ascending output.

### Complexity — derive it instead of memorizing it

Validation scans `V` rows and `E` adjacency entries. Building the reversed graph scans each arc once. Each vertex enters and leaves the queue at most once, and each reversed arc causes exactly one decrement.

- **Time:** `O(V+E)`.
- **Auxiliary space:** `O(V+E)` for the reversed adjacency lists, counts, queue and membership.
- **Output:** up to `O(V)` ascending vertex IDs.
- **Input mutation:** none.

### Memoization / repeated-work note

`remaining[u]` is a compact cached summary of all unresolved outgoing choices. The algorithm does not repeatedly rescan `graph[u]` to ask whether every neighbor is safe; each safe removal updates exactly the affected predecessors. For an immutable graph, store the final `safe[]` membership when many queries follow. Dynamic edge updates can invalidate transitive predecessors, so one-shot counts cannot be patched locally without additional dependency maintenance.

> **MEMORY TRICK —** REVERSE THE ARROWS; PEEL TERMINALS; WHAT PEELS IS SAFE.

### Validation strategy and source comparison

The companion runs 20 deterministic groups covering the empty extension, terminal and self-loop singletons, both official examples, DAGs, cycles with exits, mixed branches, disconnected components, parallel arcs, malformed input, a 50,000-vertex safe path and a long closing cycle. It then generates 20,000 seeded directed multigraphs. Every trial compares Kahn membership with independent four-state DFS and transitive-closure cycle reachability, checks input nonmutation and verifies vertex-relabeling invariance: 80,000 randomized checks.

The selected G-25 source establishes reverse-graph/Kahn as the official lesson but contains only two examples and a generic trace. Three earlier Markdown editions and the parsed DOCX share the same compact implementation and partial `5→2` trace. This card retains their correct outdegree-elimination idea while adding the exact universal-path contract, duplicate-edge accounting, a full residual-cycle trace, proof and independent executable oracles. G-20 remains the canonical DFS treatment rather than being duplicated here.

### Current primary references

- [Take U Forward — Find Eventual Safe States: BFS / Topological Sort (G-25)](https://takeuforward.org/data-structure/find-eventual-safe-states-bfs-topological-sort-g-25) — official reverse-graph/Kahn lesson.
- [Take U Forward practice — Find eventual safe states](https://takeuforward.org/practice/dsa/find-eventual-safe-states) — directed adjacency, universal-path and ascending-output contract.
- [LeetCode 802 — Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/) — canonical examples, terminal definition, self-loop allowance and constraints.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable FIFO deque with amortized constant-time end operations.
- [Princeton Algorithms 4/e — `DirectedCycle`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/DirectedCycle.html) — independent DFS cycle oracle and linear graph-traversal bounds.

### Interview follow-ups and variations

1. Implement the same contract with four-state DFS and explain why `ACTIVE` and durable `UNSAFE` cannot be collapsed carelessly.
2. Return unsafe vertices instead: scan for `!safe[vertex]`; they are exactly vertices that can reach a directed cycle.
3. Return the elimination round for each safe vertex—the maximum number of edges before termination can be derived by DAG dynamic programming.
4. Return one nonterminating witness for each unsafe region: run DFS in the residual graph and reconstruct a cycle.
5. If memory is tight and reverse edges cannot be stored, compare repeated scans or DFS; the `O(V+E)` Kahn bound relies on predecessor access.
6. For streaming edge insertions, explain why adding one arc can make a previously safe vertex and many transitive predecessors unsafe.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-26-alien-dictionary"></a>
## G-26. Alien Dictionary

[← G-25](#g-25-eventual-safe-states-reverse-graph-kahn) · [Index](#navigation-and-index) · [G-27 →](#g-27-shortest-path-in-a-dag)

### Detailed question understanding

You receive `words`, already sorted by an unknown alphabet, and `alphabetSize = K`. The symbols are exactly `'a'` through `'a' + K - 1`. Return all `K` symbols in an order consistent with the dictionary, or `""` when the observed ordering is impossible. The judge accepts any valid order; this guide uses the lexicographically smallest valid order so examples and tests are reproducible.

Two adjacent words reveal at most one fact. At their first different position, `left[i]` must precede `right[i]`; later characters reveal nothing because lexicographic comparison has already been decided. If every compared character is equal but the left word is longer, the dictionary is impossible: a longer word cannot precede its own prefix. Symbols absent from every word are still part of the `K`-symbol alphabet and must appear in the result.

The repository method `alienOrder(String[] words, int alphabetSize)` validates non-null words, `0 <= K <= 26`, and characters inside the declared alphabet. It does not mutate the input. `K = 0` with only empty words is a documented repository extension and returns `""`; the normal Take U Forward contract uses `1 <= K <= 26`.

### Four requirement-clarifying examples

| # | Input | Deterministic output | Contract exposed |
|---:|---|---|---|
| 1 | `words=[baa, abcd, abca, cab, cad], K=4` | `bdac` | adjacent first differences produce `b→a`, `d→a`, `a→c`, `b→d` |
| 2 | `words=[abc, ab], K=3` | `""` | invalid prefix must be rejected before topological sorting |
| 3 | `words=[ab, bc, ca, aa], K=3` | `""` | inferred constraints `a→b→c→a` form a cycle |
| 4 | `words=[aa, ab], K=4` | `abcd` | `c` and `d` are isolated but still belong in the answer |

### Pattern recognition

**Primary pattern:** Build a character dependency graph, then topologically order it.

> **KEY INTUITION —** Adjacent words define only the first-difference edge. A valid alien alphabet is exactly a topological order of all `K` symbols, provided no prefix contradiction exists.

### Brute-force / straightforward baseline

Try every permutation of the `K` symbols, rank each symbol under that permutation, and check whether every adjacent pair is sorted. This is an excellent independent oracle for small `K`, but costs `O(K! · S)`, where `S` is the total number of compared characters. The executable companion uses precisely this exhaustive oracle for randomized alphabets of at most six symbols.

### Optimized reasoning

1. Create one vertex for every symbol `0..K-1`, including symbols never seen in a word.
2. Compare only adjacent words. Scan to their first difference and add `leftChar → rightChar`. If no difference exists and the left word is longer, return `""`.
3. Store outgoing neighbors in sets. The same precedence can be inferred more than once; increment indegree only when an edge is newly inserted.
4. Seed a min-heap with every zero-indegree symbol. Repeatedly remove the smallest ready symbol, append it, and decrement each unique successor's indegree.
5. If exactly `K` symbols were removed, the result is a valid—and, because of the heap, lexicographically smallest—topological order. Otherwise a directed cycle remains, so return `""`.

**Loop invariant:** before every heap removal, the output contains exactly the already-removed vertices in a valid prefix, each stored indegree counts incoming edges from vertices not yet removed, and the heap contains every and only unremoved zero-indegree vertex. Removing any heap member is safe; choosing the smallest gives the smallest possible next character without sacrificing feasibility.

### Detailed dry run

For `[baa, abcd, abca, cab, cad]`, compare only adjacent pairs:

| Pair | First difference | New edge | Indegrees `(a,b,c,d)` after insertion |
|---|---|---|---|
| `baa / abcd` | `b / a` | `b→a` | `(1,0,0,0)` |
| `abcd / abca` | `d / a` | `d→a` | `(2,0,0,0)` |
| `abca / cab` | `a / c` | `a→c` | `(2,0,1,0)` |
| `cab / cad` | `b / d` | `b→d` | `(2,0,1,1)` |

```mermaid
graph LR
    B["b"] --> A["a"]
    B --> D["d"]
    D --> A
    A --> C["c"]
```

The heap trace makes the indegree invariant visible:

| Step | Heap before pop | Pop/output | Indegree changes | Heap after updates |
|---:|---|---|---|---|
| 0 | `[b]` | — | initial indegrees `a=2,b=0,c=1,d=1` | `[b]` |
| 1 | `[b]` | `b` | `a:2→1`, `d:1→0` | `[d]` |
| 2 | `[d]` | `bd` | `a:1→0` | `[a]` |
| 3 | `[a]` | `bda` | `c:1→0` | `[c]` |
| 4 | `[c]` | `bdac` | none | `[]` |

All four symbols were removed, so `bdac` is valid. In the cycle example no symbol initially has indegree zero, the heap is empty, and processed count `0 < K`; in the prefix example graph construction rejects the input before this phase.

### Java implementation / template

```java
static String alienOrder(String[] words, int alphabetSize) {
    if (words == null || alphabetSize < 0 || alphabetSize > 26) {
        throw new IllegalArgumentException("invalid dictionary/alphabet");
    }

    List<Set<Integer>> graph = new ArrayList<>(alphabetSize);
    for (int symbol = 0; symbol < alphabetSize; symbol++) graph.add(new HashSet<>());
    for (String word : words) {
        if (word == null) throw new IllegalArgumentException("null word");
        for (int i = 0; i < word.length(); i++) {
            int symbol = word.charAt(i) - 'a';
            if (symbol < 0 || symbol >= alphabetSize) {
                throw new IllegalArgumentException("symbol outside alphabet");
            }
        }
    }

    int[] indegree = new int[alphabetSize];
    for (int pair = 0; pair + 1 < words.length; pair++) {
        String left = words[pair], right = words[pair + 1];
        int limit = Math.min(left.length(), right.length());
        int index = 0;
        while (index < limit && left.charAt(index) == right.charAt(index)) index++;
        if (index == limit) {
            if (left.length() > right.length()) return "";
            continue;
        }
        int from = left.charAt(index) - 'a';
        int to = right.charAt(index) - 'a';
        if (graph.get(from).add(to)) indegree[to]++; // count a unique edge once
    }

    PriorityQueue<Integer> ready = new PriorityQueue<>();
    for (int symbol = 0; symbol < alphabetSize; symbol++) {
        if (indegree[symbol] == 0) ready.add(symbol);
    }
    StringBuilder order = new StringBuilder(alphabetSize);
    while (!ready.isEmpty()) {
        int symbol = ready.remove();
        order.append((char) ('a' + symbol));
        for (int next : graph.get(symbol)) {
            if (--indegree[next] == 0) ready.add(next);
        }
    }
    return order.length() == alphabetSize ? order.toString() : "";
}
```

Executable checks: [`GraphAlienDictionaryContracts.java`](../java/GraphAlienDictionaryContracts.java)

### Key line to highlight

`if (graph.get(from).add(to)) indegree[to]++;` couples the adjacency set and indegree. Without the `add` result guard, repeated evidence for the same edge increments indegree several times but the set emits that edge once; the successor may then never reach zero and a valid dictionary is falsely reported cyclic.

### Correctness checklist

1. **Edge soundness:** lexicographic order of an adjacent pair is decided by its first differing characters, so every inserted edge is necessary. A prefix contradiction is impossible under every alphabet.
2. **Edge sufficiency:** if all adjacent pairs satisfy their first-difference edge (or valid prefix relation), transitivity makes the whole list sorted; nonadjacent comparisons add no required constraint.
3. **Kahn invariant:** the heap contains exactly unprocessed vertices with no remaining predecessor. Removing one preserves every emitted precedence; deleting its outgoing edges makes precisely the newly eligible vertices ready.
4. **Success:** processing all `K` vertices yields a topological order satisfying every inferred edge and includes isolated symbols.
5. **Failure:** if fewer than `K` vertices are processed, every remaining vertex has a remaining predecessor. Following predecessors in a finite graph reaches a cycle, so no alphabet can satisfy all constraints.
6. **Lexicographic minimality:** at each position the heap exposes all feasible next vertices. Choosing its minimum is no larger than the next symbol of any other valid completion; induction gives the smallest valid full order.

### Boundary conditions

- Empty dictionary: there are no constraints, so deterministic output is all `K` symbols in normal order.
- One or repeated word: again no new constraints; repeated words are legal.
- Prefixes: `ab` before `abc` is legal; `abc` before `ab` is immediately invalid.
- Duplicate inferred edge: `[aa, ab, ba, bb]` infers `a→b` repeatedly; indegree must still be one.
- Cycle: valid pairwise comparisons can collectively imply an impossible alphabet.
- Isolated/absent symbols: initialize all `K` vertices, not only symbols observed in `words`.
- Ownership: the method reads but never sorts or rewrites the caller's array.
- Validation: reject null words, `K > 26`, and characters outside `'a'..'a'+K-1`.

### Complexity — derive it instead of memorizing it

Let `S` be the total characters examined while comparing adjacent words, `K` the alphabet size, and `E` the number of unique inferred edges. Validation scans all input characters. Graph construction costs `O(S)` expected time with hash sets. Heap-based Kahn processing costs `O((K+E) log K)` in the conservative bound (`E` indegree updates and at most `K` heap insertions/removals); because `K <= 26`, this is effectively linear in the input. Space is `O(K+E)` plus the returned string.

### Memoization / repeated-work note

There are no overlapping subproblems to memoize. The reusable state is the graph itself: its adjacency sets compress repeated evidence into one edge, and indegrees summarize how many unsatisfied prerequisites remain.

> **MEMORY TRICK —** PAIR → FIRST DIFFERENCE → EDGE; PREFIX/CYCLE → EMPTY.

### Source consolidation and current primary references

The selected G-26 source supplies the adjacent-word/first-difference contract, two examples and the prefix warning. Three earlier Markdown editions and the parsed DOCX repeat a compact Kahn implementation and the `wrt / wrf / er / ett / rftt` example. This card retains their useful edge-deduplication, isolated-symbol and cycle checks, but does not copy the older terse guide or create a duplicate. The exhaustive oracle, deterministic min-heap contract, proofs and adversarial checks are repository additions.

- [Take U Forward — Alien Dictionary, Topological Sort (G-26)](https://takeuforward.org/data-structure/alien-dictionary-topological-sort-g-26) — official lesson and graph reduction.
- [Take U Forward practice — Alien Dictionary](https://takeuforward.org/practice/dsa/alient-dictionary) — `N` sorted words, `K` starting symbols and `1 <= K <= 26` judge contract.
- [GeeksforGeeks practice — Alien Dictionary](https://www.geeksforgeeks.org/problems/alien-dictionary/1) — first-difference ordering rule and validity-oriented judge contract.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — natural-order heap used for deterministic ready-symbol selection.

### Interview follow-ups and variations

1. Return any valid order: replace the min-heap with a FIFO queue and keep the same correctness proof, but output is no longer canonical.
2. Return all valid alphabets or count them: backtrack over the current zero-indegree set, undoing indegrees; worst-case output is factorial.
3. Determine uniqueness: during Kahn processing, the order is unique exactly when the ready set always contains one symbol.
4. Explain why comparing every pair is unnecessary: sortedness is a local adjacent relation, and adjacent consistency implies global consistency.
5. Support arbitrary Unicode symbols: coordinate-compress observed symbols and explicitly supply the full alphabet so absent symbols are not unknowable.
6. Stream new words: each new adjacent pair can add an edge, but incremental cycle detection/topological maintenance is more involved than rebuilding for a bounded alphabet.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-27-shortest-path-in-a-dag"></a>
## G-27. Shortest Path in a DAG

[← G-26](#g-26-alien-dictionary) · [Index](#navigation-and-index) · [G-28 →](#g-28-shortest-path-in-unit-weight-graph)

### Detailed question understanding

Given `V` vertices `0..V-1`, weighted directed edges `[from, to, weight]`, and a source, return the minimum path weight from the source to every vertex. The input must be a **directed acyclic graph**. Edge weights may be positive, zero, or negative: negative edges are safe here because a DAG has no cycle to revisit indefinitely.

The common Take U Forward/GeeksforGeeks judge fixes the source at `0` and prints `-1` for unreachable vertices. The repository method is deliberately more explicit: `dagShortestPaths(V, edges, source)` accepts any valid source and returns `Long.MAX_VALUE` for unreachable vertices, preserving the distinction between “unreachable” and a legitimate shortest distance of `-1`. A thin judge adapter can map only the sentinel to `-1`.

The method requires `V > 0`, validates every edge row and endpoint, rejects any cycle (even in a component unreachable from the source), does not mutate `edges`, and uses `long` distances plus checked addition.

### Four requirement-clarifying examples

| # | Input | Repository result | Contract exposed |
|---:|---|---|---|
| 1 | `V=3, source=0, edges=[[0,1,2],[0,2,1],[2,1,-1]]` | `[0,0,1]` | a later topological predecessor improves vertex `1` |
| 2 | `V=6, source=0, edges=[[0,1,2],[0,4,1],[4,5,4],[4,2,2],[1,2,3],[2,3,6],[5,3,1]]` | `[0,2,3,6,1,5]` | one forward topological pass resolves competing paths |
| 3 | `V=4, source=0, edges=[[0,1,4],[0,2,5],[1,2,-2],[2,3,3]]` | `[0,4,2,5]` | negative edges need neither Dijkstra nor repeated passes in a DAG |
| 4 | `V=5, source=1, edges=[[1,3,2],[0,2,-7],[2,4,1]]` | `[∞,0,∞,2,∞]` | unreachable negative edges must not be relaxed from infinity |

### Pattern recognition

**Primary pattern:** Topological dynamic programming / ordered edge relaxation.

> **KEY INTUITION —** In topological order, every possible predecessor of `u` has already offered its best path before `u` sends distances forward. That is why each edge needs only one relaxation.

### Brute-force / straightforward baseline

Enumerate every directed path starting at the source, accumulate its weight, and keep the minimum total reaching each vertex. A DAG makes this finite, but the number of source-to-target paths can still be exponential (a layered DAG can double the path count at each layer). Bellman–Ford is a better general baseline at `O(VE)`, yet it repeats edge scans that acyclicity lets us avoid.

### Optimized reasoning

1. Build directed adjacency lists and indegrees from every edge occurrence. Parallel edges are legal and are counted/decremented consistently.
2. Run Kahn's algorithm over **all** vertices to produce a topological order. If fewer than `V` vertices are removed, reject the input because it is not a DAG.
3. Initialize every distance to `UNREACHABLE = Long.MAX_VALUE`, then set `distance[source] = 0`.
4. Scan vertices once in topological order. Skip an unreachable vertex. For each outgoing edge `u→v(w)`, compute `candidate = distance[u] + w` with `Math.addExact`; if it is smaller, assign it to `distance[v]`.

**Relaxation invariant:** immediately before topological vertex `u` is processed, `distance[u]` is the minimum weight of every source-to-`u` path. Any such path ends at a predecessor of `u`, and all predecessors occur earlier in topological order. After relaxing `u`'s outgoing edges, every path whose final processed internal vertex is `u` has been represented in its destination's best-known value.

### Detailed dry run

For Example 2, Kahn's algorithm can produce `[0,1,4,5,2,3]`.

```mermaid
graph TD
    N0["0"] -->|"2"| N1["1"]
    N0 -->|"1"| N4["4"]
    N1 -->|"3"| N2["2"]
    N4 -->|"2"| N2
    N4 -->|"4"| N5["5"]
    N2 -->|"6"| N3["3"]
    N5 -->|"1"| N3
```

| Topological vertex | Distance before | Relaxations | Distance state `(0..5)` after |
|---:|---:|---|---|
| start | — | `d[0]=0` | `[0,∞,∞,∞,∞,∞]` |
| `0` | `0` | `1:∞→2`, `4:∞→1` | `[0,2,∞,∞,1,∞]` |
| `1` | `2` | `2:∞→5` | `[0,2,5,∞,1,∞]` |
| `4` | `1` | `5:∞→5`, `2:5→3` | `[0,2,3,∞,1,5]` |
| `5` | `5` | `3:∞→6` | `[0,2,3,6,1,5]` |
| `2` | `3` | candidate `9` does not improve `3=6` | `[0,2,3,6,1,5]` |
| `3` | `6` | no outgoing edges | `[0,2,3,6,1,5]` |

Example 4 explains the infinity guard: vertices `0` and `2` occur in the topological order, but they are unreachable from source `1`. Relaxing `∞ + (-7)` would create nonsense or overflow; skipping them leaves vertices `0,2,4` unreachable.

### Java implementation / template

```java
static final long UNREACHABLE = Long.MAX_VALUE;
record Edge(int to, long weight) {}

static long[] dagShortestPaths(int vertices, long[][] edges, int source) {
    if (vertices <= 0 || source < 0 || source >= vertices || edges == null) {
        throw new IllegalArgumentException("invalid graph/source");
    }
    List<List<Edge>> graph = new ArrayList<>(vertices);
    for (int vertex = 0; vertex < vertices; vertex++) graph.add(new ArrayList<>());
    int[] indegree = new int[vertices];
    for (long[] row : edges) {
        if (row == null || row.length != 3
                || row[0] < 0 || row[0] >= vertices
                || row[1] < 0 || row[1] >= vertices) {
            throw new IllegalArgumentException("edge must be [from,to,weight]");
        }
        int from = (int) row[0], to = (int) row[1];
        graph.get(from).add(new Edge(to, row[2]));
        indegree[to]++;
    }

    Deque<Integer> ready = new ArrayDeque<>();
    for (int vertex = 0; vertex < vertices; vertex++) {
        if (indegree[vertex] == 0) ready.addLast(vertex);
    }
    int[] order = new int[vertices];
    int count = 0;
    while (!ready.isEmpty()) {
        int vertex = ready.removeFirst();
        order[count++] = vertex;
        for (Edge edge : graph.get(vertex)) {
            if (--indegree[edge.to()] == 0) ready.addLast(edge.to());
        }
    }
    if (count != vertices) throw new IllegalArgumentException("graph must be acyclic");

    long[] distance = new long[vertices];
    Arrays.fill(distance, UNREACHABLE);
    distance[source] = 0;
    for (int vertex : order) {
        if (distance[vertex] == UNREACHABLE) continue;
        for (Edge edge : graph.get(vertex)) {
            long candidate = Math.addExact(distance[vertex], edge.weight());
            if (candidate < distance[edge.to()]) distance[edge.to()] = candidate;
        }
    }
    return distance;
}
```

Executable checks: [`GraphDagShortestPathContracts.java`](../java/GraphDagShortestPathContracts.java)

### Key line to highlight

`if (distance[vertex] == UNREACHABLE) continue;` is part of correctness, not merely an optimization. Without it, adding an edge weight to the sentinel can overflow or turn an unreachable vertex into a fake reachable path. The next key line is the strict improvement assignment; equality need not reschedule anything because each vertex is processed only after all predecessors.

### Correctness checklist

1. A topological order places every edge's source before its destination.
2. The source has correct distance `0`; an unreachable earlier vertex is skipped, so it cannot invent a path.
3. Assume all vertices before `u` have final shortest distances. Every source-to-`u` path ends with an edge `p→u`, and `p` appears earlier, so relaxing all earlier predecessors has considered every possible final edge into `u`. Thus `distance[u]` is final when `u` is reached.
4. Relaxing all outgoing edges from final `distance[u]` offers every path ending with `u→v` to `v`, preserving the induction hypothesis for later vertices.
5. After the final vertex, every source-rooted path has been considered at its last edge; each reachable entry is minimal, and each sentinel has no source path.
6. If Kahn removes fewer than `V` vertices, a directed cycle exists, so the required DAG precondition is false and the method rejects rather than returning a misleading partial answer.

### Boundary conditions

- One vertex and no edges returns `[0]`.
- Disconnected vertices stay `UNREACHABLE`; judge adapters alone convert that sentinel to `-1`.
- A legitimate distance of `-1` remains distinguishable inside the repository contract.
- Negative and zero weights are legal; cycles are not, even if the cycle is unreachable from the source.
- Parallel edges are legal. Each occurrence participates in indegree accounting and relaxation; the lighter route wins naturally.
- Nonzero source is supported; do not assume vertex `0` unless using the judge adapter.
- The input edge array is read-only and may arrive in any order.
- Use `long`; `Math.addExact` deliberately surfaces a path-sum overflow instead of wrapping silently.
- Validate row width and endpoints before building adjacency.

### Complexity — derive it instead of memorizing it

Building adjacency and indegrees is `O(V+E)`. Kahn's pass removes every vertex once and scans every edge once; the distance pass again scans each vertex and edge once. Total time is `O(V+E)`, not `O(VE)`. Adjacency, order, indegree, queue, and distances use `O(V+E)` space; the returned distance array is part of the output.

### Memoization / repeated-work note

`distance[v]` is the dynamic-programming summary: it memoizes the best value over all source-to-`v` paths. Topological order ensures the summary is complete before it is used, eliminating recursive path re-enumeration and repeated global relaxation.

> **MEMORY TRICK —** DAG = ORDER ONCE, RELAX ONCE; NEVER RELAX FROM INFINITY.

### Source consolidation and current primary references

The selected G-27 source establishes weighted-DAG single-source distances, negative-edge support, unreachable conversion and the “skip infinity” warning. Three earlier Markdown editions contain the same compact relaxation loop and a partial `A→B→C→D` trace; they add no stronger separate guide. Their useful invariant is retained here, while the exact sentinel contract, cycle validation, checked arithmetic, proofs, adversarial examples and independent executable oracles are repository additions. The accessible parsed DOCX did not expose a matching G-27 section, so no material is attributed to it.

- [Take U Forward — Shortest Path in a Directed Acyclic Graph (G-27)](https://takeuforward.org/data-structure/shortest-path-in-directed-acyclic-graph-topological-sort-g-27) — official lesson and topological-relaxation method.
- [Take U Forward practice — Shortest Path in DAG](https://takeuforward.org/practice/dsa/shortest-path-in-dag) — judge edge format and source-`0` contract.
- [GeeksforGeeks practice — Shortest Path in Directed Acyclic Graph](https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph/1) — `0..V-1`, `[u,v,wt]`, source `0`, and unreachable-result convention.
- [Princeton Algorithms 4/e — `AcyclicSP`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/AcyclicSP.html) — independent single-source DAG implementation supporting positive, negative, and zero weights plus infinity for unreachable vertices.
- [Oracle Java 21 — `Math`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) — `addExact(long,long)` overflow contract used by the repository implementation.

### Interview follow-ups and variations

1. Reconstruct one shortest path: store `parent[v]=u` whenever relaxation strictly improves `distance[v]`, then walk parents backward.
2. Count shortest paths: on improvement replace the count; on equal candidate add the predecessor's count, using the same topological order.
3. Find longest paths in a DAG: replace `min`/infinity with `max`/negative infinity; unlike general graphs, acyclicity keeps it linear.
4. Multiple sources: initialize each source to zero before the relaxation pass, or add a zero-weight super-source.
5. Many source queries: reuse adjacency and topological order, but reset and relax one distance array per source; all-pairs may justify a different tradeoff.
6. If cycles are allowed, explain why one pass fails and choose Dijkstra for nonnegative weights or Bellman–Ford when negative edges may occur.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-28-shortest-path-in-unit-weight-graph"></a>
## G-28. Shortest Path in an Undirected Unit-Weight Graph

[← G-27](#g-27-shortest-path-in-a-dag) · [Index](#navigation-and-index) · [G-29 →](#g-29-word-ladder-i)

### Detailed question understanding

Given `V` vertices numbered `0..V-1`, undirected unit-weight edges `[u,v]`, and a source, return the minimum **number of edges** from the source to every vertex. Return `-1` exactly when no source-to-vertex path exists. This is single-source, all-destinations distance—not traversal order, one destination, a weighted problem, or an all-components sweep.

The repository method `unitWeightDistances(V, edges, source)` requires `V > 0`, validates the source and every two-endpoint row, accepts self-loops and parallel undirected edges, and never mutates the caller's edge array. Edge order may change which equal-length parent BFS would choose, but it cannot change the returned distances. The common Take U Forward practice version fixes the source at `0`; accepting an explicit source makes that hidden judge assumption visible.

### Four requirement-clarifying examples

| # | Input | Result | Contract exposed |
|---:|---|---|---|
| 1 | `V=9, source=0, edges=[[0,1],[0,3],[1,2],[3,4],[4,5],[2,6],[5,6],[6,7],[6,8],[7,8]]` | `[0,1,2,1,2,3,3,4,4]` | competing routes are resolved by BFS layers |
| 2 | `V=4, source=3, edges=[[0,3],[1,3]]` | `[1,1,-1,0]` | nonzero source and an unreachable vertex |
| 3 | `V=6, source=0, edges=[[0,0],[0,1],[0,1],[1,2],[2,3],[1,3],[4,5]]` | `[0,1,2,2,-1,-1]` | self-loops and parallel edges do not reschedule a discovered vertex |
| 4 | `V=7, source=4, edges=[[0,1],[1,2],[2,3],[3,4],[4,5],[1,5],[5,6]]` | `[3,2,2,1,0,1,2]` | the visually longer-numbered direction is irrelevant in an undirected graph |

### Pattern recognition

**Primary pattern:** BFS layers

> **KEY INTUITION —** In a unit-cost state graph all states at distance d are processed before d+1, so first discovery is shortest.

### Brute-force / straightforward baseline

Enumerate every simple path from the source and keep the minimum edge count reaching each vertex. Cycles make unrestricted walk enumeration infinite; even after forbidding repeated vertices, a dense graph can contain exponentially many simple paths. A repeated relaxation baseline also works because every edge has cost one, but it can rescan all edges up to `V-1` times. Both baselines repeat work that BFS's distance layers make final at first discovery.

### Optimized reasoning

1. Build both adjacency directions for every input row. Do not deduplicate: self-loops and parallel edges are valid and harmless under the discovery guard.
2. Fill `distance` with `-1`; set only `distance[source]=0` and enqueue the source.
3. Remove from the front. For each neighbor still at `-1`, assign `distance[neighbor]=distance[current]+1` **before** adding it to the back.
4. When the queue empties, every reached vertex has its shortest edge count and every remaining `-1` is outside the source component.

**Layer invariant:** just before the first vertex at distance `d+1` is removed, every reachable vertex at distance at most `d` has already been discovered, and no vertex with distance greater than `d+1` has been discovered. Every new neighbor of a distance-`d` vertex therefore has a path of length `d+1`; if a shorter path existed, its predecessor would belong to an earlier layer and would already have discovered it.

### Detailed dry run

Example 1 has distance rings `L0={0}`, `L1={1,3}`, `L2={2,4}`, `L3={6,5}`, `L4={7,8}`.

```mermaid
graph LR
    N0["0 · d=0"] --- N1["1 · d=1"]
    N0 --- N3["3 · d=1"]
    N1 --- N2["2 · d=2"]
    N3 --- N4["4 · d=2"]
    N2 --- N6["6 · d=3"]
    N4 --- N5["5 · d=3"]
    N5 --- N6
    N6 --- N7["7 · d=4"]
    N6 --- N8["8 · d=4"]
    N7 --- N8
```

| Pop | Queue after pop | Newly accepted neighbors | Queue after enqueue | Distance changes |
|---:|---|---|---|---|
| start | — | source `0` | `[0]` | `d[0]=0` |
| `0` | `[]` | `1,3` | `[1,3]` | `d[1]=d[3]=1` |
| `1` | `[3]` | `2` | `[3,2]` | `d[2]=2` |
| `3` | `[2]` | `4` | `[2,4]` | `d[4]=2` |
| `2` | `[4]` | `6` | `[4,6]` | `d[6]=3` |
| `4` | `[6]` | `5` | `[6,5]` | `d[5]=3` |
| `6` | `[5]` | `7,8`; `5` is already claimed | `[5,7,8]` | `d[7]=d[8]=4` |
| `5,7,8` | drains to `[]` | none | `[]` | unchanged |

The edge `5-6` demonstrates the invariant doing real work: although `5` is still queued when `6` is processed, it already owns distance `3`. The discovery-time assignment prevents a duplicate queue entry and preserves the first-discovery proof.

### Java implementation / template

```java
static int[] unitWeightDistances(int vertices, int[][] edges, int source) {
    if (vertices <= 0 || edges == null || source < 0 || source >= vertices) {
        throw new IllegalArgumentException("invalid graph/source");
    }
    List<List<Integer>> graph = new ArrayList<>(vertices);
    for (int vertex = 0; vertex < vertices; vertex++) graph.add(new ArrayList<>());
    for (int[] edge : edges) {
        if (edge == null || edge.length != 2
                || edge[0] < 0 || edge[0] >= vertices
                || edge[1] < 0 || edge[1] >= vertices) {
            throw new IllegalArgumentException("edge must be [u,v] inside 0..V-1");
        }
        graph.get(edge[0]).add(edge[1]);
        graph.get(edge[1]).add(edge[0]);
    }

    int[] distance = new int[vertices];
    Arrays.fill(distance, -1);
    Deque<Integer> queue = new ArrayDeque<>();
    distance[source] = 0;
    queue.addLast(source);
    while (!queue.isEmpty()) {
        int vertex = queue.removeFirst();
        for (int neighbor : graph.get(vertex)) {
            if (distance[neighbor] != -1) continue;
            distance[neighbor] = distance[vertex] + 1;
            queue.addLast(neighbor);
        }
    }
    return distance;
}
```

Executable checks: [`GraphUnitWeightShortestPathContracts.java`](../java/GraphUnitWeightShortestPathContracts.java)

### Key line to highlight

`distance[neighbor] = distance[vertex] + 1` must occur **before** `queue.addLast(neighbor)`. The distance array is both answer and visited state: claiming a vertex at enqueue time guarantees one queue entry. Marking at dequeue time lets two parents in the same layer enqueue it repeatedly and destroys the clean “queue contains discovered, not-yet-processed vertices” invariant.

### Correctness checklist

1. Initially the source is the only discovered vertex, with exact distance `0`.
2. FIFO order processes all distance-`d` vertices before any distance-`d+1` vertex.
3. When an unseen neighbor is discovered from `u`, the edge gives a path of length `distance[u]+1`.
4. A shorter path to that neighbor would end at a vertex from an earlier layer; that predecessor would already have discovered it. Therefore first discovery is shortest.
5. Discovery-time assignment prevents later equal-or-longer routes from changing or rescheduling the vertex, while still scanning all its incident edges once when popped.
6. Every vertex connected to the source has some finite shortest path; induction along that path discovers it. A vertex left at `-1` therefore has no source path.

### Boundary conditions

- One vertex and no edges returns `[0]`; other valid vertices in an edgeless graph remain `-1`.
- A self-loop returns to an already discovered vertex. Parallel edges repeat a constant-time check but do not create duplicate queue entries.
- Disconnected components outside the source component remain `-1`; there is no outer component loop.
- Any valid vertex may be the source. Do not silently hard-code `0` outside a judge adapter.
- Each input row is one undirected edge, so both adjacency directions are required—even if the row order happens to point toward the source.
- The result depends on connectivity and edge count, not adjacency order. Only a separately requested parent/path tie-break would need deterministic neighbor ordering.
- The caller retains ownership of `edges`; validation and adjacency construction read it without sorting or rewriting it.
- Reject null edges, row widths other than two, invalid endpoints, nonpositive `V`, and invalid sources.
- An `int` distance is safe: a shortest simple path in a `V`-vertex unweighted graph uses at most `V-1` edges.
- If costs stop being equal, first-discovery BFS is no longer justified; choose 0-1 BFS, Dijkstra, Bellman–Ford, or DAG relaxation from the weight contract.

### Complexity — derive it instead of memorizing it

Building adjacency costs `O(V+E)` and stores two entries per edge occurrence. Discovery-time marking enqueues each vertex at most once; popping vertices scans each stored adjacency entry once, including parallel edges and the two stored entries of a self-loop. Total time is `O(V+E)`. Adjacency uses `O(V+E)` space, while distance and queue use `O(V)`; the returned distance array is output.

### Memoization / repeated-work note

`distance[v] != -1` is the memoized fact “the shortest layer for `v` is already known.” Equal edge costs make that fact final on first discovery, so no heap, repeated relaxation, or separate visited array is needed.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected G-28 source supplies the all-destinations unit-weight contract, two compact examples and the FIFO warning. Three earlier Markdown editions and the parsed DOCX repeat the same Q2 layer diagram, enqueue-time distance assignment and three-row trace. This card retains that useful invariant without copying an older guide or creating a duplicate; the exact ownership/validation contract, four adversarial examples, proof, certificate checks and independent randomized oracle are repository additions.

- [Take U Forward practice — Shortest path in an undirected graph with unit weights](https://takeuforward.org/practice/dsa/shortest-path-in-undirected-graph-with-unit-weights) — full-array source-`0` judge contract, official sample and `-1` unreachable convention.
- [Take U Forward — Shortest Path in an Unweighted Undirected Graph Using BFS](https://takeuforward.org/blogs/data-structure-and-algorithm/shortest-path-in-an-unweighted-undirected-graph-using-bfs) — explicit-source formulation and level-order argument.
- [GeeksforGeeks — Shortest Path in an Undirected and Unweighted Graph](https://www.geeksforgeeks.org/dsa/shortest-path-in-undirected-graph-having-unit-distance/) — independently maintained single-destination variant and exponential simple-path baseline.
- [Princeton Algorithms 4/e — `BreadthFirstPaths`](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/BreadthFirstPaths.html) — independent undirected shortest-edge-count implementation and `Theta(V+E)` construction bound.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque with amortized constant-time queue-end operations.

### Interview follow-ups and variations

1. Reconstruct one shortest path: store `parent[v]=u` on first discovery, then walk backward from the target.
2. Count shortest paths: keep `ways`; first discovery copies the parent's count, while an edge satisfying `distance[v]==distance[u]+1` adds another shortest-route count.
3. Multiple sources: initialize each source to distance `0` and enqueue each once; the same proof finds distance to the nearest source.
4. Stop at one destination: return when the destination is first discovered (or popped); the layer invariant proves optimality.
5. Directed unit edges: store only `u→v`; the BFS proof is unchanged for source-reachable directed paths.
6. Repeated queries: reuse immutable adjacency. Run BFS per source, cache selected source rows, or precompute all pairs only when graph size/query volume justifies `O(V(V+E))` work and `O(V²)` space.
7. Return lexicographically smallest shortest path: sort adjacency or use an explicit tie rule; distance alone does not need that cost.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-29-word-ladder-i"></a>
## G-29. Word Ladder I

[← G-28](#g-28-shortest-path-in-unit-weight-graph) · [Index](#navigation-and-index) · [G-30 →](#g-30-word-ladder-ii)

### Detailed question understanding

Given `beginWord`, `endWord`, and a dictionary, return the number of **words** in a shortest valid transformation sequence. One move changes exactly one character; every word after the beginning—including `endWord`—must be in the dictionary. Return `0` when no such sequence exists. Thus `hit → hot → dot → dog → cog` has length `5`, not four moves.

The repository method `ladderLength(beginWord, endWord, wordList)` requires non-null, non-empty, equal-length lowercase ASCII words. It accepts duplicate dictionary entries by deduplicating them, never mutates the caller's list, and allows `beginWord` to appear in that list. Common judges promise distinct endpoints and unique entries; as a documented repository extension, equal endpoints return `1` even when the dictionary is empty.

Model only the useful implicit graph: each valid word is a vertex and two vertices share an unweighted edge exactly when their strings differ at one position. Building all `N²` pairwise edges is unnecessary. Generate at most `26L` candidates from a dequeued length-`L` word and retain only unused dictionary members.

### Four requirement-clarifying examples

| # | Input | Result | Contract exposed |
|---:|---|---|---|
| 1 | `begin="hit"`, `end="cog"`, words `hot,dot,dog,lot,log,cog` | `5` via `hit→hot→dot→dog→cog` (also a route through `lot,log`) | answer counts words; BFS may choose either equal shortest route |
| 2 | Same endpoints, words `hot,dot,dog,lot,log` | `0` | the target itself must be in the dictionary |
| 3 | `begin=end="same"`, empty dictionary | `1` | repository extension for an already-complete sequence; common judge constraints exclude it |
| 4 | `begin="red"`, `end="tax"`, words `ted,tex,red,tax,tad,den,rex,pee` | `4`, via `red→ted→tad→tax` or `red→ted→tex→tax` | dictionary order and the chosen equal shortest route do not change the length |

### Pattern recognition

**Primary pattern:** BFS layers

> **KEY INTUITION —** In a unit-cost state graph all states at distance d are processed before d+1, so first discovery is shortest.

### Brute-force / straightforward baseline

Materialize a graph by comparing every pair of dictionary words, connect pairs with Hamming distance one, add the beginning as needed, then run BFS. This is correct and is a useful independent oracle, but pair construction costs `O(N²L)` time and `O(N²)` edges in the worst case. Enumerating transformation sequences directly is worse: cycles permit infinite walks, and even simple-path enumeration can be exponential. The optimized method keeps BFS but generates only possible one-character neighbors.

### Optimized reasoning

1. Validate the equal-length lowercase contract. If the endpoints are equal, return the repository-defined length `1`.
2. Copy `wordList` into `unused`. If `endWord` is absent, no legal sequence can finish, so return `0`. Remove `beginWord` if present.
3. Enqueue `(beginWord,1)`. For each removed state, try every position and every lowercase replacement except the existing character.
4. Construct the candidate string. `unused.remove(candidate)` is both the membership test and the one-time claim. If it succeeds, this is the candidate's first—and therefore shortest—BFS discovery.
5. Return `currentLength+1` when the claimed candidate is the target; otherwise enqueue it. Restore the changed character before moving to the next position. Return `0` if the queue drains.

**Layer invariant:** before any sequence-length-`d+1` state is removed, every reachable dictionary word with shortest sequence length at most `d` has been claimed, and every queued word has its minimum sequence length. Removal from `unused` at discovery time ensures that one word cannot be scheduled by two parents in the same layer.

### Detailed dry run

For Example 1, only useful implicit edges are shown; generated strings absent from `unused` never become graph state.

```mermaid
graph TD
    HIT["hit · 1"] --> HOT["hot · 2"]
    HOT --> DOT["dot · 3"]
    HOT --> LOT["lot · 3"]
    DOT --> DOG["dog · 4"]
    LOT --> LOG["log · 4"]
    DOG --> COG["cog · 5"]
    LOG --> COG
```

| Pop / layer | Queue after pop | Newly claimed from `unused` | Queue after enqueue | Why the claim is final |
|---|---|---|---|---|
| start | — | remove `hit` if present | `[(hit,1)]` | the start sequence contains one word |
| `hit / 1` | `[]` | `hot` | `[(hot,2)]` | every one-edit length-2 state is discovered before length 3 |
| `hot / 2` | `[]` | `dot`, `lot` | `[(dot,3),(lot,3)]` | both are equal-layer states; dictionary order affects only queue order |
| `dot / 3` | `[(lot,3)]` | `dog` | `[(lot,3),(dog,4)]` | `dog` cannot have an undiscovered shorter parent |
| `lot / 3` | `[(dog,4)]` | `log` | `[(dog,4),(log,4)]` | the entire length-3 layer precedes length 4 |
| `dog / 4` | `[(log,4)]` | `cog` | return `5` | first target discovery is a shortest sequence |

If `log` were popped first, it could claim `cog` instead. Immediate removal makes the other parent fail its later `remove("cog")`; Word Ladder I needs only the distance. Word Ladder II must preserve all equal-layer parents and therefore uses a different state policy.

### Java implementation / template

```java
private record Step(String word, int length) {}

static int ladderLength(String beginWord, String endWord, List<String> wordList) {
    validateWords(beginWord, endWord, wordList); // equal length, lowercase, non-null
    if (beginWord.equals(endWord)) return 1;

    Set<String> unused = new HashSet<>(wordList);
    if (!unused.contains(endWord)) return 0;
    unused.remove(beginWord);

    Deque<Step> queue = new ArrayDeque<>();
    queue.addLast(new Step(beginWord, 1));
    while (!queue.isEmpty()) {
        Step current = queue.removeFirst();
        char[] letters = current.word().toCharArray();
        for (int position = 0; position < letters.length; position++) {
            char original = letters[position];
            for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                if (replacement == original) continue;
                letters[position] = replacement;
                String next = new String(letters);
                if (!unused.remove(next)) continue; // membership test + one-time claim
                int nextLength = current.length() + 1;
                if (next.equals(endWord)) return nextLength;
                queue.addLast(new Step(next, nextLength));
            }
            letters[position] = original;
        }
    }
    return 0;
}
```

Executable checks: [`GraphWordLadderContracts.java`](../java/GraphWordLadderContracts.java)

### Key line to highlight

`if (!unused.remove(next)) continue;` combines expected-constant-time membership testing with discovery-time marking. Removing only when dequeued would let `dot` and `lot`, or `dog` and `log`, schedule the same word repeatedly. A separate `contains` followed by `remove` is correct in this single-threaded method but performs two hash operations and makes the claim invariant less explicit.

### Correctness checklist

1. The queue starts with exactly `beginWord` at sequence length `1`, so its stored length is minimal.
2. FIFO order removes all states of length `d` before any state of length `d+1`.
3. Every generated accepted candidate differs at exactly one position and belongs to the dictionary; appending it therefore produces a valid sequence of length `d+1`.
4. If that candidate had a shorter valid sequence, its predecessor would be in an earlier BFS layer and would already have removed it from `unused`. Thus a successful removal fixes its shortest length.
5. A claimed target can be returned immediately because no later queue state has smaller length. If the queue empties, all dictionary states reachable from the beginning have been claimed, so an unclaimed target is unreachable.

### Boundary conditions

- `endWord` absent from the dictionary means `0`; do this check before BFS, except for the documented equal-endpoint extension.
- `beginWord` need not be in the dictionary. If present, remove it before traversal so a cycle cannot rediscover it.
- Duplicate dictionary entries are harmless after the defensive `HashSet` copy; the caller's list remains unchanged.
- All words must be non-null, non-empty, equal length and lowercase ASCII. Parameterize the alphabet instead of silently applying `'a'..'z'` to a Unicode/general-alphabet variant.
- Skip the original replacement character. Even without the skip, the unused-set guard preserves correctness, but the attempt cannot represent a legal one-character change.
- Restore `letters[position]` after trying its replacements; otherwise candidates for the next position may differ in two characters.
- Count words, not moves: the start has length `1`. A move count would be the returned value minus one for a nonempty ladder.
- `int` is safe under normal list-backed contracts: a shortest simple ladder uses at most the number of distinct dictionary words plus the start.
- Immediate one-time claiming is right for one shortest length. It is insufficient for enumerating every shortest sequence, which must retain equal-depth predecessor information.

### Complexity — derive it instead of memorizing it

Let `N` be the number of distinct dictionary words, `L` the word length, and `A=26` the alphabet size. At most `N` dictionary words are claimed and dequeued. Each dequeued word tries `A·L` replacements. In this Java implementation, constructing and hashing each length-`L` candidate costs `O(L)`, so the explicit worst-case bound is **`O(N·A·L²)`**, not merely `O(N·A·L)`. The shorter bound assumes candidate construction/hash work is constant or absorbed by a fixed small `L`.

The unused set, queue, and surviving generated strings occupy `O(N·L)` character storage at peak; the mutable candidate buffer uses `O(L)`. Hash operations are expected constant time after the string's hash is computed, assuming well-dispersed buckets. The baseline explicit pair graph costs `O(N²L)` comparison time before BFS and can store `O(N²)` edges.

### Memoization / repeated-work note

`unused` is the visited structure in negative form: membership means “valid but not yet solved,” and successful removal memoizes the first BFS distance without storing a separate map. For many queries against one immutable dictionary, precompute wildcard buckets such as `h*t → hot,hit`; share the index, but keep per-query distance/visited state. Bidirectional BFS often reduces explored states for one large query while preserving the same unweighted shortest-path argument.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected G-29 source supplies the one-letter rule, target-in-dictionary contract, classic `hit→cog` result and BFS direction. Three earlier Markdown editions and the parsed DOCX repeat the same implicit-word-graph idea, layer trace, lowercase mutation loop and discovery-time removal. This card retains those useful invariants without copying an older guide or creating a duplicate; the ownership/validation extension, four adversarial examples, explicit Java string-cost bound, proof and dual independent randomized oracles are repository additions.

- [Take U Forward — Word Ladder I: Shortest Transformation Length](https://takeuforward.org/blogs/data-structure-and-algorithm/word-ladder) — current statement, BFS construction, discovery-time dictionary removal and explicit `O(N·L·26·L)` Java-like string-cost analysis.
- [Take U Forward practice — Word Ladder I](https://takeuforward.org/practice/dsa/word-ladder-i?subject=dsa-concept-revision) — distinct endpoints, lowercase/equal-length dictionary contract and `0` for no sequence.
- [LeetCode 127 — Word Ladder](https://leetcode.com/problems/word-ladder/) — independent judge contract, classic `hit→cog` examples, unique-word constraints and bidirectional-search classification.
- [Oracle Java 21 — `HashSet`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) — expected constant-time `contains`/`remove` under well-dispersed hashing and deduplicating collection semantics.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) — queue-end operations used by the `ArrayDeque`-backed BFS.

### Interview follow-ups and variations

1. Return one ladder: store a parent when a word is first claimed, then reconstruct from target to beginning.
2. Return every shortest ladder: keep all parents from the preceding layer and delay destructive pruning appropriately; first-parent removal loses valid answers.
3. Bidirectional BFS: expand the smaller frontier from the beginning and target, detect intersection, and combine depths. Both endpoints still need compatible dictionary semantics.
4. Wildcard buckets: index patterns such as `h*t` to enumerate existing neighbors instead of generating all alphabet replacements; clear/mark buckets carefully to avoid repeated scans.
5. Weighted transformations: if substitutions have different costs, FIFO layers no longer prove optimality; use Dijkstra or another algorithm matching the weight contract.
6. General alphabets: accept an explicit finite alphabet or index actual dictionary patterns; do not iterate Java `char` values and pretend that covers Unicode code points.
7. Repeated queries: reuse an immutable wildcard index or connected-component metadata, but use fresh query-local visited state because source and target change.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-30-word-ladder-ii"></a>
## G-30. Word Ladder II

[← G-29](#g-29-word-ladder-i) · [Index](#navigation-and-index) · [G-31 →](#g-31-optimized-word-ladder-ii)

### Detailed question understanding

Given `beginWord`, `endWord`, and a dictionary, return **every shortest** transformation sequence. Consecutive words must differ at exactly one character; every word after the beginning—including the end—must belong to the dictionary. Return an empty outer list if no sequence exists. Output order is not part of the problem contract.

This G-30 lesson deliberately teaches the baseline that places **complete paths** in a FIFO queue. It is correct and exposes the crucial level-removal invariant, but it copies common prefixes and can consume substantial memory. G-31 keeps the same output contract while replacing queued paths with distances/parents and backtracking; do not collapse the two lessons into a duplicate parent-DAG implementation here.

The repository method `findLadders(beginWord, endWord, wordList)` requires non-null, non-empty, equal-length lowercase ASCII words, accepts duplicate list entries by deduplicating them, and never mutates the caller's list. Common judges promise distinct endpoints and unique dictionary entries; as a documented repository extension, equal endpoints return `[[beginWord]]` even when the dictionary is empty.

### Four requirement-clarifying examples

| # | Input | Result, in any order | Contract exposed |
|---:|---|---|---|
| 1 | `begin="hit"`, `end="cog"`, words `hot,dot,dog,lot,log,cog` | `[[hit,hot,dot,dog,cog], [hit,hot,lot,log,cog]]` | both equal-length routes must survive their shared layers |
| 2 | Same endpoints, words `hot,dot,dog,lot,log` | `[]` | the target itself must be in the dictionary |
| 3 | `begin=end="same"`, empty dictionary | `[[same]]` | repository extension for an already-complete sequence; common judge constraints exclude it |
| 4 | `begin="red"`, `end="tax"`, words `ted,tex,red,tax,tad,den,rex,pee` | three length-4 paths: through `ted→tad`, `ted→tex`, and `rex→tex` | several partial paths may merge at one word and still represent distinct answers |

### Pattern recognition

**Primary pattern:** BFS layers

> **KEY INTUITION —** In a unit-cost state graph all states at distance d are processed before d+1, so first discovery is shortest.

### Brute-force / straightforward baseline

An unrestricted DFS can enumerate valid simple transformations, but it does not know the minimum length until it explores all alternatives; the number of paths can be exponential. Running Word Ladder I once, finding only the shortest length, and then trying all sequences of that length repeats the same reachability work. The G-30 baseline instead makes each queue state a complete path, so BFS order both proves minimum length and preserves route history without a separate parent structure.

### Optimized reasoning

1. Validate the word contract. Handle equal endpoints, copy `wordList` into `unused`, reject an absent target, and remove the beginning if present.
2. Enqueue the one-word path `[beginWord]`. For the last word of each removed path, generate every one-character lowercase mutation.
3. If a candidate is still in `unused`, append it to a **new path copy**, enqueue that path, and record the candidate in `usedThisLevel`.
4. When the first path of a larger size is removed, the preceding BFS layer is complete. Only then remove all `usedThisLevel` words from `unused` and clear the level set.
5. The first target path fixes `shortestDepth`. Continue accepting other target paths of exactly that depth, do not expand any path at that depth, and stop before processing a deeper path.

**Why removal is delayed:** suppose `dog` and `log` are both in the same layer and both lead to `cog`. Removing `cog` when `dog` first generates it would erase the equally short route through `log`. Keeping it available until every path in the current layer has generated successors preserves all equal-depth parents. Removing the whole level before the next depth then rejects longer revisits and cycles.

**Queue invariant:** paths are removed in nondecreasing length. At the start of path length `d`, `unused` contains exactly the dictionary words not reached by any path of length at most `d`; words first reached from length-`d` paths remain available to every other length-`d` path and are removed together before length `d+1` expands.

### Detailed dry run

The useful implicit shortest-path DAG for Example 1 has two branches. G-30 does **not** materialize this graph; it emerges from queued path copies.

```mermaid
graph TD
    HIT["hit"] --> HOT["hot"]
    HOT --> DOT["dot"]
    HOT --> LOT["lot"]
    DOT --> DOG["dog"]
    LOT --> LOG["log"]
    DOG --> COG["cog"]
    LOG --> COG
```

| Depth being popped | Representative queue state | Paths generated | Level-boundary removal | Answer state |
|---:|---|---|---|---|
| 1 | `[hit]` | `[hit,hot]` | none yet; `hot` enters `usedThisLevel` | none |
| 2 | `[hit,hot]` | paths ending `dot`, `lot` | remove `{hot}` before expanding depth 2 | none |
| 3 | paths ending `dot`, `lot` | paths ending `dog`, `log` | remove `{dot,lot}` before expanding depth 3 | none |
| 4 | path ending `dog` | `[hit,hot,dot,dog,cog]` | `cog` stays available for every other depth-4 path | none until target path is popped |
| 4 | path ending `log` | `[hit,hot,lot,log,cog]` | still no early deletion of `cog` | none |
| 5 | both target paths | no expansion | remove `{dog,log,cog}` on entry to depth 5 | record both paths; `shortestDepth=5` |

The central mutation is the transition from depth 4 to 5: `cog` is removed only after both depth-4 routes have enqueued it. A later depth-5 non-target path is not expanded once the shortest target depth is known, and any already-enqueued depth-6 path terminates the loop.

### Java implementation / template

```java
static List<List<String>> findLadders(String beginWord, String endWord,
                                      List<String> wordList) {
    validateWords(beginWord, endWord, wordList); // non-null, equal length, lowercase
    List<List<String>> answers = new ArrayList<>();
    if (beginWord.equals(endWord)) {
        answers.add(List.of(beginWord));
        return answers;
    }

    Set<String> unused = new HashSet<>(wordList);
    if (!unused.contains(endWord)) return answers;
    unused.remove(beginWord);

    Deque<List<String>> queue = new ArrayDeque<>();
    queue.addLast(List.of(beginWord));
    Set<String> usedThisLevel = new HashSet<>();
    int currentDepth = 1;
    int shortestDepth = Integer.MAX_VALUE;

    while (!queue.isEmpty()) {
        List<String> path = queue.removeFirst();
        if (path.size() > currentDepth) {
            unused.removeAll(usedThisLevel); // every previous-layer path contributed
            usedThisLevel.clear();
            currentDepth = path.size();
        }
        if (path.size() > shortestDepth) break;

        String word = path.get(path.size() - 1);
        if (word.equals(endWord)) {
            shortestDepth = path.size();
            answers.add(List.copyOf(path));
            continue;
        }
        if (path.size() >= shortestDepth) continue;

        char[] letters = word.toCharArray();
        for (int position = 0; position < letters.length; position++) {
            char original = letters[position];
            for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                if (replacement == original) continue;
                letters[position] = replacement;
                String next = new String(letters);
                if (!unused.contains(next)) continue;
                List<String> nextPath = new ArrayList<>(path);
                nextPath.add(next);
                queue.addLast(nextPath);
                usedThisLevel.add(next);
            }
            letters[position] = original;
        }
    }
    return answers;
}
```

Executable checks: [`GraphWordLadderPathsContracts.java`](../java/GraphWordLadderPathsContracts.java)

### Key line to highlight

`unused.removeAll(usedThisLevel)` belongs at the **depth boundary**, not inside neighbor generation. Immediate removal is correct for G-29's single length but loses equal shortest paths here. Never removing words, by contrast, allows longer cycles and a combinatorial queue explosion.

### Correctness checklist

1. `[beginWord]` is the only length-1 path, and FIFO appends ensure nondecreasing path lengths.
2. Every enqueued extension changes exactly one character and accepts only a dictionary member, so every queued path is valid.
3. During one layer, a newly reached word remains in `unused`; therefore every same-depth path can create its own equal-length extension to that word.
4. At the next layer boundary, bulk removal is safe: any future route to those words is longer, while all shortest predecessor paths have already enqueued their extensions.
5. Consequently the first target path has minimum length. FIFO order places every other target path of that same length before any deeper path, so recording that complete layer returns all and only shortest sequences.
6. Once a deeper path appears, no later path can be shorter or equal, so termination cannot omit a valid answer.

### Boundary conditions

- An absent `endWord` returns `[]`, except for the documented equal-endpoint extension handled first.
- `beginWord` need not be in the dictionary. Remove it if present so a transformation cannot cycle back to the start.
- Duplicate list entries are deduplicated in the internal set; the caller's list remains unchanged and output paths stay unique.
- All words must be non-null, non-empty, equal length and lowercase ASCII. A different alphabet needs an explicit generator.
- Skip the original character and restore it after each position. Failing to restore can create illegal two-character transitions.
- Do not return one arbitrary route. Do not include valid but longer routes after a shortest target depth is known.
- Result ordering is unspecified. Tests should compare sets of sequences unless a platform explicitly imposes order.
- Do not share one mutable `ArrayList` between queue entries; each branch needs its own path snapshot. `List.copyOf` freezes recorded answers.
- This baseline may exceed memory even when the output is manageable because it stores repeated prefixes. That is a design limitation, not a correctness defect; G-31 addresses it.

### Complexity — derive it instead of memorizing it

Let `N` be distinct dictionary words, `L` word length, `A=26`, `K` the shortest sequence length, `P` the number of complete partial paths enqueued before the cutoff, and `S` the number of returned shortest sequences. The baseline cannot be bounded by `N` queue states because the same word may appear at the end of several different path histories.

Each expanded partial path generates `A·L` candidate strings; constructing and hashing a Java length-`L` string costs `O(L)`. Candidate work is therefore `O(P·A·L²)`. Copying each accepted path costs up to `O(K)` references, adding `O(P·K)`; materializing the output costs `O(S·K)` word references. Peak queue storage is `O(P·K)` references plus the referenced strings, while dictionary/level sets use `O(N·L)` character storage. In a highly branching graph, `P` can be exponential—exactly why the next lesson builds a compact shortest-path DAG.

### Memoization / repeated-work note

`unused` memoizes completed BFS layers, but G-30 intentionally does **not** merge equal-depth path histories: two paths ending at `cog` are two answers. The repeated prefixes in those queue entries motivate G-31's distance-and-parent DAG, which memoizes each word's shortest depth while retaining all equal-depth parent edges. For repeated queries, an immutable wildcard-pattern index can share neighbor lookup, but the per-query path/visited state must remain separate.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected G-30 source explicitly identifies this as the complete-path queue baseline and requires level-delayed deletion. Three earlier Markdown editions and the parsed DOCX instead emphasize the parent-DAG optimization that belongs to G-31; their same-layer-parent warning is retained here, but their optimized implementation is not copied into the wrong card or duplicated. The exact ownership/validation contract, four adversarial examples, complete queue trace, Java string/copy cost model, proof and independent explicit-graph oracle are repository additions.

- [Take U Forward practice — Word Ladder II](https://takeuforward.org/practice/dsa/word-ladder-ii?tab=editorial) — current all-shortest-sequences contract, lowercase/equal-length rules, empty-list behavior and order independence.
- [LeetCode 126 — Word Ladder II](https://leetcode.com/problems/word-ladder-ii/) — independent statement, classic two-route example, `beginWord` dictionary exception and bounded total output constraint.
- [Oracle Java 21 — `List`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) — `List.copyOf` snapshot semantics used for recorded paths.
- [Oracle Java 21 — `HashSet`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) — expected constant-time membership/removal under well-dispersed hashing.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque backing FIFO complete-path traversal.

### Interview follow-ups and variations

1. Reduce repeated path copies: BFS records shortest distances and every equal-depth parent, then DFS backtracks from end to beginning—the G-31 lesson.
2. Generate neighbors faster: preindex wildcard patterns such as `h*t`, but avoid rescanning the same bucket without losing same-level parents.
3. Bidirectional search: meeting-frontier parent direction and reconstruction become more delicate because every shortest sequence must be oriented consistently.
4. Count shortest sequences only: store `distance[word]` and `ways[word]`; first discovery copies the parent's count and equal-depth discovery adds to it.
5. Return at most `M` ladders: stop backtracking after a documented cap; do not claim the truncated list contains all answers.
6. Weighted substitutions: FIFO layers no longer define shortest cost. Use an appropriate weighted shortest-path algorithm and retain every equal-optimal predecessor.
7. Dynamic dictionaries: version or rebuild the wildcard index; mixing query state across dictionary revisions can create invalid paths.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-31-optimized-word-ladder-ii"></a>
## G-31. Optimized Word Ladder II

[← G-30](#g-30-word-ladder-ii) · [Index](#navigation-and-index) · [G-32 →](#g-32-dijkstra-priority-queue)

### Detailed question understanding

Return every shortest transformation sequence from `beginWord` to `endWord`, where each step changes exactly one lowercase letter and every word after the beginning belongs to the dictionary. Return `[]` when the target cannot be reached; sequence order is unspecified.

G-31 keeps G-30's output contract but changes the internal state. BFS queues each **word once at its shortest distance**, records every predecessor that reaches it at that same distance, and then backtracks through the resulting shortest-path DAG. It must not queue complete path copies again.

The repository method requires non-null, non-empty, equal-length lowercase ASCII words, accepts duplicate list entries by deduplicating them, and does not mutate the caller's list. Common judges require distinct endpoints and unique list entries; this guide's documented extension returns `[[beginWord]]` for equal endpoints even with an empty dictionary.

### Four requirement-clarifying examples

| # | Input | Result, in any order | Contract exposed |
|---:|---|---|---|
| 1 | `hit → cog`, words `hot,dot,dog,lot,log,cog` | two length-5 ladders through `dot→dog` and `lot→log` | equal-distance parents of `cog` must both survive |
| 2 | `aaa → bbb`, words `aab,aba,abb,bba,bbb` | three paths: through `aab→abb`, `aba→abb`, and `aba→bba` | one DAG node may have several parents and several routes may merge again at the target |
| 3 | `hit → cog`, words `hot,dot,dog,lot,log` | `[]` | the target itself must be in the dictionary |
| 4 | `same → same`, empty dictionary | `[[same]]` | repository extension for an already-complete sequence |

### Pattern recognition

**Primary pattern:** BFS layers

> **KEY INTUITION —** In a unit-cost state graph all states at distance d are processed before d+1, so first discovery is shortest.

### Brute-force / straightforward baseline

G-30's correct baseline queues full paths. If many routes share a prefix or merge at the same word, each queue entry repeats the whole history. A dictionary word may therefore appear at the end of many different queued paths, so frontier memory can grow with the number of partial routes rather than the number of words.

The optimized question is: **what is the minimum reusable history needed to reconstruct every answer?** For a word reached at shortest depth `d`, retain its distance and every predecessor at depth `d-1`; longer arrivals can never participate in a shortest target path.

### Optimized reasoning

1. Deduplicate the dictionary. Handle equal endpoints, then reject an absent target.
2. Set `distance[beginWord]=0` and queue only `beginWord`.
3. For a mutation `next` from a word at distance `d`:
   - if `next` has no distance, assign `d+1`, record the current word as its first parent, and enqueue `next` once;
   - if `distance[next] == d+1`, append the current word as another shortest parent but do **not** enqueue `next` again;
   - otherwise ignore the edge because it goes sideways, backward, or reaches `next` too late.
4. The first discovery of `endWord` fixes `targetDistance`. Continue processing every queued word at depth `targetDistance-1` so all target parents are captured; stop before expanding the target layer.
5. Backtrack from target to beginning through `parents`, adding/removing one word around each recursive branch. Each root-to-target path in the reversed DAG becomes one answer.

**BFS/DAG invariant:** every key in `distance` has its true shortest distance; `parents[v]` contains exactly the processed predecessors `u` with `distance[u]+1=distance[v]`. A word is queued only on first discovery, so repeated prefixes are stored as DAG edges rather than repeated lists.

### Detailed dry run

Example 2 creates this shortest-path DAG:

```mermaid
graph TD
    AAA["aaa"] --> AAB["aab"]
    AAA --> ABA["aba"]
    AAB --> ABB["abb"]
    ABA --> ABB
    ABA --> BBA["bba"]
    ABB --> BBB["bbb"]
    BBA --> BBB
```

| BFS event | Distance action | Parent action | Queue consequence |
|---|---|---|---|
| start at `aaa` | `distance[aaa]=0` | none | enqueue `aaa` |
| `aaa` generates `aab`,`aba` | assign both distance 1 | parent is `aaa` | enqueue each word once |
| `aab` generates `abb` | assign distance 2 | `parents[abb]=[aab]` | enqueue `abb` |
| `aba` also generates `abb` | known distance is the required 2 | append `aba` | do **not** enqueue `abb` again |
| `aba` generates `bba` | assign distance 2 | `parents[bba]=[aba]` | enqueue `bba` |
| `abb` then `bba` generate `bbb` | first assign distance 3, then confirm the same distance | `parents[bbb]=[abb,bba]` | enqueue target once; finish every depth-2 word |
| backtrack from `bbb` | no distance changes | choose each parent recursively | emit three distinct length-4 ladders |

The parent map stores seven shortest edges, not three complete paths with repeated copies of `aaa` and `aba`. The optimization becomes more valuable as the shortest-path DAG shares longer prefixes and suffixes.

### Java implementation / template

```java
static List<List<String>> findLadders(String beginWord, String endWord,
                                      List<String> wordList) {
    validateWords(beginWord, endWord, wordList);
    List<List<String>> answers = new ArrayList<>();
    if (beginWord.equals(endWord)) return List.of(List.of(beginWord));

    Set<String> dictionary = new HashSet<>(wordList);
    if (!dictionary.contains(endWord)) return answers;

    Map<String, Integer> distance = new HashMap<>();
    Map<String, List<String>> parents = new HashMap<>();
    Deque<String> queue = new ArrayDeque<>();
    distance.put(beginWord, 0);
    queue.addLast(beginWord);
    int targetDistance = Integer.MAX_VALUE;

    while (!queue.isEmpty()) {
        String word = queue.removeFirst();
        int currentDistance = distance.get(word);
        if (currentDistance >= targetDistance) break;
        int nextDistance = currentDistance + 1;

        char[] letters = word.toCharArray();
        for (int position = 0; position < letters.length; position++) {
            char original = letters[position];
            for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                if (replacement == original) continue;
                letters[position] = replacement;
                String next = new String(letters);
                if (!dictionary.contains(next)) continue;

                Integer knownDistance = distance.get(next);
                if (knownDistance == null) {
                    distance.put(next, nextDistance);
                    parents.computeIfAbsent(next, ignored -> new ArrayList<>()).add(word);
                    queue.addLast(next);             // exactly once
                    if (next.equals(endWord)) targetDistance = nextDistance;
                } else if (knownDistance == nextDistance) {
                    parents.computeIfAbsent(next, ignored -> new ArrayList<>()).add(word);
                }
            }
            letters[position] = original;
        }
    }

    if (targetDistance != Integer.MAX_VALUE) {
        backtrack(endWord, beginWord, parents, new ArrayDeque<>(), answers);
    }
    return answers;
}

static void backtrack(String word, String beginWord,
                      Map<String, List<String>> parents,
                      Deque<String> path, List<List<String>> answers) {
    path.addFirst(word);
    if (word.equals(beginWord)) {
        answers.add(List.copyOf(path));
    } else {
        for (String parent : parents.getOrDefault(word, List.of())) {
            backtrack(parent, beginWord, parents, path, answers);
        }
    }
    path.removeFirst();
}
```

Executable checks: [`GraphWordLadderOptimizedContracts.java`](../java/GraphWordLadderOptimizedContracts.java)

### Key line to highlight

`else if (knownDistance == nextDistance)` preserves an additional shortest parent without scheduling duplicate BFS work. Replacing it with `knownDistance != null` admits longer/backward edges and can create cycles; omitting it loses valid shortest sequences.

### Correctness checklist

1. The beginning has distance 0, and FIFO processing examines words in nondecreasing distance.
2. First discovery of `v` from depth `d` assigns `d+1`; no unprocessed route can be shorter because every depth below `d` is already complete.
3. Every later predecessor accepted for `v` has depth `d` and therefore creates another route of the same shortest length. All other arrivals are correctly rejected.
4. When the target is first discovered at depth `K`, FIFO order guarantees every word at depth `K-1` is processed before any depth-`K` word is removed, so the complete shortest parent set of the target is recorded.
5. Parent edges always reduce distance by exactly one when traversed backward; the recorded graph is acyclic and every backtracking branch reaches the beginning after exactly `K` steps.
6. Thus backtracking emits only valid shortest ladders. Conversely, every shortest ladder uses only consecutive distance layers, so all of its edges were recorded and its branch is emitted.

### Boundary conditions

- Reject null, empty, unequal-length or non-lowercase inputs under this repository contract.
- Handle equal endpoints before checking target membership; common judge constraints exclude this extension.
- An absent or disconnected target returns `[]`. `beginWord` need not be in the dictionary.
- Deduplicate dictionary entries internally and never mutate `wordList`.
- Restore each mutated character before advancing to the next position; otherwise one edge may change multiple letters.
- Queue a word only on first discovery, but keep every parent whose distance is exactly one smaller.
- Finish the whole predecessor layer after finding the target. Stopping on first target discovery loses other shortest parents.
- Backtracking state must be branch-local through add/recurse/remove. Store a snapshot such as `List.copyOf(path)` in the result.
- Recursive enumeration can be deep and the number of answers can be large; output cost cannot be optimized away.

### Complexity — derive it instead of memorizing it

Let `N` be the number of distinct dictionary words, `L` word length, `A=26`, `R` the number of words expanded before the target cutoff, `D` the number of retained shortest-parent edges, `K` the shortest sequence length and `S` the number of returned sequences.

Each reached word is queued at most once and generates `A·L` candidates. Constructing and hashing a Java length-`L` string costs `O(L)`, so BFS candidate work is `O(R·A·L²)` plus `O(D)` parent appends. Backtracking and copying answers costs `O(S·K)`, which is unavoidable output work.

Dictionary character storage is `O(N·L)`; distances and queue use `O(R)` references/entries; the parent DAG uses `O(D)` references; recursion uses `O(K)`; returned output uses `O(S·K)`. Unlike G-30's `O(P·K)` queue of complete partial paths, the BFS frontier here is bounded by distinct reached words.

### Memoization / repeated-work note

`distance` is the memo table that merges all equal word states while preserving the only future-relevant fact: shortest depth. `parents` retains the alternative histories required for output without copying their common prefixes through BFS. For repeated queries over one immutable dictionary, a wildcard-pattern index can memoize neighbor lookup; distances and parents remain per query.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected G-31 source explicitly requires BFS distances/parents plus DFS backtracking. The three earlier Markdown editions and parsed DOCX independently supply the same shortest-path-DAG invariant and equal-parent warning; their useful implementation pattern is consolidated here rather than creating another guide or leaking it backward into G-30. The exact validation/ownership contract, branch-and-merge example, full trace, Java string-cost model, proof and independent explicit-graph oracle are repository additions.

- [Take U Forward practice — Word Ladder II](https://takeuforward.org/practice/dsa/word-ladder-ii?tab=editorial) — current all-shortest-sequences contract, lowercase/equal-length rules, target membership and order independence.
- [LeetCode 126 — Word Ladder II](https://leetcode.com/problems/word-ladder-ii/) — independent statement, classic two-route example, distinct-endpoint/unique-word constraints and output bound.
- [Oracle Java 21 — `HashMap`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html) — expected map operations and `computeIfAbsent` multi-value-map pattern used for parents.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — resizable deque used for the BFS queue and reversible backtracking path.
- [Oracle Java 21 — `List`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) — `List.copyOf` snapshot semantics for completed answers.

### Interview follow-ups and variations

1. Store forward children instead of parents and backtrack from the beginning; the retained edge condition remains `distance[next]=distance[word]+1`.
2. Count rather than enumerate ladders: accumulate `ways[next]` on equal-distance discoveries and omit parent lists.
3. Preindex wildcard patterns such as `h*t` to trade preprocessing/storage for faster neighbor discovery; consume buckets carefully so equal-layer edges are not lost.
4. Use bidirectional BFS: preserve frontier orientation when recording edges, and finish the entire meeting layer before reconstruction.
5. Cap output at `M`: stop DFS only under an explicit truncation contract; the result no longer represents all shortest sequences.
6. Weighted substitutions: replace BFS with a suitable nonnegative/negative weighted shortest-path method and retain every equal-optimal predecessor.
7. Avoid recursion limits: enumerate the parent DAG with explicit backtracking frames while preserving add/remove path ownership.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-32-dijkstra-priority-queue"></a>
## G-32. Dijkstra — Priority Queue

[← G-31](#g-31-optimized-word-ladder-ii) · [Index](#navigation-and-index) · [G-33 →](#g-33-dijkstra-ordered-set-variant)

### Detailed question understanding

**Problem.** Given a weighted directed or undirected graph, a source `s`, and **non-negative edge weights**, compute the minimum total weight from `s` to every vertex. A vertex that cannot be reached keeps an infinity sentinel (or is converted to `-1` if the platform requires it).

**Repository contract.** Vertices are exactly `0..vertexCount-1`; each edge row is `[from,to,weight]`; parallel edges, self-loops and zero weights are legal; `undirected=true` adds the reverse direction; the source and every endpoint must be in range; weights must be non-negative; the edge table is read-only. A second entry point accepts a caller-owned `List<List<Edge>>`, validates every row and edge, snapshots the rows, and delegates to the same heap core. Results use `long`, reserve `Long.MAX_VALUE` for unreachable vertices and fail with `ArithmeticException` if a reachable sum overflows or equals that reserved sentinel. A judge with bounded `int` weights can use a smaller documented INF, but must not silently wrap a path sum.

Before coding, write:

```text
NODE      = graph vertex
EDGE      = allowed move between vertices
COST      = non-negative edge weight
STATE     = (best-known distance, vertex)
GOAL      = minimum source-to-vertex total cost
```

**Verified source note (refreshed 2026-12-12).** The selected G-32 source identifies the priority-queue variant, the non-negative-weight gate, relaxation and the standard heap bound. Its supplemental dry run at lines 3059–3061 is the same stale-entry boundary already taught by Example 1 and the larger trace below, so it is not added as a redundant fifth example. Instead, its exact three-edge graph is retained as an executable operational certificate. The later explicit-heap pattern at lines 3209–3241 repeats that same state/stale/update loop but contributes a useful `List<List<Edge>>` calling shape. The canonical card retains only that nonduplicate adapter and routes it into the already stronger checked heap core. Take U Forward's current lesson and practice statement independently confirm the min-heap, stale-entry and unreachable-output behavior. The older Graph editions add the useful “heap entries are routes, not unique vertices” warning, but their `int` snippets are not copied because they omit reusable validation and checked `long` arithmetic. The exact ownership/overflow contract, four-case test matrix, full trace, proof and executable oracle below are repository additions.

### Four requirement-clarifying examples

| # | Graph / source | Result | What it teaches |
|---:|---|---|---|
| 1 | `0-1(4), 0-2(1), 2-1(2)`, source 0 | `[0,3,1]` | first discovery is not necessarily final; 1 improves from 4 to 3 |
| 2 | undirected `0-1(1), 0-2(6), 1-2(3)`, source 2 | `[4,3,0]` | an undirected edge must be stored in both directions |
| 3 | directed `0→1(9), 0→1(2), 1→1(0), 1→2(3)` plus isolated 3 | `[0,2,5,INF]` | parallel edges, a zero self-loop and disconnection are all legal |
| 4 | `0→1(5), 0→2(2), 2→1(-4)` | **do not use Dijkstra** | negative edges break the greedy finalization argument |

### Visual model

```mermaid
flowchart LR
    S0((0)) -->|4| S1((1))
    S0 -->|1| S2((2))
    S2 -->|2| S1
    S1 -. "old (4,1) skipped" .-> X[stale heap state]
```

The solid arcs are graph edges. The dotted arc is not an edge: it visualizes the obsolete heap entry left behind after vertex 1 improves from distance 4 to 3.

```text
          4
      0 ------> 1
       \        ^
      1 \       | 2
         v      |
          2 ----+

Initial: dist = [0, INF, INF], pq = [(0,0)]
From 0 : dist = [0, 4, 1],   pq = [(1,2),(4,1)]
From 2 : dist = [0, 3, 1],   pq = [(3,1),(4,1)]
From 1 : settle distance 3
Later  : (4,1) is stale → skip
```

### Pattern recognition

Think **Dijkstra** when all of these are true:

- the question asks for minimum/shortest accumulated cost;
- edge costs are non-negative;
- the graph is not a special easier case such as unit weight (BFS) or a DAG (topological relaxation);
- one source or a small number of sources are involved.

Do **not** reflexively use Dijkstra:

| Situation | Better first thought |
|---|---|
| every edge has cost 1 | BFS |
| costs are only 0 or 1 | 0-1 BFS |
| DAG, even with negative edges | topological-order relaxation |
| arbitrary negative edges | Bellman-Ford |
| all-pairs shortest path, small dense graph | Floyd-Warshall |

> **KEY INTUITION — CHEAPEST FRONTIER FIRST.**  
> The priority queue does not mean “this vertex is permanently finished when first inserted.” It means “among all currently known routes, inspect the cheapest route next.”

### Baseline: repeated minimum scan

The textbook baseline keeps `dist[]` and repeatedly scans all unprocessed vertices to find the minimum tentative distance.

- minimum selection: `O(V)` each time;
- repeated up to `V` times;
- edge relaxation: `O(E)`.

For a dense graph this `O(V² + E)` approach can be reasonable, but on sparse graphs it repeatedly rescans vertices just to answer: **which tentative distance is smallest?**

The heap removes that repeated minimum scan.

### Optimized invariant

`dist[v]` = smallest source-to-`v` distance discovered so far.

Every heap entry `(d,v)` represents a discovered route of length `d`. Because Java's `PriorityQueue` has no decrease-key operation, a better route inserts a **new** pair. The old pair remains in the heap.

Therefore this line matters:

```java
if (cur.d() != dist[cur.u()]) continue;
```

It rejects an outdated route. Without it, correctness can still survive with non-negative weights if relaxations are guarded, but the same adjacency list can be scanned unnecessarily many times.

### Executable stale-skip certificate

The supplemental source graph `0→1(10), 0→2(1), 2→1(1)` finishes with distances `[0,2,1]`. It is deliberately small enough to audit the work, not just the answer:

| Measurement | Exact value | Why |
|---|---:|---|
| heap removals | `4` | `(0,0)`, `(1,2)`, `(2,1)`, then obsolete `(10,1)` |
| non-stale removals | `3` | each reachable vertex is usefully expanded once |
| stale removals | `1` | `(10,1)` no longer matches `dist[1]=2` |
| adjacency scans | `3` | two edges leave `0`, one leaves `2`, and the stale state scans none |

The companion records those counters around the production loop:

```java
pops++;
if (current.distance() != distance[current.vertex()]) {
    stalePops++;
    continue;                         // before adjacency work
}
for (Edge edge : graph.get(current.vertex())) {
    scannedEdges++;
    // checked relaxation
}
```

For every tested non-negative graph, `pops - stalePops` equals the number of reachable vertices, and `scannedEdges` equals the sum of their stored outgoing degrees. Those equalities would fail if an obsolete state rescanned neighbors. They turn the placement of `continue` into a testable complexity contract rather than a stylistic preference.

### Detailed dry run

Graph:

```text
0 --4--> 1 --1--> 3 --3--> 4
 \       ^
  1      |2
   v     |
    2 -- + 
    \5------>3
```

Edges: `0→1(4), 0→2(1), 2→1(2), 1→3(1), 2→3(5), 3→4(3)`.

| Step | pop | important relaxations | dist after step | heap after pushes |
|---:|---|---|---|---|
| 0 | — | initialize source | `[0,∞,∞,∞,∞]` | `(0,0)` |
| 1 | `(0,0)` | 1←4, 2←1 | `[0,4,1,∞,∞]` | `(1,2),(4,1)` |
| 2 | `(1,2)` | 1 improves 4→3; 3←6 | `[0,3,1,6,∞]` | `(3,1),(4,1),(6,3)` |
| 3 | `(3,1)` | 3 improves 6→4 | `[0,3,1,4,∞]` | `(4,1),(4,3),(6,3)` |
| 4 | `(4,1)` | stale: 4 != dist[1]=3 | unchanged | skip |
| 5 | `(4,3)` | 4←7 | `[0,3,1,4,7]` | includes `(7,4)` |
| 6 | `(6,3)` | stale: 6 != dist[3]=4 | unchanged | skip |
| 7 | `(7,4)` | none | final `[0,3,1,4,7]` | empty |

The important observation is that **heap entries are routes, not unique vertices**.

### Java implementation

```java
import java.util.*;

final class DijkstraGuide {
    static final long INF = Long.MAX_VALUE;
    record Edge(int to, long weight) {}
    record State(long distance, int vertex) {}

    static long[] shortestPaths(int vertexCount, long[][] edges,
                                int source, boolean undirected) {
        validate(vertexCount, edges, source);
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int u = 0; u < vertexCount; u++) graph.add(new ArrayList<>());
        for (long[] edge : edges) {
            int from = Math.toIntExact(edge[0]);
            int to = Math.toIntExact(edge[1]);
            graph.get(from).add(new Edge(to, edge[2]));
            if (undirected && from != to) graph.get(to).add(new Edge(from, edge[2]));
        }

        long[] dist = new long[vertexCount];
        Arrays.fill(dist, INF);
        dist[source] = 0L;
        PriorityQueue<State> pq = new PriorityQueue<>(
                Comparator.comparingLong(State::distance)
                        .thenComparingInt(State::vertex));
        pq.offer(new State(0L, source));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            if (cur.distance() != dist[cur.vertex()]) continue; // stale route
            for (Edge edge : graph.get(cur.vertex())) {
                long candidate = Math.addExact(cur.distance(), edge.weight());
                if (candidate == INF) {
                    throw new ArithmeticException("reserved unreachable sentinel");
                }
                if (candidate < dist[edge.to()]) {
                    dist[edge.to()] = candidate;
                    pq.offer(new State(candidate, edge.to()));
                }
            }
        }
        return dist;
    }

    private static void validate(int n, long[][] edges, int source) {
        if (n <= 0 || source < 0 || source >= n || edges == null) {
            throw new IllegalArgumentException("invalid graph/source");
        }
        for (long[] edge : edges) {
            if (edge == null || edge.length != 3
                    || edge[0] < 0 || edge[0] >= n
                    || edge[1] < 0 || edge[1] >= n
                    || edge[2] < 0) {
                throw new IllegalArgumentException("invalid [from,to,weight]");
            }
        }
    }
}
```

Executable checks: [`GraphDijkstraPriorityQueueContracts.java`](../java/GraphDijkstraPriorityQueueContracts.java)

#### Adjacency-list adapter without a second Dijkstra

The selected pattern-library snippet receives `List<List<Edge>>` directly. That shape is useful when a caller has already built the graph, but copying its complete loop would create two Dijkstra implementations that could drift. The companion therefore validates and snapshots the caller-owned rows, then calls the same private heap core as the edge-table overload:

```java
static long[] shortestPaths(List<List<Edge>> graph, int source) {
    return runAdjacency(validatedAdjacencyCopy(graph, source), source).distance();
}
```

The adapter's boundary is exact:

| # | Adjacency input | Outcome | Contract exposed |
|---:|---|---|---|
| 1 | `0:[(1,10),(2,1)]`, `2:[(1,1)]`, source 0 | `[0,2,1]` | preserves the selected source's useful calling shape and stale-entry fixture |
| 2 | parallel `0→1(9), 0→1(2)`, self-loop `1→1(0)`, `1→2(3)`, isolated 3 | `[0,2,5,INF]` | legal multigraph structure is retained; row order is not semantic |
| 3 | a null row, null edge, or destination outside `0..V-1` | reject before the heap runs | malformed ownership boundaries do not become late indexing failures |
| 4 | any negative weight | reject before the heap runs | an adapter cannot weaken Dijkstra's non-negative-weight proof obligation |

```mermaid
flowchart TD
    A[edge table] --> V[validate and build]
    B[caller adjacency] --> S[validate and snapshot]
    V --> H[one checked heap core]
    S --> H
    H --> D[distance array]
```

Snapshotting is deliberate: neither the outer list nor any row is modified, and the core sees a stable private representation. `Edge` is an immutable record, so copying row membership is sufficient. This is a read-only ownership guarantee, not a promise to support concurrent mutation while the snapshot itself is being created.

The executable companion compares both entry points with independent repeated edge relaxation, checks input nonmutation and edge-order invariance, applies a positive-weight scaling metamorphic property, and verifies the operational stale-skip certificate. Its fail-closed overflow policy is intentionally stronger than the bounded judge snippets in the source editions.

### Why Dijkstra is correct

**Invariant.** When a non-stale pair `(d,u)` is the minimum heap entry, `d = dist[u]` is the true shortest distance to `u`.

Suppose there were a shorter undiscovered path to `u`. Walk along that path from the source and find the first vertex `y` not yet reached with its final shortest distance; let `x` be its predecessor. The prefix to `x` has already been available for relaxation. Because the edge `x→y` is non-negative, the candidate for `y` cannot exceed the total hypothetical shorter path to `u`. That candidate would therefore have priority no worse than `u`, contradicting that `u` was the smallest valid heap state. The argument fails with negative edges because a later edge could reduce the path below a vertex already chosen greedily.

### Complexity — derive it

Using adjacency lists and lazy heap updates:

- every adjacency entry is examined when its source is processed from a valid state;
- every successful relaxation can push one heap entry;
- there are at most `O(E)` successful edge relaxations/pushes;
- each heap push/pop costs `O(log E)`, commonly written `O(log V)` for standard simple-graph bounds.

So the usual bound is **`O((V+E) log V)`**, often simplified to **`O(E log V)`** for a connected graph. Storage is **`O(V+E)`** for graph, distance array, and heap entries.

### Boundary conditions and common mistakes

- **Negative edge:** switch algorithms; Dijkstra's proof no longer applies.
- **Disconnected vertex:** leave as INF, then translate to `-1` only if required by the problem.
- **Large path sums:** use `long` and checked addition. Reserving an infinity sentinel requires rejecting a real sum equal to that sentinel.
- **Stale heap entries:** skip them before scanning neighbors.
- **Undirected graph:** add both directions; directed graph: add only the stated direction.
- **Multiple equal shortest paths:** distance alone is unchanged; if the question asks for counts, maintain `ways[]`.
- **Path reconstruction:** maintain `parent[v]=u` on a strict improvement.
- **Early exit:** safe when the target is popped as the smallest **non-stale** state under Dijkstra's assumptions.

### Memoization / repeated-work note

This is not recursive memoization, but `dist[]` is reusable solved-state knowledge: a relaxation is accepted only if it improves the best known state. The stale-entry check prevents obsolete routes from repeating adjacency work. For repeated shortest-path queries from the **same source**, cache the computed `dist[]`; for many different sources, reconsider whether an all-pairs strategy or preprocessing fits the constraints.

> **MEMORY TRICK —** **POP CHEAPEST → SKIP STALE → RELAX NEIGHBORS.**

### Source consolidation and current primary references

Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`. The original G-32 card at source lines 1750–1800 and supplemental stale-entry dry run at lines 3059–3061 were already promoted. This pass compares only the explicit-heap pattern at lines 3209–3241: its state record, stale check and update-before-enqueue rule were already canonical, so only its adjacency-list calling shape is retained as a validated adapter. The immutable snapshot, shared-core structure, exact fixture, counter instrumentation and operational laws are repository additions.

The companion now runs 33 deterministic groups plus 20,000 seeded graphs and 120,000 independent distance-oracle, edge-table nonmutation, adjacency-adapter parity/nonmutation, operational-certificate, edge-order and positive-scaling checks.

- [Take U Forward — Dijkstra's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/dijkstras-algorithm) — current baseline/heap comparison, stale-entry rule, Java implementation and complexity.
- [Take U Forward practice — Dijkstra's algorithm](https://takeuforward.org/practice/dsa/dijkstra%27s-algorithm?tab=editorial) — exact undirected edge-table statement, constraints, samples and unreachable convention.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — comparator ordering, least-element head and logarithmic `offer`/`poll` operations; iteration order is not heap order.
- [Oracle Java 21 — `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(long,long)) — checked `long` addition and overflow exception contract.
- [Oracle Java 21 — `List`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) — list indexing and unmodifiable-copy semantics relevant when adapting the edge-table builder to collection inputs.

### Interview follow-ups and variations

1. Return the actual path: add a parent array and reverse the parent chain.
2. Count shortest paths: keep `ways[v]`; replace on shorter distance, add on equal distance.
3. Minimum-effort / minimax path: change the path-combine operation from sum to `max`.
4. Multi-source Dijkstra: seed every source with distance 0.
5. Why ordinary FIFO queue is insufficient: weighted discoveries are not ordered by total cost.
6. Compare with BFS, 0-1 BFS, DAG relaxation, Bellman-Ford, and Floyd-Warshall.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-33-dijkstra-ordered-set-variant"></a>
## G-33. Dijkstra — Ordered Set Variant

[← G-32](#g-32-dijkstra-priority-queue) · [Index](#navigation-and-index) · [G-34 →](#g-34-why-ordinary-queue-fails-for-weighted-shortest-path)

### Detailed question understanding

Implement Dijkstra with an **ordered set** instead of a heap. The algorithm still needs the unsettled state with minimum tentative distance, but a set also supports removing the exact old `(distance, vertex)` pair before inserting an improvement. That is genuine decrease-key emulation: at most one frontier state represents each unsettled vertex.

The repository method `shortestPaths(vertexCount, edges, source, undirected)` accepts a non-empty vertex domain `0..V-1` and a non-null edge table whose rows are exactly `[from,to,weight]`. Weights must be non-negative `long` values. A directed call stores `from→to`; an undirected call stores both directions, except that one self-loop is stored once. Parallel edges, zero-weight edges and self-loops are legal. The caller's table is read-only. The result is a fresh `long[V]`; unreachable vertices retain the documented sentinel `Long.MAX_VALUE` (`INF`). Because that value is reserved, a reachable path equal to it, or any overflowing sum, is rejected rather than confused with unreachable.

### Four requirement-clarifying examples

| # | Input / setup | Exact result | Contract exposed |
|---:|---|---|---|
| 1 | directed, source `0`: `0→1(4), 0→2(1), 2→1(2)` | `[0,3,1]` | discovering distance `3` erases `(4,1)` before inserting `(3,1)` |
| 2 | directed, source `0`: `0→1(5), 0→2(5)` | `[0,5,5]` | `(5,1)` and `(5,2)` must coexist; distance-only comparison loses one vertex |
| 3 | undirected, source `2`: `0-1(1), 0-2(6), 1-2(3)` | `[4,3,0]` | the flag changes ownership of every non-loop edge; source need not be `0` |
| 4 | any row with weight `-1` | reject with `IllegalArgumentException` | Dijkstra's settled-minimum proof requires non-negative edges |

### Pattern recognition

**Primary pattern:** best-first shortest path with explicit frontier replacement

> **KEY INTUITION —** The `TreeSet` contains exactly one `(best known distance, vertex)` state for every discovered but unsettled vertex. Remove the old state before changing that vertex's distance.

### Brute-force / straightforward baseline

Keep only `distance[]` and repeatedly scan every unsettled vertex to find the smallest tentative value, then relax its outgoing edges. This textbook array implementation is correct for non-negative weights and useful as a conceptual baseline, but the `V` minimum scans cost `O(V²)` before edge scanning. Enumerating paths is not a useful baseline: a cyclic graph has infinitely many walks and exponentially many simple paths.

A priority queue avoids full scans but Java's `PriorityQueue` has no indexed decrease-key. The usual solution inserts the improvement and later skips the stale pair. An ordered set makes the alternative policy explicit: locate and erase the exact old pair in `O(log V)`, then add its replacement in `O(log V)`.

### Optimized reasoning

1. Validate the full contract and build a defensive adjacency list. Initialize every distance to `INF`, set the source to `0`, and add `(0,source)` to a `TreeSet` ordered first by distance and then by vertex.
2. Remove `frontier.pollFirst()`. It is the discovered unsettled vertex with minimum tentative distance. Non-negative weights imply no later path can improve it, so it is now settled.
3. For each outgoing edge `u→v(w)`, compute `candidate = Math.addExact(distance[u],w)`. Reject the reserved `INF` result.
4. If `candidate < distance[v]`, remove `State(distance[v],v)` when the old value is finite, set the new distance, and add `State(candidate,v)`.
5. When the set empties, no discovered unsettled vertex remains; finite entries are shortest distances and remaining `INF` entries are unreachable.

**Comparator rule:** `distance` alone is not a total identity for a state. A `TreeSet` treats `compare(a,b)==0` as set equality, so the comparator must tie-break on `vertex`. With `distance` then `vertex`, comparison is consistent with the two-component record's equality and both `(5,1)` and `(5,2)` survive.

**Frontier invariant:** immediately before each `pollFirst`, the set contains exactly `State(distance[v],v)` for every discovered unsettled vertex `v`, and no state for any settled or unreachable vertex. Therefore no stale-state guard is needed. If old states are intentionally left in the set, add the same stale check as heap Dijkstra—but that is lazy duplication, not the ordered-set decrease-key variant.

### Detailed dry run

Example 1 exposes the one operation that differs from heap Dijkstra.

```mermaid
flowchart TD
    A["frontier {(0,0)}"] --> B["settle 0; add (4,1) and (1,2)"]
    B --> C["settle 2; candidate for 1 is 3"]
    C --> D["erase (4,1); add (3,1)"]
    D --> E["settle 1; result [0,3,1]"]
```

| Step | Removed minimum | Relaxation | Frontier after the step | `distance` | Why the invariant holds |
|---:|---|---|---|---|---|
| 0 | — | seed source | `{(0,0)}` | `[0,INF,INF]` | source is the only discovered unsettled vertex |
| 1 | `(0,0)` | `0→1(4)`, `0→2(1)` | `{(1,2),(4,1)}` | `[0,4,1]` | each discovered unsettled vertex has one exact state |
| 2a | `(1,2)` | `2→1(2)` gives `3<4` | temporarily `{(4,1)}` | `[0,4,1]` | old distance still matches old state before mutation |
| 2b | — | erase `(4,1)`, assign `3`, add `(3,1)` | `{(3,1)}` | `[0,3,1]` | replacement is atomic from the invariant's perspective |
| 3 | `(3,1)` | no improvement | `{}` | `[0,3,1]` | every reachable vertex is settled |

For Example 2, after settling `0`, the frontier is `{(5,1),(5,2)}`. A comparator over distance alone would report those records equal, refuse the second insertion, and leave vertex `2` undiscovered despite its finite distance.

### Java implementation / template

```java
private record Edge(int to, long weight) {}
private record State(long distance, int vertex) {}

private static final long INF = Long.MAX_VALUE;
private static final Comparator<State> STATE_ORDER =
        Comparator.comparingLong(State::distance)
                .thenComparingInt(State::vertex);

static long[] shortestPaths(int vertexCount, long[][] edges, int source,
                            boolean undirected) {
    validate(vertexCount, edges, source);
    List<List<Edge>> graph = new ArrayList<>(vertexCount);
    for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
    for (long[] edge : edges) {
        int from = Math.toIntExact(edge[0]);
        int to = Math.toIntExact(edge[1]);
        long weight = edge[2];
        graph.get(from).add(new Edge(to, weight));
        if (undirected && from != to) graph.get(to).add(new Edge(from, weight));
    }

    long[] distance = new long[vertexCount];
    Arrays.fill(distance, INF);
    distance[source] = 0L;
    TreeSet<State> frontier = new TreeSet<>(STATE_ORDER);
    frontier.add(new State(0L, source));

    while (!frontier.isEmpty()) {
        State current = frontier.pollFirst();
        for (Edge edge : graph.get(current.vertex())) {
            long candidate = Math.addExact(current.distance(), edge.weight());
            if (candidate == INF) {
                throw new ArithmeticException("Long.MAX_VALUE is reserved for unreachable");
            }
            if (candidate < distance[edge.to()]) {
                if (distance[edge.to()] != INF) {
                    boolean removed = frontier.remove(
                            new State(distance[edge.to()], edge.to()));
                    if (!removed) throw new AssertionError("missing frontier state");
                }
                distance[edge.to()] = candidate;
                frontier.add(new State(candidate, edge.to()));
            }
        }
    }
    return distance;
}
```

`validate` rejects non-positive `vertexCount`, an out-of-range source or endpoint, null/malformed rows, and negative weights. See the executable companion for the complete validator and oracle suite.

Executable checks: [`GraphDijkstraOrderedSetContracts.java`](../java/GraphDijkstraOrderedSetContracts.java)

### Key line to highlight

`frontier.remove(new State(distance[v], v));` must run **before** `distance[v]` changes. The set contains the old pair, not the new one. Reversing those actions searches for a state that is not present, leaves the obsolete pair behind, and breaks the one-state-per-unsettled-vertex invariant.

### Correctness checklist

1. **Initialization:** `distance[source]=0` is the empty-path cost and the frontier contains exactly the source. All other vertices are undiscovered with `INF`, so the frontier invariant holds.
2. **Safe settlement:** let `(d,u)` be the first state. Suppose a shorter path to `u` existed. On that path, take the first unsettled vertex `x` and its settled predecessor `p`. When `p` was settled, relaxation assigned `x` a tentative value no greater than that path prefix, which is no greater than the alleged shorter path to `u` because remaining weights are non-negative. The ordered set would then place `x` before `(d,u)`, a contradiction. Thus `d` is final.
3. **Relaxation preservation:** a non-improving edge changes nothing. For an improvement to unsettled `v`, removing its exact old state and adding the new exact state restores one-to-one correspondence. Strict improvement cannot target an already settled vertex by the safe-settlement argument.
4. **Termination:** each iteration settles one vertex and never reopens it, so there are at most `V` iterations. When the set is empty, every reachable vertex must already have been discovered and settled; otherwise the first edge crossing from settled to reachable-unsettled would have inserted it. Finite values are therefore shortest, while `INF` means unreachable.

### Boundary conditions

- **Comparator identity:** compare both distance and vertex. Subtraction-based comparators such as `(int)(a.distance-b.distance)` can overflow; use `comparingLong` and `thenComparingInt`.
- **Replacement order:** remove the exact finite old pair before assigning the new distance. A failed removal indicates an implementation invariant violation, not a harmless miss.
- **Negative edges:** reject even if a particular negative edge looks unreachable; the method promises a validated Dijkstra domain, not partial validation based on traversal order.
- **Overflow and sentinel collision:** use `Math.addExact`; also reject candidate `Long.MAX_VALUE` because `INF` is reserved. A judge that promises smaller constraints may safely use a bounded sentinel, but its contract must say so.
- **Zero weights, parallel edges and self-loops:** all are valid. Strict `<` prevents equal-cost churn; parallel edges simply compete by relaxation.
- **Disconnected graph:** the set empties with `INF` entries. Do not insert all vertices at `INF`, which would collide with the reserved sentinel and do needless work.
- **Ownership:** never sort or rewrite the caller's edge rows. Build private adjacency lists.
- **Undirected self-loop:** store it once; two copies would remain correct but waste a relaxation.

### Complexity — derive it instead of memorizing it

The set holds at most one state per vertex. Each vertex is removed once; each successful relaxation performs at most one `remove` and one `add`, each `O(log V)`. Every stored adjacency is scanned once when its tail settles. Time is `O((V+E) log V)` and auxiliary space is `O(V+E)` including adjacency, distances and at most `V` frontier states. For an undirected input table with `E` rows, adjacency stores at most `2E` entries, which does not change the bound.

Compared with lazy heap Dijkstra, both standard bounds simplify to `O((V+E) log V)` on ordinary graphs. The set can keep the frontier at `O(V)` instead of retaining up to `O(E)` stale heap records, but balanced-tree nodes, exact deletion and comparator work often have larger constants. Java's `PriorityQueue` is usually the simpler practical choice unless explicit replacement is the point of the lesson or frontier size matters.

### Memoization / repeated-work note

`distance[]` is the reusable certificate: it stores the best route discovered so far and prevents non-improving paths from entering the frontier. This is not recursive memoization. The set is a scheduler keyed by that certificate, and erasing the old key keeps scheduler state synchronized with the array.

> **MEMORY TRICK —** TREE SET = ERASE OLD PAIR, THEN INSERT NEW PAIR.

### Source consolidation and current primary references

The selected G-33 source contributes the ordered-set replacement requirement, equal-tentative-pair example and comparator warning. Three earlier Markdown editions contained no matching ordered-set section, so no inferior generic snippet was copied and no duplicate guide was created. The exact edge-table ownership, sentinel/overflow policy, four adversarial examples, proof and executable randomized oracle are repository additions.

- [Take U Forward — Dijkstra's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/dijkstras-algorithm) — current non-negative edge contract, minimum-frontier rule and stale-record heap comparison.
- [Take U Forward practice — Dijkstra's algorithm](https://takeuforward.org/practice/dsa/dijkstra%27s-algorithm?tab=editorial) — current problem contract and negative-weight boundary.
- [Oracle Java 21 — `TreeSet`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeSet.html) — comparator-defined identity plus guaranteed logarithmic `add`, `remove` and `contains`.
- [Oracle Java 21 — `Comparator`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html) — total-order and equality-consistency requirements.
- [Oracle Java 21 — `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(long,long)) — checked `long` addition.

### Interview follow-ups and variations

1. Compare ordered set with a lazy priority queue: state count, deletion support, asymptotic bounds and practical constants.
2. Reconstruct one shortest path by assigning `parent[v]=u` only on strict improvement; define a tie rule if a particular equal-cost path is required.
3. Count shortest paths: on equality, add route counts without replacing the distance state; use the problem's modulus and confirm zero-weight-cycle semantics.
4. Multi-source Dijkstra: seed every distinct source at distance `0`; the distance-then-vertex comparator retains all of them.
5. Target-only query: stop when the target is polled, because that event settles its shortest distance.
6. Integer weights in `{0,1}`: use 0-1 BFS and a deque for `O(V+E)` time. A DAG permits topological relaxation; negative edges require Bellman-Ford or another compatible algorithm.
7. Dynamic edge updates: one completed Dijkstra run is not automatically reusable. Decreases and insertions may invalidate a whole settled region; choose a dynamic shortest-path method only when update/query volume justifies it.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-34-why-ordinary-queue-fails-for-weighted-shortest-path"></a>
## G-34. Why Ordinary Queue Fails for Weighted Shortest Path

[← G-33](#g-33-dijkstra-ordered-set-variant) · [Index](#navigation-and-index) · [G-35 →](#g-35-shortest-path-with-path-reconstruction)

### Detailed question understanding

This is a **reasoning and complexity lesson**, not a new shortest-path output contract. Explain why Dijkstra schedules tentative states by total distance, why ordinary BFS's first-discovery rule is invalid for arbitrary weights, how lazy duplicate heap entries remain correct, and where the `O((V+E) log V)` shorthand comes from.

Be precise about “queue fails.” A FIFO traversal that marks a weighted vertex final at first discovery is wrong. A FIFO **label-correcting** algorithm that re-enqueues every strict improvement can still converge on non-negative graphs, but it is no longer BFS and loses Dijkstra's settle-once efficiency; its worst case can reach `O(VE)`. The priority queue is preferred because its head is the globally smallest tentative state, exactly the greedy choice justified by non-negative weights.

The executable companion uses the same validated, read-only `[from,to,weight]` table as G‑32/G‑33, `long` distances, `Long.MAX_VALUE` for unreachable, directed/undirected ownership, and checked addition. Its `Run` result adds counters for removals, stale removals, adjacency scans and insertions so the complexity claims are observable.

### Four requirement-clarifying examples

| # | Input / setup | Exact result / observation | Lesson |
|---:|---|---|---|
| 1 | unit edges `0→1,0→2,1→3,2→3` | `[0,1,1,2]` with FIFO BFS or Dijkstra | equal edge costs make queue order nondecreasing in total cost; BFS is simpler `O(V+E)` |
| 2 | `0→1(10),0→2(1),2→1(1)` | visited-once FIFO returns wrong `[0,10,1]`; Dijkstra returns `[0,2,1]` | first discovery is not final when edge costs differ |
| 3 | `0→1(100),0→2(1),2→1(1),1→3(1),2→3(100)` | heap and FIFO label correction both return `[0,2,1,3]`; FIFO scans 6 edges versus heap's 5 | re-enqueueing repairs correctness but repeats downstream work |
| 4 | any negative edge | reject | the minimum-tentative settlement proof and stated complexity contract no longer apply |

### Pattern recognition

**Primary pattern:** frontier order must match path-cost order

> **KEY INTUITION —** BFS orders by number of edges; Dijkstra orders by accumulated weight. Those orders coincide only when the edge-cost contract makes them coincide.

```mermaid
flowchart TD
    A["What are legal edge costs?"] --> B["all equal: FIFO BFS"]
    A --> C["only 0 or 1: deque / 0-1 BFS"]
    A --> D["arbitrary non-negative: min-priority queue"]
    A --> E["negative edges: Bellman-Ford or another compatible method"]
```

### Brute-force / straightforward baseline

Three baselines expose three different costs:

1. **Enumerate paths:** exponential on simple paths and unbounded on walks in cyclic graphs. It ignores the reusable best-known distance.
2. **Array Dijkstra:** keep `settled[]` and linearly scan all vertices for the smallest unsettled distance. Correct for non-negative weights, but `V` minimum scans cost `O(V²)`; edge scans add `O(E)`.
3. **FIFO label correction:** re-enqueue a vertex whenever its label improves. This can compute the same distances for the repository's non-negative domain, but a vertex and all its outgoing edges may be processed repeatedly. It does not support Dijkstra's “the removed minimum is final” proof.

The binary heap replaces the `O(V)` minimum scan with logarithmic scheduling while preserving global tentative-distance order.

### Optimized reasoning

Use the lazy Java `PriorityQueue` policy from G‑32:

1. Initialize `distance[source]=0`, everything else to `INF`, and offer `(0,source)`.
2. Poll the smallest stored pair. If its distance differs from the current array value, it was superseded by a later improvement; skip it **before** scanning adjacency.
3. Otherwise this is the globally smallest current tentative state. Non-negative edges make it safe to settle. Relax every outgoing edge with checked arithmetic.
4. Every strict improvement updates `distance[v]` and offers a new pair. The previous pair, if any, remains but will later fail the stale check.
5. Continue until the heap is empty. Unreachable vertices remain `INF`.

**Heap invariant:** every discovered unsettled vertex has at least one pair in the heap matching its current distance; the heap may also contain older pairs. Therefore the first non-stale pair removed has minimum tentative distance. The stale guard ensures obsolete pairs perform `O(log E)` removal work but never rescan edges.

### Detailed dry run

Example 3 makes the scheduling difference visible. Adjacency order from `0` is `(1,100)` then `(2,1)`.

| Step | FIFO label-correcting frontier / action | Min-heap frontier / action | Consequence |
|---:|---|---|---|
| 0 | queue `[0]` | heap `[(0,0)]` | both start with source distance `0` |
| 1 | remove `0`; enqueue `[1,2]` with labels `100,1` | poll `(0,0)`; heap `[(1,2),(100,1)]` | FIFO preserves discovery order; heap restores cost order |
| 2 | remove `1`; set `d[3]=101`, queue `[2,3]` | poll `(1,2)`; improve `d[1]=2,d[3]=101` | FIFO propagates a route already known to be expensive |
| 3 | remove `2`; improve `d[1]=2`, queue `[3,1]` | poll `(2,1)`; improve `d[3]=3` | heap expands vertex `1` only after its best label is exposed |
| 4 | remove `3` at `101`, then remove `1` and re-enqueue `3` at `3` | poll `(3,3)`; later `(100,1)` and `(101,3)` are stale skips | FIFO repeats vertex `1`'s edge; heap does not rescan stale states |
| final | 6 removals, 6 edge scans | 6 removals, 2 stale skips, 5 edge scans | same distances, different useful work |

The equal removal count in this tiny graph is incidental: heap stale pairs are cheap skips, while every FIFO reprocessing can rescan a high-degree adjacency list. Families of graphs can repeat that work many times.

### Java implementation / template

```java
private record State(long distance, int vertex) {}
private record Run(long[] distance, long removals, long staleRemovals,
                   long edgeScans, long insertions) {}

static Run dijkstra(int vertexCount, long[][] edges, int source,
                    boolean undirected) {
    List<List<Edge>> graph = buildValidated(vertexCount, edges, source, undirected);
    long[] distance = new long[vertexCount];
    Arrays.fill(distance, INF);
    distance[source] = 0L;
    PriorityQueue<State> frontier = new PriorityQueue<>(
            Comparator.comparingLong(State::distance)
                    .thenComparingInt(State::vertex));
    frontier.offer(new State(0L, source));
    long removals = 0, stale = 0, scans = 0, insertions = 1;

    while (!frontier.isEmpty()) {
        State current = frontier.poll();
        removals++;
        if (current.distance() != distance[current.vertex()]) {
            stale++;
            continue; // obsolete pair must not rescan adjacency
        }
        for (Edge edge : graph.get(current.vertex())) {
            scans++;
            long candidate = checkedCandidate(current.distance(), edge.weight());
            if (candidate < distance[edge.to()]) {
                distance[edge.to()] = candidate;
                frontier.offer(new State(candidate, edge.to()));
                insertions++;
            }
        }
    }
    return new Run(distance, removals, stale, scans, insertions);
}
```

The companion also implements the deliberately wrong visited-once FIFO and a correct FIFO label-correcting comparator so the distinctions are tested rather than asserted.

Executable checks: [`GraphDijkstraFrontierTheoryContracts.java`](../java/GraphDijkstraFrontierTheoryContracts.java)

### Key line to highlight

`if (current.distance() != distance[current.vertex()]) continue;` must precede the adjacency loop. Removing the guard does not necessarily change final distances on the non-negative domain, but every obsolete pair can rescan and reattempt all outgoing edges, invalidating the useful-work accounting and causing severe avoidable work.

### Correctness checklist

1. **Initialization:** the source pair represents the empty path of cost `0`; no other vertex is discovered.
2. **Minimum extraction:** after stale pairs are discarded, the polled pair has the least current tentative distance because the heap head is least by `(distance,vertex)`.
3. **Safe settlement:** if a shorter path to `u` existed, take the first unsettled vertex on that path. Its settled predecessor would already have offered a tentative prefix no larger than the alleged route to `u` because remaining weights are non-negative. That prefix would have been removed first, contradiction.
4. **Relaxation:** every offered candidate is a real source-to-neighbor path. Updating only on strict improvement preserves “best discovered path” in `distance[]`; leaving the old pair is safe because the array identifies it later as stale.
5. **Termination:** there is at most one successful relaxation per scanned directed adjacency entry, hence finitely many offers. When the heap empties, every reachable vertex has settled; otherwise the first crossing edge from the settled region would have offered it.

### Boundary conditions

- **Do not say “FIFO is always incorrect.”** First-discovery weighted BFS is incorrect; improvement-driven label correction is a different, potentially much slower algorithm.
- **Unit weights:** ordinary BFS is both correct and asymptotically better. For weights `{0,1}`, use deque-based 0-1 BFS.
- **Negative weights:** this repository contract rejects them. Use Bellman-Ford or another algorithm whose proof matches the domain.
- **Lazy duplicates:** Java `PriorityQueue` lacks indexed decrease-key. Offer the improvement and skip the older pair when polled; `remove(Object)` is linear and is not the desired substitute.
- **Equality:** only strict improvement creates a new pair. Equal-length alternate routes need separate parent/count logic, not another distance update.
- **Overflow and sentinel:** perform `Math.addExact` and reject a candidate equal to reserved `Long.MAX_VALUE`.
- **Disconnected source scope:** unreachable vertices stay `INF`; complexity can be stated over the reachable subgraph, while `O(V+E)` remains a safe whole-input bound.
- **Dense graphs:** `O(V²)` array Dijkstra can be competitive with a heap once `E=Theta(V²)` and constants/locality matter.

### Complexity — derive it instead of memorizing it

For the lazy binary-heap implementation:

| Work | Count | Cost each | Contribution |
|---|---:|---:|---:|
| initialize adjacency/distances | `O(V+E)` | `O(1)` | `O(V+E)` |
| scan outgoing adjacency from non-stale states | at most `O(E)` entries | `O(1)` plus arithmetic | `O(E)` |
| successful relaxations / offers | at most `E` plus the source | `O(log E)` | `O(E log E)` |
| polls, including stale pairs | at most the number offered | `O(log E)` | `O(E log E)` |

Thus the explicit lazy bound is `O((V+E) log E)` time and `O(V+E)` space: adjacency is `O(V+E)`, distances are `O(V)`, and the heap can retain `O(E)` pairs. For simple graphs, `E=O(V²)`, so `log E=O(log V)` and the conventional statement is `O((V+E) log V)`, often shortened to `O(E log V)` for a source-reachable connected graph. Do not drop `V` initialization when isolated vertices are allowed.

An indexed heap with real decrease-key holds `O(V)` frontier records and gives `O((V+E) log V)` directly. Java's ordinary `PriorityQueue` is the lazy variant: Oracle specifies logarithmic `offer` and `poll`, but linear `remove(Object)`.

### Memoization / repeated-work note

`distance[]` is the reusable best-path summary. The heap is a scheduler, not the source of truth: a pair becomes stale precisely when it no longer matches that summary. This separation is what makes lazy decrease-key correct.

> **MEMORY TRICK —** FIFO ORDERS HOPS; DIJKSTRA ORDERS COST.

### Source consolidation and current primary references

The selected G‑34 source defines this as the priority-queue rationale and complexity derivation rather than a new coding problem. The earlier Mermaid and DOCX workbooks contribute the useful stale-pair trace and standard bound; their unchecked compact `int` implementation was not copied, and G‑32's full solution was not duplicated. The weighted-BFS distinction, observable operation counters, exact lazy-heap derivation and independent randomized comparisons are repository additions.

- [Take U Forward — Dijkstra's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/dijkstras-algorithm) — current array-versus-heap approaches, stale-entry policy and explicit lazy-heap complexity.
- [Princeton Algorithms 4/e — Shortest Paths](https://algs4.cs.princeton.edu/44sp/) — non-negative-weight premise and `E log V` Dijkstra proposition.
- [Princeton `LazyDijkstraSP`](https://algs4.cs.princeton.edu/44sp/LazyDijkstraSP.java.html) — lazy heap may grow proportional to `E` instead of `V`.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — least-element head, logarithmic `offer`/`poll`, and linear `remove(Object)`.

### Interview follow-ups and variations

1. Derive the bound for an indexed decrease-key heap versus lazy duplicate entries; state the different frontier-space bounds.
2. Explain exactly why unit weights permit FIFO BFS and `{0,1}` weights permit a deque.
3. Construct a first-discovery FIFO counterexample and then explain why re-enqueueing changes the algorithm rather than repairing BFS.
4. Stop at one target when its non-stale pair is polled; explain why stopping at first discovery is unsafe.
5. Compare an adjacency-matrix `O(V²)` implementation with a heap on dense graphs.
6. Add parents or shortest-path counts without confusing equal distances with strict improvements.
7. Discuss why dynamic edge updates or negative weights invalidate this completed-run proof and require different machinery.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-35-shortest-path-with-path-reconstruction"></a>
## G-35. Shortest Path with Path Reconstruction

[← G-34](#g-34-why-ordinary-queue-fails-for-weighted-shortest-path) · [Index](#navigation-and-index) · [G-36 →](#g-36-shortest-path-in-binary-maze)

### Detailed question understanding

Implement the exact **Take U Forward G‑35 lesson contract**:

- vertices are numbered `1..n`;
- every input row `[u,v,w]` is a positive-weight **undirected** edge;
- source is fixed at `1`, destination is fixed at `n`;
- return `[totalWeight, 1, ..., n]`, or exactly `[-1]` when `n` is unreachable.

This output is not merely a distance. Dijkstra supplies the minimum distance, while `parent[v]` records the predecessor responsible for each strict improvement. Following parents from `n` back to `1`, then reversing, produces the certificate path.

Do not silently substitute the current GeeksforGeeks problem reached by the historical source link: that page now accepts arbitrary `src` and `dest`, returns only vertices, and demands the lexicographically smallest shortest path. That is a related but materially different contract. Under this selected lesson, any minimum-weight route is valid unless a separate tie rule is added.

The executable companion validates the 1-based domain, positive weights, read-only edge ownership, `long` distances, reserved `Long.MAX_VALUE` sentinel and checked addition. Parallel edges and positive self-loops are legal.

### Four requirement-clarifying examples

| # | Input / setup | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `n=5`, edges `1-2(2),2-5(5),2-3(4),1-4(1),4-3(3),3-5(1)` | `[5,1,4,3,5]` | current official sample; first item is weight, not a vertex |
| 2 | `n=2`, no edges | `[-1]` | unreachable has one sentinel item and no partial path |
| 3 | `n=1`, no edges | `[0,1]` | source already equals destination; empty path has weight zero |
| 4 | `n=4`, edges `1-2(7),1-2(1),2-2(5),2-3(1),3-4(2),1-4(9)` | `[4,1,2,3,4]` | the lighter parallel edge wins; a positive self-loop cannot improve a shortest path |

### Pattern recognition

**Primary pattern:** Dijkstra plus one predecessor per strict improvement

> **KEY INTUITION —** `distance[v]` proves the cost; `parent[v]` remembers the edge that achieved that cost.

```mermaid
flowchart LR
    A["1 / d=0"] -->|"1"| B["4 / parent=1"]
    A -->|"2"| C["2 / parent=1"]
    B -->|"3"| D["3 / parent=4"]
    D -->|"1"| E["5 / parent=3"]
    C -. "candidate 7, replaced" .-> E
```

The solid parent edges form the returned route. The dotted edge created an earlier tentative parent for `5`; the later strict improvement replaces it.

### Brute-force / straightforward baseline

Enumerate every simple path from `1` to `n`, sum each path, and retain the lightest. This is a useful correctness oracle on tiny graphs, but the number of simple paths is exponential and each candidate also stores up to `O(V)` vertices.

Running ordinary Dijkstra and returning only `distance[n]` is efficient but incomplete: many paths can share the same numeric total, and a distance array alone does not reveal which edges formed the chosen route. Copying a full path into every heap state repairs the output but causes avoidable copying. One `parent[]` entry per vertex is the minimal reusable history.

### Optimized reasoning

1. Build both directions of every validated edge. Initialize all distances to `INF`, `parent[v]=v`, then set `distance[1]=0` and offer `(0,1)`.
2. Poll the smallest `(storedDistance,vertex)`. Skip it when the stored value differs from `distance[vertex]`; it is a superseded lazy-heap entry.
3. For each incident edge, compute the checked candidate. Only when it is **strictly smaller** update both fields together: `distance[to]=candidate` and `parent[to]=vertex`, then offer the new state.
4. The first non-stale poll of `n` is final because all weights are positive. Stop without scanning outgoing edges from `n`.
5. If `distance[n]` is still `INF`, return `[-1]`. Otherwise walk `n,parent[n],...` until `1`, reverse those vertices, and prepend `distance[n]`.

**Coupled invariant:** whenever `parent[v] != v`, the edge `(parent[v],v)` produced the current finite `distance[v]` at some successful relaxation. A later improvement changes the distance and parent atomically, so the two arrays never describe different candidate routes.

### Detailed dry run

Trace Example 1; omitted entries remain `INF` with self-parent.

| Step | Non-stale poll | Successful updates | Relevant parent state | Heap after updates |
|---:|---|---|---|---|
| 0 | — | `d[1]=0` | `p[1]=1` | `(0,1)` |
| 1 | `(0,1)` | `d[2]=2`, `d[4]=1` | `p[2]=1`, `p[4]=1` | `(1,4),(2,2)` |
| 2 | `(1,4)` | `d[3]=4` | `p[3]=4` | `(2,2),(4,3)` |
| 3 | `(2,2)` | `d[5]=7`; candidate `d[3]=6` loses | `p[5]=2` | `(4,3),(7,5)` |
| 4 | `(4,3)` | improve `d[5]:7→5` | `p[5]:2→3` | `(5,5),(7,5)` |
| 5 | `(5,5)` | destination settled; stop | chain `5←3←4←1` | obsolete `(7,5)` need not be polled |

Reverse the chain to `1,4,3,5` and prepend `d[5]=5`, yielding `[5,1,4,3,5]`.

### Java implementation / template

```java
long[] distance = new long[n + 1];
Arrays.fill(distance, INF);
int[] parent = new int[n + 1];
for (int vertex = 1; vertex <= n; vertex++) parent[vertex] = vertex;
distance[1] = 0L;

PriorityQueue<State> frontier = new PriorityQueue<>(
        Comparator.comparingLong(State::distance)
                .thenComparingInt(State::vertex));
frontier.offer(new State(0L, 1));

while (!frontier.isEmpty()) {
    State current = frontier.poll();
    if (current.distance() != distance[current.vertex()]) continue;
    if (current.vertex() == n) break;

    for (Edge edge : graph.get(current.vertex())) {
        long candidate = checkedCandidate(current.distance(), edge.weight());
        if (candidate < distance[edge.to()]) {
            distance[edge.to()] = candidate;
            parent[edge.to()] = current.vertex();
            frontier.offer(new State(candidate, edge.to()));
        }
    }
}
```

Reconstruction is iterative and guarded by at most `n` parent visits, then the collected list is reversed and prefixed with `distance[n]`.

Executable checks: [`GraphShortestPathReconstructionContracts.java`](../java/GraphShortestPathReconstructionContracts.java)

### Key line to highlight

`parent[edge.to()] = current.vertex();` belongs inside the same strict-improvement branch as the distance assignment. Updating a parent for a losing or equal candidate can disconnect the reconstructed chain from the distance it claims to certify.

### Correctness checklist

1. **Dijkstra distances:** the non-stale heap head is the least tentative distance. With positive weights, once a vertex is polled non-stale, no later route can improve it.
2. **Parent witness:** every parent assignment accompanies a real edge relaxation, so it witnesses the new candidate route. Strict improvements preserve only the best discovered cost.
3. **Chain termination:** for every non-source vertex on the final chain, `distance[parent[v]] < distance[v]` because its connecting edge is positive. Distances therefore decrease while walking backward; the chain cannot cycle and must reach `1`.
4. **Path weight:** expanding the parent equalities along the chain telescopes from `distance[n]` to `distance[1]=0`, so the reconstructed edge weights sum to `distance[n]`.
5. **Optimality:** when `n` is polled non-stale, Dijkstra's settlement proof makes `distance[n]` the global shortest-path weight. The parent witness is therefore a shortest path, and prepending that weight satisfies the exact output contract.

### Boundary conditions

- `n=1` returns `[0,1]` before any edge is needed.
- unreachable `n` returns exactly `[-1]`; do not return `[INF]` or a partial parent chain.
- the selected lesson requires **positive** weights. Zero would not invalidate Dijkstra distances, but it breaks the strict parent-distance descent used by this reconstruction proof and is outside this exact contract; negative weights invalidate Dijkstra.
- parallel edges are legal. A positive self-loop never strictly improves its own vertex.
- use strict `<`. Equal candidates do not replace a parent; this contract permits any shortest route. A lexicographically smallest route needs an explicit tie algorithm, not an undocumented `<=` change.
- the source and destination are fixed at `1` and `n`; do not expose arbitrary endpoints while claiming this exact exercise.
- use checked `long` addition and reserve `Long.MAX_VALUE` for unreachable. The companion rejects a candidate that overflows or collides with the sentinel.
- input rows are read-only; build owned adjacency entries.
- stop only when `n` is **polled non-stale**, never when it is first discovered.

### Complexity — derive it instead of memorizing it

Building the undirected adjacency lists is `O(V+E)`. In the lazy Java heap, each successful relaxation offers a pair and each pair is polled at most once, giving the explicit bound `O((V+E) log E)`; on a simple graph `log E=O(log V)`, yielding the conventional `O((V+E) log V)` statement. Reconstruction visits at most `V` parents and reverses at most `V` vertices, so it adds `O(V)` time.

Adjacency, distances, parents, heap and output require `O(V+E)` space for the lazy implementation. The returned path itself is `O(V)` and is part of the requested output, not avoidable working memory.

### Memoization / repeated-work note

`distance[]` prevents inferior routes from becoming current state; `parent[]` stores only the witness for the current winner. It is not necessary to retain every candidate path or copy a list into the heap.

> **MEMORY TRICK —** RELAX THE COST; REMEMBER THE EDGE.

### Source consolidation and current primary references

The selected source fixes the Take U Forward `1→n`, weight-prefixed output contract. The three earlier Graph workbooks contain no matching Dijkstra-parent section; their Q35 is the unrelated Eulerian-itinerary problem, so none was copied. The historical GeeksforGeeks link now resolves to a different arbitrary-endpoint, path-only, lexicographic contract; it is retained below only to make that drift explicit. The checked-long implementation, parent-chain guard and independent certificate tests are repository additions.

- [Take U Forward — Print Shortest Path](https://takeuforward.org/blogs/data-structure-and-algorithm/print-shortest-path) — current selected lesson contract, parent-array reconstruction, stale-entry handling and complexity.
- [Take U Forward practice — Print Shortest Path](https://takeuforward.org/practice/dsa/print-shortest-path-) — weight-prefixed result and driver-validation note.
- [GeeksforGeeks — current Shortest Path in an Undirected Graph](https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1) — related but incompatible path-only, arbitrary-endpoint, lexicographic variant.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — least-element head and logarithmic `offer`/`poll` operations.

### Interview follow-ups and variations

1. Return only vertices, only distance, or `[weight,path...]`; explain why these are different APIs even with the same Dijkstra run.
2. Support arbitrary `src`/`dest` without smuggling in the fixed `1→n` assumptions.
3. Return the lexicographically smallest shortest path. Explain why heap vertex tie-breaking alone does not generally compare whole path prefixes.
4. Retain every shortest parent and enumerate all shortest routes; describe the output-sensitive cost and possible exponential result count.
5. Reconstruct a route in BFS, DAG relaxation or Bellman–Ford by changing the distance engine while preserving the parent-witness idea.
6. Stop early at destination settlement and prove why discovery-time stopping is unsafe.
7. Handle many path queries: compare repeated Dijkstra, one-source predecessor trees and all-pairs preprocessing.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-36-shortest-path-in-binary-maze"></a>
## G-36. Shortest Path in Binary Maze

[← G-35](#g-35-shortest-path-with-path-reconstruction) · [Index](#navigation-and-index) · [G-37 →](#g-37-path-with-minimum-effort)

### Detailed question understanding

Given a non-empty rectangular `0/1` matrix and 0-based coordinates `source=[row,column]` and `destination=[row,column]`, return the minimum number of **moves** from source to destination under this exact contract:

- `1` means walkable and `0` means blocked;
- one move changes the row or column by one: up, right, down or left;
- source and destination are arbitrary in-bounds cells;
- return `-1` when either endpoint is blocked or no legal route exists;
- valid `source == destination` returns `0` moves.

This is not the similarly named LeetCode binary-matrix problem used by older workbooks: that variant uses a square matrix, `0` as open, eight directions, fixed corners and counts cells rather than moves. Swapping in that code changes all five parts of the contract.

The executable companion rejects null, empty, ragged and non-binary matrices plus malformed/out-of-range coordinates. It keeps the maze and coordinate arrays read-only and stores visitation in a separate distance matrix.

### Four requirement-clarifying examples

| # | Input / setup | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `[[1,1,1,1],[1,1,0,1],[1,1,1,1],[1,1,0,0],[1,0,0,1]]`, source `(0,1)`, destination `(2,2)` | `3` | current official sample; the route contains three edges |
| 2 | `[[1,1],[0,1]]`, `(0,0)→(1,1)` | `2` | diagonal contact is not a move; go right then down |
| 3 | `[[1]]`, `(0,0)→(0,0)` | `0`; for `[[0]]`, `-1` | endpoint eligibility is checked before the same-cell shortcut |
| 4 | `[[1,0,1],[1,0,1],[1,0,1]]`, `(0,0)→(2,2)` | `-1` | a blocked column separates two walkable components |

### Pattern recognition

**Primary pattern:** implicit unweighted graph plus BFS discovery distance

> **KEY INTUITION —** Each walkable cell is a vertex and each legal orthogonal move is a unit edge; BFS therefore visits cells in nondecreasing move count.

```mermaid
flowchart LR
    A["(0,1) d=0"] --> B["(1,1) d=1"]
    B --> C["(2,1) d=2"]
    C --> D["(2,2) d=3"]
    X["(1,2) blocked"]
```

The blocked cell is not a vertex in the implicit graph. No explicit adjacency list is necessary; the four direction offsets generate edges on demand.

### Brute-force / straightforward baseline

A depth-first search can enumerate simple routes while marking and unmarking cells. It eventually finds a minimum if every route is explored, but branching by up to four moves across `R*C` cells is exponential in the worst case. DFS also needs per-path visited state to avoid cycles.

Building a separate graph with one node object per walkable cell and four edges per cell is correct but adds `O(RC)` representation noise. The grid already answers both vertex eligibility and neighbor generation in constant time.

### Optimized reasoning

1. Validate the rectangular binary maze and both coordinates.
2. If either endpoint is `0`, return `-1`. If the two valid coordinates match, return `0`.
3. Fill `distance[][]` with `-1`, set the source to `0`, and append it to a FIFO queue.
4. Remove from the front. For each of four offsets, reject out-of-bounds, blocked or already-discovered cells.
5. Assign `distance[next]=distance[current]+1` **before** appending. That assignment is both the shortest distance and the visited mark.
6. If the newly discovered cell is the destination, return its distance. If the queue empties, return `-1`.

**Queue invariant:** immediately before a removal, every queued cell has its shortest distance assigned, and queue distances are nondecreasing from front to back. Each cell enters at most once.

### Detailed dry run

Trace Example 1 with direction order up, right, down, left:

| Checkpoint | Queue before work | New distance assignments | Why |
|---:|---|---|---|
| 0 | `[(0,1)]` | `d[0][1]=0` | valid source is discovered before enqueue |
| 1 | remove `(0,1)` | `(0,2)=1`, `(1,1)=1`, `(0,0)=1` | all three legal unseen neighbors are one move away |
| 2 | process distance-1 cells | `(0,3)=2`, `(1,0)=2`, `(2,1)=2` | `(1,2)` is blocked; repeats are skipped |
| 3 | remove earlier distance-2 cells | `(1,3)=3`, `(2,0)=3` | BFS has not yet reached the target but cannot skip to distance 4 |
| 4 | remove `(2,1)` | `(2,2)=3`; return `3` | first discovery of destination is globally shortest |

The algorithm counts edges. The displayed route `(0,1)→(1,1)→(2,1)→(2,2)` visits four cells but uses three moves.

### Java implementation / template

```java
int[][] directions = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
int[][] distance = new int[rows][columns];
for (int[] row : distance) Arrays.fill(row, -1);

distance[sourceRow][sourceColumn] = 0;
ArrayDeque<int[]> queue = new ArrayDeque<>();
queue.addLast(new int[]{sourceRow, sourceColumn});

while (!queue.isEmpty()) {
    int[] current = queue.removeFirst();
    for (int[] direction : directions) {
        int nextRow = current[0] + direction[0];
        int nextColumn = current[1] + direction[1];
        if (!inside(nextRow, nextColumn, rows, columns)
                || maze[nextRow][nextColumn] == 0
                || distance[nextRow][nextColumn] != -1) continue;

        distance[nextRow][nextColumn] =
                distance[current[0]][current[1]] + 1;
        if (nextRow == destinationRow && nextColumn == destinationColumn) {
            return distance[nextRow][nextColumn];
        }
        queue.addLast(new int[]{nextRow, nextColumn});
    }
}
```

Executable checks: [`GraphBinaryMazeShortestDistanceContracts.java`](../java/GraphBinaryMazeShortestDistanceContracts.java)

### Key line to highlight

`distance[nextRow][nextColumn] = distance[current[0]][current[1]] + 1;` must happen before queue insertion. Delaying the visited mark until removal permits several parents in the same layer to enqueue the same cell, wasting work and weakening the once-per-cell bound.

### Correctness checklist

1. The valid source is assigned distance `0`, the length of its empty route.
2. Assume a removed cell has shortest distance `d`. Every accepted neighbor has a real route of length `d+1`, so its assigned value is achievable.
3. FIFO processes every distance-`d` cell before any distance-`d+1` cell. If an undiscovered neighbor had a shorter route than `d+1`, its predecessor would have appeared in an earlier layer and discovered it already, contradiction.
4. Marking at discovery preserves the first and therefore shortest value; later routes cannot improve a unit-edge BFS distance.
5. Thus the first destination discovery is its minimum move count. If no discovery occurs before queue exhaustion, every source-reachable walkable cell has been processed, so destination is unreachable.

### Boundary conditions

- validate a non-null, non-empty, rectangular matrix; reject ragged rows and values outside `{0,1}`;
- coordinates are exactly two 0-based integers and must be in bounds;
- check blocked endpoints before the source-equals-destination shortcut;
- only four orthogonal moves are legal; diagonals do not connect components;
- `1` is open and `0` is blocked, the opposite of the common eight-direction variant;
- the answer counts moves, so a valid same-cell query is `0`, not `1`;
- keep the maze read-only; a separate `distance` array makes ownership explicit;
- mark on enqueue, not dequeue;
- arbitrary rectangular dimensions and arbitrary endpoints are part of the contract;
- returning on destination discovery is safe only because every transition costs exactly one.

### Complexity — derive it instead of memorizing it

There are `R*C` possible cells. Each is discovered and enqueued at most once, removed at most once, and checks exactly four offsets. Therefore time is `O(R*C)` rather than `O(R*C*4)` asymptotically.

The distance matrix and worst-case queue each use `O(R*C)` auxiliary space. The maze remains unchanged. A level-counter implementation can avoid storing a distance per cell only by keeping another visited matrix, so its asymptotic space is the same.

### Memoization / repeated-work note

`distance[row][column]` combines the two facts needed later: whether this cell is already claimed and the minimum number of moves used to claim it. A separate Boolean visited matrix would duplicate the first fact.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected source and current primary pages agree on the four-direction, `1`-walkable, arbitrary-endpoint, move-count contract. The older Mermaid/Java/DOCX workbooks instead cover the eight-direction `0`-walkable corner-to-corner variant and mutate their grids; those useful but incompatible materials were not merged. The rectangular validation, read-only ownership and independent whole-grid relaxation/metamorphic checks are repository additions.

- [Take U Forward — Shortest Distance in a Binary Maze Using BFS](https://takeuforward.org/blogs/data-structure-and-algorithm/shortest-distance-binary-maze) — exact movement, eligibility, endpoint and discovery-distance contract.
- [GeeksforGeeks — Shortest Distance in a Binary Maze](https://www.geeksforgeeks.org/problems/shortest-path-in-a-binary-maze-1655453161/1) — current platform statement, constraints and expected `O(R*C)` bounds.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) — FIFO queue equivalence of append-at-tail and remove-from-head operations.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — concrete non-null deque used by the companion.

### Interview follow-ups and variations

1. Change to eight directions, `0`-walkable fixed corners and cell-count length; list every contract change before editing code.
2. Return an actual shortest route by adding parent coordinates and reconstructing as in G‑35.
3. Count the number of shortest routes by combining BFS distance with equal-distance accumulation.
4. Assign costs `0` and `1` to moves and replace FIFO with a deque-based 0-1 BFS.
5. Assign arbitrary non-negative move costs and replace BFS with Dijkstra.
6. Answer many queries on one static maze: compare repeated BFS with component checks and more expensive distance preprocessing.
7. Mutate the grid to mark visited only when the caller explicitly transfers ownership; otherwise preserve it.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-37-path-with-minimum-effort"></a>
## G-37. Path With Minimum Effort

[← G-36](#g-36-shortest-path-in-binary-maze) · [Index](#navigation-and-index) · [G-38 →](#g-38-cheapest-flights-within-k-stops)

### Detailed question understanding

Given a non-empty rectangular integer matrix `heights`, start at `(0,0)` and reach `(rows-1,columns-1)` using only up, right, down or left moves. The cost of one move is the absolute height difference between its two cells. A route's **effort** is the maximum move cost on that route; return the minimum possible effort over all legal routes.

This is a bottleneck objective, not an ordinary shortest-path sum. For edge differences `2,2,2,2`, the route effort is `2`, not `8`. Every cell is reachable in a valid grid because there are no blocked cells, and a one-cell route uses no edges, so its effort is `0`.

The executable companion rejects null, empty and ragged matrices, leaves the input unchanged, and returns `long` so a height difference remains exact even for arbitrary Java `int` values. Under the official `1..10^6` height constraint, the result also fits in `int`.

### Four requirement-clarifying examples

| # | `heights` | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `[[1,2,2],[3,8,2],[5,3,5]]` | `2` | route `1→3→5→3→5` has differences `2,2,2,2`; the shorter-looking top/right route has bottleneck `3` |
| 2 | `[[1,2,3],[3,8,4],[5,3,5]]` | `1` | route `1→2→3→4→5` shows that more moves can produce a smaller bottleneck |
| 3 | `[[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]` | `0` | an all-equal-height route may wind around higher cells without paying positive effort |
| 4 | `[[42]]` | `0` | an empty edge set has bottleneck `0`; no special unreachable value is needed |

### Pattern recognition

**Primary pattern:** minimax / bottleneck Dijkstra on an implicit grid graph

> **KEY INTUITION —** Replace Dijkstra's additive relaxation with `candidate = max(currentEffort, edgeDifference)`; extending a route can never reduce its bottleneck.

```mermaid
flowchart TB
    S["1 start"] -->|2| A["3"]
    A -->|2| B["5"]
    B -->|2| C["3"]
    C -->|2| T["5 target"]
    S -->|1| U["2"]
    U -->|0| V["2"]
    V -->|0| W["2"]
    W -->|3| T
```

The lower branch reaches effort `3`; the longer upper branch reaches effort `2` and wins. Adding edge differences would incorrectly prefer a different objective.

### Brute-force / straightforward baseline

DFS can enumerate all simple top-left-to-bottom-right routes, compute each maximum edge difference and keep the minimum. The grid contains cycles and exponentially many simple routes, so that direct search repeats the same cell under many worse or equivalent bottlenecks.

An independent alternative uses a candidate threshold `k`: BFS/DFS can test whether the target is reachable using only edges of difference at most `k`. Reachability is monotone in `k`, so binary search over `0..maxDifference` costs `O(RC log W)`, where `W` is the height range. The companion instead sorts distinct grid-edge thresholds for its test oracle; production code uses Dijkstra to avoid a numeric-range factor.

### Optimized reasoning

1. Treat each cell as a vertex and each orthogonal adjacency as an undirected edge weighted by the absolute height difference.
2. Let `best[r][c]` be the smallest bottleneck found so far from `(0,0)` to `(r,c)`. Initialize all labels to infinity and the source to `0`.
3. Store `(effort,row,column)` states in a min-heap. Remove the least-effort state; skip it when it no longer equals the cell's current label.
4. For each legal neighbor, compute `edge = abs(height-current - height-next)` and `candidate = max(currentEffort, edge)`.
5. If `candidate` improves the neighbor, record it **before** inserting a new state.
6. Return only when a non-stale destination state is removed. At that moment no unseen route can have a smaller bottleneck.

**Heap invariant:** every queued state certifies a real route with its stored bottleneck, `best` is the smallest certificate discovered for each cell, and the next non-stale removal has the smallest unsettled certificate globally.

### Detailed dry run

Trace Example 1. Coordinates in the heap are shown as `(effort,row,column)`; ties may be removed in either order without changing the answer.

| Checkpoint | Non-stale state removed | Important improvements | Reason |
|---:|---|---|---|
| 0 | `(0,0,0)` | `(0,1)=1`, `(1,0)=2` | source bottleneck is zero; candidate is the first edge difference |
| 1 | `(1,0,1)` | `(0,2)=1`, `(1,1)=6` | path to `(1,1)` currently crosses difference `6` |
| 2 | `(1,0,2)` | `(1,2)=1` | edge `2→2` costs `0`, so the route bottleneck stays `1` |
| 3 | `(1,1,2)` | `(2,2)=3`, `(1,1)=6` unchanged | target certificate `3` is real but not yet final |
| 4 | `(2,1,0)` | `(2,0)=2`, `(1,1)=5` | the gentler lower route improves the center from `6` to `5` |
| 5 | `(2,2,0)` then `(2,2,1)` | `(2,1)=2`, then `(2,2)=2` | route differences `2,2,2,2` reduce target effort to `2` |
| 6 | `(2,2,2)` | return `2` | every remaining heap state has effort at least `2` |

The earlier target state with effort `3` remains in the heap but would be stale if reached; returning when it was *inserted* would have been wrong.

### Java implementation / template

```java
record State(long effort, int row, int column) {}

long[][] best = new long[rows][columns];
for (long[] row : best) Arrays.fill(row, Long.MAX_VALUE);
PriorityQueue<State> frontier = new PriorityQueue<>(
        Comparator.comparingLong(State::effort));

best[0][0] = 0L;
frontier.add(new State(0L, 0, 0));

while (!frontier.isEmpty()) {
    State current = frontier.remove();
    if (current.effort() != best[current.row()][current.column()]) continue;
    if (current.row() == rows - 1 && current.column() == columns - 1) {
        return current.effort();
    }

    for (int[] direction : DIRECTIONS) {
        int nr = current.row() + direction[0];
        int nc = current.column() + direction[1];
        if (!inside(nr, nc, rows, columns)) continue;

        long edge = Math.abs((long) heights[current.row()][current.column()]
                - heights[nr][nc]);
        long candidate = Math.max(current.effort(), edge);
        if (candidate < best[nr][nc]) {
            best[nr][nc] = candidate;
            frontier.add(new State(candidate, nr, nc));
        }
    }
}
```

Executable checks: [`GraphMinimumEffortPathContracts.java`](../java/GraphMinimumEffortPathContracts.java)

### Key line to highlight

`long candidate = Math.max(current.effort(), edge);` changes the path algebra. Addition solves minimum total variation, while `min` would forget a previously expensive step. The outer minimization remains in `candidate < best[nr][nc]`.

### Correctness checklist

1. The source label `0` is achievable by its empty route. Every relaxation appends one real edge to a certified route, so every finite label remains achievable.
2. Extending a route changes its effort from `e` to `max(e,w)`, which is never smaller than `e`. Thus route cost is monotone under extension—the property Dijkstra's greedy order needs.
3. Suppose the least non-stale removed cell `u` had a route with bottleneck smaller than its label. On that route, take the first not-yet-settled cell `x` and its settled predecessor `p`. When `p` was removed, relaxation would have offered `x` a candidate no larger than that route's bottleneck, which is smaller than `u`'s label. Then `x`, not `u`, would have been the least frontier state, a contradiction.
4. Therefore every non-stale removed label is final. When the destination is removed, its label is the minimum route effort; stale entries cannot justify an early return.
5. A valid rectangular grid has an orthogonal route between every pair of cells, so heap exhaustion without reaching the destination is impossible.

### Boundary conditions

- reject null, empty and ragged matrices before reading dimensions;
- a one-cell grid and any all-equal connecting route require effort `0`;
- only four orthogonal moves are legal; diagonal adjacency changes the graph;
- there are no blocked cells or unreachable sentinel in the official contract;
- keep the matrix read-only; `best` owns algorithm state;
- skip stale heap entries and return on non-stale destination **removal**, not insertion;
- compute the difference after widening: `Math.abs((long) a - b)`; `Math.abs(a-b)` can overflow before `abs` runs;
- equal-effort routes need no second insertion because the requested output is only the value;
- arbitrary rectangular dimensions are valid; do not assume a square grid;
- a FIFO queue is insufficient because edge differences are not uniform, although threshold reachability may use BFS.

### Complexity — derive it instead of memorizing it

There are `V=R*C` cells and fewer than `4V` directed neighbor checks, so `E=O(RC)`. A successful relaxation inserts one heap state; each insertion/removal costs `O(log(RC))`. Therefore time is `O(R*C*log(R*C))` and auxiliary space is `O(R*C)` for labels and the heap.

The input matrix is not copied or mutated. Stale states can increase constants, but each arises from a strict improvement caused by an examined edge, so the `O(E)` insertion bound still holds.

### Memoization / repeated-work note

`best[row][column]` is not a Boolean visited mark. A cell may be discovered with effort `6` and later improved to `5` or `2`; the stale-entry equality test identifies which queued certificate still matches current knowledge.

> **MEMORY TRICK —** MINIMIZE THE WORST STEP: `min` outside, `max` along the path.

### Source consolidation and current primary references

The selected source, the three older accessible Graph workbooks and current primary statements agree on the four-direction top-left-to-bottom-right minimax contract. The older diagram and stale-entry insight were retained, but their terse `int` snippet was not copied because it assumes a valid matrix and can overflow for arbitrary Java integers. Rectangular validation, read-only ownership, widened arithmetic and the independent sorted-threshold reachability oracle are repository additions.

- [Take U Forward — Path with Minimum Effort](https://takeuforward.org/blogs/data-structure-and-algorithm/path-with-minimum-effort) — current minimax relaxation, stale-state handling, destination-finalization and complexity.
- [LeetCode 1631 — Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/) — exact endpoints, four-direction movement, route-effort definition, examples and constraints.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — least comparator element at the head and logarithmic insertion/removal operations.
- [Oracle Java 21 — `Math`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) — exact arithmetic APIs and overflow boundary motivating widened subtraction.

### Interview follow-ups and variations

1. Solve by binary-searching an effort threshold and running BFS/DFS; derive `O(RC log W)` and explain when it is preferable.
2. Sort grid edges and use DSU until source and destination connect; relate the answer to the maximum edge on their MST path.
3. Allow diagonal moves; change only neighbor generation and oracle agreement, not the minimax relaxation.
4. Return one minimum-effort route by storing parents on strict improvement and reconstructing at destination finalization.
5. Among minimum-effort routes, minimize steps: use a lexicographic `(effort,steps)` label and comparator.
6. Compare with Swim in Rising Water, where the path metric is the maximum vertex elevation rather than maximum edge difference.
7. Answer many endpoint queries on one static grid via an MST plus path-maximum query structure instead of repeated Dijkstra runs.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-38-cheapest-flights-within-k-stops"></a>
## G-38. Cheapest Flights Within K Stops

[← G-37](#g-37-path-with-minimum-effort) · [Index](#navigation-and-index) · [G-39 →](#g-39-minimum-multiplications-to-reach-end)

### Detailed question understanding

Cities are vertices `0..n-1`. Each triple `[from,to,price]` is one directed flight with a non-negative price. Given `src`, `dst` and `k`, return the minimum total price of a route from source to destination with **at most `k` intermediate stops**; return `-1` when no such route exists.

The counting conversion is the first contract to write down:

`k stops = at most k+1 flights (edges)`.

Thus `k=0` permits only a direct flight. A cheap route with `k+1` intermediate cities is illegal even when its total price beats every legal route. The published problem has positive prices, distinct endpoints and no duplicate directed pair. The reusable companion accepts the safe generalization of zero-price and parallel flights, rejects negative prices and malformed endpoints, leaves `flights` unchanged, and returns `long` so a legal multi-flight sum need not fit in `int`.

### Four requirement-clarifying examples

| # | Input | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `n=4`, `flights=[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]]`, `src=0`, `dst=3`, `k=1` | `700` via `0→1→3` | `0→1→2→3` costs only `400` but has two stops and is illegal |
| 2 | `n=3`, `flights=[[0,1,100],[1,2,100],[0,2,500]]`, `src=0`, `dst=2`, `k=1` | `200` | one stop permits two flights, so the connection beats the direct flight |
| 3 | same graph, but `k=0` | `500` | zero stops means one edge; the `200` route is no longer legal |
| 4 | `n=3`, `flights=[[0,1,5]]`, `src=0`, `dst=2`, `k=1` | `-1` | the stop budget does not create missing connectivity |

### Pattern recognition

**Primary pattern:** bounded-edge shortest path / layered Bellman–Ford

> **KEY INTUITION —** After round `r`, `previous[v]` is the cheapest price to `v` using at most `r` flights. Read only that completed layer while building round `r+1`.

```mermaid
flowchart LR
    S["0 source"] -->|100| A["1"]
    A -->|100| B["2"]
    B -->|100| S
    A -->|600| T["3 target"]
    B -->|200| T
```

With `k=1`, the budget is two edges. `0→1→3` is legal and costs `700`; `0→1→2→3` costs `400` but needs three edges. A city-only cheapest-cost label is not a complete heap state because cost and remaining edge budget can trade off.

### Brute-force / straightforward baseline

Enumerate every directed walk starting at `src`, stop after `k+1` edges, and keep the smallest cost seen at `dst`. This mirrors the contract and is a useful small-input oracle. A visited set must not reject a city globally because revisiting it at a different depth is a different bounded state.

If maximum out-degree is `b`, enumeration may examine `O(b^(k+1))` walks. Cycles make the unbounded version non-terminating, while the edge budget makes this oracle finite but still exponential. Memoizing `(city,edgesLeft)` yields an `O((k+1)E)` dynamic program—the same state space exposed more directly by layered relaxation.

### Optimized reasoning

1. Initialize `previous[src]=0` and every other city to infinity. This is the cheapest price using at most zero flights.
2. Let `R=min(k+1,n-1)`. The request permits `k+1` edges, but with non-negative prices a cheapest route never needs a repeated-vertex cycle, so at most `n-1` edges are useful. At the start of a round, clone `previous` into `current`; the clone retains every route that already uses fewer flights.
3. For each flight `(u,v,w)`, relax `current[v]` from `previous[u]+w`, never from a value written to `current` during this same round.
4. Replace `previous` only after every flight has been scanned. Its meaning advances from “at most `r` flights” to “at most `r+1` flights.” Count whether any label changed during that complete scan.
5. Stop after `R` rounds, or earlier only when an entire completed layer is unchanged. Then convert infinity at `dst` to `-1`; otherwise return the stored price.

**Layer invariant:** before round `r+1`, `previous[v]` equals the minimum cost of every source-to-`v` route using at most `r` edges. `current=previous.clone()` represents not taking a new edge; every relaxation appends exactly one edge to a route from the completed layer.

This is intentionally not an in-place Bellman–Ford pass. If `current[u]` fed another relaxation in the same scan, the answer would depend on flight-array order and one round could consume several edges, violating the stop limit.

**Fixed-point certificate:** labels are componentwise non-increasing from one completed layer to the next because `current` starts as a clone. If one complete round changes nothing, applying the same relaxation operator again has exactly the same inputs and cannot change anything later. Finding `dst` is *not* such a certificate: a later layer may still replace an expensive direct flight with a cheaper multi-flight route.

### Detailed dry run

Trace Example 1. `∞` means unreachable with the completed edge allowance.

| Checkpoint | Completed allowance | `previous=[city0,city1,city2,city3]` | What happened |
|---:|---:|---|---|
| 0 | 0 flights | `[0,∞,∞,∞]` | only the empty route at the source exists |
| 1 | 1 flight | `[0,100,∞,∞]` | `0→1` reads source cost `0`; `1→2` and `1→3` cannot chain from the newly written `100` |
| 2 | 2 flights | `[0,100,200,700]` | both `1→2` and `1→3` read the completed one-flight price `100` |
| answer | at most `k+1=2` flights | destination `700` | stop; the third edge `2→3` is not allowed |

The same input with `k=2` performs a third round and improves city `3` to `400`. The trace also exposes the in-place bug: if the first pass immediately reused the just-written cost of city `1`, edge order could produce `400` despite a two-edge budget.

The executable companion also checks the operational boundary. For `0→4 (100), 0→1→2→3→4 (1 each)` with a four-edge allowance, destination `4` is finite after round 1 but improves only in round 4; early return on first reach would be wrong. Conversely, with only `0→1 (5)` and unreachable destination `3`, round 1 changes city 1, round 2 changes nothing, and the fixed-point certificate safely avoids the remaining permitted scan. A run that completes `q` rounds must report exactly `qE` flight scans.

### Java implementation / template

```java
long[] previous = new long[cityCount];
Arrays.fill(previous, Long.MAX_VALUE);
previous[source] = 0L;

if (source == destination) return 0L;
int usefulEdgeLimit = Math.min(maxStops + 1, cityCount - 1);

for (int edgesAllowed = 1; edgesAllowed <= usefulEdgeLimit; edgesAllowed++) {
    long[] current = previous.clone();
    boolean changed = false;
    for (int[] flight : flights) {
        int from = flight[0];
        int to = flight[1];
        int price = flight[2];
        if (previous[from] == Long.MAX_VALUE) continue;

        long candidate = Math.addExact(previous[from], (long) price);
        if (candidate < current[to]) {
            current[to] = candidate;
            changed = true;
        }
    }
    previous = current;
    if (!changed) break; // whole-layer fixed point, not first reach of dst
}
return previous[destination] == Long.MAX_VALUE
        ? -1L : previous[destination];
```

Executable checks: [`GraphCheapestFlightsWithinStopsContracts.java`](../java/GraphCheapestFlightsWithinStopsContracts.java)

### Key line to highlight

`long[] current = previous.clone();` separates consecutive edge-count layers. The scan reads only `previous[from]` and writes only `current[to]`. Replacing either read with `current[from]` permits a route to use multiple flights in one round and makes the stop guarantee false. The `changed` flag is meaningful only after the whole scan; destination discovery alone cannot justify stopping.

### Correctness checklist

1. **Base layer:** before any round, the empty source route costs `0`; no other city is reachable with zero flights. Therefore `previous` is correct for at most zero edges.
2. **Inductive retention:** cloning preserves every optimum that uses at most `r` edges, covering routes that do not need the new allowance.
3. **Inductive extension:** every route using exactly `r+1` edges ends with some flight `(u,v,w)`. Its prefix uses at most `r` edges, so by the hypothesis `previous[u]` is no more expensive than that prefix. Relaxing every flight offers a cost no greater than this route.
4. Conversely, each finite candidate appends one real flight to a certified at-most-`r`-edge route, so `current` never represents an illegal longer route. Taking minima yields exactly the optimum with at most `r+1` edges.
5. **Simple-path cap:** deleting a repeated-vertex cycle from a non-negative-price walk never increases cost. Therefore some cheapest legal route has at most `n-1` edges, and replacing `k+1` by `min(k+1,n-1)` cannot discard an optimum.
6. **Fixed-point stop:** if one complete round changes no label, the next round applies the same minimum recurrence to the same vector and also changes nothing. Induction makes every later layer identical. Otherwise, after the useful round limit the destination label is the required minimum, and infinity means no legal route exists.

### Boundary conditions

- convert stops to edges exactly once: `maxEdges=k+1`; do not run only `k` rounds;
- with non-negative prices, cap useful work at `n-1` edges; this is a cycle-removal theorem, not a rule for arbitrary negative-price extensions;
- `k=0` still performs one round and permits a direct flight;
- unreachable departure cities must be skipped before arithmetic;
- `src==dst` is `0` in the reusable extension because the empty route is legal, although the published LeetCode constraint makes them distinct;
- retain the previous layer with a clone so “at most” does not become “exactly”;
- never read a value written during the current round;
- stop early only after a complete unchanged layer; do not stop merely because the destination became reachable;
- disconnected destinations return `-1`, not the infinity sentinel;
- parallel flights and zero-price edges remain safe under minimum relaxation; negative prices are rejected by the reusable contract;
- validate every flight triple and 0-based endpoint before indexing;
- keep the input read-only; only distance layers are mutated;
- widen before addition and use `Math.addExact` so overflow is detected rather than wrapped;
- no city-only visited set is valid for heap variants: `(city,edgesUsed)` is the complete state.

### Complexity — derive it instead of memorizing it

Let `R=min(k+1,V-1)`, and let `q<=R` be the rounds actually completed before a fixed point. Each completed round scans all `E` flight triples and clones a `V`-entry layer, so measured work is exactly `qE` edge scans plus `qV` clone entries: `O(q(E+V))`, with worst case `O(R(E+V))`. Under the usual connected-flight focus this is reported as `O(RE)`.

Only two `V`-entry `long` arrays are live at once, so auxiliary space is `O(V)`. The flight input remains unchanged. An expanded-state heap alternative uses `O((k+2)V)` labels and logarithmic frontier operations; it can return early but is more complex than the deterministic layered scan.

### Memoization / repeated-work note

Layering compresses the full DP table `best[edgesAllowed][city]` to two rows because round `r+1` depends only on round `r`. A single city label is safe here only because rounds impose the missing edge dimension externally; it is not permission to use a city-only visited set in Dijkstra.

> **MEMORY TRICK —** READ OLD; WRITE NEW; `K` STOPS MEANS `K+1` ROUNDS.

### Source consolidation and current primary references

The selected corrected source fixes the `k`-stops/`k+1`-edges contract but supplies only two examples and generic frontier guidance. Its Java pattern-library loop at exact lines 3337–3361, source SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3` and section SHA-256 `69f554c1c71e8333d007e692e4333ea6d05e514af63687a7ff80fc86ec219a2f`, agrees with the old-layer/new-layer invariant. It was not copied over the checked-long core; instead, this comparison added the non-negative simple-path round cap, whole-layer fixed-point stop and exact `qE` scan certificate. Three older accessible Markdown workbooks and the corroborating DOCX contain the useful layered Bellman–Ford invariant, diagram and clone-before-scan warning; these were retained without copying their compact unchecked `int` snippet or its mislabeled dry-run columns. The exact validation, widened arithmetic, immutable-input check, exhaustive bounded-walk oracle and edge-order/scaling tests are repository additions.

- [Take U Forward — Cheapest Flights Within K Stops](https://takeuforward.org/blogs/data-structure-and-algorithm/cheapest-flights-within-k-stops) — current directed-flight contract, `k+1` rounds, separate layers and complexity.
- [Take U Forward practice — Cheapest Flight Within K Stops](https://takeuforward.org/practice/dsa/cheapest-flight-within-k-stops) — current examples, constraints and unreachable return value.
- [LeetCode 787 — Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) — exact stop semantics, examples and published input bounds.
- [Oracle Java 21 — `Math`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) — `addExact(long,long)` overflow behavior used by the companion.

The Take U Forward article/practice contract, LeetCode constraints and Oracle Java 21 checked-addition behavior were reverified on 2026-12-12 before the pattern-loop certificate was promoted.

### Interview follow-ups and variations

1. Store the full `best[edgesUsed][city]` table and reconstruct one cheapest legal itinerary with parent state `(previousCity,edgesUsed-1)`.
2. Use a min-heap over `(cost,city,edgesUsed)` plus a two-dimensional best table; justify why the first popped legal destination is final for non-negative prices.
3. Add a secondary objective—fewest flights among minimum-price routes—by comparing `(price,edgesUsed)` lexicographically.
4. Return the number of cheapest legal routes; preserve equal-cost transitions per layer and define duplicate-flight semantics.
5. Permit negative prices but no negative-cycle concern beyond the finite edge budget; layered relaxation still works, while the heap early-return argument does not.
6. Answer many `(src,dst,k)` queries: compare repeated bounded Bellman–Ford with min-plus matrix powers or per-source preprocessing.
7. Add layover-time windows; state must include time or the feasible itinerary frontier, not only city and flight count.
8. Compare with ordinary Bellman–Ford: that algorithm typically runs `V-1` passes to cover simple shortest paths and performs an extra pass for negative-cycle detection; here the pass count comes from the request's route budget.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-39-minimum-multiplications-to-reach-end"></a>
## G-39. Minimum Multiplications to Reach End

[← G-38](#g-38-cheapest-flights-within-k-stops) · [Index](#navigation-and-index) · [G-40 →](#g-40-number-of-ways-to-arrive-at-destination)

### Detailed question understanding

Given positive integer multipliers `arr`, a `start` residue and an `end` residue, one operation chooses any `m` in `arr` and changes the current value `x` to:

`next = (x * m) mod 100000`.

Return the minimum number of operations needed to reach `end`, or `-1` when it is unreachable. The modulus is part of the selected Take U Forward contract: the possible states are exactly `0..99999`, regardless of how many multiplication sequences exist.

Model each residue as a vertex. For every multiplier, residue `x` has a directed unit-cost edge to `(x*m)%100000`. The graph is implicit, cyclic and finite. The input array is read-only; duplicate multipliers merely create duplicate transitions. The executable companion accepts any positive Java `int` multiplier and widens before multiplication, while the current platform constraints use `1..10000`.

### Four requirement-clarifying examples

| # | Input | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `arr=[2,5,7]`, `start=3`, `end=30` | `2` via `3→6→30` | two different multipliers form the shortest sequence |
| 2 | `arr=[3,4,65]`, `start=7`, `end=66175` | `4` via `7→21→63→4095→66175` | the modulo-`100000` wrap on the last multiplication is essential |
| 3 | `arr=[2,5,7]`, `start=30`, `end=30` | `0` | the empty sequence wins before any queue work |
| 4 | `arr=[2,4]`, `start=3`, `end=5` | `-1` | after the first step every reachable residue is even, so the odd target is unreachable |

### Pattern recognition

**Primary pattern:** BFS layers

> **KEY INTUITION —** In a unit-cost state graph all states at distance d are processed before d+1, so first discovery is shortest.

```mermaid
flowchart LR
    S["3"] -->|"×2"| A["6"]
    S -->|"×5"| B["15"]
    S -->|"×7"| C["21"]
    A -->|"×5"| T["30 target"]
    B -->|"×2"| T
```

The drawn edges omit `%100000` only because these products are already smaller. Every real transition reduces to one of the fixed residue vertices.

### Brute-force / straightforward baseline

Depth-first enumeration can try every multiplier sequence, but it neither discovers minimum length in order nor terminates safely without remembering residues. Branching factor `N=arr.length` gives up to `N^d` sequences of depth `d`, and modulo arithmetic quickly creates cycles such as `x→x`.

A depth-limited exhaustive search can serve tiny test cases, but the right compression is to retain only the first distance assigned to each residue. All future arrivals to that same residue have the same legal outgoing transitions and are no shorter, so they cannot improve any continuation.

### Optimized reasoning

1. Allocate `distance[100000]`, fill it with `-1`, set `distance[start]=0`, and enqueue `start`.
2. Remove the queue head. For every positive multiplier, compute the next residue after widening the product to `long`.
3. If that residue already has a distance, ignore it. Otherwise set `distance[next]=distance[current]+1` **before** appending it.
4. Return immediately when the newly discovered residue is `end`; FIFO layering makes that first distance minimal.
5. If the queue empties, every reachable residue has been processed and the target is unreachable.

**Queue invariant:** residues are removed in nondecreasing distance order; each enqueued residue is unique and its stored distance is the length of a real multiplication sequence. The queue contains the discovered but not yet expanded boundary between completed BFS layers.

### Detailed dry run

Trace Example 1. Multiplier order is `[2,5,7]`; duplicate discoveries are not enqueued again.

| Checkpoint | Removed | Newly claimed residues | Queue after processing | Distance fact |
|---:|---:|---|---|---|
| 0 | — | start `3` | `[3]` | `distance[3]=0` |
| 1 | `3` | `6,15,21` | `[6,15,21]` | all are one multiplication away |
| 2a | `6`, try `×2` | `12` | `[15,21,12]` | `12` first appears at distance `2` |
| 2b | `6`, try `×5` | `30` | return | `30` is first discovered at distance `2` |

The queued states `15` and `21` also belong to distance `1`; none can produce a one-step route to `30` that was missed, because every one-step neighbor of `3` was claimed together at checkpoint 1.

### Java implementation / template

```java
final int MODULUS = 100_000;
if (start == end) return 0;

int[] distance = new int[MODULUS];
Arrays.fill(distance, -1);
ArrayDeque<Integer> queue = new ArrayDeque<>();
distance[start] = 0;
queue.addLast(start);

while (!queue.isEmpty()) {
    int current = queue.removeFirst();
    for (int multiplier : multipliers) {
        int next = (int) (((long) current * multiplier) % MODULUS);
        if (distance[next] != -1) continue;

        distance[next] = distance[current] + 1;
        if (next == end) return distance[next];
        queue.addLast(next);
    }
}
return -1;
```

Executable checks: [`GraphMinimumMultiplicationsContracts.java`](../java/GraphMinimumMultiplicationsContracts.java)

### Key line to highlight

`distance[next] = distance[current] + 1;` runs before `queue.addLast(next)`. Claim-on-enqueue guarantees one queue entry per residue; marking on removal would allow many parents from the same layer to enqueue the same state repeatedly.

### Correctness checklist

1. `start` has a real zero-operation sequence, so its initial distance is correct.
2. If `current` has a certified sequence of length `d`, multiplying by one chosen array value creates a real sequence of length `d+1` to `next`; every assigned distance is therefore achievable.
3. FIFO BFS removes all distance-`d` residues before any distance-`d+1` residue. Thus when an unvisited `next` is first reached, no shorter sequence to it can remain undiscovered.
4. Later routes to the same residue have the same future transitions and length at least its first distance, so discarding them cannot remove a better route to any target.
5. Therefore first discovery of `end` is the minimum operation count. If the queue empties, closure under every multiplier has been explored, so returning `-1` is correct.

### Boundary conditions

- `start==end` returns `0` before exploring self-loops;
- `start` and `end` must already be residues in `0..99999`; do not silently change the stated inputs with another modulus;
- reject null/empty arrays and non-positive multipliers under this contract;
- duplicate multipliers cannot change reachability or distance, though deduplicating them can reduce work;
- multiplier `1` creates only self-loops and cannot help reach a different target;
- modulo cycles are expected; the distance array is both shortest-distance storage and the visited set;
- claim on enqueue, not dequeue, to prevent duplicate frontier states;
- widen before multiplication; the official current bounds fit in `int`, but the reusable positive-`int` contract deliberately remains safe if a multiplier grows;
- do not use Dijkstra or a heap: every multiplication costs exactly one operation;
- keep `multipliers` read-only;
- returning on first **discovery** is safe only because BFS uses unit-cost edges.

### Complexity — derive it instead of memorizing it

Let `M=100000` and `N=arr.length`. Each residue is enqueued and removed at most once. Processing it tries exactly `N` implicit outgoing transitions, so time is `O(M*N)` in the worst case. This is the implicit-graph form of `O(V+E)`, where `V=M` and `E≤M*N`.

The distance array and queue each hold at most `M` integers, so auxiliary space is `O(M)`. No adjacency list with up to one billion explicit edges is built.

### Memoization / repeated-work note

`distance[residue]` is the complete reusable fact because future choices depend only on the current residue, not on the multiplication history. If the contract also constrained which multipliers may be reused or bounded the product before reduction, residue alone would no longer be a complete state.

> **MEMORY TRICK —** BFS = RINGS OF EQUAL EDGE COUNT.

### Source consolidation and current primary references

The selected corrected source and current Take U Forward practice page agree on modulus `100000`, unit-cost multiplication steps and `-1` for unreachable targets. Three earlier accessible Markdown workbooks supplied a useful residue-graph diagram, claim-on-enqueue BFS and exact complexity; the DOCX contains no matching section. Their compact snippet was not copied because it omits validation and hard-codes the platform boundary. The current GeeksforGeeks page linked by the historical source has since changed to a materially different modulus-`1000` problem, so it is documented as source drift rather than merged. Widened arithmetic, immutable-input checks, a parameterized small-modulus relaxation oracle and order/duplicate metamorphic tests are repository additions.

- [Take U Forward practice — Minimum Multiplications to Reach End](https://takeuforward.org/practice/dsa/minimum-multiplications-to-reach-end) — selected modulus-`100000` contract, examples and current bounds.
- [GeeksforGeeks — Minimum Multiplications to Reach End](https://www.geeksforgeeks.org/problems/minimum-multiplications-to-reach-end/1) — current modulus-`1000` variant; useful only to document the incompatible contract drift.
- [Oracle Java 21 — `ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — concrete FIFO deque with amortized constant-time endpoint operations.

### Interview follow-ups and variations

1. Return one shortest multiplication sequence by storing the predecessor residue and chosen multiplier at first discovery.
2. Count shortest sequences by accumulating equal-layer arrivals; first define whether equal-valued duplicate array entries represent distinct choices.
3. Change the modulus to a runtime input `M`; validation, state-array sizes and complexity become `O(M*N)`.
4. Allow multiplier `0`; residue `0` becomes an absorbing state, but ordinary BFS remains correct.
5. Allow negative multipliers; use mathematical floor-mod normalization before indexing.
6. Give multipliers different operation costs; replace FIFO BFS with Dijkstra over the same implicit residue graph.
7. Add division operations only when their integer/modular semantics are specified; modular inverses exist only for values coprime to the modulus.
8. Answer many targets for one `(start,arr)` by completing one BFS and reusing its entire distance array.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-40-number-of-ways-to-arrive-at-destination"></a>
## G-40. Number of Ways to Arrive at Destination

[← G-39](#g-39-minimum-multiplications-to-reach-end) · [Index](#navigation-and-index) · [G-41 →](#g-41-bellman-ford)

### Detailed question understanding

Given `n` intersections labeled `0..n-1` and `roads[i]=[u,v,time]`, each road is undirected and takes a **positive** number of minutes. The graph is connected, has no self-road and has at most one road for an unordered pair of intersections. Return how many distinct routes from `0` to `n-1` have minimum total travel time, modulo `1_000_000_007`.

The exact current platform bounds are `1≤n≤200`, `n-1≤roads.length≤n(n-1)/2`, and `1≤time≤10^9`. Keep distances as `long`: a valid route total can exceed `Integer.MAX_VALUE`. Apply the modulus only to route counts, never to distance comparisons. The input is read-only.

For `n=1`, source and destination coincide. The empty route has travel time `0`, so the answer is `1`. Positive road times are not a cosmetic restriction: they ensure every predecessor on a shortest route to `v` has strictly smaller distance and is fully counted before `v` leaves the heap.

### Four requirement-clarifying examples

| # | Input | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `n=7`, `roads=[[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]` | `4` | the official routes `0→6`, `0→4→6`, `0→1→2→5→6`, and `0→1→3→5→6` all cost `7` |
| 2 | `n=2`, `roads=[[1,0,10]]` | `1` | road orientation in the input does not change its undirected meaning |
| 3 | `n=4`, `roads=[[0,1,1],[0,2,1],[1,3,1],[2,3,1]]` | `2` | an equal-distance relaxation must add counts instead of replacing them |
| 4 | `n=1`, `roads=[]` | `1` | the empty source-to-itself route is the unique shortest route |

### Pattern recognition

**Primary pattern:** Dijkstra plus shortest-prefix counts

> **KEY INTUITION —** `distance[v]` chooses the optimum travel time; `ways[v]` counts how many shortest prefixes achieve exactly that optimum.

```mermaid
flowchart LR
    S["0 source"] -->|1| A["1"]
    S -->|1| B["2"]
    A -->|1| T["3 target"]
    B -->|1| T
```

Both routes in the diamond cost `2`. The first relaxation of target `3` replaces its old distance and count; the second equal relaxation preserves the distance and adds another count.

### Brute-force / straightforward baseline

Enumerate every simple route from `0` to `n-1`, sum its road times, remember the minimum, and count routes attaining it. Positive weights mean a shortest route cannot benefit from repeating a vertex, so a path-local visited set makes this a finite independent oracle.

The number of simple routes can still be exponential—complete graphs contain factorially many source-to-destination simple paths. Enumeration repeatedly solves the same shortest-prefix question. Ordinary Dijkstra removes that repeated distance work, but a distance array alone discards how many equally short prefixes produced the optimum; the second `ways` array retains exactly that missing fact.

### Optimized reasoning

1. Build an undirected adjacency list. Set every distance to infinity, then set `distance[0]=0`, `ways[0]=1`, and push `(0,0)` into a min-heap.
2. Remove the smallest `(knownDistance,vertex)`. If its distance differs from the current array value, it is a stale entry created before a later improvement; skip it.
3. For each road `(vertex,next,time)`, compute `candidate=knownDistance+time` using widened, checked arithmetic.
4. If `candidate<distance[next]`, a strictly better optimum was found: replace both `distance[next]` and `ways[next]`, then push the improved heap state.
5. If `candidate==distance[next]`, the optimum is unchanged but another family of shortest prefixes was found: add `ways[vertex]` into `ways[next]` modulo `1_000_000_007`. Do not push another heap state because the distance did not improve.
6. After the heap is exhausted, `ways[n-1]` is the required count.

**Settled-count invariant:** when a non-stale vertex `u` leaves the heap, `distance[u]` is its shortest travel time and `ways[u]` is the number of shortest routes to `u`, modulo the required constant. Every final edge on such a route has positive weight, so its predecessor has strictly smaller shortest distance and was processed earlier. This is why equal contributions cannot arrive after `u` has already propagated its count.

**Operational certificate:** for the selected connected positive-weight contract, every vertex has exactly one non-stale removal and scans its adjacency row exactly once. Therefore a run over `V` vertices and `E` undirected roads must satisfy:

```text
useful heap removals = V
adjacency scans      = 2E
heap removals        = 1 + strict relaxations
stale removals       = strict relaxations - (V - 1)
```

The source state creates the initial heap record. Every strict relaxation creates exactly one more record; an equal relaxation changes only `ways` and creates none. Connectivity guarantees one final useful record per vertex, so every surplus record must later be rejected as stale. These identities detect missing stale guards, accidental tie enqueues and duplicate adjacency scans without changing the algorithm's answer.

### Detailed dry run

Trace Example 1. The deterministic companion breaks equal heap distances by vertex number; `∞` means no route has been found.

| Popped vertex | Distance | Important relaxations | Relevant `(distance,ways)` after the step |
|---:|---:|---|---|
| start | — | seed vertex `0` | `0:(0,1)` |
| `0` | `0` | first reach `1` at `2`, `4` at `5`, `6` at `7` | `1:(2,1)`, `4:(5,1)`, `6:(7,1)` |
| `1` | `2` | first reach both `2` and `3` at `5` | `2:(5,1)`, `3:(5,1)` |
| `2` | `5` | first reach `5` at `6` | `5:(6,1)` |
| `3` | `5` | another distance-`6` route reaches `5` | `5:(6,2)` after equal-distance addition |
| `4` | `5` | another distance-`7` route reaches `6` | `6:(7,2)` |
| `5` | `6` | its two shortest prefixes extend through road `5-6` | `6:(7,4)` |
| `6` | `7` | destination is settled | answer `ways[6]=4` |

The two contributions to vertex `5` are complete before distance `6` is popped because both predecessors have distance `5`. That strict ordering is exactly what a zero-time road would invalidate.

Two compact certificate traces isolate the branch behavior:

| Graph | Strict | Equal | Heap removals | Stale | Adjacency scans | Result |
|---|---:|---:|---:|---:|---:|---:|
| diamond `0-{1,2}-3`, all weights `1` | `3` | `1` | `4` | `0` | `8=2E` | `2` routes |
| roads `0-1:10, 0-2:1, 2-1:1, 1-3:1, 2-3:10` | `5` | `0` | `6` | `2` | `10=2E` | `1` route |

In the second graph, tentative records `(10,1)` and `(11,3)` become stale after shorter labels `2` and `3` replace them. They still leave the heap, but the stale guard prevents either record from scanning neighbors again.

### Java implementation / template

```java
long[] distance = new long[n];
Arrays.fill(distance, Long.MAX_VALUE);
int[] ways = new int[n];
PriorityQueue<State> frontier = new PriorityQueue<>(
        Comparator.comparingLong(State::distance)
                .thenComparingInt(State::vertex));

distance[0] = 0L;
ways[0] = 1;
frontier.add(new State(0L, 0));

while (!frontier.isEmpty()) {
    State current = frontier.remove();
    heapRemovals++;
    int from = current.vertex();
    if (current.distance() != distance[from]) {
        staleRemovals++;
        continue;
    }

    for (Edge edge : graph[from]) {
        adjacencyScans++;
        long candidate = Math.addExact(current.distance(), (long) edge.weight());
        int to = edge.to();
        if (candidate < distance[to]) {
            strictRelaxations++;
            distance[to] = candidate;
            ways[to] = ways[from];
            frontier.add(new State(candidate, to));
        } else if (candidate == distance[to]) {
            equalRelaxations++;
            ways[to] = (int) (((long) ways[to] + ways[from]) % 1_000_000_007);
        }
    }
}
return ways[n - 1];
```

Executable checks: [`GraphShortestPathCountingContracts.java`](../java/GraphShortestPathCountingContracts.java)

### Key line to highlight

`ways[to] = ways[from]` on a strict improvement **replaces** obsolete longer-route evidence; `ways[to] += ways[from]` on an exact tie **adds** another shortest-prefix family. Reversing either action overcounts routes that are not shortest or erases valid ties. Only the strict branch enqueues, which is the key to the exact heap/stale accounting above.

### Correctness checklist

1. **Initialization:** the empty route reaches vertex `0` in time `0`, so `distance[0]=0` and `ways[0]=1` are correct; all other vertices initially have no known route.
2. **Distance finality:** with positive road times, ordinary Dijkstra's minimum-heap argument makes every non-stale popped distance final.
3. **Count finality:** every shortest route to popped vertex `u` ends at a predecessor `p` with `distance[p]<distance[u]`. Therefore all such predecessors have already propagated their complete counts, and `ways[u]` is final when used.
4. **Strict relaxation:** when `candidate<distance[v]`, every previously counted route to `v` is longer. Replacing the distance and copying `ways[u]` records exactly the newly best routes through `u`.
5. **Equal relaxation:** when `candidate==distance[v]`, shortest routes through `u` are disjoint from previously counted routes by their final predecessor edge. Adding `ways[u]` therefore counts their union exactly, modulo the requested constant.
6. Every shortest source-to-destination route has a final road that is examined from its predecessor, so no valid route is omitted. No longer route contributes. Thus the final destination count is correct.
7. **Work partition:** each non-source vertex receives at least one strict relaxation because the graph is connected, and its final record is the unique non-stale removal for that vertex. Every strict relaxation enqueues once; ties never enqueue. Thus `1+strict=useful+stale`, useful removals equal `V`, and their row scans total the `2E` stored undirected adjacency entries.

### Boundary conditions

- `n=1` returns `1`, not `0`: the empty route is the unique minimum-time route;
- current platform roads are undirected, connected, loop-free, unique per unordered pair, and strictly positive;
- do not silently accept zero-time roads with this one-pass count propagation—equal-distance vertices can receive counts after being processed, and zero cycles make walk-count semantics problematic;
- a strict improvement copies the predecessor count; an exact tie adds it;
- stale heap entries must not relax neighbors after their vertex receives a shorter label;
- do not enqueue on a count-only tie; the distance key did not change;
- operational counters belong around the exact branch they measure: count every removal before the stale guard and every adjacency entry only after it;
- keep distances as `long`; three legal `10^9`-time roads already total `3,000,000,000`;
- apply modulo only to `ways`, never to travel times or heap ordering;
- widen the count addition before the modulus even though each stored count is already reduced;
- validate endpoint ranges before indexing and keep `roads` unchanged;
- duplicate or parallel roads are excluded by the exact contract; if a variant allows them, define whether edge-distinct routes count separately;
- a disconnected reusable variant can return `0`, but the selected current contract guarantees connectivity and the companion rejects a disconnected graph.

### Complexity — derive it instead of memorizing it

Each undirected road produces two adjacency entries, so graph construction is `O(V+E)` space and time. Every strict distance improvement creates one heap entry; across the run there are `O(E)` such entries, and each heap insertion/removal costs `O(log V)` up to the usual equivalent `O(log E)` bound. Every adjacency entry is scanned once from its settled endpoint.

Therefore time is `O((V+E) log V)` and stored adjacency, labels and frontier use `O(V+E)` space. More precisely, useful removals scan exactly `2E` adjacency entries; strict improvements create every non-seed heap record; and equal-distance count updates are constant-time and create no heap entry.

### Memoization / repeated-work note

`distance[v]` and `ways[v]` summarize every relevant shortest prefix ending at `v`; full route histories are unnecessary because future road choices depend only on the current vertex. A visited boolean alone is insufficient: before a vertex settles, a later relaxation can improve its distance or tie its optimum and change its count.

> **MEMORY TRICK —** SHORTER REPLACES; EQUAL ACCUMULATES.

### Source consolidation and current primary references

The selected corrected source supplies the destination-count goal, modulus and two abstract examples, but labels weights as non-negative and leaves the count invariant generic. Its Java pattern-library loop at exact lines 3363–3396, source SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3` and section SHA-256 `8c588f592e2106e76e5ef5b4229e6d4cc1353eebcf6f7e4bfbb30f409ca12d2a`, agrees with the shorter-replaces/equal-adds rule and stale guard. It was not copied over the validated checked-long core; its branch structure instead contributes the exact useful/stale/scan certificate above. The current LeetCode contract requires strictly positive times, connectivity, no self-roads and at most one road per pair; the canonical card follows that exact contract because positivity is also central to the count-finality proof. Three earlier accessible Markdown editions contain the useful two-array invariant, diamond diagram and compact Dijkstra snippet. Those ideas were retained without copying their unchecked addition or their suggestion that zero-weight and parallel-edge cases belong to the same platform contract. The corroborating DOCX has no matching titled section. Exact validation, checked-long arithmetic, ownership checks, the exhaustive simple-path oracle and order/scaling tests are repository additions.

- [LeetCode 1976 — Number of Ways to Arrive at Destination](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/) — current graph contract, official examples, modulus and published constraints.
- [Oracle Java 21 — `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) — comparator-ordered heap used for the smallest tentative distance.
- [Oracle Java 21 — `Math`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) — `addExact(long,long)` overflow behavior used by the companion.

The LeetCode 1976 contract and Oracle Java 21 `PriorityQueue`/`Math.addExact` behavior were reverified on 2026-12-12 before this pattern-loop certificate was promoted.

### Interview follow-ups and variations

1. Return one shortest route by storing one predecessor on strict improvement; return all shortest routes by storing every equal-distance predecessor and backtracking through the resulting DAG.
2. Count shortest routes from an arbitrary source to every vertex by returning the full `(distance,ways)` arrays.
3. Permit a disconnected graph and return `0` when the destination remains unreachable; explain why no other algorithmic change is needed for positive weights.
4. Permit parallel roads and decide whether routes are edge-distinct or only vertex-sequence-distinct before modifying the count rule.
5. Allow zero-time roads: explain why the simple pop-and-propagate count proof fails, then contract zero-weight components or count on a correctly constructed shortest-path structure with cycle semantics defined.
6. Add a secondary objective such as fewest roads among minimum-time routes by comparing lexicographic labels `(time,edgeCount)` and counting exact label ties.
7. Answer many sources by rerunning Dijkstra per source; compare that with all-pairs distances plus shortest-path-DAG counting under the workload's limits.
8. Replace road times with negative values: Dijkstra is invalid, and counting shortest routes is undefined when a reachable negative cycle can precede the destination.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-41-bellman-ford"></a>
## G-41. Bellman-Ford

[← G-40](#g-40-number-of-ways-to-arrive-at-destination) · [Index](#navigation-and-index) · [G-42 →](#g-42-floyd-warshall)

### Detailed question understanding

Given a directed weighted graph with vertices `0..V-1`, edges `[from,to,weight]`, and a valid source, compute the shortest distance from that source to every vertex even when edge weights are negative. Also report whether a **negative-weight cycle reachable from the source** exists. If such a cycle exists, finite shortest distances for the cycle and every vertex reachable from it are not defined; the boolean is therefore the authoritative result.

This reusable contract accepts self-loops, parallel directed edges, disconnected graphs, arbitrary `int` weights and any source vertex. It returns `Long.MAX_VALUE` for an unreachable vertex and keeps the edge array read-only. The current GeeksforGeeks judge instead encodes unreachable as `100000000` and returns `[-1]` for a negative cycle; adapt only that output wrapper, not the relaxation proof.

A cycle in a disconnected component does **not** invalidate this single-source query. The reachability guard before addition is what enforces that distinction.

### Four requirement-clarifying examples

| # | Directed edges and source | Exact result | Why it matters |
|---:|---|---|---|
| 1 | `V=3`, `src=0`, `0→1(1), 1→2(-2), 0→2(4)` | distances `[0,1,-1]`, cycle `false` | a negative edge makes the direct `0→2` route suboptimal without creating a negative cycle |
| 2 | `V=3`, `src=0`, `0→1(1), 1→2(-2), 2→1(-1)` | cycle `true` | the reachable cycle has total weight `-3`, so repeated walks keep lowering its labels |
| 3 | `V=4`, `src=0`, `0→1(2), 2→3(-5), 3→2(1)` | distances `[0,2,∞,∞]`, cycle `false` | the negative cycle exists but is unreachable from this source |
| 4 | `V=1`, `src=0`, no edges | distances `[0]`, cycle `false` | the empty path is the source's zero-cost shortest path |

### Pattern recognition

**Primary pattern:** Repeated relaxation

> **KEY INTUITION —** A simple shortest path uses at most V−1 edges; each complete pass can propagate a best path one edge farther.

### Brute-force / straightforward baseline

Enumerate all source-rooted walks and keep the minimum cost reaching each vertex. That procedure does not even terminate when a reachable negative cycle exists: every trip around the cycle creates a cheaper walk. Restricting enumeration to simple paths makes the set finite, but a graph can contain exponentially many simple paths and the restriction itself loses the evidence needed to identify a negative cycle.

Bellman-Ford replaces path enumeration with dynamic relaxation. Any finite shortest route can be chosen simple when no reachable negative cycle improves it, so it uses at most `V-1` edges. Repeated complete edge scans cover those edge budgets in polynomial time.

### Optimized reasoning

1. Fill `distance` with infinity and set only `distance[source]=0`.
2. Repeat a complete scan of every directed edge at most `V-1` times.
3. For edge `u→v(w)`, do nothing when `u` is unreachable. Otherwise compute `candidate=distance[u]+w` using widened, checked arithmetic and lower `distance[v]` when the candidate is better.
4. Stop early if a full pass changes nothing: the labels are already a fixed point.
5. Scan all edges once more. An improvement from a reachable `u` proves that some reachable negative cycle can still lower a distance.

**Pass invariant:** after complete pass `i`, `distance[v]` is no greater than the cost of every source-to-`v` path containing at most `i` edges, and every finite label is the cost of an actual source-rooted walk. In-place scanning may discover a longer path earlier when its edges happen to be ordered favorably; that only accelerates convergence and never invalidates the guarantee.

**Operational certificate:** let `q` be the number of completed main passes, including an unchanged pass that proves an early fixed point. The companion deliberately completes the final detection scan instead of stopping at its first witness. For `E` input edges:

```text
0 <= q <= V - 1
main edge scans      = qE
detection edge scans = E
reachable checks + unreachable skips = scans   (for each phase)
reachable negative-cycle flag <=> detection relaxable edges > 0
```

If early stopping occurs, the last main pass has zero relaxations. These identities distinguish a legal unreachable skip from a missing edge visit, prove that a claimed fixed point follows a whole unchanged pass, and prevent the negative-cycle check from silently drifting away from the source-reachability contract.

```mermaid
flowchart TD
    A["Scan one directed edge"] --> B{"from reachable?"}
    B -->|no| C["Count unreachable skip"]
    B -->|yes| D["Check exact candidate"]
    D --> E{"Which phase?"}
    E -->|main and shorter| F["Relax label"]
    E -->|detection and shorter| G["Count cycle witness"]
```

```mermaid
flowchart LR
    S["0 source"] -->|1| A["1"]
    A -->|-2| B["2"]
    B -->|-1| A
    U["3 unreachable"] -->|-5| W["4"]
    W -->|1| U
```

The `1↔2` cycle is reachable from source `0` and has weight `-3`, so it invalidates finite shortest distances there. The separate `3↔4` cycle would be ignored in a source-`0` query because no finite label ever reaches either endpoint.

### Detailed dry run

Use `0→1(4), 0→2(5), 1→2(-2), 2→3(3)` with deliberately adverse scan order `(2,3),(1,2),(0,2),(0,1)`. `∞` means unreachable.

| Full pass | Labels after the pass | What changed |
|---:|---|---|
| initial | `[0,∞,∞,∞]` | only the empty path to source `0` is known |
| 1 | `[0,4,5,∞]` | late edges from `0` discover vertices `1` and `2`; earlier scan positions are not revisited |
| 2 | `[0,4,2,8]` | `2→3` first uses old distance `5`, then `1→2` improves vertex `2` to `2` |
| 3 | `[0,4,2,5]` | the improved distance to `2` now reaches `3`; this is the third and last required pass for `V=4` |
| extra scan | unchanged | no reachable edge improves, so no reachable negative cycle exists |

With the reverse favorable order, all four distances settle during the first pass. Correctness must not depend on that speed difference.

Three compact work traces isolate the accounting contract:

| Graph / edge order | `q` | Main scans | Detection checked / skipped | Detection relaxable | Result |
|---|---:|---:|---:|---:|---|
| adverse four-edge order above | `3` | `12=qE` | `4 / 0` | `0` | distances `[0,4,2,5]` |
| `0→1(2)` plus unreachable cycle `2→3(-5), 3→2(1)` | `2` | `6=qE` | `1 / 2` | `0` | cycle `false` |
| `0→1(1), 1→2(-2), 2→1(-1)` | `2` | `6=qE` | `3 / 0` | `1` | cycle `true` |

The unreachable cycle's two edges are still scanned, but the infinity guard classifies them as skips; they cannot become cycle witnesses for source `0`.

### Java implementation / template

```java
static Result bellmanFord(int vertexCount, int[][] edges, int source) {
    validate(vertexCount, edges, source);
    long[] distance = new long[vertexCount];
    Arrays.fill(distance, Long.MAX_VALUE);
    distance[source] = 0L;

    for (int pass = 1; pass < vertexCount; pass++) {
        boolean changed = false;
        for (int[] edge : edges) {
            int from = edge[0], to = edge[1];
            if (distance[from] == Long.MAX_VALUE) continue;
            long candidate = Math.addExact(distance[from], (long) edge[2]);
            if (candidate < distance[to]) {
                distance[to] = candidate;
                changed = true;
            }
        }
        if (!changed) break;
    }

    long detectionRelaxableEdges = 0L;
    for (int[] edge : edges) {
        int from = edge[0], to = edge[1];
        if (distance[from] == Long.MAX_VALUE) continue;
        if (Math.addExact(distance[from], (long) edge[2]) < distance[to]) {
            detectionRelaxableEdges++;
        }
    }
    return new Result(distance, detectionRelaxableEdges > 0L);
}
```

The executable companion places counters before the reachability guard and around the strict-relaxation branches, retaining the complete `qE + E` certificate without cluttering the interview template above.

Executable checks: [`GraphBellmanFordContracts.java`](../java/GraphBellmanFordContracts.java). For cycle extraction, predecessor handling and a second worked trace, continue to the existing [Bellman-Ford deep dive](bellman-ford-deep-dive.md) and its [matching reader](../html/bellman-ford-deep-dive.html).

### Key line to highlight

`if (distance[from] == Long.MAX_VALUE) continue;` is part of the algorithm, not only an overflow guard. Removing it lets an unreachable edge manufacture a fake finite label from the infinity sentinel and can make an unreachable negative cycle appear relevant to the selected source. Completing the detection scan changes no labels; it only counts every reachable relaxable edge so `flag == (witnesses > 0)` is directly testable.

### Correctness checklist

1. **Initialization:** `distance[source]=0` represents the empty path. Infinity correctly represents every other vertex when zero edges are allowed.
2. **Achievability:** a relaxation appends one real directed edge to a walk whose finite cost is already represented, so every finite label remains the cost of an actual source-rooted walk.
3. **Edge-budget induction:** assume all paths of at most `i-1` edges are covered before pass `i`. A path of at most `i` edges ends with some `u→v`; its prefix has at most `i-1` edges, so scanning that edge makes `distance[v]` no larger than the full path cost. In-place updates can only add valid earlier discoveries.
4. **Shortest distances:** without a reachable negative cycle, a shortest route can remove every repeated nonnegative cycle and become simple, hence use at most `V-1` edges. The pass invariant therefore covers it, while achievability prevents a label from being smaller than the true optimum.
5. **Cycle detection:** if the extra pass improves a reachable label, concatenate predecessor witnesses and the improving edge. A walk with at least `V` edges repeats a vertex; because it beats all `V-1`-edge optima, some repeated cycle has negative total weight and is reachable. Conversely, traversing any reachable negative cycle enough times must create another improvement, so the extra scan finds one.
6. **Work partition:** every completed main pass iterates all `E` rows, and every row is either rejected by the reachability guard or checked exactly once. The read-only detection pass has the same partition. Therefore the measured scan identities above follow directly from loop ownership; a fixed-point break is valid only after a full pass records zero relaxations.

### Boundary conditions

- `V=1` and no edges returns `[0]`; a reachable negative self-loop is detected by the extra scan;
- an unreachable negative cycle must not set the source-specific flag;
- a directed zero-weight or positive cycle does not invalidate shortest distances;
- parallel edges are legal; ordinary relaxation naturally keeps the cheaper useful edge;
- an undirected negative edge represented by two directed edges creates an immediate reachable negative cycle of weight `2w`;
- use strict `<`, not `<=`; equality is not an improvement and must not signal a zero cycle;
- edge order changes how many passes do work, not the final answer;
- keep infinity distinct and guard it before addition;
- `long` protects totals beyond `int`, while `Math.addExact` fails loudly if a widened contract can still overflow;
- validate source and endpoints before indexing, and keep the caller's edge rows unchanged;
- if a reachable negative cycle exists, do not present the returned intermediate numeric labels as shortest distances;
- count scans before the infinity guard, and count a candidate only after that guard, so skipped and checked edges form a complete disjoint partition;
- to report affected vertices rather than one flag, seed every vertex relaxed on pass `V` and traverse forward from those seeds.

### Complexity — derive it instead of memorizing it

There are at most `V-1` main passes and one detection pass. Each scans all `E` edges in constant time, so the worst-case running time is `O(VE)`. More exactly, a run completing `q` main passes performs `qE + E` edge scans; reachability determines how many scans proceed to checked addition, not whether the row was visited. Early termination can reduce an already stable instance to `O(kE)` for `k<V`, but it does not improve the worst-case bound.

The distance array uses `O(V)` auxiliary space. The edge list is input rather than additional algorithm storage. Adding predecessors for route or cycle reconstruction requires another `O(V)` array.

### Memoization / repeated-work note

`distance[v]` is the reusable summary of every source-rooted walk considered so far. Repeated edge scans are still necessary because improving one summary may enable a later edge. For many queries on a static graph, compare one Bellman-Ford run per source with Johnson's reweighting (sparse all-pairs) or Floyd-Warshall (dense all-pairs); one source's labels cannot simply be reused as another source's answer.

> **MEMORY TRICK —** NEGATIVE EDGES → RELAX ALL EDGES REPEATEDLY.

### Validation strategy

The companion runs 22 deterministic groups covering the selected example, reachable and unreachable negative cycles, exact adverse-order/unreachable-cycle scan certificates, self-loops, parallel edges, zero cycles, arbitrary sources, disconnection, totals above `int`, adverse edge order, nonmutation, validation failures and a 50,000-vertex chain. It then checks 20,000 seeded small directed multigraphs, including loops and negative edges. An independent Floyd-Warshall implementation supplies the distance and reachable-cycle oracle; every trial also checks input ownership, edge-order invariance, pass caps, fixed-point evidence, exact main/detection scan counts, reachability partitions and witness/flag equivalence, for 200,000 randomized checks.

### Source consolidation and current primary references

The selected corrected v3 source supplies the two core examples and correctly limits cycle detection to cycles reachable from the chosen source. Its Java pattern-library loop at exact lines 3398–3430, source SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3` and section SHA-256 `9b469a9ec959d2c25b73f3bca92937cca9212148fcd099ba3b8488a38a7eb3d9`, agrees with the whole-pass fixed-point stop and guarded extra scan. It was not copied over the validated checked-long core; its loop ownership instead contributes the exact main/detection scan and reachability-partition certificate above. Three older accessible Markdown editions and the corroborating DOCX contain the useful `V-1`-passes/extra-scan invariant, negative-edge diagram, infinity guard and `O(VE)` analysis. Those ideas were retained, but their compact unchecked-addition snippet was not copied. The exact reusable contract, checked `long` arithmetic, immutable result/input boundaries, independent Floyd-Warshall oracle and randomized order checks are repository additions. The separate canonical Bellman-Ford deep dive remains linked instead of being duplicated.

- [GeeksforGeeks practice — Bellman Ford](https://www.geeksforgeeks.org/problems/distance-from-the-source-bellman-ford-algorithm/0) — current directed edge-list judge contract, source input, unreachable sentinel and negative-cycle output wrapper.
- [NIST Dictionary of Algorithms and Data Structures — Bellman-Ford](https://xlinux.nist.gov/dads/HTML/bellmanford.html) — `V-1` full relaxation passes, one additional edge check and `O(VE)` complexity.
- [Algorithms for Competitive Programming — Bellman-Ford](https://cp-algorithms.com/graph/bellman_ford.html) — relaxation proof, early stopping and the explicit reachable-negative-cycle criterion after one extra phase.
- [Oracle Java 21 — `Math`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html) — `addExact(long,long)` overflow behavior used by the companion.

The current GeeksforGeeks judge contract, NIST Bellman-Ford definition and Oracle Java 21 `Math.addExact` behavior were reverified on 2026-12-12 before this pattern-loop certificate was promoted.

### Interview follow-ups and variations

1. Return one shortest route by storing `parent[v]=u` on strict improvement, then reverse the destination-to-source chain.
2. Extract one negative cycle by remembering the last pass-`V` relaxed vertex, following parents `V` times to enter the cycle, then walking parents until it repeats.
3. Mark every vertex whose distance is `-∞`: seed vertices improved on pass `V`, then traverse all directed edges forward.
4. Detect a negative cycle anywhere in the graph by using a super-source with zero edges to every vertex (equivalently initialize every distance to zero).
5. Preserve exact `i`-edge layers instead of in-place updates when the request limits stops or edge count; G-38 uses that bounded variant.
6. Reconstruct actual numeric distances only when no reachable negative cycle can lead to the requested vertex.
7. For nonnegative weights, compare `O(VE)` Bellman-Ford with heap Dijkstra's `O((V+E)log V)`.
8. For all-pairs queries, compare repeated Bellman-Ford, Johnson's algorithm and G-42 Floyd-Warshall under sparse versus dense limits.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-42-floyd-warshall"></a>
## G-42. Floyd-Warshall

[← G-41](#g-41-bellman-ford) · [Index](#navigation-and-index) · [G-43 →](#g-43-find-the-city-with-smallest-reachable-count)

### Detailed question understanding

**Exact current judge contract.** The input is a nonempty square `int[][] dist` for a **directed** graph. `dist[i][i] = 0`; an off-diagonal `100_000_000` means that no direct edge exists; every other entry is an edge weight. Negative edges are legal, but the judge guarantees no negative cycle. Replace every cell in place with the shortest distance from `i` to `j`, leaving `100_000_000` for an unreachable pair.

The lesson is broader than that wrapper: it asks for all-pairs shortest paths by admitting vertices `0, 1, …, V-1` as possible internal vertices one at a time. The companion [GraphFloydWarshallContracts.java](../java/GraphFloydWarshallContracts.java) converts the sentinel to a true `long` infinity, owns its result, guards both unreachable operands, uses checked addition, and reports whether any final diagonal is negative. Its exact judge adapter performs the required in-place conversion and rejects a result that cannot fit the judge's `int` matrix.

Do not mix contracts. Some older versions use `-1` for “no edge”; the current problem page uses `10^8`, so `-1` is now a valid negative edge. A matrix also has only one cell per ordered pair, so parallel-edge minimization must happen before this algorithm receives the matrix.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `[[0,3,INF],[INF,0,1],[INF,INF,0]]` | `dist[0][2]` becomes `4` through vertex `1` | selected-source example and central relaxation |
| 2 | `0→1=5, 1→2=3, 2→3=1, 0→3=10` | `0→3` becomes `9`; `3→0` remains `INF` | direction matters and improvements can compose across phases |
| 3 | `[[0,INF,INF],[INF,0,2],[INF,INF,0]]` | row `0` remains `[0,INF,INF]` | infinity is not a large edge that may participate in arithmetic |
| 4 | extension only: `0→1=1, 1→2=-2, 2→0=-2` | some final `dist[v][v] < 0`; finite shortest distances through that cycle do not exist | explains detection without pretending the judge accepts this input |

### Pattern recognition

**Primary pattern:** all-pairs dynamic programming over the set of allowed internal vertices.

> **KEY INTUITION —** When k becomes an allowed intermediate, every i→j path either avoids k or uses i→k→j.

Let `D(k)[i][j]` be the minimum cost of an `i→j` path whose internal vertices are drawn only from `{0,…,k}`. Then

`D(k)[i][j] = min(D(k-1)[i][j], D(k-1)[i][k] + D(k-1)[k][j])`.

This definition explains the loop order: **`middle` must be outermost**. Putting `from` or `to` outside changes cells before the required intermediate phase is globally complete and destroys the stated invariant.

### Brute-force / straightforward baseline

Run a single-source shortest-path algorithm from every vertex. Repeated Bellman-Ford supports negative edges in `O(V²E)` time; when the graph has no negative edges, repeated heap Dijkstra costs `O(V(V+E) log V)`. Those are useful sparse-graph alternatives and an independent testing oracle, but on a dense adjacency matrix Floyd-Warshall's fixed `V³` transitions are simpler and asymptotically better than repeated Bellman-Ford.

### Optimized reasoning

1. Copy the direct-edge matrix, map the no-edge sentinel to a genuine unreachable state, and keep every diagonal at zero.
2. For `middle = 0..V-1`, examine every ordered pair `(from,to)`.
3. Skip the pair unless both `from→middle` and `middle→to` are reachable. Otherwise form their checked sum and keep it only if it improves `from→to`.
4. After all phases, `dist[i][j]` is the all-pairs answer when no negative cycle exists. A negative diagonal detects a negative cycle anywhere in the graph.

The reachability guards are semantic, not just overflow hygiene: “unreachable + negative edge” must remain unreachable. The code uses `long` for path sums and `Math.addExact` so overflow fails loudly instead of fabricating a shorter path.

**Exact transition certificate.** The selected pattern-library loop makes the full `(middle,from,to)` cube explicit. The optimized implementation may skip an entire `to` loop when `from→middle` is unreachable, but that is still exactly `V` conceptual transitions. Therefore every run can certify

`V³ = outer-pruned transitions + inner unreachable skips + checked candidates`,

with `successful relaxations <= checked candidates`. The companion exposes this partition and phase-by-phase relaxation counts; the identity catches missing cells, a misplaced loop, and guards that silently discard reachable candidates without requiring a second shortest-path implementation.

```mermaid
flowchart LR
    A((A)) -->|3| B((B))
    B -->|4| C((C))
    A -->|10| C
```

When `B` is admitted, the direct `A→C=10` competes with `A→B→C=3+4`; the cell becomes `7`.

### Detailed dry run

Use `INF` for unreachable and the graph in the diagram:

| Phase | Allowed internal vertices | Distance matrix rows `[A,B,C]` | Reason |
|---|---|---|---|
| initial | none | `A:[0,3,10]`, `B:[INF,0,4]`, `C:[INF,INF,0]` | direct edges only |
| `middle=A` | `{A}` | unchanged | nobody reaches `A` except `A`; no new route appears |
| `middle=B` | `{A,B}` | `A:[0,3,7]`, other rows unchanged | `3+4 < 10`, so `A→C` improves to `7` |
| `middle=C` | `{A,B,C}` | unchanged | `C` has no outgoing edge to improve another pair |

The selected-source example is the same transition with no direct `0→2`: `INF` becomes `3+1=4`. Notice that the phase is about an **allowed internal vertex**, not a BFS/heap frontier and not a fixed number of edges.

For that selected three-vertex example, the certificate accounts for all `3³ = 27` conceptual transitions: `9` are pruned because `from→middle` is unreachable, `9` reach the inner loop but skip an unreachable `middle→to`, and `9` check a finite candidate. Exactly one candidate improves a cell, in phase `middle=1`, so the phase vector is `[0,1,0]`. Self-pairs are included in the nine checked candidates; they are valid zero-length competitors, not special-case omissions.

### Java implementation / template

```java
static Result allPairsShortestPaths(int[][] matrix) {
    validateSquareZeroDiagonal(matrix);
    int n = matrix.length;
    long[][] dist = new long[n][n];
    for (int from = 0; from < n; from++) {
        for (int to = 0; to < n; to++) {
            dist[from][to] = from != to && matrix[from][to] == 100_000_000
                    ? Long.MAX_VALUE : matrix[from][to];
        }
    }

    for (int middle = 0; middle < n; middle++) { // phase/invariant owner
        for (int from = 0; from < n; from++) {
            if (dist[from][middle] == Long.MAX_VALUE) continue;
            for (int to = 0; to < n; to++) {
                if (dist[middle][to] == Long.MAX_VALUE) continue;
                long throughMiddle = Math.addExact(
                        dist[from][middle], dist[middle][to]);
                if (throughMiddle < dist[from][to]) {
                    dist[from][to] = throughMiddle;
                }
            }
        }
    }

    boolean negativeCycle = false;
    for (int vertex = 0; vertex < n; vertex++) {
        negativeCycle |= dist[vertex][vertex] < 0;
    }
    return new Result(dist, negativeCycle);
}
```

The executable companion includes the complete validation, defensive-copy record and current judge adapter, plus deterministic and randomized checks.

Its `transitionCertificate` method deliberately replays the same guarded transition order while counting the mutually exclusive outcomes. The returned record defensively owns its phase array and rejects a partition that does not sum to `V³` or claims more relaxations than checked candidates.

### Key line to highlight

`dist[from][to] = min(dist[from][to], dist[from][middle] + dist[middle][to])` is the only state transition. The outer `middle` loop guarantees both subproblems already obey the previous-phase restriction. The two reachability guards must run before addition.

### Correctness checklist

1. **Invariant:** after finishing phase `middle=k`, each cell is the cheapest path whose internal vertices belong to `{0,…,k}`.
2. **Base:** before phase `0`, the matrix contains zero-length self paths and direct edges, so it represents paths with no internal vertex.
3. **Step:** an eligible path either avoids `k`, retaining the old cell, or uses `k`. In the latter case, split it at `k`; its two subpaths use only earlier allowed internal vertices, so their stored sum is the best such route. Taking the smaller candidate is therefore exact.
4. **Termination:** after `k=V-1`, every vertex is allowed internally, so each reachable cell is the unrestricted shortest distance—provided no negative cycle exists.
5. **Cycle signal:** if `dist[v][v] < 0`, a negative-cost closed walk is reachable from `v` back to itself. Repeating it makes affected path costs unbounded below; the diagonal test detects the condition but does not turn those cells into finite answers.

### Boundary conditions

- Reject null, empty, ragged/non-square matrices and a nonzero diagonal in the reusable contract.
- A `1×1` zero matrix returns `[[0]]` and has no negative cycle.
- Preserve unreachable pairs; never add the infinity marker to a real distance.
- Keep direction: improving `i→j` says nothing about `j→i`.
- Negative edges are valid; the exact judge excludes negative cycles, while the extension reports them.
- The `10^8` sentinel cannot simultaneously represent a real edge of that weight. This is safe only because the judge's constraints keep real edge weights far below it.
- Use `long` internally. Checked addition and checked conversion prevent silent `long` or judge-`int` overflow.
- The reusable method does not mutate input and returns a defensive matrix; the judge adapter intentionally mutates in place.

### Complexity — derive it instead of memorizing it

There are `V` choices each for `middle`, `from` and `to`, so the conceptual cube has exactly `V³` transitions. An outer reachability guard can prune `V` inner cells at once, but the worst case still checks every cell: **`O(V³)` time**. The reusable contract returns an owned `V×V` long matrix, so it uses **`O(V²)` output/working space**. A platform implementation that safely reuses the supplied distance matrix has **`O(1)` auxiliary space**, excluding the input/output matrix itself; the optional certificate adds `O(V)` phase counters.

### Memoization / repeated-work note

The matrix is a compressed DP table: later phases reuse all earlier pair distances instead of enumerating paths. Once built, it answers each distance query in `O(1)`. That preprocessing is attractive for many queries or dense graphs; sparse one-shot workloads may favor repeated Dijkstra, Bellman-Ford, or Johnson's algorithm.

> **MEMORY TRICK —** FLOYD = UNLOCK ONE MORE INTERMEDIATE.

### Interview follow-ups and variations

1. Reconstruct a path with a `next[i][j]` matrix updated whenever a relaxation wins.
2. Mark every pair whose route can pass through a negative cycle: some `k` has `i→k`, `dist[k][k] < 0`, and `k→j`.
3. Compare the dense `O(V³)` preprocessing with repeated Dijkstra, repeated Bellman-Ford, and Johnson's algorithm on sparse graphs.
4. Replace `min`/addition with Boolean OR/AND to compute transitive closure—the Warshall form of the same recurrence.
5. Apply the completed matrix in G-43, then count threshold-reachable neighbors while excluding self and honoring the greatest-index tie rule.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2268–2314.
- The same confirmed source's Java pattern library, exact lines 3432–3451 and section SHA-256 `f75d2b79465a3602273b11d1d72ce09932d8bd1ad956330925a16bd6d8e0fd19`, supplies the explicit full triple-loop ownership used for the transition certificate. Its unchecked finite-sentinel addition was not copied over the checked-`long` core.
- Three earlier Graph Markdown editions and the corroborating DOCX agree on the intermediate-set invariant and the `A→B→C` improvement trace. Their compact unchecked-addition snippets were not copied.
- Current contract/reference checks: [Take U Forward G-42](https://takeuforward.org/data-structure/floyd-warshall-algorithm-g-42), [current GeeksforGeeks judge](https://www.geeksforgeeks.org/problems/implementing-floyd-warshall2042/1), [NIST DADS Floyd-Warshall definition and Θ(V³) bound](https://xlinux.nist.gov/dads/HTML/floydWarshall.html), [Floyd-Warshall recurrence and negative-cycle note](https://cp-algorithms.com/graph/all-pair-shortest-path-floyd-warshall.html), and [Java 21 `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(long,long)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-43-find-the-city-with-smallest-reachable-count"></a>
## G-43. Find the City With Smallest Reachable Count

[← G-42](#g-42-floyd-warshall) · [Index](#navigation-and-index) · [G-44 →](#g-44-minimum-spanning-tree-theory)

### Detailed question understanding

There are `n` cities numbered `0..n-1` and a read-only edge list in which every `[from,to,weight]` is a distinct **undirected**, positive-weight road. For each city, count the **other** cities whose shortest-path distance is at most `distanceThreshold`. Return the city with the smallest count; if several tie, return the **greatest city index**.

The current referenced contract has `2 <= n <= 100`, one to `n(n-1)/2` edges, `0 <= from < to < n`, distinct endpoint pairs, and `1 <= weight,distanceThreshold <= 10^4`. The graph need not be connected. “Neighbor” here means reachable by any path within the threshold, not merely joined by one direct road.

The executable [GraphCityThresholdContracts.java](../java/GraphCityThresholdContracts.java) validates that exact structure, leaves the caller's edge rows unchanged, computes checked-long all-pairs distances, excludes self, and implements the tie rule explicitly. If an interviewer generalizes the input to parallel roads, initialize the matrix cell with the minimum parallel weight instead of rejecting duplicates.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `n=4`, roads `[[0,1,3],[1,2,1],[1,3,4],[2,3,1]]`, threshold `4` | counts `[2,3,3,2]`; return `3` | official tie: cities `0` and `3` tie, so choose the larger index |
| 2 | `n=5`, roads `[[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]]`, threshold `2` | counts `[1,2,2,2,3]`; return `0` | official unique minimum and indirect paths |
| 3 | `n=3`, roads `[[0,1,1],[0,2,3]]`, threshold `2` | city `2` reaches nobody; return `2` | disconnected **within the threshold** is different from graph disconnection |
| 4 | `n=4`, only road `[0,1,5]`, threshold `1` | every count is `0`; return `3` | self is excluded and the all-city tie still chooses the greatest index |

### Pattern recognition

**Primary pattern:** all-pairs shortest paths followed by an ordered threshold reduction.

> **KEY INTUITION —** First compute the metric closure of the road graph; then each matrix row turns the graph question into a simple count.

Floyd-Warshall fits because `n <= 100`: after intermediate city `k`, `distance[i][j]` is optimal among paths whose internal cities are drawn from `0..k`. Positive weights also permit repeated Dijkstra. Prefer repeated Dijkstra for a much larger sparse graph; prefer Floyd-Warshall here for its compact invariant and predictable `n³` bound.

### Brute-force / straightforward baseline

For each source city, run Dijkstra and count finalized cities at distance at most the threshold. Doing this from all `n` sources costs `O(n(E+n) log n)` with an adjacency list and is a good independent oracle. Running a separate shortest-path search for every ordered **pair** repeats still more work; Floyd-Warshall shares all subpaths across the entire distance matrix.

### Optimized reasoning

1. Fill an `n×n` matrix with unreachable, set the diagonal to zero, and write each undirected road in both directions.
2. Run Floyd-Warshall with `middle` outermost. Guard both halves before checked addition.
3. For each city, count columns `other != city` with `distance[city][other] <= distanceThreshold`.
4. Scan cities in ascending order. Replace the answer when `reachable <= bestCount`; equality replacement is what leaves the greatest tied index.

```mermaid
flowchart LR
    C0((0)) ---|3| C1((1))
    C1 ---|1| C2((2))
    C1 ---|4| C3((3))
    C2 ---|1| C3
```

For threshold `4`, road `1—3=4` is not the best route between those cities: `1—2—3` costs `2`. Threshold counting must use shortest paths, not direct-road weights.

### Detailed dry run

Trace Example 1 after the all-pairs phase:

| City | Final distance row `[0,1,2,3]` | Other cities within `4` | Count | Best after scan |
|---:|---|---|---:|---|
| 0 | `[0,3,4,5]` | `{1,2}` | 2 | city `0`, count `2` |
| 1 | `[3,0,1,2]` | `{0,2,3}` | 3 | city `0`, count `2` |
| 2 | `[4,1,0,1]` | `{0,1,3}` | 3 | city `0`, count `2` |
| 3 | `[5,2,1,0]` | `{1,2}` | 2 | equality replaces `0`; answer `3` |

Two boundaries do the real work: distance exactly equal to `4` counts (`0↔2`), while each diagonal zero is excluded. Using `< threshold`, counting self, or updating only on `< bestCount` changes the answer.

### Java implementation / template

```java
static int findCity(int n, int[][] edges, int threshold) {
    long unreachable = Long.MAX_VALUE;
    long[][] distance = new long[n][n];
    for (int city = 0; city < n; city++) {
        Arrays.fill(distance[city], unreachable);
        distance[city][city] = 0L;
    }
    for (int[] edge : edges) {
        distance[edge[0]][edge[1]] = edge[2];
        distance[edge[1]][edge[0]] = edge[2];
    }

    for (int middle = 0; middle < n; middle++) {
        for (int from = 0; from < n; from++) {
            if (distance[from][middle] == unreachable) continue;
            for (int to = 0; to < n; to++) {
                if (distance[middle][to] == unreachable) continue;
                long candidate = Math.addExact(
                        distance[from][middle], distance[middle][to]);
                if (candidate < distance[from][to]) {
                    distance[from][to] = candidate;
                }
            }
        }
    }

    int answer = -1;
    int bestCount = Integer.MAX_VALUE;
    for (int city = 0; city < n; city++) {
        int reachable = 0;
        for (int other = 0; other < n; other++) {
            if (other != city && distance[city][other] <= threshold) reachable++;
        }
        if (reachable <= bestCount) { // equality keeps the greatest index
            bestCount = reachable;
            answer = city;
        }
    }
    return answer;
}
```

The companion contains the complete input validation and an independent repeated-Dijkstra oracle rather than testing Floyd-Warshall against itself.

### Key line to highlight

`if (reachable <= bestCount)` encodes the problem's secondary objective. With an ascending city scan, strict `<` would keep the **smallest** tied index. The Floyd transition is the prerequisite metric computation; this equality-aware reduction turns it into the requested city.

### Correctness checklist

1. Before Floyd-Warshall, the matrix represents zero-edge self paths and one-road paths.
2. After phase `middle=k`, each cell is the shortest path whose internal cities are limited to `0..k`: an optimal path either avoids `k` or splits into already-optimal `from→k` and `k→to` parts.
3. After the last phase every internal city is permitted, so each finite cell is the unrestricted shortest distance. Positive weights guarantee no negative-cycle qualification is needed.
4. The row scan counts exactly the other cities meeting the inclusive threshold, so `reachable` is the problem's primary score.
5. After scanning city `i`, `answer` has the minimum score among `0..i` and is the greatest index attaining it: a smaller score replaces; an equal score also replaces with current, larger `i`. The terminal answer therefore satisfies both objectives.

### Boundary conditions

- Enforce `2 <= n <= 100`, a nonempty edge list, three fields per edge, and endpoints `0 <= from < to < n`.
- The exact contract has distinct endpoint pairs and no self-loops; generalized parallel roads require taking the minimum weight.
- Roads and threshold are positive. This enables Dijkstra and safe threshold pruning in the alternative solution.
- Disconnected cities have infinite distance and are not counted; a high-index isolated city may win.
- Threshold comparison is inclusive: use `<=`, not `<`.
- Never count `city` itself even though its diagonal distance is zero.
- Preserve the input edge list; the result is only an index.
- Guard unreachable operands before addition and use `long`/checked arithmetic even though official bounds keep valid sums modest.

### Complexity — derive it instead of memorizing it

Matrix initialization costs `O(n²)`, roads cost `O(E)`, Floyd-Warshall costs `O(n³)`, and threshold counting costs `O(n²)`. The total is **`O(n³ + E)` time**, dominated by `O(n³)`, with **`O(n²)` space** for the distance matrix.

### Memoization / repeated-work note

The completed matrix is the reusable summary: every threshold test becomes one constant-time cell lookup. If there is only one source query, all-pairs preprocessing is wasteful; if the same static road graph receives many thresholds, compute the matrix once and reuse or sort each row's non-self distances for faster repeated counts.

> **MEMORY TRICK —** FLOYD = UNLOCK ONE MORE INTERMEDIATE.

### Interview follow-ups and variations

1. Implement repeated heap Dijkstra and stop when the heap minimum exceeds the threshold; compare its sparse-graph cost with Floyd-Warshall.
2. Return every minimum-count city rather than only the greatest index.
3. Support parallel roads by retaining the minimum direct weight for each pair.
4. Answer many thresholds on one static graph by sorting each completed distance row and binary-searching counts.
5. If roads change online, discuss recomputation versus dynamic shortest-path techniques instead of pretending the static matrix remains valid.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2319–2365.
- Three earlier Graph Markdown editions agree on the Floyd-Warshall invariant, self-exclusion and equality-aware greatest-index rule. The older DOCX has no matching section. Their compact unchecked-infinity snippet was not copied.
- Current contract/reference checks: [LeetCode 1334](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/), [Take U Forward G-43 lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/find-city-smallest-number-neighbors-threshold-distance), [Take U Forward practice contract](https://takeuforward.org/practice/dsa/find-the-city-with-the-smallest-number-of-neighbors), and [Java 21 `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(long,long)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-44-minimum-spanning-tree-theory"></a>
## G-44. Minimum Spanning Tree — Theory

[← G-43](#g-43-find-the-city-with-smallest-reachable-count) · [Index](#navigation-and-index) · [G-45 →](#g-45-prim-algorithm)

### Detailed question understanding

A **spanning tree** of a connected, weighted, undirected graph contains every vertex, is connected, and has no cycle. Those conditions force exactly `V-1` selected edges. Its weight is the sum of those edge weights; a **minimum spanning tree (MST)** has the least total weight among all spanning trees.

This is a global connection-cost objective, not a source-distance objective. A shortest-path tree minimizes each root-to-vertex distance, while an MST minimizes only the sum of its selected edges. Neither is generally the other.

The selected lesson defines the connected case. The reusable executable [GraphMstTheoryContracts.java](../java/GraphMstTheoryContracts.java) accepts a read-only `int[][]` undirected edge list, returns one immutable edge witness plus checked-`long` total weight, permits equal/zero/negative weights and parallel edges, ignores self-loops as ineligible, and rejects a disconnected graph rather than silently returning a forest.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | Triangle edges `0—1:1`, `1—2:2`, `0—2:5` | choose weights `1,2`; total `3` | selected-source example; `V-1=2` edges connect all vertices |
| 2 | Four-cycle with every edge weight `1` | any three cycle edges form an MST of weight `3` | equal weights can produce several different MSTs with the same optimum |
| 3 | Triangle weights `-4,2,5` | choose `-4,2`; total `-2` | negative edges are legal; MST has no “negative-cycle” problem because the answer is a tree |
| 4 | `V=3`, only edge `0—1:7` | no spanning tree; reject (or explicitly request a minimum spanning forest) | connectivity is an existence condition, not an implementation detail |

### Pattern recognition

**Primary pattern:** greedy choice certified by a cut.

For any partition of the vertices into two nonempty sides, an edge with minimum weight among those crossing that cut is **safe** for some MST (and, when uniquely lightest, belongs to every MST). Prim repeatedly uses the cut between its current tree and the unselected vertices. Kruskal uses cuts between the components of its current forest.

The dual memory aid is the **cycle property**: a uniquely heaviest edge on a cycle cannot belong to an MST, because removing it preserves connectivity and makes the tree cheaper.

> **KEY INTUITION —** Grow a connected acyclic witness with safe crossing edges; minimize the total selected weight, not distances from a source.

### Brute-force / straightforward baseline

Enumerate every subset of exactly `V-1` edges, reject any subset that is cyclic or disconnected, sum the survivors, and keep the least total. This is a strong oracle for tiny graphs, but it examines up to `2^E` subsets. The cut property removes that combinatorial search: it proves that a locally light crossing edge can be committed without enumerating the trees that contain it.

### Optimized reasoning

One theory-to-code bridge is lazy Prim:

1. Start with any one vertex in the tree; the zero-edge singleton is already a tree.
2. Put every incident edge that crosses to an unselected vertex into a minimum heap.
3. Remove the lightest candidate. Skip it if both endpoints are already selected; otherwise accept it, add the new vertex, and expose that vertex's outgoing edges.
4. Stop after `V-1` accepted edges. If the heap empties first, the graph is disconnected.

**Invariant:** before every acceptance, the selected edges form a tree on exactly the selected vertices, and the heap contains every currently exposed crossing edge (possibly plus stale edges whose far endpoint has since joined). The minimum eligible heap edge is therefore a lightest edge across the current-tree cut, so the cut property makes it safe.

```mermaid
flowchart LR
    A((0)) ---|1 ✓| B((1))
    B ---|2 ✓| C((2))
    A ---|5 rejected| C
    linkStyle 0,1 stroke:#16a34a,stroke-width:4px
    linkStyle 2 stroke:#dc2626,stroke-width:2px,stroke-dasharray:5 5
```

The chosen green edges connect all three vertices with total `3`. Adding the red edge would create a cycle, and exchanging either chosen edge for it would increase the total.

### Detailed dry run

Trace Example 1 from vertex `0`:

| Step | Current tree vertices | Eligible heap minimum | Decision | Accepted weights | Total |
|---:|---|---|---|---|---:|
| 0 | `{0}` | `0—1:1` | lightest edge across cut `{0} \| {1,2}`; accept | `[1]` | 1 |
| 1 | `{0,1}` | `1—2:2` | lightest edge across cut `{0,1} \| {2}`; accept | `[1,2]` | 3 |
| 2 | `{0,1,2}` | `0—2:5` | stale: both endpoints are already in the tree; skip | `[1,2]` | 3 |

At two accepted edges, the witness has `V-1` edges. Because each acceptance introduced one previously unselected vertex, it is connected and acyclic, so it is a spanning tree.

### Java implementation / template

```java
record Arc(int to, int weight) {}
record Candidate(int from, int to, int weight) {}
record Result(long weight, List<Candidate> edges) {}

static Result mst(int vertexCount, int[][] edges) {
    List<List<Arc>> graph = new ArrayList<>();
    for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
    for (int[] edge : edges) {
        graph.get(edge[0]).add(new Arc(edge[1], edge[2]));
        if (edge[0] != edge[1]) graph.get(edge[1]).add(new Arc(edge[0], edge[2]));
    }

    boolean[] inTree = new boolean[vertexCount];
    PriorityQueue<Candidate> heap = new PriorityQueue<>(
            Comparator.comparingInt(Candidate::weight));
    List<Candidate> chosen = new ArrayList<>();
    long total = 0L;

    inTree[0] = true;
    for (Arc arc : graph.get(0)) heap.add(new Candidate(0, arc.to(), arc.weight()));
    while (!heap.isEmpty() && chosen.size() < vertexCount - 1) {
        Candidate edge = heap.remove();
        if (inTree[edge.to()]) continue;       // stale or cycle-closing candidate
        inTree[edge.to()] = true;              // accept one safe crossing edge
        total = Math.addExact(total, (long) edge.weight());
        chosen.add(edge);
        for (Arc arc : graph.get(edge.to())) {
            if (!inTree[arc.to()]) {
                heap.add(new Candidate(edge.to(), arc.to(), arc.weight()));
            }
        }
    }
    if (chosen.size() != vertexCount - 1) {
        throw new IllegalArgumentException("graph must be connected");
    }
    return new Result(total, List.copyOf(chosen));
}
```

The companion adds full validation, a deterministic tie-break, singleton handling, immutable witness records, a Kruskal cross-oracle, exhaustive tiny-graph enumeration, and input-ownership checks. G-45 and G-47 deepen Prim and Kruskal mechanics separately; this card's purpose is the shared theory that proves both.

### Key line to highlight

`if (inTree[edge.to()]) continue` is not merely a performance check. Lazy Prim can hold an edge that once crossed the cut but later has both endpoints inside the tree. Accepting it would add no vertex, create a cycle, corrupt the `V-1` certificate, and double-count weight.

### Correctness checklist

1. Initially the selected vertex set `{0}` and empty edge set form a tree, and the heap contains its crossing edges.
2. Skipping a stale edge changes neither the tree nor its invariant.
3. An accepted candidate crosses from the current tree to one new vertex. Adding it preserves connectivity and cannot create a cycle.
4. It is a minimum-weight crossing edge. By the cut exchange argument, if an MST lacks it, add it to that MST, then remove another edge crossing the same cut; the result is no heavier and includes the accepted edge. Thus every acceptance is compatible with an optimum.
5. After `V-1` acceptances, exactly `V` vertices are in one connected acyclic subgraph, so it is a spanning tree. Repeated safe exchanges establish that its weight is minimum.
6. If the heap empties earlier, no edge crosses from selected to unselected vertices, proving the graph is disconnected and has no spanning tree.

### Boundary conditions

- `V=1` has the unique empty spanning tree of weight `0`; `V<=0` is invalid.
- A disconnected graph has no spanning tree. Return a forest only when that different contract is explicit.
- Equal edge weights may yield multiple valid MST witnesses; compare optimal weight or validate the witness, not one fixed edge list.
- Zero and negative weights are valid. Greedy comparisons still work because MST reasoning is not shortest-path relaxation.
- Parallel edges are independent candidates; a self-loop can never connect two components and is never selected.
- Preserve the caller's edge rows. Sorting them in place for Kruskal would violate a read-only contract unless copied first.
- Use `long` for the total and checked addition. An `int` edge weight does not imply the sum fits `int`.
- Deterministic output needs a stated secondary comparator; optimal weight itself does not depend on tie order.

### Complexity — derive it instead of memorizing it

The lazy heap implementation inserts each undirected edge at most twice and removes at most that many candidates. Its time is **`O(E log E)`**, equivalent to `O(E log V)` for a simple connected graph, and its adjacency lists plus heap use **`O(V+E)` space**. Eager Prim can keep one best edge per outside vertex for `O(E log V)` time; Kruskal sorts once for `O(E log E)` time. The exponential baseline is `O(2^E · (V+E))` in the blunt subset form.

### Memoization / repeated-work note

There are no overlapping subproblems to memoize. `inTree` is the monotone history that makes stale heap candidates cheap to reject. For repeated MST queries on one unchanged graph, cache the completed tree only if the return contract permits it; changing one edge weight can invalidate many choices, so a static MST is not a generally reusable answer to dynamic updates.

> **MEMORY TRICK —** CUT SAYS “SAFE TO ADD”; CYCLE SAYS “SAFE TO DROP.”

### Interview follow-ups and variations

1. Implement Prim with a heap, then Kruskal with sorted edges and DSU; name the cut each one uses.
2. Return a minimum spanning forest for a disconnected graph and state how component count changes the edge certificate.
3. Certify a proposed tree: verify `V-1`, connectivity, acyclicity, total weight, then check cut optimality.
4. Prove uniqueness when every edge weight is distinct; give a counterexample with equal weights.
5. Explain why adding the same constant to every edge preserves MST order but can change shortest paths by changing paths with different edge counts.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2370–2416.
- The three earlier Markdown workbooks and corroborating DOCX contain Prim/Kruskal implementation cards rather than a matching standalone G-44 theory card. Their useful `V-1` certificate, cut invariant, disconnected-case warning and complexity comparison were retained; their compact unchecked implementations were not copied and no duplicate guide was created.
- Current primary/reference checks: [Take U Forward MST lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/find-the-mst-weight), [Princeton Algorithms 4.3 MST definitions, assumptions and cut property](https://algs4.cs.princeton.edu/43mst/), and [Java 21 `Math.addExact`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html#addExact(long,long)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-45-prim-algorithm"></a>
## G-45. Prim Algorithm

[← G-44](#g-44-minimum-spanning-tree-theory) · [Index](#navigation-and-index) · [G-46 →](#g-46-disjoint-set-union)

### Detailed question understanding

The current judge gives a **connected, simple, undirected, positively weighted graph** with vertices `0..V-1` and edge rows `[u,v,w]`. Return only the sum of the weights in a minimum spanning tree, using Prim's algorithm to grow one tree from a chosen start vertex.

Current constraints are `2 <= V <= 1000`, `V-1 <= E <= V(V-1)/2`, `1 <= w <= 1000`, with no self-loops or parallel endpoint pairs. The selected source's one-vertex example is mathematically valid (`0`) but lies outside this current judge's input range; do not make an exact adapter accept it silently.

The executable [GraphPrimMstContracts.java](../java/GraphPrimMstContracts.java) validates that exact contract, preserves the caller's edge rows, uses checked accumulation before returning `int`, rejects a disconnected extension explicitly, and cross-checks Prim against an independent sorted-edge/DSU oracle.

### Three requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `V=3`, edges `[[0,1,5],[1,2,3],[0,2,1]]` | `4` from weights `1+3` | current judge sample; the cheapest first edge alone is not the whole answer |
| 2 | `V=5`, edges `[[0,1,2],[0,3,6],[1,2,3],[1,3,8],[1,4,5],[2,4,7],[3,4,9]]` | `16` from `2+3+5+6` | current Take U Forward sample and the full trace below |
| 3 | four-cycle, every edge weight `1` | `3`; several edge sets are valid | equal frontier weights need not produce one unique witness, but the total is fixed |
| 4 | `V=2`, edge `[0,1,5]` | `5` | smallest current legal graph; generalized `V=1 -> 0` is outside the judge contract |

### Pattern recognition

**Primary pattern:** a minimum heap over the current tree's crossing-edge frontier.

The heap entry `(weight, vertex)` means: “this vertex can join the current tree through an edge of this weight.” Multiple entries may target the same vertex. Only the **first popped entry that reaches an unselected vertex** is accepted; later entries are stale because they no longer cross the tree/outside cut.

> **KEY INTUITION —** POP THE LIGHTEST CROSSING EDGE; PAY ONLY WHEN ITS VERTEX JOINS.

### Brute-force / straightforward baseline

The dense-array form of Prim keeps `key[v]`, the cheapest edge currently known from the tree to unselected vertex `v`, and scans all `V` keys to choose the next vertex. It is already greedy—not exponential—but repeats a full `V`-entry minimum scan `V` times: `O(V^2 + E)` time. That can be appropriate for dense graphs. On sparse input, an adjacency list plus heap avoids scanning vertices whose key cannot be minimum.

### Optimized reasoning

1. Build an undirected adjacency list; each input edge appears in both endpoint lists.
2. Seed the heap with synthetic state `(0, vertex=0)`. The zero pays for choosing a root, not for a real edge.
3. Pop minimum. If its vertex is already in the tree, skip it without adding its weight.
4. Otherwise mark the vertex, add the entry weight, then push every edge from it to a currently unselected neighbor.
5. Stop after accepting `V` vertices. The `V-1` real accepted entries form the MST; an empty heap before then means the graph was disconnected.

**Invariant:** the accepted entries form a tree on exactly the marked vertices, and every edge exposed from that tree to an unmarked vertex is represented in the heap unless a cheaper or equal entry to the same vertex is also present. Therefore the first eligible pop is a lightest crossing edge and is safe by the cut property.

```mermaid
flowchart LR
    V0((0)) ---|2| V1((1))
    V0 ---|6| V3((3))
    V1 ---|3| V2((2))
    V1 ---|8| V3
    V1 ---|5| V4((4))
    V2 ---|7| V4
    V3 ---|9| V4
    linkStyle 0,1,2,4 stroke:#16a34a,stroke-width:4px
    linkStyle 3,5,6 stroke:#64748b,stroke-width:2px,stroke-dasharray:5 5
```

Green edges are one MST of total `16`. Prim discovers other edges too; discovery makes an edge a candidate, not a commitment.

### Detailed dry run

Trace Example 2. Heap notation is `weight:parent→vertex`; only the relevant minimums are shown.

| Pop | Marked before | Decision | Newly exposed candidates | Running total |
|---|---|---|---|---:|
| `0:root→0` | `{}` | accept root `0` | `2:0→1`, `6:0→3` | 0 |
| `2:0→1` | `{0}` | accept `1` | `3:1→2`, `5:1→4`, `8:1→3` | 2 |
| `3:1→2` | `{0,1}` | accept `2` | `7:2→4` | 5 |
| `5:1→4` | `{0,1,2}` | accept `4` | `9:4→3` | 10 |
| `6:0→3` | `{0,1,2,4}` | accept `3`; all `V` vertices are marked | none needed | 16 |

If the loop continued, `7:2→4`, `8:1→3`, and `9:4→3` would all be stale. Adding any of those weights would double-count a vertex and create a cycle in the conceptual witness.

### Java implementation / template

```java
record Arc(int to, int weight) {}
record State(int weight, int vertex) {}

static int spanningTree(int vertexCount, int[][] edges) {
    List<List<Arc>> graph = new ArrayList<>(vertexCount);
    for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
    for (int[] edge : edges) {
        graph.get(edge[0]).add(new Arc(edge[1], edge[2]));
        graph.get(edge[1]).add(new Arc(edge[0], edge[2]));
    }

    boolean[] inTree = new boolean[vertexCount];
    PriorityQueue<State> heap = new PriorityQueue<>(
            Comparator.comparingInt(State::weight)
                    .thenComparingInt(State::vertex));
    heap.add(new State(0, 0));
    long total = 0L;
    int selected = 0;

    while (!heap.isEmpty() && selected < vertexCount) {
        State state = heap.remove();
        if (inTree[state.vertex()]) continue; // stale entry: do not pay twice

        inTree[state.vertex()] = true;
        selected++;
        total = Math.addExact(total, (long) state.weight());
        for (Arc arc : graph.get(state.vertex())) {
            if (!inTree[arc.to()]) heap.add(new State(arc.weight(), arc.to()));
        }
    }
    if (selected != vertexCount) {
        throw new IllegalArgumentException("graph must be connected");
    }
    return Math.toIntExact(total);
}
```

The companion adds exact constraint validation, pair deduplication, input-ownership protection, deterministic secondary heap keys, and an independent Kruskal oracle. The judge needs only the total; storing `parent` in each heap state is the small extension needed to return the actual MST edges.

### Key line to highlight

`if (inTree[state.vertex()]) continue` must occur **before** adding `state.weight()`. Lazy Prim deliberately permits duplicate destinations in the heap. Paying before the stale check turns discarded candidates into fake MST edges and can produce more than `V-1` paid connections.

### Correctness checklist

1. The synthetic root state creates a one-vertex tree of cost zero.
2. Skipping a stale state changes neither the tree nor its total.
3. For an eligible state, the heap order makes its edge a minimum-weight edge crossing from marked to unmarked vertices.
4. By the cut property, some MST contains that edge. Accepting it adds exactly one new vertex, so connectivity grows without a cycle and the invariant is preserved.
5. After `V` accepted vertices, the root plus `V-1` real accepted edges form a spanning tree. Repeating the safe-edge argument proves its total is minimum.
6. If the heap empties early, no crossing edge reaches the remaining vertices, proving disconnection; rejecting is correct for the connected-input contract.

### Boundary conditions

- Enforce current bounds: `2..1000` vertices, `V-1..V(V-1)/2` edges, and weights `1..1000`.
- The current judge excludes self-loops and parallel pairs. A generalized multigraph needs either both candidates or the lightest parallel edge retained.
- The graph is promised connected; a reusable API should still detect an early-empty heap rather than return a partial-tree total.
- Equal weights can create multiple valid MSTs. Java `PriorityQueue` does not promise which equal element is removed first, so add secondary keys only when deterministic witnesses/traces matter.
- The selected source's `V=1 -> 0` is a valid generalized boundary but not a current judge input.
- Mark on **pop/accept**, not on push: a later, cheaper edge may reach the same vertex before its first acceptance.
- Preserve the edge rows. Prim needs no input sorting or mutation.
- Accumulate in `long` and convert deliberately even though the current maximum MST total fits `int`.

### Complexity — derive it instead of memorizing it

Building adjacency costs `O(V+E)`. Each undirected edge can create at most two heap entries; every offer/poll is `O(log E)`. Thus lazy Prim is **`O(E log E)`**, which is `O(E log V)` for this simple graph because `E <= V(V-1)/2`, with **`O(V+E)` auxiliary space** for adjacency, heap, and membership. Dense key-scanning Prim is `O(V^2+E)` and may be preferable when `E` is near `V^2`.

### Memoization / repeated-work note

This is not dynamic programming. `inTree[]` is a monotone finalization record: it prevents stale heap entries from being paid twice. Eager Prim additionally stores the best known crossing weight per unmarked vertex, replacing duplicates with decrease-key behavior. Repeated queries on an unchanged graph may reuse the completed MST, but any edge update can invalidate it.

> **MEMORY TRICK —** ROOT COSTS ZERO; FIRST VALID POP PAYS; REPEATED POP SKIPS.

### Interview follow-ups and variations

1. Return the actual MST edges by storing `parent` in each heap state.
2. Implement eager Prim with `bestWeight[]` and an indexed heap; compare its heap size to lazy Prim.
3. For a disconnected graph, restart Prim from each unmarked vertex to return a minimum spanning forest.
4. Compare heap Prim, `O(V^2)` dense Prim, and Kruskal for sparse edge lists versus dense matrices.
5. Explain why marking on push is wrong by constructing a vertex first offered through weight `10`, then through weight `1`.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2421–2467.
- Three earlier Markdown workbooks and the corroborating DOCX agree on the crossing-edge heap, skip-visited rule and `O(E log V)` simple-graph lens. Their compact snippets omit exact validation, deterministic ties, ownership and explicit disconnected handling, so those snippets were not copied and no duplicate Prim guide was created.
- Current primary/reference checks: [Take U Forward Prim's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/graphs/prims-algorithm), [GeeksforGeeks current MST judge contract](https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1), [Princeton Algorithms 4.3 lazy/eager Prim](https://algs4.cs.princeton.edu/43mst/), and [Java 21 `PriorityQueue`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-46-disjoint-set-union"></a>
## G-46. Disjoint Set Union (Union-Find)

[← G-45](#g-45-prim-algorithm) · [Index](#navigation-and-index) · [G-47 →](#g-47-kruskal-algorithm)

### Detailed question understanding

**DSU is not a traversal algorithm.** It maintains a changing partition of elements into disjoint connected groups while supporting two questions efficiently:

1. **FIND(x):** which component/set currently owns x?
2. **UNION(a,b):** merge the components containing a and b.

Use it when the story repeatedly says **connect, merge, same group, redundant edge, component size, dynamic island, account identity, or Kruskal**.

```text
STATE = parent[] forest + size[] (or rank[])
FIND  = representative/root of a component
UNION = attach one representative tree below another
GOAL  = answer connectivity/merge questions without re-traversing whole components
```

### Exact reusable API contract

The selected lesson uses nodes `1..N`; this repository's reusable Java API deliberately uses elements **`0..n-1`**. Translate labels at the adapter boundary instead of mixing conventions inside the data structure.

- `new DisjointSet(n)` creates `n >= 0` singleton components.
- `find(x)` returns an **opaque current representative**. Callers may compare representatives, but must not rely on a particular root number remaining stable after later unions.
- `union(a,b)` returns `true` exactly when two different components merge. A self/duplicate union returns `false`, changes no component size/count, and is not an error.
- `connected(a,b)`, `componentSize(x)`, and `componentCount()` expose semantic state without leaking the parent forest.
- Every element argument must lie in `[0,n)`; a multi-argument call validates **all** indices before any path compression can mutate the forest. The structure owns its arrays and is not thread-safe.

The current Take U Forward lesson presents both rank and size variants over `1..N`. This card implements **union by size** only: combining rank and size update rules in one array is a bug, not an extra optimization.

### Four clarifying examples

| # | Operations | Result | What it teaches |
|---:|---|---|---|
| 1 | `n=4; union(0,1); union(1,2)` | returns `true,true`; `connected(0,2)=true`; count `2` | connectivity is transitive |
| 2 | sets `{0,1,2}`, `{3,4}`; `union(2,4)` | returns `true`; `componentSize(3)=5` | union must merge **roots**, not arbitrary nodes |
| 3 | `union(0,1)` followed by `union(1,0)` | second call returns `false`; size `2`, count unchanged | same-root edge is redundant |
| 4 | `n=5; union(0,1); union(3,4)` | components `{0,1}`, `{2}`, `{3,4}`; count `3` | component count changes only on a successful union |

### Visual model

The solid arrows are parent links. The dotted arrow names the two operations separating the snapshots: union by size attaches root `3` below root `0`, then `find(4)` compresses `4` directly to `0`.

```mermaid
flowchart TB
    subgraph Before[Before merge]
        A0["root 0, size 3"] --> A1["1"]
        A0 --> A2["2"]
        B3["root 3, size 2"] --> B4["4"]
    end
    subgraph After[After union and find(4)]
        C0["root 0, size 5"] --> C1["1"]
        C0 --> C2["2"]
        C0 --> C3["3"]
        C0 --> C4["4"]
    end
    A0 -. "union(2,4), then find(4)" .-> C0
```

> **MEMORY TRICK — FIND COMPRESSES; UNION BALANCES.**

### Why the naive approach repeats work

Suppose each connectivity query runs DFS/BFS from `a` to see whether `b` is reachable. With many interleaved merges and queries, the same component may be traversed repeatedly.

A naive parent forest is better, but arbitrary unions can create:

```text
0 <- 1 <- 2 <- 3 <- 4 <- 5
```

Then `find(5)` walks the whole chain: `O(n)`.

DSU removes both forms of repeated work:

- **union by size/rank** prevents tall trees from forming quickly;
- **path compression** remembers the representative discovered by a find and rewires visited nodes to it.

This is the DSU equivalent of memoizing repeated ownership lookup.

### Optimized invariant

For every element `x`:

- repeatedly following `parent[x]` ends at a root `r`;
- a root satisfies `parent[r] == r`;
- two elements are in the same set **iff** their roots are equal;
- `size[r]` is meaningful only when `r` is a current root.

Never compare `parent[a] == parent[b]` as a substitute for `find(a) == find(b)`: two nodes can have different immediate parents but the same representative.

### Detailed dry run

Start with six isolated elements:

```text
parent = [0,1,2,3,4,5]
size   = [1,1,1,1,1,1]
components = 6
```

| Step | Operation | Roots before | Structural change | components |
|---:|---|---|---|---:|
| 1 | `union(0,1)` | 0,1 | 1→0; size[0]=2 | 5 |
| 2 | `union(2,3)` | 2,3 | 3→2; size[2]=2 | 4 |
| 3 | `union(3,4)` | find(3)=2, 4 | 4→2; size[2]=3 | 3 |
| 4 | `union(1,4)` | find(1)=0, find(4)=2 | smaller root 0→2; size[2]=5 | 2 |
| 5 | `find(1)` | path 1→0→2 | compress: parent[1]=2 | 2 |
| 6 | `union(0,4)` | both root 2 | no merge; redundant | 2 |

After step 5 a useful snapshot is:

```text
parent ≈ [2,2,2,2,2,5]
root 2 owns {0,1,2,3,4}; root 5 owns {5}
```

The exact non-root parent layout can differ depending on earlier compression calls; **component membership must not depend on a particular internal tree shape**.

### Java implementation — union by size + path compression

```java
final class DisjointSet {
    private final int[] parent;
    private final int[] size;
    private int components;

    DisjointSet(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        parent = new int[n];
        size = new int[n];
        components = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        checkElement(x);
        return findValidated(x);
    }

    private int findValidated(int x) {
        int root = x;
        while (root != parent[root]) root = parent[root];

        while (x != root) {             // full iterative path compression
            int next = parent[x];
            parent[x] = root;
            x = next;
        }
        return root;
    }

    boolean union(int a, int b) {
        checkElement(a);
        checkElement(b);                 // complete validation before compression
        int ra = findValidated(a);
        int rb = findValidated(b);

        if (ra == rb) return false;      // already connected

        // Attach smaller below larger; smaller-root tie is deterministic only.
        if (size[ra] < size[rb] || (size[ra] == size[rb] && ra > rb)) {
            int tmp = ra;
            ra = rb;
            rb = tmp;
        }

        parent[rb] = ra;
        size[ra] += size[rb];
        components--;
        return true;
    }

    boolean connected(int a, int b) {
        checkElement(a);
        checkElement(b);
        return findValidated(a) == findValidated(b);
    }

    int componentSize(int x) {
        checkElement(x);
        return size[findValidated(x)];
    }

    int componentCount() {
        return components;
    }

    private void checkElement(int x) {
        if (x < 0 || x >= parent.length) {
            throw new IndexOutOfBoundsException(
                    "element " + x + " outside [0," + parent.length + ")");
        }
    }
}
```

The executable companion, [`GraphDisjointSetContracts.java`](../java/GraphDisjointSetContracts.java), adds a deliberately independent `O(n)` relabeling oracle, a one-million-element boundary, operation-order metamorphism, seeded mixed-operation streams, and exact pre-mutation snapshots for invalid multi-argument calls. Iterative compression avoids making stack depth part of the reusable API; union by size already bounds height, but the loop is just as explicit.

### Atomic validation before path compression

Path compression is an internal performance mutation. That is harmless during a valid query, but it creates an easy-to-miss boundary bug: `find(a)` may rewrite several parents before a later `find(b)` discovers that `b` is invalid. If the contract says invalid calls fail before mutation, validating arguments one at a time inside `find` is insufficient.

The safe sequence is:

```mermaid
flowchart TD
    R["union(a,b) or connected(a,b)"] --> V["validate a and b"]
    V -->|invalid| X["throw; forest unchanged"]
    V -->|valid| F["find and compress both paths"]
    F --> M["merge roots or answer query"]
```

Four boundary calls make the distinction concrete:

| # | Starting call | Result | Forest ownership guarantee |
|---:|---|---|---|
| 1 | layered path `7→6→4→0`; `union(7,8)` in an eight-element DSU | `IndexOutOfBoundsException` | `7→6→4→0` remains byte-for-byte unchanged; the valid first path is not compressed |
| 2 | same path; `connected(7,-1)` | `IndexOutOfBoundsException` | read-like connectivity query also performs no partial compression |
| 3 | same path; valid `connected(7,0)` | `true` | valid call may compress `7` and its visited ancestors directly to root 0 |
| 4 | valid duplicate `union(7,0)` after compression | `false` | no component size/count change because both representatives already match |

The regression forest is deliberately deep enough to expose partial mutation:

```text
before rejected call: parent = [0,0,0,2,0,4,4,6]
validate 7           : valid, but do not find/compress yet
validate 8           : invalid -> throw
after rejected call : parent = [0,0,0,2,0,4,4,6]
```

This is an API atomicity guarantee, not a DSU asymptotic requirement. Competitive-programming snippets often assume trusted indices; a reusable library must either document that assumption or validate the complete request before performing any structural optimization.

### The two lines interviewers care about

```java
parent[x] = root;                  // compress every traversed path node
parent[smallerRoot] = largerRoot;  // link representatives, never raw inputs
```

The first line turns information learned during a lookup into future speed. The second prevents a large tree from being unnecessarily placed below a small one.

### Correctness reasoning

**Claim 1 — find returns the component representative.** Initially each node is its own root. A union changes only one root's parent to another root, so parent links never connect two elements unless their sets are intentionally merged. Following parents therefore ends at the representative of exactly that merged set. Path compression changes intermediate parent pointers to the **same root**, so it preserves membership.

**Claim 2 — union merges exactly two components.** If `find(a)==find(b)`, they already belong to one component and no change is required. Otherwise attaching one root beneath the other creates exactly one parent connection between the two previously disjoint trees. No third component is touched.

**Claim 3 — union-by-size changes performance, not semantics.** Choosing which root becomes parent changes only tree shape; both sets still receive the same representative afterward.

**Claim 4 — sizes and count remain exact.** Initially every root has size one and the count is `n`. A successful union adds the two disjoint root sizes and decrements the count once. A failed union changes neither value. Induction over calls therefore preserves root cardinality and the number of partition blocks.

### Complexity — derive it instead of saying "O(1)"

Initialization costs `O(n)` time and `O(n)` space.

With **both** path compression and union by size/rank, a sequence of `m` DSU operations costs `O(m alpha(n))` amortized, where `alpha` is the inverse Ackermann function and grows extraordinarily slowly. Treat this as practically constant for normal inputs, but in an interview say **amortized O(alpha(n))**, not literally O(1).

Useful contrast:

| Implementation | Typical bound |
|---|---|
| arbitrary parent attachment | find can degrade to `O(n)` |
| union by size/rank, no path compression | `O(log n)` per operation |
| size/rank + path compression | `O(alpha(n))` amortized |

### Boundary conditions and common mistakes

- `n=0`: constructor is valid, but no element index is valid.
- `n=1`: find returns itself; self-union must not decrement component count.
- Duplicate edges: `union` should return false when roots already match.
- Always call `find` before merging; attaching `parent[b]=a` directly can corrupt balancing metadata.
- Update `size[]` only for the surviving root.
- Rank and size are different heuristics; do not increment "rank" as though it were component size.
- Representatives and non-root parent layouts are not stable output. Deterministic equal-size ties help tests and traces, but callers must depend only on partition membership, size, and count.
- Do not expose the mutable arrays. External writes can create cycles, corrupt sizes, or make a parent escape `[0,n)`.
- Standard DSU handles **merges**, not arbitrary online deletions/splits. Dynamic connectivity with deletions needs more advanced machinery or offline reversal techniques.

### Pattern recognition map

| Problem clue | DSU move |
|---|---|
| edge joins two previously separate components | `union(u,v)` |
| "are these connected?" | compare roots |
| redundant connection / cycle in undirected incremental graph | union fails because roots already equal |
| Kruskal MST | accept edge iff union succeeds |
| number of components | start at n, decrement on successful union |
| largest merged group | maintain root size |
| Accounts Merge | union account IDs sharing an email |
| Number of Islands II | create/activate cells, union active neighbors |

### Related variations

1. **Union by rank** instead of size: same asymptotic performance.
2. **Rollback DSU:** supports undo for offline divide-and-conquer connectivity; ordinary path compression is usually avoided because rollback must restore mutations.
3. **Weighted/potential DSU:** stores relative information such as parity or distance-to-parent.
4. **DSU on a grid:** flatten `(r,c)` to `r * cols + c`.
5. **Kruskal:** sort edges by weight, union endpoints only when they are in different components.

### Interview follow-ups

1. Why is `parent[a] == parent[b]` insufficient for connectivity?
2. What exact repeated work does path compression remove?
3. Why does union by size prevent long chains?
4. Can DSU detect a cycle in a directed graph? Standard DSU is naturally suited to undirected connectivity; directed cycles usually need DFS state or topological methods.
5. Why is the complexity amortized rather than worst-case constant per call?
6. How would you maintain component count and maximum component size?

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`. The original G-46 card at lines 2472–2518 was already promoted; this pass compares only the Java pattern-library DSU at lines 3243–3282. Its recursive compression, union-by-size and root-only attachment are already canonical. The unchecked recursive class is not copied; comparing it with the reusable contract instead exposed and closed the partial-compression-on-invalid-second-argument gap.
- Three earlier Markdown editions and the corroborating DOCX agree on representative forests, successful-union counting, union by size/rank, path compression, and the compression snapshot. Their compact snippets omit index validation, ownership, component-count/size contracts, deterministic traces, and independent checks, so they were not copied and no duplicate DSU guide was created.
- Current primary/reference checks, reverified 2026-12-12: [Take U Forward DSU lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/disjoint-set-union), [CP-Algorithms DSU](https://cp-algorithms.com/data_structures/disjoint_set_union.html), [Princeton Union-Find case study](https://algs4.cs.princeton.edu/15uf/), and [Princeton weighted quick-union with full path compression](https://algs4.cs.princeton.edu/15uf/WeightedQuickUnionPathCompressionUF.java.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-47-kruskal-algorithm"></a>
## G-47. Kruskal Algorithm

[← G-46](#g-46-disjoint-set-union) · [Index](#navigation-and-index) · [G-48 →](#g-48-number-of-provinces-dsu)

### Detailed question understanding

The current judge gives a **connected, simple, undirected, positively weighted** graph as `V` zero-based vertices and edge rows `[u,v,w]`. Return only the sum of one minimum spanning tree's edge weights.

| Contract item | Exact meaning |
|---|---|
| Vertex/edge range | `2 <= V <= 1000`, `V-1 <= E <= V(V-1)/2`; endpoints are distinct members of `0..V-1` |
| Weight range | `1 <= w <= 1000` |
| Graph promise | connected, no self-loops and no parallel edges |
| Output | one `int` MST total; the maximum promised total is `999 * 1000 = 999000` |
| Ownership | treat the caller's edge rows as read-only; sort copied edge objects, not `edges` itself |
| Equal weights | legal; the MST may be non-unique, but every minimum total is the same |

The word **minimum** applies to the **sum of all selected tree edges**. It does not mean shortest paths from a source. Kruskal grows a forest globally: examine edges from lightest to heaviest and accept an edge exactly when it joins two different forest components.

### Four requirement-clarifying examples

| # | Input edge list | Expected result | Requirement exposed |
|---:|---|---:|---|
| 1 | `V=3`, `[[0,1,5],[1,2,3],[0,2,1]]` | `4` from weights `1+3` | current official example; the weight-5 edge would close a cycle |
| 2 | `V=4`, `[[0,1,1],[1,2,1],[2,3,1],[3,0,1],[0,2,2]]` | `3` | equal weights allow several valid MST edge sets |
| 3 | `V=2`, `[[0,1,5]]` | `5` | current lower bound; exactly `V-1=1` edge is accepted |
| 4 | extension: `V=4`, triangle `0-1-2` only | reject as disconnected | outside the current connected promise; do not return a partial forest as though it spanned all vertices |

### Pattern recognition

**Primary pattern:** globally sorted edges + DSU cycle test + MST cut reasoning.

> **KEY INTUITION —** Just before accepting `(u,v)`, the current forest separates `u`'s component from `v`'s component. Because all lighter edges were already considered, this edge is a light crossing edge for that component cut and is safe to add.

Use Kruskal when the input naturally arrives as a **sparse edge list**. Prim is often natural with adjacency lists or a dense matrix. Both solve MST; neither computes source-to-vertex shortest paths.

### Brute-force / straightforward baseline

Enumerate every subset of `V-1` edges, reject any subset that is cyclic or disconnected, and keep the smallest total. This is a useful tiny-graph oracle, but there can be `C(E,V-1)` candidates. Re-running DFS for every tentative edge also repeats component discovery. Kruskal replaces both sources of repeated work: one global sort establishes candidate order, while DSU answers “would this edge close a cycle?” in near-constant amortized time.

### Optimized reasoning

1. At a reusable API boundary, validate the **entire** edge table before sorting or changing any caller-visible state. This includes rows that the later `V-1` early stop will not scan.
2. Copy the input into sortable edge values and order by `(weight,lowEndpoint,highEndpoint,inputIndex)` for a reproducible trace.
3. Initialize DSU with one component per vertex.
4. For each edge in that order, call `union(u,v)`.
   - `false`: both endpoints are already connected; accepting it would create a cycle.
   - `true`: accept it, add its weight and increment the selected-edge count.
5. Stop as soon as `V-1` edges are accepted. If the sorted list ends earlier, the graph is disconnected.

**Loop invariant after the first `i` sorted edges:** the accepted edges form an acyclic forest; DSU components are exactly that forest's connected components; and some MST contains every accepted edge. Initially the empty forest satisfies it. A rejected edge preserves it. For an accepted edge, the cut property makes the light edge joining its two components safe, and DSU merging preserves the component representation.

```mermaid
graph TD
    A((0)) ---|1 ✓| B((1))
    B ---|2 ✓| C((2))
    C ---|3 ✓| D((3))
    A ---|4 × cycle| C
    B ---|5 × cycle| D
```

In this study graph the sorted weights are `1,2,3,4,5`. The first three edges merge four components into one for total `6`; later edges have endpoints in the same DSU component.

#### Why full preflight must precede the early stop

For `V=3`, rows `[[0,1,1],[1,2,2],[2,2,999]]` contain a complete two-edge tree followed by an illegal self-loop. A scan that validates only the row it is about to use can accept two edges, return `3`, and never inspect the invalid final row. The reusable contract instead rejects the call before DSU construction. Because validation is read-only and sorting uses copied edge values, both successful and rejected calls preserve the caller's row order and contents.

```mermaid
flowchart TD
    A[Validate every row] --> B[Copy and sort values]
    B --> C[Union and add]
    C --> D{Selected V-1?}
    D -->|yes| E[Return total]
    D -->|no| C
```

This is a **contract-order** rule, not a change to Kruskal's greedy proof: preflight establishes that the whole input belongs to the declared domain; the sorted DSU loop then establishes the MST result.

### Detailed dry run

Trace `V=4` with sorted edges `(0,1,1)`, `(1,2,2)`, `(0,2,3)`, `(2,3,3)`, `(1,3,8)`:

| Step | Edge | Components before | `union` | Accepted weights | Why |
|---:|---|---|---|---|---|
| 0 | — | `{0} {1} {2} {3}` | — | `[]` | empty forest |
| 1 | `(0,1,1)` | `{0} {1} {2} {3}` | true | `[1]` | joins two components |
| 2 | `(1,2,2)` | `{0,1} {2} {3}` | true | `[1,2]` | cheapest edge crossing from `{0,1}` to `{2}` |
| 3 | `(0,2,3)` | `{0,1,2} {3}` | false | `[1,2]` | endpoints already connected; would close `0-1-2-0` |
| 4 | `(2,3,3)` | `{0,1,2} {3}` | true | `[1,2,3]` | third accepted edge reaches `V-1`; stop with total `6` |

The rejected weight-3 edge is not “bad because it is heavy”—another weight-3 edge is accepted. Its endpoints' **current component identity** is the deciding fact.

### Java implementation / template

```java
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

class Solution {
    private record Edge(int u, int v, int weight, int inputIndex) {}

    static int spanningTree(int vertexCount, int[][] edges) {
        validateAllRows(vertexCount, edges); // must precede the V-1 early return
        Edge[] ordered = new Edge[edges.length];
        for (int i = 0; i < edges.length; i++) {
            int low = Math.min(edges[i][0], edges[i][1]);
            int high = Math.max(edges[i][0], edges[i][1]);
            ordered[i] = new Edge(low, high, edges[i][2], i);
        }
        Arrays.sort(ordered, Comparator.comparingInt(Edge::weight)
                .thenComparingInt(Edge::u)
                .thenComparingInt(Edge::v)
                .thenComparingInt(Edge::inputIndex));

        Dsu dsu = new Dsu(vertexCount);
        long total = 0L;
        int selected = 0;
        for (Edge edge : ordered) {
            if (!dsu.union(edge.u(), edge.v())) { // cycle: endpoints already connected
                continue;
            }
            total = Math.addExact(total, (long) edge.weight());
            if (++selected == vertexCount - 1) {
                return Math.toIntExact(total);
            }
        }
        throw new IllegalArgumentException("graph must be connected");
    }

    private static void validateAllRows(int vertexCount, int[][] edges) {
        if (vertexCount < 2 || vertexCount > 1_000) {
            throw new IllegalArgumentException("vertexCount must be inside 2..1000");
        }
        int maxEdges = vertexCount * (vertexCount - 1) / 2;
        if (edges == null || edges.length < vertexCount - 1 || edges.length > maxEdges) {
            throw new IllegalArgumentException("edge count is outside the judge range");
        }
        Set<Long> pairs = new HashSet<>();
        for (int index = 0; index < edges.length; index++) {
            int[] edge = edges[index];
            if (edge == null || edge.length != 3) {
                throw new IllegalArgumentException("edge " + index + " must be [u,v,w]");
            }
            int u = edge[0], v = edge[1], weight = edge[2];
            if (u < 0 || u >= vertexCount || v < 0 || v >= vertexCount || u == v) {
                throw new IllegalArgumentException("endpoints must be distinct vertices");
            }
            if (weight < 1 || weight > 1_000) {
                throw new IllegalArgumentException("weight must be inside 1..1000");
            }
            int low = Math.min(u, v), high = Math.max(u, v);
            if (!pairs.add((long) low * vertexCount + high)) {
                throw new IllegalArgumentException("parallel edge outside simple-graph contract");
            }
        }
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        Dsu(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            int root = x;
            while (root != parent[root]) root = parent[root];
            while (x != root) {
                int next = parent[x];
                parent[x] = root;
                x = next;
            }
            return root;
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return false;
            if (size[rootA] < size[rootB]) {
                int temporary = rootA;
                rootA = rootB;
                rootB = temporary;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            return true;
        }
    }
}
```

The executable companion [`GraphKruskalMstContracts.java`](../java/GraphKruskalMstContracts.java) adds full judge-range validation, pair deduplication, disconnected-input rejection, deterministic ties, a 1,000-vertex boundary and an independent lazy-Prim oracle.

### Key line to highlight

```java
if (!dsu.union(edge.u(), edge.v())) continue;
```

This single test is both the **cycle gate** and the **forest transition**. Checking only `parent[u] == parent[v]` is wrong because non-root parents are not canonical component identifiers; `find` must be applied through `union`.

### Correctness checklist

1. **Acyclicity:** DSU accepts an edge only between different components, so the accepted forest never gains a cycle.
2. **Safe greedy choice:** for accepted `(u,v)`, consider the cut separating `u`'s current forest component from the rest. No previously processed edge could connect the two sides without already merging them. The current edge is therefore a light available crossing edge; by the cut property, some MST contains it.
3. **Induction:** the empty forest is contained in an MST. Replacing that MST's crossing edge when necessary preserves its total while adding the chosen edge, so the safe-edge claim continues after every acceptance.
4. **Termination:** `V-1` accepted acyclic edges on `V` vertices, when connected by the final merge, form a spanning tree. Because every accepted edge is safe, its total is minimum.
5. **Failure extension:** if fewer than `V-1` edges can be accepted, more than one component remains and no spanning tree exists.
6. **Whole-input certificate:** validation visits every caller-owned row before the greedy scan. Therefore early success cannot hide a malformed trailing row, and neither validation nor copied-edge sorting mutates the input.

### Boundary conditions

- `V=2` is the current minimum; one legal edge is the entire MST.
- Equal weights require no special case. Deterministic secondary keys stabilize demonstrations, not the minimum total.
- The current judge excludes self-loops and parallel edges. A reusable multigraph version may ignore loops and keep parallel edges as distinct candidates.
- Reversing `(u,v)` to `(v,u)` cannot change an undirected result.
- Sorting caller-owned `int[][]` rows in place is an observable mutation; copy first unless mutation is explicitly allowed.
- Validate all rows before the `V-1` early return. Per-row lazy validation can incorrectly accept a valid tree prefix followed by malformed data.
- The current connected promise lets the judge return directly after `V-1` acceptances. Reusable code should still detect a disconnected input instead of returning a partial forest.
- Negative weights are valid for the general MST problem and do not break Kruskal, but they are outside this judge's `1..1000` contract.
- Use a widened accumulator before narrowing even though the current documented maximum fits `int`; this keeps arithmetic intent explicit.

### Complexity — derive it instead of memorizing it

Copying edges costs `O(E)`. Sorting dominates at `O(E log E)`. At most `2E` DSU finds plus `V-1` successful unions cost `O(E alpha(V))` amortized with path compression and union by size, so total time is **`O(E log E)`**. The copied edge array and two DSU arrays use **`O(E+V)` auxiliary space**. Because a simple graph has `E <= V^2`, `log E = O(log V)`, but write the direct sorting bound in an interview.

### Memoization / repeated-work note

There are no overlapping subproblems to memoize. DSU is the reusable state: it compresses the entire accepted forest into component representatives, avoiding a DFS/BFS cycle check for every candidate edge.

> **MEMORY TRICK —** **SORT → SAME ROOT? SKIP : UNION + ADD → STOP AT V-1.**

### Interview follow-ups and variations

1. Return the actual selected edges, not only their total; keep immutable accepted-edge values.
2. For a disconnected graph, return a minimum spanning **forest** deliberately instead of mixing that contract with MST.
3. Classify edges as critical or pseudo-critical by excluding/forcing them, or use more advanced MST sensitivity techniques.
4. Compare Kruskal's sorted global frontier with Prim's tree-to-outside frontier.
5. If edges arrive online, explain why ordinary Kruskal cannot simply accept every locally safe arrival without considering unseen lighter edges.
6. For Manhattan points without an explicit edge list, discuss why materializing all `O(V^2)` edges may be the real bottleneck.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, problem card lines 2521–2567 and Java pattern-library core lines 3284–3307.
- The pattern-library loop confirms sorted-edge DSU acceptance, the `V-1` certificate and disconnected rejection. Its direct `Arrays.sort(edges, ...)` mutates caller-owned row order, and it has no whole-table preflight, so those weaker boundary semantics were not copied. Canonical G-47 instead validates every row before an early return and sorts immutable copied values; executable checks cover both successful and rejected-call nonmutation without creating a duplicate guide.
- Current primary/reference checks: [current GeeksforGeeks Kruskal judge contract](https://www.geeksforgeeks.org/problems/minimum-spanning-tree-kruskals-algorithm/1), [Take U Forward Kruskal lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/graphs/kruskals-algorithm-minimum-spanning-tree), [Princeton MST cut property and Kruskal analysis](https://algs4.cs.princeton.edu/43mst/), and [Oracle Java 21 `Arrays` sorting contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-48-number-of-provinces-dsu"></a>
## G-48. Number of Provinces — DSU

[← G-47](#g-47-kruskal-algorithm) · [Index](#navigation-and-index) · [G-49 →](#g-49-make-network-connected)

### Detailed question understanding

The current problem gives an `n x n` **binary, symmetric adjacency matrix** for an undirected city graph. `isConnected[i][j] == 1` means cities `i` and `j` have a direct connection. A province is one connected component under direct **or transitive** reachability; return the component count.

| Contract item | Exact meaning |
|---|---|
| Size | `1 <= n <= 200`; there is at least one city |
| Shape | exactly `n` rows of length `n` |
| Values | every entry is `0` or `1` |
| Undirected guarantee | `isConnected[i][j] == isConnected[j][i]` |
| Diagonal | `isConnected[i][i] == 1` for every city |
| Output/ownership | return one integer province count; do not mutate the matrix |

This is the same graph objective as G‑7, but this card deliberately practices the **DSU formulation**: start with `n` singleton provinces and decrement the count only when a direct connection merges two previously distinct sets. G‑7 remains the traversal-focused card; no duplicate guide is created.

### Four requirement-clarifying examples

| # | `isConnected` | Output | Requirement exposed |
|---:|---|---:|---|
| 1 | `[[1,1,0],[1,1,0],[0,0,1]]` | `2` | official case: `{0,1}` and `{2}` |
| 2 | `[[1,0,0],[0,1,0],[0,0,1]]` | `3` | official identity matrix: every city is isolated |
| 3 | `[[1,1,0],[1,1,1],[0,1,1]]` | `1` | `0` and `2` are indirectly connected through `1` |
| 4 | `[[1]]` | `1` | current lower bound; one city is one province |

### Pattern recognition

**Primary pattern:** static connected-component count from a matrix, expressed as repeated DSU unions.

> **KEY INTUITION —** Begin with `n` components. Every successful union removes exactly one boundary between two provinces, so `components--`; a failed union is redundant evidence inside an already known province.

Because the matrix is symmetric, scan only `j > i`. The diagonal represents self-connections and cannot merge sets; scanning both halves is correct but repeats every undirected pair.

### Brute-force / straightforward baseline

For each city, launch a fresh reachability search without retaining a global `visited` set, then compare it with every other city. That repeatedly rediscovers the same province. The standard traversal baseline fixes this with one shared `visited[]` and costs `Theta(n^2)` on a matrix. DSU is not asymptotically better here—the matrix itself still requires quadratic inspection—but it turns each discovered direct connection into a reusable component merge and prepares the pattern for later dynamic-connectivity problems.

### Optimized reasoning

1. Create `parent[i]=i`, `size[i]=1`, and `components=n`.
2. Scan the strict upper triangle: every unordered pair `{i,j}` appears exactly once.
3. When `isConnected[i][j] == 1`, find both representatives.
4. If the representatives differ, attach the smaller tree below the larger and decrement `components` exactly once.
5. Return `components` after all pairs are processed.

**Invariant after every scanned pair:** DSU equivalence classes are exactly the connected components induced by the `1` entries processed so far, and `components` equals the number of those classes. A zero changes nothing. A one inside one class is redundant. A one between classes creates a path between every member of those two classes, so unioning them and decrementing once preserves the invariant.

```mermaid
graph LR
    C0((0)) --- C1((1))
    C1 --- C2((2))
    C3((3)) --- C4((4))
    subgraph "Province A"
      C0
      C1
      C2
    end
    subgraph "Province B"
      C3
      C4
    end
```

The missing `0-2` edge does not split Province A: DSU already represents the transitive path `0-1-2`.

### Detailed dry run

Trace `[[1,1,0],[1,1,1],[0,1,1]]`. Only cells above the diagonal are inspected:

| Pair | Matrix value | Roots before | Union result | Components | Meaning |
|---|---:|---|---|---:|---|
| initial | — | `0,1,2` | — | `3` | three singleton provinces |
| `(0,1)` | `1` | `0`, `1` | merge | `2` | `{0,1}` becomes one set |
| `(0,2)` | `0` | `0`, `2` | skip | `2` | no direct evidence yet |
| `(1,2)` | `1` | `0`, `2` | merge | `1` | the path `0-1-2` joins all cities |

If a later direct edge `0-2` were also present, `union(0,2)` would return false and the count would remain `1`; redundant edges do not create new provinces.

### Java implementation / template

```java
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        Dsu dsu = new Dsu(n);
        for (int first = 0; first < n; first++) {
            for (int second = first + 1; second < n; second++) {
                if (isConnected[first][second] == 1) {
                    dsu.union(first, second);
                }
            }
        }
        return dsu.components;
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;
        private int components;

        Dsu(int n) {
            parent = new int[n];
            size = new int[n];
            components = n;
            for (int city = 0; city < n; city++) {
                parent[city] = city;
                size[city] = 1;
            }
        }

        int find(int city) {
            int root = city;
            while (root != parent[root]) root = parent[root];
            while (city != root) {
                int next = parent[city];
                parent[city] = root;
                city = next;
            }
            return root;
        }

        boolean union(int first, int second) {
            int rootA = find(first);
            int rootB = find(second);
            if (rootA == rootB) return false;
            if (size[rootA] < size[rootB]) {
                int temporary = rootA;
                rootA = rootB;
                rootB = temporary;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            components--;
            return true;
        }
    }
}
```

The judge supplies a valid matrix. The executable companion [`GraphProvincesDsuContracts.java`](../java/GraphProvincesDsuContracts.java) adds exact `1..200` validation, binary/square/symmetry/diagonal checks, read-only ownership verification, a 200-city boundary and an independent iterative-BFS oracle.

### Key line to highlight

```java
if (rootA == rootB) return false;
```

Only a **successful** merge reduces `components`. Decrementing for every matrix `1` would undercount whenever a cycle or redundant direct connection appears. Checking raw `parent[first] == parent[second]` is also unsafe because only `find` returns canonical representatives.

### Correctness checklist

1. Initially, every city is its own DSU set, matching the graph with no off-diagonal connections processed.
2. A scanned zero adds no graph edge, so both graph components and DSU sets stay unchanged.
3. For a scanned one, equal roots mean its endpoints already have a processed path; skipping it changes no component. Different roots mean the new edge joins exactly two components; union merges exactly those sets and decrements the count once.
4. Induction proves DSU sets match the components of every processed prefix of matrix pairs.
5. The strict upper triangle contains every undirected pair exactly once. After it is exhausted, DSU sets therefore match the full graph's provinces, and the maintained count is the required answer.

### Boundary conditions

- `n=1` returns `1`; the diagonal does not trigger a merge.
- An identity matrix returns `n`; no off-diagonal pair is connected.
- A dense all-ones matrix returns `1`; most attempted unions are redundant.
- A chain of direct connections is one province even when many matrix pairs are zero.
- The exact contract requires square, binary, symmetric input with ones on the diagonal. Do not silently reinterpret an asymmetric matrix as directed reachability.
- The method is read-only: path compression mutates DSU arrays, never the caller's matrix.
- City labels are identities, but relabeling rows and the matching columns cannot change the answer.
- DSU supports incremental merges. If direct connections can be deleted, ordinary DSU cannot split a province and a different online/offline strategy is needed.

### Complexity — derive it instead of memorizing it

The strict upper triangle contains `n(n-1)/2` entries, so matrix inspection is `Theta(n^2)`. At most that many ones invoke DSU, each costing amortized `O(alpha(n))` with path compression and union by size. A precise upper bound is **`O(n^2 alpha(n))`**, customarily described as quadratic because matrix scanning dominates and `alpha` is tiny. The DSU arrays use **`O(n)` auxiliary space**; the input matrix already occupies `O(n^2)`.

### Memoization / repeated-work note

There is no recursive DP state to memoize. DSU representatives are the minimal reusable summary: once cities are merged, future connections query their component identity instead of rediscovering a path through the matrix.

> **MEMORY TRICK —** **START AT N; SUCCESSFUL UNION MEANS N--.**

### Interview follow-ups and variations

1. Solve the same matrix with iterative DFS/BFS and compare its invariant with the DSU invariant.
2. If the input is an edge list instead of a matrix, time becomes `O((V+E) alpha(V))` rather than forcing `Theta(V^2)` inspection.
3. Return the member cities in each province by grouping city IDs by final representative.
4. Maintain province count while new direct connections arrive online; every successful union decrements it.
5. Explain why deleting a connection is hard for DSU and when offline reversal or dynamic-connectivity structures apply.
6. Extend DSU with component sizes and return the largest province.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2570–2615.
- Three earlier Markdown workbooks and the corroborating DOCX agree on upper-triangle scanning, successful-union counting and the `O(n)` DSU state. Their compact snippets omit exact matrix validation, input ownership, independent checks and the distinction from G‑7's traversal card, so those weaker parts were not copied.
- The historical GeeksforGeeks `/number-of-provinces/1` URL now serves an edge-list “Number of Connected Components” contract rather than this selected matrix problem; that contract drift is documented instead of blended into G‑48.
- Current primary/reference checks: [LeetCode 547 matrix contract](https://leetcode.com/problems/number-of-provinces/), [Take U Forward Number of Provinces lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/number-of-provinces), [CP-Algorithms DSU analysis](https://cp-algorithms.com/data_structures/disjoint_set_union.html), and [Oracle Java 21 nested-array equality contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#deepEquals(java.lang.Object%5B%5D,java.lang.Object%5B%5D)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-49-make-network-connected"></a>
## G-49. Make Network Connected

[← G-48](#g-48-number-of-provinces-dsu) · [Index](#navigation-and-index) · [G-50 →](#g-50-accounts-merge)

### Detailed question understanding

There are `n` computers labelled `0..n-1` and a **simple undirected** cable list `connections`, where `[u,v]` is one existing cable. One operation removes a cable whose endpoints remain connected by some other route and places that cable between any two computers. Return the minimum operations needed to make the whole network connected, or `-1` when it is impossible.

The current judge contract has `1 <= n <= 100000`, at most `100000` connections, two valid distinct endpoints per connection, and no repeated undirected cable. The input is read-only. A cable is useful when it joins two previously separate components; otherwise it is redundant and can be reassigned without disconnecting its old component.

Do not confuse three quantities:

- `m = connections.length`: physical cables; rewiring does not create another cable.
- `components`: DSU sets after all existing cables are processed.
- `spares = m - (n - components)`: cables outside a spanning forest.

### Four requirement-clarifying examples

| # | Input | Output | Reason |
|---:|---|---:|---|
| 1 | `n=4`, `[[0,1],[0,2],[1,2]]` | `1` | The triangle has one redundant cable; move it to computer `3`. |
| 2 | `n=6`, `[[0,1],[0,2],[0,3],[1,2],[1,3]]` | `2` | Three components remain and the dense component supplies two spare cables. |
| 3 | `n=6`, `[[0,1],[0,2],[0,3],[1,2]]` | `-1` | Four cables cannot connect six computers; every connected six-node graph needs at least five. |
| 4 | `n=5`, `[[0,1],[1,2],[2,3],[3,4]]` | `0` | The input is already a spanning tree, so there is nothing to move. |

### Pattern recognition

**Primary pattern:** DSU component counting plus a global resource lower bound.

> **KEY INTUITION —** A successful union consumes a cable in the spanning forest; a failed union identifies a spare. Connecting `c` components needs exactly `c-1` spares.

### Brute-force / straightforward baseline

Build an adjacency list and run BFS/DFS from every unvisited computer to count connected components. Within each component, a traversal tree uses `size-1` cables, so all other internal cables are spare. This gives the same result in `O(n+m)` time and `O(n+m)` auxiliary space.

A literal simulation that tries each possible cable removal and reruns connectivity is much worse and unnecessary. We never need to choose the actual endpoints to answer the minimum-count question; the component count and cable count are sufficient certificates.

### Optimized reasoning

Initialize `n` singleton DSU components. For every cable:

1. If its endpoint roots differ, union them and decrement `components`.
2. If the roots are equal, the cable closes a cycle and is redundant.

First apply the global feasibility gate: fewer than `n-1` physical cables can never connect `n` computers. When `m >= n-1`, DSU may simply return `components-1`. The algebra proves that enough redundant cables exist:

`spares = m - (n-components) >= (n-1) - (n-components) = components-1`.

```mermaid
flowchart LR
    I["Initial: {0,1,2} and {3}<br/>cables 0-1, 0-2, 1-2"]
    S["Remove redundant 1-2<br/>one spare cable"]
    F["Place cable 2-3<br/>one connected component"]
    I --> S --> F
```

**Invariant after the first `i` cables:** DSU roots are exactly the connected components of the graph formed by those `i` cables, and `components` equals their count. A failed union is precisely a cable outside the maintained spanning forest.

### Detailed dry run

Trace Example 2. Here `m=5=n-1`, so the feasibility gate passes.

| Cable | Roots before | Action | Components | Spares seen |
|---|---|---|---:|---:|
| start | six singleton roots | — | 6 | 0 |
| `0-1` | `0`, `1` | union | 5 | 0 |
| `0-2` | `0`, `2` | union | 4 | 0 |
| `0-3` | `0`, `3` | union | 3 | 0 |
| `1-2` | `0`, `0` | redundant | 3 | 1 |
| `1-3` | `0`, `0` | redundant | 3 | 2 |

The final components are `{0,1,2,3}`, `{4}`, and `{5}`. Any solution needs at least two moves because one move can merge at most two components. The two spare cables achieve those two merges, so the answer is `3-1=2`.

### Java implementation / template

```java
class Solution {
    public int makeConnected(int n, int[][] connections) {
        // A connected n-vertex graph needs at least n-1 physical edges.
        if (connections.length < n - 1) {
            return -1;
        }

        Dsu dsu = new Dsu(n);
        for (int[] cable : connections) {
            dsu.union(cable[0], cable[1]);
        }
        return dsu.components - 1;
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;
        private int components;

        Dsu(int n) {
            parent = new int[n];
            size = new int[n];
            components = n;
            for (int node = 0; node < n; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        int find(int node) {
            int root = node;
            while (root != parent[root]) {
                root = parent[root];
            }
            while (node != root) {       // iterative path compression
                int next = parent[node];
                parent[node] = root;
                node = next;
            }
            return root;
        }

        boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return false;             // this cable is reusable
            }
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            components--;                 // exactly one component merge
            return true;
        }
    }
}
```

The judge guarantees a valid simple graph, so the submission does not spend memory detecting duplicate or malformed edges. [`GraphMakeNetworkConnectedContracts.java`](../java/GraphMakeNetworkConnectedContracts.java) adds explicit validation, the `100000`-computer boundary, an independent BFS oracle, and deterministic/metamorphic checks without changing the interview method.

### Key line to highlight

```java
components--;
```

This line runs **only** when two different roots merge. Decrementing for every cable would mistake cycle edges for component merges and undercount the answer.

### Correctness argument

1. **DSU invariant.** Initially every computer is its own graph component and DSU set. For a processed cable within one DSU set, connectivity does not change. For a cable between two sets, `union` merges exactly the two graph components. Induction gives exact components after every prefix.
2. **Impossibility.** A connected `n`-vertex graph contains a spanning tree with `n-1` distinct cables. Rewiring preserves the cable count, so `m<n-1` cannot succeed.
3. **Lower bound.** If DSU finishes with `c` components, a single rewired cable can reduce the count by at most one; at least `c-1` moves are necessary.
4. **Enough spares.** The spanning forest contains `n-c` useful cables. When `m>=n-1`, at least `m-(n-c)>=c-1` cables are redundant. Move one between two different components repeatedly; each move reduces the component count by one without disconnecting the source component.

Therefore `c-1` moves are both necessary and sufficient whenever the feasibility gate passes.

### Boundary conditions

- `n=1` naturally needs zero moves; no DSU union occurs.
- Exactly `n-1` cables may form a tree (`0`) or include cycles and leave components; if the latter occurs, each cycle cable supplies a required move.
- More than `n-1` cables do not imply the network is already connected; they only guarantee enough total cable resource.
- Endpoints are identities in `0..n-1`; reversing an undirected pair, reordering cables, or consistently relabelling computers cannot change the answer.
- The judge forbids self-cables and duplicate undirected pairs. State how your API behaves if it accepts data outside that contract.
- The solution never modifies `connections`; only DSU arrays change.

### Complexity — derive it instead of memorizing it

There are `m` union attempts. With path compression and union by size, each costs amortized `O(alpha(n))`, so total time is **`O(m alpha(n))`** after the constant-time feasibility gate. DSU stores two length-`n` arrays, so auxiliary space is **`O(n)`**. The answer fits in `int` because it is at most `n-1`.

### Memoization / repeated-work note

There is no recursive DP state. DSU representatives are the reusable summary: each cable queries component identity without retraversing the component. If cables can later be removed, ordinary DSU cannot split a set; dynamic connectivity needs a different online structure or offline rollback/reversal strategy.

> **MEMORY TRICK —** **FEWER THAN `N-1`: IMPOSSIBLE. OTHERWISE: COMPONENTS MINUS ONE.**

### Interview follow-ups and variations

1. Return one concrete rewire plan by retaining redundant edges and one representative from each final component.
2. Solve with BFS/DFS and compare `O(n+m)` adjacency storage with DSU's `O(n)` auxiliary storage beyond the input.
3. Process cable additions online and report the current component count after each addition.
4. Explain why deletions invalidate ordinary DSU and sketch offline rollback DSU.
5. If cable creation has a cost but redundant cables are free to move, separate connectivity feasibility from minimum-cost selection.
6. Generalize to connecting offices when some spare cables have forbidden destination pairs.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2618–2664.
- Three earlier Graph Markdown editions were compared. Their line-aligned locations cover different questions, while the selected v3 source matches the canonical 56-card sequence and explicitly names G‑49 Make Network Connected; no mismatched older card was copied.
- Current primary/reference checks: [LeetCode 1319 exact cable-rewiring contract and bounds](https://leetcode.com/problems/number-of-operations-to-make-network-connected/), [Take U Forward G‑49 lesson](https://takeuforward.org/data-structure/number-of-operations-to-make-network-connected-dsu-g-49), and [CP‑Algorithms DSU analysis](https://cp-algorithms.com/data_structures/disjoint_set_union.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-50-accounts-merge"></a>
## G-50. Accounts Merge

[← G-49](#g-49-make-network-connected) · [Index](#navigation-and-index) · [G-51 →](#g-51-number-of-islands-ii)

### Detailed question understanding

Each `accounts[i]` is `[name, email1, email2, ...]`. Two rows belong to the same person when they share an email, directly or through a chain of shared-email rows. Merge every such connected component into one row containing its name followed by its **unique emails in lexicographic order**. The result rows may appear in any order.

The identity key is the email, not the displayed name. Two disjoint rows named `"John"` can represent different people and must remain separate. Conversely, if rows are connected through emails, the problem guarantees that their names agree.

**Exact working contract**

- `1 <= accounts.length <= 1000`; every row contains one name and at least one email.
- Each string has length `1..30`; names contain English letters and the remaining strings are valid emails.
- Treat `accounts` and its nested rows as read-only.
- Sort emails inside each result row. Do not rely on a particular ordering of result rows.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `[["John","johnsmith@mail.com","john_newyork@mail.com"], ["John","johnsmith@mail.com","john00@mail.com"], ["Mary","mary@mail.com"], ["John","johnnybravo@mail.com"]]` | The first two rows merge into `["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"]`; Mary and the other John remain separate. | Shared email merges; equal name alone does not. |
| 2 | `[["Ana","a@x.com","bridge@x.com"], ["Ana","bridge@x.com","c@x.com"], ["Ana","c@x.com","d@x.com"]]` | One row with `a`, `bridge`, `c`, and `d`, sorted. | Connectivity is transitive even when the first and third rows share no email directly. |
| 3 | `[["Sam","left@x.com"], ["Sam","right@x.com"]]` | Two separate `Sam` rows. | Names are labels, not union keys. |
| 4 | `[["Zoe","z@x.com","a@x.com","m@x.com"]]` | `[["Zoe","a@x.com","m@x.com","z@x.com"]]` | A singleton component still requires sorted emails. |

### Pattern recognition

**Primary pattern:** DSU over account indices + an email-owner map

> **KEY INTUITION —** The first row that exposes an email becomes its temporary owner. Seeing that email again is a connectivity edge: union the current row with the recorded owner.

### Brute-force / straightforward baseline

Build an undirected graph on account rows: connect two rows if they share an email, then BFS/DFS each component and collect its emails. A straightforward pairwise construction compares every row pair and intersects their email sets, costing up to `O(A²K)` membership work for `A` rows and at most `K` emails per row. It is correct but repeatedly asks whether previously seen emails overlap.

An email-to-owner map discovers the same edges in one scan. DSU retains only the connected-component representative, so it avoids materializing the potentially dense row graph.

### Optimized reasoning

Let each account row be a DSU node.

1. Scan every email in every row. If an email is new, store `email -> rowIndex`. If it was seen before, union the current row with that stored row.
2. After all unions, iterate the email-owner map. Find the owner's final root and append the email to that root's bucket. Because map keys are unique, no email can be appended twice.
3. Sort each bucket, prepend the name from its representative row, and emit it. The representative can change during union, but all rows in that component have the same name by contract.

**Invariant after processing any prefix of email occurrences:** two processed account rows are in the same DSU set exactly when the processed shared-email edges connect them. A new email creates no edge; a repeated email adds precisely the edge needed to preserve the invariant.

```mermaid
flowchart TD
    A0["row 0: Ana"] --> E1["a@x.com"]
    A0 --> EB["bridge@x.com"]
    A1["row 1: Ana"] --> EB
    A1 --> E2["c@x.com"]
    A2["row 2: Ana"] --> E2
    A2 --> E3["d@x.com"]
```

Rows `0`, `1`, and `2` form one component through the two shared-email nodes. DSU stores the row component without retaining this bipartite graph.

### Detailed dry run

Trace example 2; initially `parent = [0,1,2]`.

| Step | Row/email | Owner-map action | DSU sets after action |
|---:|---|---|---|
| 1 | row 0, `a@x.com` | record `a -> 0` | `{0} {1} {2}` |
| 2 | row 0, `bridge@x.com` | record `bridge -> 0` | `{0} {1} {2}` |
| 3 | row 1, `bridge@x.com` | already owned by 0; `union(1,0)` | `{0,1} {2}` |
| 4 | row 1, `c@x.com` | record `c -> 1` | `{0,1} {2}` |
| 5 | row 2, `c@x.com` | already owned by 1; `union(2,1)` | `{0,1,2}` |
| 6 | row 2, `d@x.com` | record `d -> 2` | `{0,1,2}` |

Final aggregation maps all four unique email keys through `find(owner)`, so they enter the same bucket. Sorting produces `a@x.com, bridge@x.com, c@x.com, d@x.com`.

### Java implementation / template

```java
class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int accountCount = accounts.size();
        Dsu dsu = new Dsu(accountCount);
        Map<String, Integer> firstOwner = new HashMap<>();

        for (int account = 0; account < accountCount; account++) {
            List<String> row = accounts.get(account);
            for (int column = 1; column < row.size(); column++) {
                String email = row.get(column);
                Integer owner = firstOwner.putIfAbsent(email, account);
                if (owner != null) {
                    dsu.union(account, owner); // this repeated email is a component edge
                }
            }
        }

        Map<Integer, List<String>> emailsByRoot = new HashMap<>();
        for (Map.Entry<String, Integer> entry : firstOwner.entrySet()) {
            int root = dsu.find(entry.getValue());
            emailsByRoot.computeIfAbsent(root, ignored -> new ArrayList<>())
                    .add(entry.getKey());
        }

        List<List<String>> answer = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : emailsByRoot.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);
            List<String> merged = new ArrayList<>(emails.size() + 1);
            merged.add(accounts.get(entry.getKey()).get(0));
            merged.addAll(emails);
            answer.add(merged);
        }
        return answer; // outer order is intentionally unspecified
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int node = 0; node < count; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        void union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) return;
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
        }
    }
}
```

### Key line to highlight

```java
dsu.union(account, owner); // a repeated email is exactly one connectivity edge
```

Unioning by equal names would over-merge different people. Unioning only adjacent rows would miss shared emails that appear far apart in the input.

### Correctness checklist

1. **Every required merge occurs.** If two rows share an email, the first occurrence is stored and every later occurrence is unioned with it. Thus all rows containing that email enter one set.
2. **Transitive merges occur.** DSU connectivity is transitive, so a chain of shared emails puts all rows in one set even when its endpoints share nothing directly.
3. **No false merge occurs.** The algorithm calls `union` only for an equal email. Therefore any two rows in one DSU set are connected by shared-email edges and belong to the same person under the contract.
4. **Output is exact.** Each unique email-map key is appended once to the bucket of its final root. Hence one bucket contains exactly the unique emails of one person; sorting and prepending that component's guaranteed-common name yields the required row.

### Boundary conditions

- one account with one email;
- one account whose emails arrive unsorted;
- many rows connected transitively through different bridge emails;
- equal names with disjoint email sets—keep separate;
- repeated appearances of an email—map uniqueness prevents duplicate output;
- up to 1000 rows and 9 emails per row under the LeetCode contract;
- do not sort or otherwise mutate the caller's nested lists;
- output-group order is unspecified, so normalize it only in tests.

### Complexity — derive it instead of memorizing it

Let `A` be the account count, `E` the total email occurrences, and `U` the unique-email count. The scan performs `O(E)` expected map operations and at most `E-U` unions, each amortized `O(α(A))`. Aggregation is `O(U α(A))`; sorting all component buckets is at most `O(U log U)`. Total time is `O(E α(A) + U log U)` and auxiliary space is `O(A + U)`.

### Memoization / repeated-work note

This is not a memoized recursion. `firstOwner` is the minimal reusable history: it converts “which previous row had this email?” from a repeated scan into an expected `O(1)` lookup. DSU then caches the evolving component partition.

> **MEMORY TRICK —** EMAIL REPEATS → UNION ROWS; ROOT BUCKETS → SORT EMAILS.

### Interview follow-ups and variations

1. Model emails themselves as graph/DSU nodes instead of account indices; compare memory and name recovery.
2. Return original account IDs for each person in addition to merged emails.
3. Support online account arrivals and emit a stable person identifier after each insertion.
4. Explain how deletion of an account or email breaks ordinary DSU and suggest offline rollback or rebuild strategies.
5. Handle conflicting names for a shared email by rejecting the input or applying an explicit reconciliation policy.
6. Produce deterministic outer ordering for snapshots without changing the judge-required semantics.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2671–2721.
- Three earlier Graph Markdown editions were compared. They describe the same broad DSU idea, but their line-aligned cards are older or less exact; only the useful email-connectivity invariant was retained, with no duplicate guide created.
- Current primary/reference checks: [LeetCode 721 exact identity, ordering, and bounds](https://leetcode.com/problems/accounts-merge/), [Take U Forward Accounts Merge statement](https://takeuforward.org/practice/dsa/accounts-merge), [CP-Algorithms DSU analysis](https://cp-algorithms.com/data_structures/disjoint_set_union.html), and [Java 21 `Collections.sort`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html#sort(java.util.List)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-51-number-of-islands-ii"></a>
## G-51. Number of Islands II

[← G-50](#g-50-accounts-merge) · [Index](#navigation-and-index) · [G-52 →](#g-52-making-a-large-island)

### Detailed question understanding

Start with an `n × m` all-water grid. Each operator `[row, column]` changes that cell to land. After **every** operator, return the current number of islands, where an island is a maximal group of land cells joined through up, down, left, or right sides. Diagonal contact does not connect islands.

This is an insertion-only online problem: later answers depend on all earlier additions. If an operator repeats a cell that is already land, the grid and island count do not change, but the answer still needs one entry for that operator.

**Exact working contract**

- `1 <= n, m <= 1000`, `1 <= operators.length <= 10^4`, and every operator contains one in-bounds zero-based cell.
- Return exactly `operators.length` counts in input order.
- Treat `operators` as read-only.
- Map `(row, column)` to `row * m + column`; `n * m <= 10^6`, so this index fits `int` under the stated bounds.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `n=4, m=5`, operators `[(1,1),(0,1),(3,3),(3,4)]` | `[1,1,2,2]` | A new cell creates one island, then may merge with side-adjacent land. |
| 2 | `n=3, m=3`, operators `[(0,0),(0,0),(1,1),(0,1)]` | `[1,1,2,1]` | The duplicate is a no-op; the last cell bridges two components. |
| 3 | `n=4, m=5`, operators `[(0,0),(1,1),(2,2),(3,3)]` | `[1,2,3,4]` | Diagonal contact does not connect islands. |
| 4 | `n=3, m=3`, operators `[(0,0),(0,2),(1,0),(1,2),(1,1)]` | `[1,2,2,2,1]` | One insertion can touch several cells but must decrement once per **distinct successful component merge**. |

### Pattern recognition

**Primary pattern:** online grid activation + DSU connectivity

> **KEY INTUITION —** Activating a water cell first creates one singleton island. Every successful union with an active four-neighbor joins two previously different islands, so decrement the count exactly once.

### Brute-force / straightforward baseline

After each operator, run a complete BFS/DFS over the current grid and recount components. This directly mirrors the definition and is an excellent oracle, but it costs `O(Knm)` for `K` operators because almost the entire earlier grid is rediscovered after every insertion.

Insertions never split a component. DSU therefore preserves precisely the reusable history that the repeated traversal throws away.

### Optimized reasoning

Keep a Boolean `land[id]`, a DSU over all possible cell IDs, and an integer `islands`.

1. If the requested cell is already land, append the unchanged count.
2. Otherwise activate it and increment `islands`: it begins as a singleton component.
3. Inspect four neighbors. For each in-bounds land neighbor, call `union`. Decrement `islands` only when `union` returns `true`.
4. Append the count after all four directions.

**Invariant after each operator:** among active cells, DSU sets are exactly the four-direction land components, and `islands` equals the number of those sets.

**Exact work certificate.** Let `K` be operations, `D` duplicate no-ops, `A` new activations and `U` successful unions. The source loop exposes three conservation laws:

- `K = D + A` because every operation takes exactly one of those branches;
- the `4A` direction slots partition into out-of-bounds, water, already-connected and successful-union outcomes;
- after any prefix—and therefore at the end—`islands = A - U`.

The companion returns these mutually exclusive totals from the same checked core. The identities catch a lost direction, an accidental duplicate activation, or an island decrement after a failed union without depending on the slower BFS oracle.

```mermaid
flowchart TD
    O["One operator"] --> D{"Already land?"}
    D -->|yes| N["Duplicate no-op"]
    D -->|no| A["Activate: islands + 1"]
    A --> S["Classify four direction slots"]
    S --> P["boundary | water | same set | successful union"]
```

```mermaid
flowchart TD
    A["(0,0) land"] --- B["(0,1) added"]
    B --- C["(0,2) land"]
    B --- D["(1,1) land"]
    W["(1,0) water"] -. "diagonal/absent: no edge" .- B
```

When `(0,1)` is added, it starts as one new island and then joins the existing components reached through its active side neighbors. A repeated operator never reaches this union phase.

### Detailed dry run

Trace example 2 on the `3 × 3` grid:

| Step | Operator | Activation / active neighbors | Successful unions | Count appended |
|---:|---|---|---:|---:|
| 1 | `(0,0)` | new singleton; none | 0 | 1 |
| 2 | `(0,0)` | duplicate; skip all changes | 0 | 1 |
| 3 | `(1,1)` | new singleton; `(0,1),(1,0),(1,2),(2,1)` are water | 0 | 2 |
| 4 | `(0,1)` | new singleton; active `(0,0)` and `(1,1)` | 2 | 1 |

At step 4 the provisional count is `3`; two successful unions reduce it to `1`. If two active neighbors already belonged to the same island, the second `union` would return `false`, preventing an incorrect extra decrement.

The same run's certificate is `K=4, D=1, A=3, 4A=12`: the direction outcomes are `3` out-of-bounds, `7` water, `0` already-connected and `2` successful unions. They total `12`, and the final count is `A-U = 3-2 = 1`. In the `2 × 2` fill order `[(0,0),(0,1),(1,0),(1,1)]`, the last cell sees one neighbor that has already joined its component; the totals become `8` boundary, `4` water, `1` already-connected and `3` successful unions, proving why active-neighbor checks alone cannot justify decrements.

### Java implementation / template

```java
class Solution {
    public List<Integer> numOfIslands(int n, int m, int[][] operators) {
        int cells = n * m;
        Dsu dsu = new Dsu(cells);
        boolean[] land = new boolean[cells];
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        List<Integer> answer = new ArrayList<>(operators.length);
        int islands = 0;

        for (int[] operator : operators) {
            int row = operator[0];
            int column = operator[1];
            int id = row * m + column;
            if (land[id]) {
                answer.add(islands);
                continue;
            }

            land[id] = true;
            islands++;
            for (int[] direction : directions) {
                int nextRow = row + direction[0];
                int nextColumn = column + direction[1];
                if (nextRow < 0 || nextRow >= n || nextColumn < 0 || nextColumn >= m) {
                    continue;
                }
                int neighbor = nextRow * m + nextColumn;
                if (land[neighbor] && dsu.union(id, neighbor)) {
                    islands--; // two different islands became one
                }
            }
            answer.add(islands);
        }
        return answer;
    }

    private static final class Dsu {
        private final int[] parent;
        private final int[] size;

        Dsu(int count) {
            parent = new int[count];
            size = new int[count];
            for (int cell = 0; cell < count; cell++) {
                parent[cell] = cell;
                size[cell] = 1;
            }
        }

        int find(int cell) {
            if (parent[cell] != cell) parent[cell] = find(parent[cell]);
            return parent[cell];
        }

        boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) return false;
            if (size[firstRoot] < size[secondRoot]) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            return true;
        }
    }
}
```

The executable companion's `analyze` method runs this same core and returns immutable counts plus the work certificate; `numOfIslands` is only its count-list projection. The certificate constructor rejects any broken operation partition, direction partition or `A-U` component identity.

### Key line to highlight

```java
if (land[neighbor] && dsu.union(id, neighbor)) islands--;
```

Testing only `land[neighbor]` is insufficient: two neighbors may already be in one island. The Boolean result from `union` proves that the number of components actually decreased.

### Correctness checklist

1. **Base state.** Before any operator there are no active cells, no active DSU sets, and `islands = 0`.
2. **Duplicate operator.** It changes neither the land set nor any edge, so the invariant and count remain true.
3. **New activation.** The new cell initially has no accepted incident edges, so making it a singleton and incrementing the count preserves the invariant.
4. **Neighbor processing.** Every legal new graph edge is exactly an active four-neighbor edge. A successful union joins two different components and decrements their count once; a failed union joins cells already connected and changes nothing.
5. **Reported answer.** After all four possible edges are processed, DSU sets equal the current islands, so the appended set count is exactly the required answer.

### Boundary conditions

- `1 × 1` grid and repeated additions of its only cell;
- duplicate operators anywhere in the stream;
- diagonal-only land remains disconnected;
- one new cell touches two or more cells from the same existing component—decrement once for that root;
- one new cell bridges multiple distinct components—decrement once per successful union;
- boundary cells have only two or three legal neighbors;
- maximum `1000 × 1000` grid and `10^4` operators;
- reject malformed or out-of-range operators before mutating algorithm state in a defensive wrapper.

### Complexity — derive it instead of memorizing it

Each of `K` operators examines at most four neighbors and performs at most four DSU operations. With path compression and union-by-size, time is `O(K α(nm))`, effectively linear in the operator stream. DSU and activation state use `O(nm)` auxiliary space; the required result uses `O(K)` additional space. The optional certificate adds only constant-sized counters and does not change either bound.

### Memoization / repeated-work note

There is no recursive memo table. `land` remembers which implicit vertices exist, while DSU caches all connectivity established by earlier operators. This is precisely the history needed to avoid recounting the whole grid.

> **MEMORY TRICK —** NEW LAND: `+1`; EACH SUCCESSFUL NEIGHBOR UNION: `-1`; DUPLICATE: `0`.

### Interview follow-ups and variations

1. Use a sparse `Map<Long, Node>` DSU when the grid dimensions are huge but only a few cells are activated.
2. Return component sizes or the largest island after each insertion by storing size at DSU roots.
3. Support eight-direction adjacency by changing the direction set; explain why every proof step still applies.
4. Explain why land deletion can split a component and is not supported by ordinary online DSU.
5. Process additions and deletions offline with reverse time, segment-tree-over-time, or rollback DSU.
6. Extend coordinates to 3D with six face-neighbors and a collision-safe cell identifier.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2722–2775.
- The same confirmed source's Java pattern library, exact lines 3453–3486 and section SHA-256 `8a55befb1f50234e3bf6cda88f698c95b561b8e5df17a0f25f20d3e2949c08e0`, supplies the explicit duplicate/activation and four-direction branch ownership used for the work certificate. Its thinner unchecked wrapper was not copied over the validated canonical core.
- Three earlier Graph Markdown editions were checked. They cover static island counting or a differently numbered MST sequence rather than this online-addition contract, so no incompatible static traversal or duplicate guide was imported.
- Current contract/reference checks: [GeeksforGeeks Number of Islands After K Operations](https://www.geeksforgeeks.org/problems/number-of-islands/1), [Take U Forward Number of Islands II practice contract](https://takeuforward.org/practice/dsa/number-of-islands-ii), [Take U Forward G-51 lesson](https://takeuforward.org/graph/number-of-islands-ii-online-queries-dsu-g-51), [Princeton union-find API and component semantics](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/UF.html), and [Java 21 `List.copyOf`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection)).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-52-making-a-large-island"></a>
## G-52. Making a Large Island

[← G-51](#g-51-number-of-islands-ii) · [Index](#navigation-and-index) · [G-53 →](#g-53-most-stones-removed)

### Detailed question understanding

Given an `n × n` binary matrix, change **at most one** `0` to `1`, then return the maximum area of a **four-directionally** connected island of `1`s.

Write these contract details before choosing an algorithm:

- `1 <= n <= 500`; every row has length `n`, and every cell is `0` or `1`.
- Diagonal cells are not adjacent.
- The operation is optional: an all-land grid keeps area `n²`.
- The answer is an area, not the modified grid or the chosen coordinate.
- The implementation below treats the caller's matrix as read-only.

### Four requirement-clarifying examples

| # | Grid | Answer | Requirement exposed |
|---:|---|---:|---|
| 1 | `[[1,0],[0,1]]` | `3` | Changing either zero joins the two diagonal land cells through four-direction edges. |
| 2 | `[[1,1],[1,0]]` | `4` | One zero can extend an existing component. |
| 3 | `[[1,1],[1,1]]` | `4` | “At most one” means no destructive change is required. |
| 4 | `[[1,1,1],[1,0,1],[1,1,1]]` | `9` | The center touches the same size-eight component on four sides; count that root once. |

### Pattern recognition

**Primary pattern:** static component labeling with DSU, followed by one local what-if query per zero.

> **KEY INTUITION —** Precompute every original island's root and size. Flipping one zero can merge only the distinct roots in its four-neighbor boundary.

```mermaid
flowchart TD
    C["center 0"] --> U["up: root R"]
    C --> L["left: root R"]
    C --> D["down: root R"]
    C --> X["right: root R"]
    U --> S["root set = {R}"]
    L --> S
    D --> S
    X --> S
    S --> A["candidate = 1 + size(R) = 9"]
```

The root set is the critical state. Summing four neighbor sizes directly would incorrectly report `1 + 4 × 8` for Example 4.

### Brute-force / straightforward baseline

For each zero, temporarily treat it as land and run DFS/BFS over the entire grid to find the largest island; also evaluate the no-flip state. There are at most `n²` choices, each scan costs `O(n²)`, so the baseline is `O(n⁴)` time and `O(n²)` traversal state. It repeatedly rediscovers the same original components.

### Optimized reasoning

1. Map cell `(row, column)` to `row * n + column`.
2. Union orthogonally adjacent original land cells. Scanning only right and down is sufficient because every undirected grid edge is considered once.
3. Record the largest existing DSU component; this covers an all-land grid and the optional no-flip choice.
4. For every zero, collect the roots of adjacent land cells in a set.
5. Its exact candidate area is `1 + Σ size[root]` over those **distinct** roots. Maximize over all zeros.

**Invariant after the union pass:** two original land cells have the same DSU root exactly when they belong to the same original four-direction island, and `size[root]` is that island's area.

### Detailed dry run

Trace Example 4. The first pass unions the eight perimeter cells into one root `R` of size `8`.

| Step | Center neighbor | DSU root | Distinct-root set | Candidate |
|---:|---|---|---|---:|
| 0 | flipped center itself | — | `{}` | `1` |
| 1 | up `(0,1)` | `R` | `{R}` | `1 + 8 = 9` |
| 2 | down `(2,1)` | `R` | `{R}` | `9` |
| 3 | left `(1,0)` | `R` | `{R}` | `9` |
| 4 | right `(1,2)` | `R` | `{R}` | `9` |

Every later `add(R)` is rejected by the set, so the existing island is never double-counted. The maximum becomes `9`.

### Java implementation / template

```java
static int largestIsland(int[][] grid) {
    int n = grid.length;
    Dsu dsu = new Dsu(n * n);
    int best = 0;

    for (int row = 0; row < n; row++) {
        for (int column = 0; column < n; column++) {
            if (grid[row][column] == 0) continue;
            int id = row * n + column;
            best = 1;
            if (row + 1 < n && grid[row + 1][column] == 1)
                dsu.union(id, (row + 1) * n + column);
            if (column + 1 < n && grid[row][column + 1] == 1)
                dsu.union(id, row * n + column + 1);
        }
    }

    int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    for (int row = 0; row < n; row++) {
        for (int column = 0; column < n; column++) {
            if (grid[row][column] == 1) {
                best = Math.max(best, dsu.componentSize(row * n + column));
                continue;
            }
            Set<Integer> roots = new HashSet<>(4);
            int candidate = 1;
            for (int[] direction : directions) {
                int nextRow = row + direction[0];
                int nextColumn = column + direction[1];
                if (nextRow < 0 || nextRow >= n || nextColumn < 0 || nextColumn >= n
                        || grid[nextRow][nextColumn] == 0) continue;
                int root = dsu.find(nextRow * n + nextColumn);
                if (roots.add(root)) candidate += dsu.size[root]; // count each island once
            }
            best = Math.max(best, candidate);
        }
    }
    return best;
}

static final class Dsu {
    final int[] parent;
    final int[] size;

    Dsu(int count) {
        parent = new int[count];
        size = new int[count];
        for (int cell = 0; cell < count; cell++) {
            parent[cell] = cell;
            size[cell] = 1;
        }
    }

    int find(int cell) {
        int root = cell;
        while (root != parent[root]) root = parent[root];
        while (cell != root) {
            int next = parent[cell];
            parent[cell] = root;
            cell = next;
        }
        return root;
    }

    void union(int first, int second) {
        int firstRoot = find(first), secondRoot = find(second);
        if (firstRoot == secondRoot) return;
        if (size[firstRoot] < size[secondRoot]) {
            int temporary = firstRoot;
            firstRoot = secondRoot;
            secondRoot = temporary;
        }
        parent[secondRoot] = firstRoot;
        size[firstRoot] += size[secondRoot];
    }

    int componentSize(int cell) {
        return size[find(cell)];
    }
}
```

The repository companion [GraphMakingLargeIslandContracts.java](../java/GraphMakingLargeIslandContracts.java) adds strict square/binary validation, input-ownership checks, the `n = 500` boundary, an independent exhaustive BFS oracle, and symmetry tests.

### Key line to highlight

```java
if (roots.add(root)) candidate += dsu.size[root];
```

`Set.add` returns `true` only for the first encounter. Without that guard, one surrounding island can be added two, three, or four times.

### Why the algorithm is correct

**Lemma 1 — DSU components are exact.** The union pass joins endpoints of every original orthogonal land edge. Thus every grid path lies inside one DSU set. Conversely, it unions only adjacent land cells, so a DSU set cannot connect separate original islands.

**Lemma 2 — the candidate for one zero is exact.** Any new path through flipped cell `z` must enter one of `z`'s four neighboring original islands. All such islands become connected through `z`; no nonadjacent island can join. Therefore the new component has area one plus the sizes of the distinct adjacent roots.

**Theorem.** Every legal result either makes no change or flips one zero. The existing-component maximum covers the first case. By Lemma 2, the scan computes the exact result for every possible flipped zero. Taking their maximum therefore returns the largest legal island.

### Boundary conditions

- A single `0` becomes area `1`; a single `1` remains area `1`.
- All zeros still returns `1`; every zero has an empty neighboring-root set.
- All ones returns `n²`, so initialize/measure existing components rather than assuming a zero exists.
- Diagonal contact does not create a union.
- A zero may border the same island through several directions; root deduplication is mandatory.
- `n <= 500` gives at most `250,000` cells, so identifiers and areas fit in Java `int`.
- Validation can be outside the judge method, but production-facing code should reject null, ragged, non-square, or non-binary input deliberately.
- DSU arrays describe original land only; do not actually union each hypothetical zero because trials must remain independent.

### Complexity — derive it instead of memorizing it

There are `n²` cells and only a constant number of neighbor operations per cell. Union by size plus path compression gives `O(n² α(n²))` time, conventionally described as near `O(n²)`. DSU arrays use `O(n²)` space. Each temporary root set contains at most four entries, so it is `O(1)` extra per zero.

### Memoization / repeated-work note

DSU root sizes are the reusable summary. They replace up to `n²` full-grid traversals with constant-neighborhood lookups; recursive memoization is unnecessary because there is no subproblem dependency graph.

> **MEMORY TRICK —** LABEL ONCE, TRY EVERY ZERO, ADD EACH ROOT ONCE.

### Interview follow-ups and variations

1. Paint components in-place with integer IDs and store sizes in an array; this saves DSU operations but mutates the grid.
2. For eight-direction islands, change both union and candidate direction sets; the proof structure is unchanged.
3. If up to `k > 1` zeros may be flipped, local independent scoring is no longer sufficient because choices interact.
4. To return a coordinate, carry the best zero and define a deterministic tie rule.
5. For sparse huge grids, map active coordinates to compact DSU IDs instead of allocating `rows × columns` arrays.
6. For many hypothetical queries on the same immutable grid, retain the built DSU/component labels and answer each candidate cell from its neighbor roots.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2776–2826.
- Three earlier Graph Markdown editions were compared. Their line layouts cover other Graph questions at this location; no inferior generic material or duplicate guide was imported.
- Current primary/reference checks: [LeetCode 827 contract](https://leetcode.com/problems/making-a-large-island/), [Take U Forward Making a Large Island lesson](https://takeuforward.org/blogs/data-structure-and-algorithm/making-a-large-island), and [CP-Algorithms DSU analysis](https://cp-algorithms.com/data_structures/disjoint_set_union.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-53-most-stones-removed"></a>
## G-53. Most Stones Removed

[← G-52](#g-52-making-a-large-island) · [Index](#navigation-and-index) · [G-54 →](#g-54-kosaraju-strongly-connected-components)

### Detailed question understanding

Given `n` stones at distinct integer coordinates, a stone may be removed only while another **remaining** stone shares its row or column. Return the maximum number of stones that can be removed.

Write the exact contract first:

- `1 <= n <= 1000`; each stone is `[row, column]`.
- Both coordinates are inside `0..10,000`, and no position is duplicated.
- Sharing either coordinate is sufficient; geometric distance and diagonal alignment do not matter.
- Removals are sequential, so the last stone in a disconnected group cannot be removed.
- Return a count only. The implementation below treats the nested input array as read-only.

### Four requirement-clarifying examples

| # | Stones | Answer | Requirement exposed |
|---:|---|---:|---|
| 1 | `[[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]` | `5` | All six stones are connected transitively through shared rows/columns, so one must remain. |
| 2 | `[[0,0],[0,2],[1,1],[2,0],[2,2]]` | `3` | Four corner stones form one component; `[1,1]` is isolated and must also remain. |
| 3 | `[[0,0]]` | `0` | A singleton has no legal first removal. |
| 4 | `[[0,0],[0,1],[1,1],[2,2]]` | `2` | Row/column links are transitive, while `[2,2]` stays in a separate component. |

### Pattern recognition

**Primary pattern:** DSU over a bipartite graph of row nodes and column nodes.

> **KEY INTUITION —** Treat stone `(r,c)` as an edge between row vertex `Rr` and column vertex `Cc`. Every connected stone group must leave exactly one stone, so `answer = stones - connected components`.

```mermaid
flowchart TD
    R0["row 0"] -->|"(0,0)"| C0["column 0"]
    R0 -->|"(0,1)"| C1["column 1"]
    R1["row 1"] -->|"(1,0)"| C0
    R1 -->|"(1,2)"| C2["column 2"]
    R2["row 2"] -->|"(2,1)"| C1
    R2 -->|"(2,2)"| C2
```

The row and column namespaces must be distinct: row `7` is not the same DSU node as column `7`.

### Brute-force / straightforward baseline

Build a graph whose vertices are stones and whose edges join pairs sharing a row or column. Checking all pairs costs `O(n²)`; DFS/BFS then counts components in `O(n²)` worst-case time and `O(n²)` explicit-edge space. The component formula is already visible, but materializing every pair repeats the same row/column relationship.

### Optimized reasoning

1. Give every distinct row and column a compact DSU node. Use separate keys for the two namespaces.
2. For each stone `(r,c)`, union the node for row `r` with the node for column `c`.
3. Count distinct DSU roots among **used** row/column nodes only. Unused capacity in the DSU arrays is not a stone component.
4. Return `n - componentCount`.

**Invariant after processing the first `i` stones:** two used line nodes share a DSU root exactly when the processed stone edges connect them in the row-column bipartite graph.

### Detailed dry run

Trace Example 1. `Rr` and `Cc` denote distinct row and column nodes.

| Stone edge | New line nodes | Union effect | Used components after edge |
|---|---|---|---:|
| `R0—C0` | `R0, C0` | join them | 1 |
| `R0—C1` | `C1` | attach `C1` to the existing root | 1 |
| `R1—C0` | `R1` | attach `R1` through `C0` | 1 |
| `R1—C2` | `C2` | attach `C2` through `R1` | 1 |
| `R2—C1` | `R2` | attach `R2` through `C1` | 1 |
| `R2—C2` | none | endpoints already share a root | 1 |

All six stone edges belong to one component, so at least one stone remains and `6 - 1 = 5` can be removed.

### Java implementation / template

```java
static int removeStones(int[][] stones) {
    Dsu dsu = new Dsu(stones.length * 2);
    Map<Integer, Integer> nodeByCoordinate = new HashMap<>();
    int nextNode = 0;

    for (int[] stone : stones) {
        int rowKey = stone[0] << 1;          // even: row namespace
        int columnKey = (stone[1] << 1) | 1; // odd: column namespace

        Integer rowNode = nodeByCoordinate.get(rowKey);
        if (rowNode == null) {
            rowNode = nextNode++;
            nodeByCoordinate.put(rowKey, rowNode);
        }
        Integer columnNode = nodeByCoordinate.get(columnKey);
        if (columnNode == null) {
            columnNode = nextNode++;
            nodeByCoordinate.put(columnKey, columnNode);
        }
        dsu.union(rowNode, columnNode);
    }

    Set<Integer> roots = new HashSet<>();
    for (int node = 0; node < nextNode; node++) roots.add(dsu.find(node));
    return stones.length - roots.size();
}

static final class Dsu {
    final int[] parent;
    final int[] size;

    Dsu(int count) {
        parent = new int[count];
        size = new int[count];
        for (int node = 0; node < count; node++) {
            parent[node] = node;
            size[node] = 1;
        }
    }

    int find(int node) {
        int root = node;
        while (root != parent[root]) root = parent[root];
        while (node != root) {
            int next = parent[node];
            parent[node] = root;
            node = next;
        }
        return root;
    }

    void union(int first, int second) {
        int firstRoot = find(first), secondRoot = find(second);
        if (firstRoot == secondRoot) return;
        if (size[firstRoot] < size[secondRoot]) {
            int temporary = firstRoot;
            firstRoot = secondRoot;
            secondRoot = temporary;
        }
        parent[secondRoot] = firstRoot;
        size[firstRoot] += size[secondRoot];
    }
}
```

The repository companion [GraphMostStonesRemovedContracts.java](../java/GraphMostStonesRemovedContracts.java) adds strict constraint/uniqueness validation, the 1,000-stone boundaries, nonmutation checks, an independent stone-graph BFS oracle and symmetry tests.

### Key line to highlight

```java
return stones.length - roots.size();
```

One survivor is necessary and sufficient per connected component. Counting every allocated DSU slot instead of roots among used nodes would invent isolated components and understate the answer.

### Why the algorithm is correct

**Lemma 1 — DSU components match stone components.** Each stone unions exactly its row vertex and column vertex. Two stones sharing a row or column therefore share an endpoint, and a transitive sequence of such stones becomes one DSU component. Conversely, DSU paths consist only of stone edges, so a shared root certifies a sequence of legal row/column relationships.

**Lemma 2 — a component of `k` stones permits exactly `k-1` removals.** At least one must remain because the final stone has no partner. For sufficiency, take a spanning tree of the connected stone graph and repeatedly remove a leaf stone while its parent remains; this preserves a connected remainder until only the root stone is left.

**Theorem.** If the component sizes are `k₁..kC`, Lemma 2 gives `Σ(ki-1) = n-C` legal removals. Lemma 1 says the counted used DSU roots equal `C`, so the algorithm returns the maximum.

### Boundary conditions

- A singleton or a collection of pairwise isolated stones returns `0`.
- `k` stones in one row or one column form one component and allow `k-1` removals.
- Connectivity is transitive: stones need not directly share a line with every member of their component.
- Equal numeric row and column coordinates need distinct namespaces.
- Sparse coordinate `10,000` should not force a large coordinate-sized DSU; compression keeps state proportional to `n`.
- Duplicate coordinates violate the contract and are rejected by the companion validation.
- Count only roots of line nodes that actually occur in a stone.
- Do not sort or rewrite the nested input; stone order cannot affect connectivity.

### Complexity — derive it instead of memorizing it

There are at most `2n` used line nodes and exactly `n` unions. With expected `O(1)` hash access plus path compression and union by size, total time is `O(n α(n))` expected and space is `O(n)`. A balanced-map implementation gives deterministic `O(n log n)` coordinate lookup if required.

### Memoization / repeated-work note

The coordinate map memoizes the compact node for each row or column, while DSU stores transitive connectivity. Together they avoid comparing every new stone with all earlier stones.

> **MEMORY TRICK —** STONE = ROW–COLUMN EDGE; REMOVE ALL BUT ONE EDGE PER COMPONENT.

### Interview follow-ups and variations

1. Union stone indices directly when they share a row/column; it is simpler but costs `O(n² α(n))` time.
2. Count successful stone-index unions instead of final components; each successful union increases the removable total by one.
3. For online insertions, retain coordinate nodes and DSU state, and track active component count after each new stone.
4. In three dimensions, model each stone as linking three coordinate namespaces; a hypergraph or chained DSU unions preserves component identity.
5. To output a valid removal order, build a spanning tree in each stone component and emit leaf-to-root postorder.
6. If duplicate positions become legal, define whether stones are distinct objects; coincident stones immediately share both coordinates.

### Verification and source provenance

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2827–2877.
- Three earlier Graph Markdown editions were compared. They mention this problem only in a broader DSU practice list and contain no stronger card-specific treatment, so no generic text or duplicate guide was imported.
- Current primary/reference checks: [LeetCode 947 contract](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/), [Take U Forward practice contract](https://takeuforward.org/practice/dsa/most-stones-removed-with-same-row-or-column), and [CP-Algorithms DSU analysis](https://cp-algorithms.com/data_structures/disjoint_set_union.html).

[↑ Back to Index](#navigation-and-index)

---

<a id="g-54-kosaraju-strongly-connected-components"></a>
## G-54. Kosaraju — Strongly Connected Components

[← G-53](#g-53-most-stones-removed) · [Index](#navigation-and-index) · [G-55 →](#g-55-bridges-critical-connections-tarjan-low-link)

### Detailed question understanding

Given a **directed** graph with `V` vertices numbered `0..V-1` and adjacency list `adj`, return the number of strongly connected components (SCCs). An SCC is a maximal set in which every vertex can reach every other vertex by directed paths.

The selected Take U Forward contract has `1 ≤ V ≤ 5000`, `0 ≤ E ≤ V(V-1)`, valid endpoints, and an adjacency-list method such as `kosaraju(int V, List<List<Integer>> adj)`. The current GeeksforGeeks judge page now exposes the same result over an `edges[i]=[u,v]` table and permits `V,E ≤ 10^6`; adapt only input construction for that API. This card and executable companion deliberately keep the selected adjacency-list contract.

The graph can be disconnected. A singleton—including one with a self-loop—is one SCC. Parallel arcs and self-loops do not change the partition. The implementation below treats the nested list as read-only, validates the full input, and uses explicit stacks so a legal deep chain cannot overflow the Java call stack.

### Four requirement-clarifying examples

| # | Input / setup | Output / observation | Why it matters |
|---:|---|---|---|
| 1 | `0↔1`, `1→2`, `2↔3` | `2`: `{0,1}`, `{2,3}` | a one-way edge joins the condensation DAG, not the SCCs |
| 2 | DAG `0→1→2→3` | `4` | reachability in one direction is insufficient; every vertex is its own SCC |
| 3 | cycle `0→1→2→3→0` | `1` | mutual reachability merges the entire cycle |
| 4 | `0↔1`, isolated `2`, self-loop `3→3` | `3`: `{0,1}`, `{2}`, `{3}` | disconnected vertices and self-loops are valid components |

### Pattern recognition

**Primary pattern:** finish-time ordering + graph transposition

> **KEY INTUITION —** Finish the original graph first; then reverse every edge and open components in decreasing finish time.

### Brute-force / straightforward baseline

From every vertex, run BFS/DFS and store all reachable vertices. Two vertices belong to the same SCC exactly when each can reach the other. Grouping those mutual-reachability classes is a clear independent oracle, but `V` traversals cost `O(V(V+E))` time and up to `O(V²)` space if all reachability is stored.

Kosaraju removes those repeated searches by using the SCC condensation graph: contract every SCC to one super-node. The result is a DAG; a directed cycle among two contracted nodes would prove that their union was one larger SCC.

### Optimized reasoning

1. Run a complete DFS forest on the original graph. Append each vertex **after** all of its outgoing DFS work finishes. The list is increasing finish time.
2. Reverse every directed edge to build the transpose `Gᵀ`. Transposition preserves every SCC internally and reverses every edge between SCCs.
3. Reset `visited`. Read the finish list from right to left (decreasing finish time).
4. If the next vertex is unseen, start a DFS in `Gᵀ`; every vertex reached by this traversal is exactly one SCC. Increment the count once.

**Why the order is safe.** For distinct SCCs `C` and `C'`, if the original condensation DAG contains `C→C'`, then the maximum finish time of `C` is greater than that of `C'`. Therefore the highest-finish unassigned component is a source of the remaining original condensation DAG. Transposition makes it a sink: its second-pass DFS cannot escape to another unassigned SCC. All vertices inside the SCC are still mutually reachable after every edge reverses, so the traversal reaches the whole SCC—not merely part of it.

**Pass invariants:** after the first pass, every vertex appears once in finish order and only after its DFS descendants. During the second pass, all marked vertices belong to already-counted SCCs; every new transpose DFS marks one whole, previously unmarked SCC and no other SCC.

### Detailed dry run

Trace Example 1 with adjacency `[[1],[0,2],[3],[2]]`. Starting the first pass at `0` follows `0→1→2→3`. Vertices append only on return, so finish order is `[3,2,1,0]` with `0` at the top/end.

```mermaid
flowchart LR
    A["original SCC {0,1}"] --> B["original SCC {2,3}"]
    C["transpose SCC {0,1}"]
    D["transpose SCC {2,3}"] --> C
```

| Step | Action | Finish / stack state | Marked in second pass | SCC count |
|---:|---|---|---|---:|
| 1 | first DFS visits `0,1,2,3` | append on return: `[3,2,1,0]` | — | — |
| 2 | transpose edges | `1→0, 0→1, 2→1, 3→2, 2→3` | — | — |
| 3 | pop `0`; DFS in `Gᵀ` | `0→1`; edge `2→1` points inward, so traversal cannot reach `2` | `{0,1}` | 1 |
| 4 | pop `1` | already marked | `{0,1}` | 1 |
| 5 | pop `2`; DFS in `Gᵀ` | `2↔3` | `{0,1,2,3}` | 2 |
| 6 | pop `3` | already marked; done | all vertices | 2 |

The line `2→1` in the original graph becomes `1→2`? No: the original cross edge is `1→2`, so its transpose is `2→1`. That exact reversal is what traps the first second-pass search inside `{0,1}`.

### Java implementation / template

```java
private record Frame(int vertex, int nextNeighbor) {}

static int kosaraju(int vertexCount, List<List<Integer>> adjacency) {
    validate(vertexCount, adjacency);
    boolean[] seen = new boolean[vertexCount];
    List<Integer> finish = new ArrayList<>(vertexCount);

    for (int start = 0; start < vertexCount; start++) {
        if (seen[start]) continue;
        Deque<Frame> frames = new ArrayDeque<>();
        seen[start] = true;
        frames.push(new Frame(start, 0));
        while (!frames.isEmpty()) {
            Frame frame = frames.pop();
            List<Integer> neighbors = adjacency.get(frame.vertex());
            if (frame.nextNeighbor() == neighbors.size()) {
                finish.add(frame.vertex()); // postorder, never discovery order
                continue;
            }
            frames.push(new Frame(frame.vertex(), frame.nextNeighbor() + 1));
            int next = neighbors.get(frame.nextNeighbor());
            if (!seen[next]) {
                seen[next] = true;
                frames.push(new Frame(next, 0));
            }
        }
    }

    List<List<Integer>> transpose = new ArrayList<>(vertexCount);
    for (int vertex = 0; vertex < vertexCount; vertex++) transpose.add(new ArrayList<>());
    for (int from = 0; from < vertexCount; from++) {
        for (int to : adjacency.get(from)) transpose.get(to).add(from);
    }

    Arrays.fill(seen, false);
    int components = 0;
    Deque<Integer> stack = new ArrayDeque<>();
    for (int index = finish.size() - 1; index >= 0; index--) {
        int start = finish.get(index);
        if (seen[start]) continue;
        components++;
        seen[start] = true;
        stack.push(start);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            for (int next : transpose.get(current)) {
                if (!seen[next]) {
                    seen[next] = true;
                    stack.push(next);
                }
            }
        }
    }
    return components;
}
```

`validate` enforces `1..5000` vertices, exactly `V` non-null rows, and non-null endpoints inside `0..V-1`. See the executable companion for the validator, 5,000-vertex stack-safety boundaries and an independent reachability oracle.

Executable checks: [`GraphKosarajuContracts.java`](../java/GraphKosarajuContracts.java)

### Key line to highlight

`finish.add(frame.vertex());` runs only when that frame has no unprocessed neighbor. Adding on discovery would produce preorder rather than decreasing exit times; the next transpose DFS could start in a sink of the original condensation DAG and cross backward into several SCCs, incorrectly merging them.

### Correctness checklist

1. **SCC partition:** mutual reachability is reflexive, symmetric by definition and transitive, so SCCs partition all vertices. Contracting maximal classes yields a DAG.
2. **Finish theorem:** if the condensation DAG has `C→C'`, DFS gives `finish(C)>finish(C')`. If DFS reaches `C` first, it can finish `C'` before returning; if it reaches `C'` first, it cannot reach `C` or the components would be mutually reachable, so `C` finishes later in a later tree.
3. **Transpose preservation:** reversing every edge keeps mutual reachability within each SCC and reverses only cross-component directions. Thus `SCC(G)=SCC(Gᵀ)`.
4. **One second-pass tree equals one SCC:** the highest-finish unassigned SCC is a source in the remaining original condensation DAG and therefore a sink in the transpose. The DFS cannot leave it, but mutual reachability lets it visit every member.
5. **Progress and termination:** each new second-pass DFS marks at least its start. Each vertex is marked once, so all vertices are assigned to exactly one counted SCC and the returned count is correct.

### Boundary conditions

- **Disconnected graph:** start a first-pass DFS from every unseen vertex, not only vertex `0`.
- **Singleton, self-loop and parallel arcs:** all are legal. A singleton is one SCC; duplicate arcs only repeat an already-seen check.
- **Postorder, not preorder:** append after processing all outgoing edges. This is the defining first-pass requirement.
- **Transpose every edge:** for original `u→v`, store `v→u`. Reusing the original graph in pass two can merge components along outgoing condensation edges.
- **Visited reset:** the second pass needs fresh marks; retaining first-pass marks would count nothing.
- **Deep legal graph:** recursive DFS may throw `StackOverflowError`; explicit frames preserve true postorder for all `V≤5000` inputs and also scale to larger edge-table adapters.
- **Ownership:** do not reorder, clear or reverse the caller's nested adjacency lists. Build a private transpose.
- **API drift:** an edge-table judge needs adjacency construction before the same core algorithm. Validate against that judge's larger `10^6` bounds and keep the implementation iterative.

### Complexity — derive it instead of memorizing it

The first DFS forest visits each vertex once and scans each original edge once. Building the transpose scans and stores each edge once. The second DFS forest again visits each vertex and scans each transposed edge once. Total time is `O(V+E)`. `seen`, finish order and explicit stacks use `O(V)` space; the transpose stores `O(V+E)`, so total auxiliary space is `O(V+E)`.

### Memoization / repeated-work note

This is not recursive memoization. `seen` is the reusable certificate that prevents rescanning a solved vertex in each pass, while finish order memoizes the only first-pass fact the second pass needs. For many reachability queries after decomposition, store a component ID per vertex and optionally build the condensation DAG once.

> **MEMORY TRICK —** FINISH, FLIP, FLOOD: finish original, flip edges, flood one SCC at a time.

### Source consolidation and current primary references

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2878–2928.
- Three earlier accessible Graph Markdown editions were compared. They contain genuine but shorter Kosaraju cards with the same finish-order/transpose invariant; their recursive snippets and older broad contracts were not copied. The iterative frame stack, API-drift note, four adversarial examples, proof and executable oracle suite are repository additions.
- [Take U Forward practice — Kosaraju's algorithm](https://takeuforward.org/practice/dsa/kosaraju%27s-algorithm) — selected adjacency-list contract and current `V≤5000` constraints.
- [Take U Forward — Kosaraju's Algorithm for Strongly Connected Components](https://takeuforward.org/blogs/data-structure-and-algorithm/kosarajus-algorithm) — finish-order, transpose and current dry-run explanation.
- [GeeksforGeeks — Count Strongly Connected](https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1) — current edge-table adapter contract and `V,E≤10^6` limits.
- [CP-Algorithms — Strongly Connected Components and Condensation Graph](https://cp-algorithms.com/graph/strongly-connected-components.html) — SCC partition, acyclic condensation graph, exit-time theorem and transpose proof.

### Interview follow-ups and variations

1. Return component IDs or vertex groups instead of only the count: collect vertices during each second-pass DFS and assign the current component number.
2. Build the condensation DAG by mapping every cross-component edge `u→v` to `component[u]→component[v]` and deduplicating pairs.
3. Compare Tarjan: one DFS uses discovery times, low links and an active stack; it avoids an explicit transpose but has a subtler invariant.
4. Compare Gabow's path-based algorithm, another one-pass SCC decomposition with two stacks.
5. Test strong connectivity only: one traversal from any vertex in `G` and one in `Gᵀ` must both visit all vertices.
6. Find a mother vertex: the last first-pass DFS root is a candidate, but verify it with another traversal.
7. Online edge insertions/deletions do not admit this static result unchanged; recompute or use a dynamic SCC structure when update volume justifies it.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-55-bridges-critical-connections-tarjan-low-link"></a>
## G-55. Bridges / Critical Connections — Low-Link DFS

[← G-54](#g-54-kosaraju-strongly-connected-components) · [Index](#navigation-and-index) · [G-56 →](#g-56-articulation-points)

### Detailed question understanding

Given an **undirected graph**, return every edge whose removal increases the number of connected components. Such an edge is a **bridge** or critical connection. This is an edge-failure question, not a shortest-path, MST or articulation-point question.

The executable repository contract accepts `1 ≤ V ≤ 100000` and up to `200000` edge occurrences in read-only rows `[u,v]`. It allows disconnected graphs, parallel edges and self-loops, normalizes each result as `[min(u,v),max(u,v)]`, and returns bridges in lexicographic order. This deterministic multigraph contract strictly generalizes the common judge variants:

- LeetCode 1192 supplies a connected simple network with `2 ≤ n ≤ 10^5`, `n-1 ≤ E ≤ 10^5`, no self-loops and no repeated connections; answer order is not significant.
- The current Take U Forward practice page lists `2 ≤ V,E ≤ 10^4`; its current article uses a connected edge list, normalized sorted output and treats parallel edges as separate occurrences.

Deleting one of two parallel edges does not disconnect their endpoints because the other occurrence remains. Therefore the traversal must identify the exact parent **edge ID**, not merely the parent vertex.

```text
tin[u] = DFS discovery time of u
low[u] = earliest discovery time reachable from u's DFS subtree
         using tree edges downward plus at most a back edge upward
```

### Four requirement-clarifying examples

| # | Edge occurrences | Exact bridges | Lesson |
|---:|---|---|---|
| 1 | `0-1,1-2,2-0,1-3,3-4` | `[[1,3],[3,4]]` | a cycle protects its edges; each tail attachment is critical |
| 2 | `0-1,1-2,2-3,3-0` | `[]` | every edge lies on a cycle |
| 3 | chain `0-1-2-3` | `[[0,1],[1,2],[2,3]]` | every edge is the only route across one cut |
| 4 | two occurrences of `0-1`, plus `1-2` | `[[1,2]]` | the parallel pair protects `0-1`; skip only the entering edge ID |

### Pattern recognition and visual intuition

```mermaid
graph LR
    n0((0)) ---|e0| n1((1))
    n1 ---|e1| n2((2))
    n2 ---|e2| n0
    n1 ---|e3 bridge| n3((3))
    n3 ---|e4 bridge| n4((4))
```

> **KEY INTUITION — A CHILD SUBTREE MUST HAVE AN ESCAPE ROUTE.**  
> After DFS returns from child `v` to parent `u`, if `low[v] <= tin[u]`, the subtree can reach `u` or an ancestor without depending solely on tree edge `u-v`. If `low[v] > tin[u]`, it cannot; `u-v` is a bridge.

### Brute force and repeated work

Count the original graph's components. For each exact edge occurrence, omit only that edge ID, rebuild/traverse the remaining graph and recount components. If the count increases, that occurrence is a bridge. This works for disconnected multigraphs and is the companion's independent oracle, but `E` candidates times `O(V+E)` work costs `O(E(V+E))` time and `O(V+E)` scratch space.

Low-link DFS summarizes that escape information once per subtree.

### Optimized low-link reasoning

Assign every vertex a strictly increasing discovery time `tin[u]`. After DFS completely processes subtree `v`, `low[v]` is the minimum discovery time reachable from `v`'s subtree by zero or more DFS-tree edges downward followed by at most one non-parent edge. The exact parent tree edge is excluded from that escape calculation.

For each undirected adjacency entry `(neighbor,edgeId)`:

1. Skip it only if `edgeId` is the exact edge that entered the current vertex.
2. If the neighbor is undiscovered, descend through a tree edge. On return, propagate `low[child]` into `low[parent]` and test the bridge condition.
3. If the neighbor is already discovered, this is a back/parallel/self-loop observation; update with `tin[neighbor]`, **not** `low[neighbor]`.
4. Start a new DFS tree from every undiscovered vertex so disconnected input is covered.

```java
if (low[v] > tin[u]) {
    // (u,v) is a bridge
}
```

Why strict **`>`**, not `>=`? If `low[v] == tin[u]`, the child subtree has another edge back to `u`; removing the DFS tree edge still leaves that alternate route. For an already discovered neighbor, using `low[neighbor]` could import an escape route that does not belong to the current edge's ancestry relationship and incorrectly hide a bridge.

**Postorder invariant:** when a frame finishes, `low[frame.vertex]` is final. Only then may the parent consume it and decide whether their tree edge is a bridge.

### Detailed dry run

Trace Example 1 with adjacency order matching its edge table. DFS discovers `0,1,2`, returns from the cycle, and then explores `3,4`.

| Event | `tin` / `low` change | Bridge test | Meaning |
|---|---|---|---|
| enter `0→1→2` | `tin=[0,1,2,-1,-1]` | — | edges `e0,e1` are DFS-tree edges |
| inspect `2→0` via `e2` | `low[2]=min(2,tin[0])=0` | — | subtree 2 can escape to ancestor 0 |
| finish `2`, return to `1` | `low[1]=min(1,0)=0` | `0>1` false | `1-2` lies on the triangle |
| inspect `1→0` | `low[1]` stays `0` | — | reverse adjacency is already discovered |
| enter and finish `4` from `3` | `tin[3]=3,tin[4]=4,low[4]=4` | `4>3` true | `3-4` is a bridge |
| finish `3`, return to `1` | `low[3]=3`, then `low[1]=0` | `3>1` true | `1-3` is a bridge |
| finish `1`, return to `0` | `low[1]=0` | `0>0` false | `0-1` lies on the triangle |

In Example 4, arriving at vertex `1` through the first `0-1` occurrence skips only that edge ID. The second parallel occurrence remains visible, sets `low[1]=tin[0]`, and prevents a false bridge.

### Supplemental executable low-link certificate

The selected source's final problem supplement uses exactly `0-1,1-2,2-0,1-3`. It is the four-vertex prefix of Example 1, so repeating it as a fifth requirement example would add no new case. Instead, the companion exposes the exact `tin`/`low` certificate produced by the documented adjacency order:

| Vertex | `tin` | final `low` | Certificate meaning |
|---:|---:|---:|---|
| 0 | 0 | 0 | DFS root and earliest triangle vertex |
| 1 | 1 | 0 | child 2's subtree reaches ancestor 0 |
| 2 | 2 | 0 | back edge `2-0` closes the triangle |
| 3 | 3 | 3 | no non-parent route leaves vertex 3 |

The postorder decisions are therefore `low[2]=0 > tin[1]=1` false, `low[3]=3 > tin[1]=1` true, and `low[1]=0 > tin[0]=0` false. The only normalized bridge is `[1,3]`. Notice that equality protects `0-1`; the theorem uses strict `>`, not `>=`.

```java
Analysis certificate = analyze(4,
        new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}});
assert certificate.bridges().equals(List.of(new Pair(1, 3)));
assert Arrays.equals(certificate.discovery(), new int[]{0, 1, 2, 3});
assert Arrays.equals(certificate.low(), new int[]{0, 0, 0, 3});
```

Two seeded operational laws run beside the edge-deletion oracle: discovery times must be a permutation of `0..V-1`, and every final value must satisfy `0 <= low[v] <= tin[v]`. These laws do not replace the deletion oracle; they catch broken timer assignment or a low-link update that moves forward in DFS time even when the final bridge set happens to match.

### Exact loop-transition accounting

The selected pattern-library loop makes one useful executable certificate visible: each stored adjacency entry must take **exactly one** of three branches. For `E` undirected edge occurrences and `C` DFS roots/components:

| Transition | Exact count | Why |
|---|---:|---|
| adjacency entries scanned | `2E` | every occurrence is stored at both endpoints; a self-loop is also stored twice |
| undiscovered-neighbor descents | `V-C` | a DFS forest on `V` vertices with `C` roots has `V-C` tree edges |
| exact parent-edge skips | `V-C` | each tree edge is skipped once from its child endpoint |
| visited non-parent entries | `2E-2(V-C)` | every remaining adjacency entry takes the `tin[neighbor]` update |

```mermaid
flowchart TD
    A[Read one adjacency entry] --> B{Exact parent edge ID?}
    B -->|yes| C[Count one parent skip]
    B -->|no| D{Neighbor undiscovered?}
    D -->|yes| E[Count one tree descent]
    D -->|no| F[Count one visited-entry update]
```

For the four-vertex source certificate, `V=4`, `E=4`, `C=1`: the traversal performs eight scans, three descents, three parent skips and two visited-entry updates. A second adversarial certificate uses two parallel `0-1` occurrences, self-loop `2-2`, and isolated vertex `3`. It has `V=4`, `E=3`, `C=3`, so the exact counts are six scans, one descent, one parent skip and four visited entries. Those four entries are the two directions of the extra parallel occurrence plus both stored directions of the self-loop.

```java
assert analysis.adjacencyScans() == 2 * edgeCount;
assert analysis.treeEdges() == vertexCount - analysis.roots();
assert analysis.parentSkips() == analysis.treeEdges();
assert analysis.visitedEntries()
        == 2 * edgeCount - 2 * analysis.treeEdges();
```

This accounting catches a parent-**vertex** skip that accidentally discards every parallel occurrence, an adjacency iterator that stops early, and a self-loop stored only once. It certifies the mechanics of the low-link loop; the independent edge-deletion oracle still certifies the bridge answer.

### Java implementation — iterative and edge-ID safe

```java
record Edge(int to, int id) {}
record Pair(int first, int second) {}

static final class Frame {
    final int vertex, parent, parentEdge;
    int nextIndex;
    Frame(int vertex, int parent, int parentEdge) {
        this.vertex = vertex;
        this.parent = parent;
        this.parentEdge = parentEdge;
    }
}

static List<Pair> findBridges(int vertexCount, int[][] edges) {
    validate(vertexCount, edges);
    List<List<Edge>> graph = new ArrayList<>(vertexCount);
    for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
    for (int id = 0; id < edges.length; id++) {
        int first = edges[id][0], second = edges[id][1];
        graph.get(first).add(new Edge(second, id));
        graph.get(second).add(new Edge(first, id));
    }

    int[] tin = new int[vertexCount];
    int[] low = new int[vertexCount];
    Arrays.fill(tin, -1);
    int timer = 0;
    List<Pair> answer = new ArrayList<>();
    Deque<Frame> stack = new ArrayDeque<>();

    for (int start = 0; start < vertexCount; start++) {
        if (tin[start] != -1) continue;
        tin[start] = low[start] = timer++;
        stack.push(new Frame(start, -1, -1));

        while (!stack.isEmpty()) {
            Frame frame = stack.peek();
            List<Edge> neighbors = graph.get(frame.vertex);
            if (frame.nextIndex < neighbors.size()) {
                Edge edge = neighbors.get(frame.nextIndex++);
                if (edge.id() == frame.parentEdge) continue;
                int next = edge.to();
                if (tin[next] == -1) {
                    tin[next] = low[next] = timer++;
                    stack.push(new Frame(next, frame.vertex, edge.id()));
                } else {
                    low[frame.vertex] = Math.min(low[frame.vertex], tin[next]);
                }
                continue;
            }

            stack.pop(); // low[frame.vertex] is now final
            if (frame.parent != -1) {
                low[frame.parent] = Math.min(low[frame.parent], low[frame.vertex]);
                if (low[frame.vertex] > tin[frame.parent]) {
                    answer.add(new Pair(Math.min(frame.parent, frame.vertex),
                            Math.max(frame.parent, frame.vertex)));
                }
            }
        }
    }

    answer.sort(Comparator.comparingInt(Pair::first).thenComparingInt(Pair::second));
    return List.copyOf(answer);
}
```

`validate` enforces the repository limits, exact two-endpoint rows and endpoints inside `0..V-1`. The explicit frame is recursive DFS state made visible: `nextIndex` remembers which neighbor to resume, and popping a finished frame performs the recursive return update without risking `StackOverflowError` on a 100,000-vertex chain.

Executable checks: [`GraphBridgesContracts.java`](../java/GraphBridgesContracts.java)

### Key lines to highlight

```java
if (edge.id() == frame.parentEdge) continue;
low[u] = Math.min(low[u], tin[v]);           // visited neighbor
if (low[child] > tin[parent]) recordBridge(); // finished tree child
```

These lines handle three different relationships. Skipping by parent vertex loses a parallel escape; propagating `low[v]` on a visited edge imports the wrong subtree summary; testing before the child frame finishes uses an incomplete value.

### Correctness

1. **Discovery invariant:** every discovered vertex has one immutable `tin`; each undirected edge occurrence has one ID in both adjacency directions.
2. **Low-link invariant:** when child `v` finishes, `low[v]` is the smallest discovery time reachable from its DFS subtree without using its exact parent edge. Tree-child returns contribute `low[child]`; already-discovered non-parent edges contribute `tin[neighbor]`.
3. **Bridge sufficiency:** if `low[v] > tin[u]`, no vertex in `v`'s subtree has an alternate edge to `u` or an ancestor. The tree edge `u-v` is its only connection to the earlier DFS tree, so deleting it increases component count.
4. **Bridge necessity:** if `low[v] <= tin[u]`, a non-parent route from the subtree reaches `u` or above. Combining that route with DFS-tree paths preserves connectivity after deleting `u-v`, so the edge is not a bridge.
5. **Coverage:** the outer loop starts a tree in every component; each vertex is discovered once and each edge occurrence is examined from both endpoints. Every bridge is a DFS-tree edge and is tested exactly when its child finishes.
6. **Transition partition:** every one of the `2E` adjacency entries is classified once as a tree descent, its matching child-side parent skip, or a visited non-parent entry. A forest has `V-C` tree edges, proving the exact counts above and exposing missing/duplicated edge handling.

### Complexity, boundaries, and reuse

Each vertex is discovered and each undirected adjacency entry is inspected once: `O(V+E)` time. Adjacency costs `O(V+E)`; discovery/low arrays and the explicit stack cost `O(V)`, and output costs `O(B)` for `B` bridges. Lexicographically sorting the deterministic repository answer adds `O(B log B)` time; omit sorting when a judge accepts arbitrary order.

Boundary conditions:

- disconnected input → launch DFS from every undiscovered vertex;
- isolated vertex or self-loop → no bridge;
- parallel edges → exact edge IDs ensure the extra occurrence acts as an escape;
- deep chain → every edge is a bridge; iterative frames avoid recursion overflow;
- cycle or complete graph → no bridge;
- caller ownership → build private adjacency and never reorder or rewrite input rows;
- output convention → normalize endpoints before sorting; do not mistake different orientations for different undirected edges.

This is not classical memoization: every DFS subtree is solved once. `tin[]` is the discovery certificate and `low[]` is the minimal reusable postorder summary that prevents an edge-deletion traversal for every candidate.

> **MEMORY TRICK — BRIDGE = CHILD CANNOT REACH PARENT OR ABOVE: `low[child] > tin[parent]`.**

### Source consolidation and current primary references

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2929–2979.
- Supplemental selected-source dry run: exact lines 3063–3065. The source labels this concept G-51, while the canonical problem spine labels Bridges G-55 and already uses G-51 for Number of Islands II; conceptual identity therefore maps the supplement here instead of creating a conflicting duplicate card.
- Selected Java pattern-library bridge loop: exact lines 3309–3335. Its edge-ID parent skip, `tin` update for visited neighbors and strict bridge test agree with the canonical implementation. The recursive snippet was not copied over the stack-safe iterative core; its branch structure was retained as the exact transition-accounting certificate above.
- Three earlier accessible Graph Markdown editions were compared. They contain a genuine bridge card and useful low-link/strict-inequality explanation, but their compact recursive snippets skip a parent vertex and therefore contradict their own parallel-edge warning. That code was not copied. The iterative frame machine, deterministic generalized contract, four adversarial examples and executable deletion oracle are repository additions.
- [LeetCode 1192 — Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/) — current connected-simple-network contract and `10^5` limits.
- [Take U Forward practice — Bridges in graph](https://takeuforward.org/practice/dsa/bridges-in-graph) — current practice constraints and selected lesson identity.
- [Take U Forward — Bridges using Tarjan's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/bridges-in-graph-tarjan-algorithm) — current normalized output, edge-ID multigraph handling, brute force and optimal invariant.
- [CP-Algorithms — Finding bridges in `O(N+M)`](https://cp-algorithms.com/graph/bridge-searching.html) — low-link definition, strict bridge theorem, disconnected outer loop and parallel-edge warning.
- [Oracle Java 21 — `Deque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html) and [`ArrayDeque`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) — LIFO `push`/`pop` semantics and the resizable-array implementation used by the explicit DFS frame stack.

The Take U Forward article/practice contract, CP-Algorithms theorem and Oracle Java 21 `Deque`/`ArrayDeque` stack operations were reverified on 2026-12-12 before this pattern-loop certificate was promoted.

### Interview follow-ups and variations

1. Return bridge edge IDs as well as endpoint pairs when parallel occurrences or external edge identity matter.
2. Remove all bridges; each remaining connected component is a 2-edge-connected block. Contract blocks to obtain a bridge forest.
3. Strongly orient a connected undirected graph exactly when it has no bridge; otherwise every bridge blocks strong orientation.
4. Articulation points reuse `tin/low` but remove a vertex: a non-root uses `low[child] >= tin[u]`, and a root needs more than one DFS child.
5. Online edge additions require a dynamic bridge structure; the static low-link result is invalidated by new cycle-closing edges.
6. To answer many “does deleting edge `e` disconnect?” queries, preprocess the bridge IDs once and answer membership in `O(1)` expected time.

[↑ Back to Index](#navigation-and-index)

---

<a id="g-56-articulation-points"></a>
## G-56. Articulation Points / Cut Vertices

[← G-55](#g-55-bridges-critical-connections-tarjan-low-link) · [Index](#navigation-and-index)

### Detailed question understanding

Given an undirected graph, return every **vertex** whose removal together with its incident edges increases the number of connected components. This definition compares against the graph's original component count; an isolated vertex is not a cut vertex because deleting it decreases that count.

Current public contracts differ at the boundary:

| Surface | Input/output contract |
|---|---|
| GeeksforGeeks | `1 <= V,E <= 10^4`, edge table, disconnected input allowed, ascending answer, `[-1]` when none |
| Take U Forward practice | `1 <= V,E <= 10^4`, adjacency list, disconnected input and loops allowed, ascending answer, `[-1]` when none |
| Repository companion | `1 <= V <= 100000`, at most `200000` edge occurrences, disconnected multigraph with loops, read-only edge table, ascending answer, empty list when none |

The repository uses an empty list so the algorithmic result is not mixed with a sentinel. A judge adapter can convert `[]` to `[-1]`; it can also translate an adjacency list to unique edge occurrences. Do not silently apply both conventions in one API.

### Four examples

| Graph | Articulation points | Lesson |
|---|---|---|
| chain `0-1-2-3` | `[1,2]` | each internal vertex owns a trapped child subtree |
| cycle `0-1-2-3-0` | `[]` | every child subtree has an escape route |
| star `0-{1,2,3}` | `[0]` | the DFS root has three independent children |
| triangle plus tail `1-3-4` | `[1,3]` | equality marks non-roots 1 and 3 |

### Pattern recognition and key intuition

Think articulation point when the story asks for a **single machine/router/city/person whose failure separates other vertices**.

For a non-root DFS vertex `u`, child subtree `v` becomes separated after deleting `u` exactly when:

```text
low[v] >= tin[u]
```

Notice the difference:

```text
BRIDGE:       low[v] >  tin[u]
ARTICULATION: low[v] >= tin[u]   (non-root u)
ROOT:         DFS child count > 1
```

Why `>=` here? If `low[v] == tin[u]`, the child's alternate route returns only to `u`. Deleting **u itself** destroys that route too.

> **MEMORY TRICK — EDGE uses >; VERTEX uses >=; ROOT COUNTS CHILDREN.**

### Low-link picture

```mermaid
flowchart TD
  A["0 root"] --> B["1: tin 1, low 0"]
  B --> C["2: back edge to 0"]
  B --> D["3: tin 3, low 3"]
  D --> E["4: tin 4, low 4"]
  C -. "escape" .-> A
```

Edges `0-1-2-0` form a triangle; `1-3-4` is the tail. Child 2 can reach a strict ancestor of 1 (`low[2]=0 < tin[1]=1`). Child 3 cannot (`low[3]=3 >= 1`), and child 4 cannot reach above 3 (`low[4]=4 >= 3`). Therefore 1 and 3 are cut vertices. The dotted edge is a visited-neighbor update using `tin[0]`, not `low[0]`.

### Brute force

For every candidate vertex, ignore it and run a new traversal to count components. That repeats nearly the entire graph `V` times: `O(V(V+E))`. Low-link DFS instead determines whether each child subtree can bypass its parent during one traversal.

### Detailed dry run

For edge order `(0,1),(1,2),(2,0),(1,3),(3,4)`, one DFS produces:

| Event | `tin`/`low` change | Cut decision |
|---|---|---|
| discover `0,1,2` | `tin=[0,1,2,-1,-1]` | none yet |
| inspect visited `2-0` | `low[2]=min(2,tin[0])=0` | use discovery time on a back edge |
| finish child 2 | `low[1]=min(1,0)=0` | `0 < tin[1]`; child escapes above 1 |
| discover `3,4` | `tin[3]=3`, `tin[4]=4` | none until postorder return |
| finish child 4 | `low[4]=4 >= tin[3]=3` | mark non-root 3 |
| finish child 3 | `low[3]=3 >= tin[1]=1` | mark non-root 1 |
| finish root 0 | root child count is 1 | do **not** mark 0 |

The root test must replace, not supplement, the non-root inequality. Root 0 satisfies the numerical inequality for its only child, but after deleting 0 the remaining vertices are still one connected component.

### Java — iterative edge-ID low link

```java
import java.util.*;

final class ArticulationPoints {
    record Edge(int to, int id) { }
    static final class Frame {
        final int u, parent, parentEdge;
        int nextIndex, childCount;
        Frame(int u, int parent, int parentEdge) {
            this.u = u; this.parent = parent; this.parentEdge = parentEdge;
        }
    }

    static List<Integer> find(int n, int[][] edges) {
        List<List<Edge>> graph = new ArrayList<>(n);
        for (int u = 0; u < n; u++) graph.add(new ArrayList<>());
        for (int id = 0; id < edges.length; id++) {
            int u = edges[id][0], v = edges[id][1];
            graph.get(u).add(new Edge(v, id));
            graph.get(v).add(new Edge(u, id));
        }

        int[] tin = new int[n], low = new int[n];
        boolean[] cut = new boolean[n];
        Arrays.fill(tin, -1);
        int timer = 0;
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < n; start++) {
            if (tin[start] != -1) continue;
            tin[start] = low[start] = timer++;
            stack.push(new Frame(start, -1, -1));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                if (frame.nextIndex < graph.get(frame.u).size()) {
                    Edge edge = graph.get(frame.u).get(frame.nextIndex++);
                    if (edge.id() == frame.parentEdge) continue; // exact occurrence

                    int v = edge.to();
                    if (tin[v] == -1) {
                        frame.childCount++;
                        tin[v] = low[v] = timer++;
                        stack.push(new Frame(v, frame.u, edge.id()));
                    } else {
                        low[frame.u] = Math.min(low[frame.u], tin[v]);
                    }
                    continue;
                }

                stack.pop(); // low[frame.u] is final
                if (frame.parent == -1) {
                    if (frame.childCount > 1) cut[frame.u] = true;
                } else {
                    Frame parent = stack.peek();
                    low[frame.parent] = Math.min(low[frame.parent], low[frame.u]);
                    if (parent.parent != -1 && low[frame.u] >= tin[frame.parent]) {
                        cut[frame.parent] = true;
                    }
                }
            }
        }

        List<Integer> answer = new ArrayList<>();
        for (int u = 0; u < n; u++) if (cut[u]) answer.add(u);
        return List.copyOf(answer);
    }
}
```

`validate` in the executable companion enforces the generalized limits, two-endpoint rows and endpoints in `0..V-1`. An explicit `Frame` preserves recursive state while avoiding `StackOverflowError` on a 100,000-vertex chain. The answer scan is ascending by construction.

Executable checks: [`GraphArticulationPointsContracts.java`](../java/GraphArticulationPointsContracts.java)

### Key lines to highlight

```java
if (edge.id() == frame.parentEdge) continue;       // skip one occurrence
low[u] = Math.min(low[u], tin[v]);                 // visited neighbor
if (!isRoot && low[child] >= tin[u]) cut[u] = true;
if (isRoot && childCount > 1) cut[u] = true;
```

Skipping a parent **vertex** would also skip a parallel edge occurrence and corrupt `low`. Using `low[v]` for a visited neighbor can import a summary from outside the current tree-edge return. Applying the non-root test to a root falsely marks a one-child root.

### Correctness

1. **Discovery invariant:** each vertex receives one immutable discovery time; both adjacency entries for an undirected edge occurrence carry the same ID.
2. **Low-link invariant:** when a frame finishes, `low[u]` is the minimum discovery time reachable from `u`'s DFS subtree without using its exact parent edge. A finished child contributes `low[child]`; a visited non-parent edge contributes `tin[neighbor]`.
3. **Non-root sufficiency:** if child `v` has `low[v] >= tin[u]`, its subtree reaches neither a strict ancestor of `u` nor the rest of the DFS tree without passing through `u`. Deleting `u` separates that subtree.
4. **Non-root necessity:** if every child has `low[child] < tin[u]`, each child subtree reaches a strict ancestor. After deleting `u`, those routes reconnect the subtrees through ancestor tree paths, so `u` is not a cut vertex.
5. **Root theorem:** distinct DFS children of a root cannot have a cross route that would leave them distinct children. Deleting the root increases components exactly when it has more than one DFS child.
6. **Coverage:** the outer loop starts DFS in every original component, and the final boolean scan emits each proven vertex once.

### Complexity, boundaries, and reuse

Each vertex is discovered once and each undirected adjacency entry is inspected once: **O(V+E)** time. Adjacency uses `O(V+E)` space; discovery, low, marker and explicit-stack state use `O(V)`; output uses `O(A)` for `A` articulation points.

Boundary conditions:

- disconnected graph → compare removal against its original component count and start DFS in every component;
- singleton, isolated vertex, or two-vertex edge → no articulation point;
- chain → every internal vertex is a cut vertex; iterative frames remain stack-safe;
- cycle or parallel two-edge connection → no cut vertex inside that block;
- self-loop → cannot connect two components and does not create a tree child;
- parallel edges → skip only the exact parent edge ID;
- several proving children → store a boolean so the answer contains no duplicates;
- caller ownership → build private adjacency; never reorder or rewrite caller rows.

This is not classical memoization. `low[]` is a postorder certificate computed once per DFS subtree, replacing `V` separate deletion traversals.

### Bridge/articulation comparison card

| Question | Bridge | Articulation |
|---|---|---|
| remove | edge `u-v` | vertex `u` |
| child test | `low[v] > tin[u]` | `low[v] >= tin[u]` |
| root special case | no | yes: >1 DFS child |
| typical output | edge pairs | vertex IDs |
| static complexity | `O(V+E)` | `O(V+E)` |

### Source consolidation and current primary references

- Selected corrected source: `Take_U_Forward_Graph_Verified_Problem_Guide_v3.md`, SHA-256 `2bc8d40ba182bf6cb285cdc13fe0049999d6b34e96036752d205110bd99df7a3`, exact lines 2980–3030.
- Three earlier accessible Graph Markdown editions were compared. Their genuine cut-vertex cards preserve the useful non-root equality and root-child distinction, but their compact recursive snippets skip a parent vertex and are unsafe for parallel occurrences. Those snippets were not copied. The deterministic generalized contract, explicit-stack edge-ID implementation, four adversarial examples and executable vertex-deletion/metamorphic oracle are repository additions.
- [GeeksforGeeks — Articulation Point](https://www.geeksforgeeks.org/problems/articulation-point2616/1) — current edge-table contract, disconnected graph semantics, `10^4` limits and `[-1]` sentinel.
- [Take U Forward practice — Articulation point in graph](https://takeuforward.org/practice/dsa/articulation-point-in-graph) — current adjacency-list contract, ascending output, loops and disconnected input.
- [Take U Forward — Articulation Points using Tarjan's Algorithm](https://takeuforward.org/blogs/data-structure-and-algorithm/graphs/articulation-points-in-graph) — current edge-ID treatment, root rule and `>=` non-root theorem.
- [CP-Algorithms — Finding articulation points in `O(N+M)`](https://cp-algorithms.com/graph/cutpoints.html) — low-link definition, proof boundary and disconnected outer loop.

### Interview follow-ups and variations

1. Why can a leaf be an endpoint of a bridge but not normally an articulation point?
2. Are both endpoints of every bridge articulation points? No: a bridge incident to a leaf is the standard counterexample.
3. Emit biconnected components and construct the bipartite block-cut forest.
4. Find bridges and articulation points in the same low-link traversal.
5. Return the component-count increase for every vertex, not only a boolean marker.
6. Explain why incremental edge insertion invalidates a static low-link certificate.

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
