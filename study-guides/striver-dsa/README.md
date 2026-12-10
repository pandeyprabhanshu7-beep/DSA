# Striver DSA Study Library

Canonical interview-study guides live here. Each topic keeps one latest Markdown source and one mobile-friendly HTML reader; historical V2/V3/FINAL-copy files are intentionally avoided.

## Guides

| Topic | Markdown | Mobile HTML | Focus |
|---|---|---|---|
| Stack & Queue | [Guide](stack-queue/markdown/Striver_Stack_Queue_FINAL_Deep_Dive.md) | [Reader](stack-queue/html/index.html) | stack/queue patterns, monotonic structures, implementation |
| Linked List | [Guide](linked-list/markdown/Striver_LinkedList_FINAL_Deep_Dive.md) | [Reader](linked-list/html/index.html) | pointer patterns, reversal, cycle, merge/reorder |
| Trees & BST | [Guide](trees-bst/markdown/Striver_Trees_BST_FINAL_Deep_Dive.md) | [Reader](trees-bst/html/index.html) | traversal reasoning, recursion, BST and tree interview patterns |
| HashMap & Hashing | [Guide](hashmap-hashing/markdown/HashMap_Hashing_FINAL_Deep_Dive.md) | [Reader](hashmap-hashing/html/index.html) | frequency, lookup, prefix-state and hashing patterns |
| Graph DSA | [Guide](graph-dsa/markdown/Striver_Graph_DSA_FINAL_Deep_Dive.md) | [Reader](graph-dsa/html/index.html) | traversal, topo, shortest paths, MST/DSU, SCC and low-link |
| Arrays | [Guide](arrays/guide.md) | [Reader](arrays/guide.html) | array contracts, decision gates, Java toolkit, prefix-state compression, local occupancy, direction flags, increasing-subsequence thresholds, compaction, sorted two pointers, windows, prefix balance, offline difference events, randomized rank selection, dense order-preserving coordinates, answer-space/partition search, intervals, matrix traversal, merge counting, circular Kadane, monotonic structures, greedy frontiers, XOR cancellation, rotated pivots and virtual matrix search |

Graph also contains a focused [Bellman–Ford Markdown deep dive](graph-dsa/markdown/bellman-ford-deep-dive.md) with a matching [HTML reader](graph-dsa/html/bellman-ford-deep-dive.html), plus executable contracts for [G-1 graph modeling](graph-dsa/java/GraphModelContracts.java), [G-2 matrix/list representation parity](graph-dsa/java/GraphRepresentationContracts.java), [G-3 typed Java adjacency lists](graph-dsa/java/GraphAdjacencyListContracts.java), [G-4 connected components](graph-dsa/java/GraphComponentsContracts.java), [G-5 breadth-first search](graph-dsa/java/GraphBfsContracts.java), [G-6 depth-first search](graph-dsa/java/GraphDfsContracts.java), [G-7 Number of Provinces](graph-dsa/java/GraphProvincesContracts.java), [G-8 eight-direction islands](graph-dsa/java/GraphEightDirectionIslandsContracts.java), [G-9 four-direction Flood Fill](graph-dsa/java/GraphFloodFillContracts.java), [G-10 multi-source Rotten Oranges](graph-dsa/java/GraphRottingOrangesContracts.java), [G-11 undirected-cycle BFS](graph-dsa/java/GraphUndirectedCycleBfsContracts.java), [G-12 undirected-cycle DFS](graph-dsa/java/GraphUndirectedCycleDfsContracts.java), [G-13 nearest-one multi-source BFS](graph-dsa/java/GraphNearestOneDistancesContracts.java), [G-14 Surrounded Regions](graph-dsa/java/GraphSurroundedRegionsContracts.java), [G-15 Number of Enclaves](graph-dsa/java/GraphEnclavesContracts.java), [G-16 Number of Distinct Islands](graph-dsa/java/GraphDistinctIslandsContracts.java), [G-17 bipartite-graph BFS](graph-dsa/java/GraphBipartiteBfsContracts.java), [G-18 bipartite-graph DFS](graph-dsa/java/GraphBipartiteDfsContracts.java), [G-19 directed-cycle DFS state](graph-dsa/java/GraphDirectedCycleDfsContracts.java), [G-20 eventual-safe DFS state](graph-dsa/java/GraphEventualSafeDfsContracts.java), [G-21 DFS topological ordering](graph-dsa/java/GraphTopologicalDfsContracts.java), [G-22 Kahn topological ordering](graph-dsa/java/GraphTopologicalKahnContracts.java), [G-23 Kahn directed-cycle detection](graph-dsa/java/GraphDirectedCycleKahnContracts.java), [G-24 Course Schedule planning](graph-dsa/java/GraphCourseScheduleContracts.java), [G-25 reverse-Kahn eventual-safe states](graph-dsa/java/GraphEventualSafeKahnContracts.java), [G-26 Alien Dictionary inference](graph-dsa/java/GraphAlienDictionaryContracts.java), [G-27 DAG shortest paths](graph-dsa/java/GraphDagShortestPathContracts.java), [G-28 unit-weight shortest paths](graph-dsa/java/GraphUnitWeightShortestPathContracts.java), [G-29 Word Ladder I](graph-dsa/java/GraphWordLadderContracts.java), [G-30 Word Ladder II baseline](graph-dsa/java/GraphWordLadderPathsContracts.java), [G-31 optimized Word Ladder II](graph-dsa/java/GraphWordLadderOptimizedContracts.java), [G-32 priority-queue Dijkstra](graph-dsa/java/GraphDijkstraPriorityQueueContracts.java), [G-33 ordered-set Dijkstra](graph-dsa/java/GraphDijkstraOrderedSetContracts.java), [G-34 Dijkstra frontier theory](graph-dsa/java/GraphDijkstraFrontierTheoryContracts.java), [G-35 shortest-path reconstruction](graph-dsa/java/GraphShortestPathReconstructionContracts.java), [G-36 binary-maze shortest distance](graph-dsa/java/GraphBinaryMazeShortestDistanceContracts.java), [G-37 minimum-effort path](graph-dsa/java/GraphMinimumEffortPathContracts.java), [G-38 bounded-stop cheapest flights](graph-dsa/java/GraphCheapestFlightsWithinStopsContracts.java), [G-39 modular-state minimum multiplications](graph-dsa/java/GraphMinimumMultiplicationsContracts.java), and [G-40 shortest-route counting](graph-dsa/java/GraphShortestPathCountingContracts.java).

G-41 adds an executable [Bellman-Ford contract and oracle harness](graph-dsa/java/GraphBellmanFordContracts.java); it complements the existing focused deep-dive pair without duplicating it. G-42 adds an executable [Floyd-Warshall contract, current-judge adapter and Bellman-Ford oracle harness](graph-dsa/java/GraphFloydWarshallContracts.java). G-43 adds an executable [threshold-reachable city contract and repeated-Dijkstra oracle harness](graph-dsa/java/GraphCityThresholdContracts.java). G-44 adds an executable [minimum-spanning-tree theory contract, immutable witness and independent Kruskal/exhaustive oracles](graph-dsa/java/GraphMstTheoryContracts.java). G-45 adds an executable [current-judge Prim contract with deterministic heap behavior and an independent Kruskal oracle](graph-dsa/java/GraphPrimMstContracts.java). G-46 adds an executable [validated DSU contract with iterative compression, deterministic size ties and an independent relabeling oracle](graph-dsa/java/GraphDisjointSetContracts.java). G-47 adds an executable [current-judge Kruskal contract with read-only deterministic edge ordering and an independent lazy-Prim oracle](graph-dsa/java/GraphKruskalMstContracts.java).

The Trees & BST guide includes compiled companions for [plain BST insertion/deletion](trees-bst/java/BstIntSet.java) and its [oracle harness](trees-bst/java/BstIntSetCheck.java), plus [DFS processing moments](trees-bst/java/TreeTraversalMoments.java) and their [independent iterative-oracle checks](trees-bst/java/TreeTraversalMomentsCheck.java).

## How to study

For each question, move in this order: **requirement → examples → pattern → brute force → repeated work → invariant → optimized solution → dry run → Java → correctness → boundary cases → complexity → variations**.

Do not memorize code before you can state the invariant. For graphs, first write **NODE, EDGE, DIRECTION, COST, GOAL**. For pointer problems, draw ownership before changing links. For hashing, define exactly what the key and stored value mean.

## Navigation and mobile use

The HTML readers provide responsive layouts, searchable section navigation, table scrolling, code-copy controls, dark/light mode, and same-file anchors. Markdown remains the canonical editable study source; when it is enriched, the matching HTML payload must be synchronized in the same promotion pass.

## Canonical-version policy

- Never replace a newer repository file with an older chat/project artifact.
- Keep one canonical latest guide per topic.
- Do not create historical duplicates such as `V2`, `V3`, `FINAL-2`, or `ULTIMATE`.
- A focused subtopic deep dive is acceptable only when it adds substantial material and its Markdown/HTML pair is maintained intentionally.
- Preserve source attribution boundaries: external references validate algorithms and claims; added examples, memory tricks, proofs, diagrams, and interview notes are labeled as study-guide material.

The selected Arrays source pair is exhausted: source Sections 1–3, all 47 Section 4 problems, all five Section 15 techniques, Sections 16–20, and the final Markdown-only externally cross-checked supplement are promoted. The wider collection and placeholder backlog remain incomplete.

See [STATUS.md](STATUS.md) for promotion and deep-enrichment progress.


