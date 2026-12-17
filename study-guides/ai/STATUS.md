# AI Enrichment Status

Last updated: 2026-12-17.

## AI project labs — December 17, 2026 ET

State: **PROMOTED incrementally; Labs 1–4 complete; tool-calling lab remains**.

Canonical pair:

- [Markdown](projects/guide.md)
- [mobile-friendly searchable HTML](projects/guide.html)

The confirmed Library archive `spring-boot-ai-labs.zip`, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`, passed integrity, traversal, absolute-path and symlink checks across 104 entries. Lab 1 selects `04-prompt-evaluation/README.md` (192 lines, SHA-256 `ea63cb1ae889b337232a0e1945154d34ea9b81d13621d87e145a494f0ce9982d`) and compares its `TextChecks.java` and `Api.java` implementations. Existing AI-foundations, AI-platform and Spring AI/Python evaluation material was compared; the new guide owns the distinct runnable prompt-variant evidence workflow rather than duplicating their platform-wide evaluation sections.

The bounded section preserves the source lab's explicit demo limitation, then adds eight evidence requirements, four worked failure/comparison examples, four diagrams, paired repeated-trial and missing-run traces, current OpenAI/Spring AI/NIST/Java primary references and `PromptEvaluationLabContracts.java`. The contract uses stable length-prefixed digests, Unicode-normalized token-sequence checks, explicit terminal outcomes, exact paired-matrix validation, critical-slice gates and a predeclared minimum gain.

Validation: OpenJDK 21 source-file launch passed 26 named scenarios and 10,000 seeded token-boundary trials with 20,026 checks. A Java 17 release image and standalone `javac` were unavailable, so Java 17 bytecode compilation was not claimed. Two Pandoc 3.1.11.1 builds produced identical HTML. The reader recovered the exact 14,488-byte Markdown at SHA-256 `3ae8c6a15f0d1d7fd91e40105f8d5606a9e3b4085c5f38ed81759213501b820e`; all 26 IDs were unique, all 17 fragment links resolved, four search entries parsed, fourteen fence markers were balanced, four Mermaid sources remained, and `git diff --check` passed. Browser, assistive-technology, live-provider, human-calibration and rendered-Mermaid QA were not run. The fresh live Java-placeholder audit remains 119: 18 stack/queue, 27 linked list, 47 trees/BST, 27 hashing and 0 graph.

Lab 2 selects the refreshed `05-redacted-summarizer/README.md` (lines 1–160, SHA-256 `c4ff27965d56c386835c1e4e7cd295fb84fdb1af2dd5a8a88bf380e09ffa4f67`) and compares `Redactor.java`, `Api.java`, `AiGateway.java` and `RedactionBoundaryTest.java`. It preserves the source's honest regex-coverage warning and distinct input/output redaction flow, then adds explicit data classes, fail-closed external-processing policy, provider-configuration review, four worked examples, two flow diagrams, a sequence trace and a dependency-free executable boundary contract. The section treats regex redaction as risk reduction rather than anonymization or privacy certification and does not duplicate the platform-wide authorization/prompt-injection guidance.

Lab 2 validation: `RedactedSummarizationBoundaryContracts.java` passed **70,014 checks**, including supported/unsupported formats, undeclared data, policy rejection, code-point limits, output re-redaction, documented false-positive behavior and 10,000 seeded generated-contact trials under OpenJDK 21 source-file launch. A Java 17 release image and standalone `javac` remain unavailable, so Java 17 bytecode compilation is not claimed. Two Pandoc 3.1.11.1 builds were identical. Reader validation recovered the exact 27,250-byte Markdown at SHA-256 `794699593e87b238c7fb10af61aba170c208881decd4465750c19a1a2b22a13f`; all 48 IDs were unique, all 31 fragment links and both Java links resolved, five search entries parsed, 26 fence markers were balanced, seven Mermaid sources remained, classic JavaScript syntax passed, deterministic HTML SHA-256 was `6c416bfaffa7b4745700c44975eab00926e453dc9f10e8a44cbf021837d71d40`, and `git diff --check` passed. Browser, assistive-technology, live-provider, framework/logging/APM integration and rendered-Mermaid QA were not run. The fresh live placeholder audit is 118: 18 stack/queue, 27 linked list, 46 trees/BST, 27 hashing and 0 graph.

Lab 3 selects refreshed `01-semantic-search/README.md` lines 1–165 (SHA-256 `a08f4723468ae15d295bfcd6605e7e3f4364e46884c3b43978a6820f33a937bf`) and compares its index, vector-math, demo-vector, provider, API and test sources. It preserves the source's explicit lexical-demo limitation, then adds a complete embedding specification, document-revision/cache identity, numerical admission, deterministic ties, four worked examples, cold/warm/migration traces, three diagrams and a dependency-free executable boundary. Existing platform-wide retrieval/evaluation chapters remain canonical; this section owns only the compact project comparison and migration-safe identity contract.

Lab 3 validation: `SemanticSearchBoundaryContracts.java` passed four named examples plus 10,000 seeded vector-pair comparisons against an independent two-pass cosine oracle under OpenJDK 21 source-file launch. A Java 17 release image and standalone `javac` remain unavailable, so Java 17 bytecode compilation is not claimed. Two Pandoc 3.1.11.1 builds were identical. Reader validation recovered exact 39,023-byte Markdown at SHA-256 `953dc6859c9040d44bd3724ba51cc8d4b2d1fb6f4aa11476fb0ccaeb7f8229c4`; all 65 IDs were unique, all 41 fragment links and three Java links resolved, six search entries parsed, 36 fence markers were balanced, ten Mermaid sources remained, and deterministic 146,414-byte HTML SHA-256 was `5d05d59259d2f4654a019d93400013dc06b0a1a33d6fbc8088b44734111ca621`. Browser, assistive-technology, live-provider, database/ANN, framework/integration and rendered-Mermaid QA were not run. The fresh live placeholder audit is 117: 18 stack/queue, 27 linked list, 45 trees/BST, 27 hashing and 0 graph.

Lab 4 selects refreshed `02-chat-memory/README.md` lines 1–159 (SHA-256 `959f8e7ede9b4c2c27730c0e6a0c8fea372d1fb1f9934e9d963bba5651828e22`) and compares its store, API, provider adapter and boundary tests. It preserves the source's complete-pair trimming and failure non-mutation, then adds server-derived scope, semantic idempotency, reserve/call/commit transitions, explicit same-conversation overlap, four worked examples, three diagrams, a trace and a dependency-free executable boundary. AI Platform Chapter 17 remains canonical for durable history, token budgets, summary lineage and deletion.

Lab 4 validation: `ChatMemoryBoundaryContracts.java` passed four named examples plus 10,000 seeded transition traces and 265,271 checks under Java 21 source-file launch. Standalone `javac` was unavailable, so Java 17 bytecode compilation is not claimed. The archived Spring application, live provider, persistence, multi-instance concurrency, browser, assistive-technology and rendered-Mermaid QA were also unavailable. Deterministic reader and link validation results are recorded in the machine-readable queue after publication. The live literal-marker audit is 116 total / 44 Trees; this section added none.

Exact continuation: re-evaluate fair-domain rotation before another AI pass. When AI-project rotation recurs, compare and deepen only `03-tool-calling/README.md` lines 1–162 (SHA-256 `ee80ff44585896945c3f18c0da3c7e37436128e7fd1a2dae0f86f78a170ece1f`). That final lab, wider intake, and the placeholder backlog are incomplete.

## AI platform engineering

State: **PROMOTED incrementally; Chapters 1–21 complete; selected master exhausted**.

Canonical pair:

- [Markdown](platform/guide.md)
- [mobile-friendly searchable HTML](platform/guide.html)

Source comparison:

- Selected the expanded 21-chapter `ai_platform_master_guide.html`, SHA-256 `c0d23c3a9b64d88e8ad52720402b162c124283958aa7ad0afe228f9a4bc2b24a`.
- Used bundle member `02_rag_mcp.md`, SHA-256 `45896b5283ca92e712f7cb3db075b0f076edfaeff34d9127cd867520ff5dfa05`, as the editable companion source.
- Compared `ai_platform_engineering_illustrated.html`, SHA-256 `006aaba7bfaf978849a5fe1df6a8e9f611c0d99a806ef6c3a05c3eeb2101beb9`; it is byte-identical to the HTML inside the bundle and is not a competing canonical edition.
- Processed only Chapter 1, bounded by the Chapter 2 heading. It now includes four authority-selection examples, evidence and mutation traces, invariants, failure review, current primary references, and a Java 17 routing contract.
- Compared Chapter 2 in the master and bundled editable companion; their token, embedding, and generation material agrees, so no duplicate guide was created.
- Deepened Chapter 2 with four model-mechanics examples, token and migration traces, four diagrams, current primary references, and an executable Java 17 contract for context admission, embedding compatibility, guarded cosine similarity, decoding metadata, and semantic output acceptance.
- Compared Chapter 3 in selected master lines 96–138 and editable companion lines 65–127; both specify versioned ingestion, bounded parsing, chunking, staged publication, and deletion, so no duplicate guide was created.
- Deepened Chapter 3 with four ingestion examples, retry/limit/window/publication traces, five diagrams, current primary references, and an executable Java 17 contract for idempotency, monotonic revisions, resource limits, deterministic chunk windows, coherent generations, tombstones, and ACL epochs.
- Compared Chapter 4 in selected master lines 139–168 and editable companion lines 129–178; both cover lexical/vector retrieval, capacity, rank fusion, reranking, and authorization-before-disclosure, so no duplicate guide was created.
- Deepened Chapter 4 with four retrieval examples, exact identifier/ANN/RRF/reranker traces, five diagrams, current primary references, and an executable Java 17 contract for BM25, tenant-scoped exact vectors, checked capacity, deterministic RRF, and authorization-first bounded reranking with timeout fallback.
- Compared Chapter 5 in selected master lines 169–204 and editable companion lines 180–222; both specify the pgvector schema pattern, fixed example dimension, parameterized cosine query, tenant/generation scope, ACL caveat, and datastore-selection criteria, so no duplicate guide was created.
- Deepened Chapter 5 with four PostgreSQL/RAG data-design examples, retry/publication/query/migration traces, five diagrams, current primary references, and an executable Java 17 state-machine contract for immutable chunk identity, generation-wide embedding specifications, guarded publication, authorization-first exact search, bounded top-k, and monotonic tombstones.
- Compared Chapter 6 in selected master lines 205–226 and editable companion lines 224–256; both specify host-built evidence envelopes, untrusted retrieved content, citation membership and support checks, calibrated abstention, conflict handling, and separation of advice from action, so no duplicate guide was created.
- Deepened Chapter 6 with four context/citation/abstention examples, envelope/citation/decision/action traces, five diagrams, current primary references, and an executable Java 17 contract for authorization-first context construction, exact citation support, server-rendered provenance, typed abstention/conflict, and a separate action boundary, plus 10,000 seeded evidence-set trials.
- Compared Chapter 7 in selected master lines 227–248 and editable companion lines 257–290; both specify versioned evaluation data, retrieval and answer metrics, judge calibration, paired release comparison, critical-slice protection and reproducibility identities, so no duplicate guide was created.
- Deepened Chapter 7 with four evaluation examples, stage-isolation and release-gate traces, five diagrams, current primary references, and an executable Java 17 contract for duplicate-aware retrieval metrics, typed stage outcomes, hard-slice gates and exact paired sign-test evidence, plus 10,000 seeded ranking checks.
- Compared Chapter 8 in selected master lines 249–259 and editable companion lines 291–309; both cover cache identity/invalidation, a ten-second latency-budget example, bounded retry/cancellation controls, and complete cost accounting, so no duplicate guide was created.
- Deepened Chapter 8 with four cache/deadline/failure/cost examples, four diagrams, cache and retry traces, current primary references, and an executable Java 17 contract for behavior-complete keys, ACL/source invalidation, deadline arithmetic, replay-safe retry admission, bounded full jitter, and unit-safe cost totals, plus 10,000 seeded jitter checks.
- Compared Chapter 9 in selected master lines 260–377 and editable companion lines 311–414; both cover host/client/server/model boundaries, tools/resources/prompts, explicitly separate modern and legacy protocol eras, current HTTP request metadata, and stdio versus Streamable HTTP, so no duplicate guide was created.
- Deepened Chapter 9 with four ownership/discovery/cancellation/transport examples, four diagrams, current primary references, and an executable Java 17 contract for modern metadata, capability admission, model/host/server authority composition, separately gated legacy lifecycle, request correlation, transport cancellation, and terminal-state ownership, plus 10,000 seeded trials.
- Compared Chapter 10 in selected master lines 388–398 and editable companion lines 415–433; both cover token/resource authorization, object ownership, prompt-injection containment, least tool exposure, explicit approval, idempotency, uncertain outcomes, version-fenced compensation, bounded execution and redacted audit fields, so no duplicate guide was created.
- Deepened Chapter 10 with four authorization/injection/approval/idempotency examples, four diagrams, current primary references, and an executable Java 17 contract for exact issuer/audience/scope and resource checks, fixed destinations, approval fingerprints, version fences, durable operation reconciliation and bounded execution, plus 10,000 seeded authorization trials.
- Reconciled the queued `Observability and operations` label against both confirmed sources: selected master lines 399–411 and editable companion lines 435–449 identify Chapter 11 as `Putting RAG and MCP together without unnecessary agents`, ending before Chapter 12. No duplicate or off-sequence topic was promoted.
- Deepened Chapter 11 with four deterministic/degradation/checkpoint/bounded-agent examples, four diagrams, an exact budgeted failure trace, current primary references, and an executable Java 17 contract for deterministic-first plan selection, typed failures, explicit transitions, fenced side-effect state, safe correlated events and 10,000 seeded planner-oracle trials.
- Compared Chapter 12 in selected master lines 483–487 and editable companion lines 453–457; both cover managed AWS/Azure/Google retrieval services, an independent pgvector/Sentence Transformers/vLLM stack, retained team ownership, regional constraints and a reproducible comparison, so no duplicate guide was created.
- Deepened Chapter 12 with four managed/independent/bake-off/migration examples, four diagrams, ownership, capacity, cost and migration traces, current primary references, and an executable Java 17 contract for hard capability qualification, team/provider ownership, outcome-based cost, checked capacity and reversible migration, plus 10,000 seeded capacity-oracle trials.
- Compared Chapter 13 in selected master lines 417–423 and editable companion lines 459–471; both expose the same five exercises and senior-answer pattern, and the companion ends at that boundary, so no duplicate guide was created.
- Deepened Chapter 13 with four integrated interview cases covering all five source exercises, five diagrams, diagnosis/migration/revocation/mutation/retrieval traces, current primary references, and an executable Java 17 contract for first-failed-stage diagnosis, generation-fenced embeddings, authorization-epoch cache admission, reconciliation-first mutation retry and hard retrieval-slice gates, plus 10,000 seeded diagnosis-oracle trials.
- Compared Chapter 14 in selected master HTML lines 425–512 (Pandoc conversion lines 553–616). The companion Markdown and byte-identical illustrated HTML end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 14 source and no duplicate guide was created.
- Deepened Chapter 14 with four control-plane/fallback/tenant/revocation examples, four diagrams, snapshot/route/scope/cache traces, current primary references, and an executable Java 17 contract for bounded signed snapshots, emergency revocation, policy-compatible fallback, verified tenant selection and release-fenced cache identity, plus 10,000 seeded route-admission trials.
- Compared Chapter 15 in selected master HTML lines 513–539 (Pandoc conversion lines 617–661). The companion Markdown and byte-identical illustrated HTML end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 15 source and no duplicate guide was created.
- Deepened Chapter 15 with four prefill/decode/KV/batching/prefix-cache examples, four diagrams, latency and scheduler traces, current primary references, and an executable Java 17 contract for checked KV arithmetic, bounded admission, exact prefix identity, tenant-aware scheduling and phase-specific SLO signals, plus 10,000 seeded reservation/admission trials.
- Compared Chapter 16 in selected master HTML lines 540–563 (Pandoc conversion lines 662–705). The companion Markdown and byte-identical illustrated HTML still end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 16 source and no duplicate guide was created.
- Deepened Chapter 16 with four embedding/retrieval/answer/prefix-cache examples, four diagrams, authorization and stale-publication traces, current primary references, and an executable Java 17 contract for behavior-complete cache keys, tenant/ACL/generation scope, risk-gated semantic reuse, generation-fenced publication and exact prefix compatibility, plus 10,000 seeded dual-oracle trials.
- Compared Chapter 17 in selected master HTML lines 596–623 (Pandoc conversion lines 706–741). The companion Markdown and byte-identical illustrated HTML still end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 17 source and no duplicate guide was created.
- Deepened Chapter 17 with four concurrency/context/summary/deletion examples, four diagrams, short-transaction and deletion-graph traces, current Spring AI and PostgreSQL primary references, and an executable Java 17 contract for append-only ordering, tenant/owner scope, expected-version finalization, bounded whole-event context, summary lineage/authority denial and derived-store deletion state, plus 10,000 seeded oracle trials.
- Compared Chapter 18 in selected master HTML lines 624–652 (Pandoc conversion lines 742–777). The companion Markdown and byte-identical illustrated HTML still end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 18 source and no duplicate guide was created.
- Deepened Chapter 18 with four identity/parser/publication/authority examples, four diagrams, replay, rejection, cutover and stale-ACL traces, current primary references, and an executable Java 17 contract for full transformation identity, bounded parsing, resumable stages, generation-CAS publication, tombstones, evidence-time ACL checks and versioned embedding spaces, plus 10,000 seeded parser-policy trials.
- Compared Chapter 19 in selected master HTML lines 653–730 (current Pandoc GFM lines 1338–1433). The companion Markdown and byte-identical illustrated HTML still end after Chapter 13, so the expanded master is the only confirmed substantive Chapter 19 source. The broad provider-selection material overlaps canonical Chapter 12 and was not duplicated.
- Deepened Chapter 19 at the distinct private-invocation boundary with four AWS/Azure/GCP/independent examples, four diagrams, identity/DNS/TLS/network/endpoint/data-action/role-separation traces, current primary references, accepted-outcome cost, and an executable Java 17 contract with 31 scenario groups and 10,000 seeded conjunction trials.
- Compared Chapter 20 in selected master HTML lines 731–753 (fresh Pandoc 3.1.3 GFM lines 1434–1500). The companion Markdown and byte-identical illustrated HTML still end after Chapter 13, so no duplicate Chapter 20 guide was created; canonical Chapter 15 remains the owner of inference-server internals.
- Deepened Chapter 20 at the distinct fleet/release boundary with four fleet-lease, tenant/deadline, compatibility-tuple and stage/slice/error-budget examples, five diagrams, current primary references, exact numerator/denominator traces and `CapacityReleaseContracts.java` with 31 scenario groups and 10,000 seeded admission/tuple/rollout oracle trials.
- Compared Chapter 21 in selected master HTML lines 754–773 (fresh Pandoc 3.1.3 GFM lines 864–902). The companion Markdown and byte-identical illustrated HTML end after Chapter 13, so no duplicate guide was created.
- Deepened Chapter 21 with three complete platform exercises and an integrated mastery defense: four support-assistant examples, four refund-copilot examples, four ingestion examples, five diagrams, authority/deadline/retry/publication traces, current primary references, and `PlatformDesignExercisesContracts.java` with 28 scenario groups plus 10,000 seeded support-decision trials.

The selected AI-platform master is exhausted through Chapter 21. The immediate cross-domain continuation is Arrays problem 20, followed by Spring AI/Python Section 21; wider confirmed intake remains open.

Validation for Chapter 21: Java 17 source-file launch passed all twenty-one AI-platform contracts; `PlatformDesignExercisesContracts` passed 28 scenario groups and 10,000 seeded trials. Two deterministic Pandoc builds produced identical readers. The platform reader recovered the exact 289,924-byte Markdown payload at SHA-256 `0404941b3dffa9eeac3ef9dff1f0ecc8a0e385a5d02e5d634071fd56344550b6`; 701 unique HTML IDs, 76 search entries, 487 resolved fragment links, 292 balanced fence markers, 96 Mermaid sources, search JSON, inline/module JavaScript, responsive controls and `git diff --check` passed. Standalone `javac`, live identity/order/payment/queue/index integration, browser, assistive-technology and rendered Mermaid visual QA were unavailable. The live literal-marker audit remains 170 placeholders (51 graph, 27 hashing, 27 linked list, 18 stack/queue and 47 trees/BST); this section added none.

## AI employment impact evidence taxonomy — November 25, 2026 ET

State: **PROMOTED; source Sections 1–10 complete; selected source analysis exhausted**.

Canonical pair:

- [Markdown](employment-impact/guide.md)
- [mobile-friendly searchable HTML](employment-impact/guide.html)

The confirmed `ai_jobs_elimination_deep_research_2026.md` source was refreshed from Library at SHA-256 `32006ec0ff03ed1b643e6e10083977df523266112cfe8f2646e827b8c2e1e0a8`. Sections 1–10 are now promoted through the final analytical line 197; the source reference list at lines 199–212 is reconciled into the guide provenance. The bounded Section 10 pass unbundles the source conclusion into observed evidence, a near-term planning scenario, a conditional mid-2030s scenario and role-design advice. It adds four worked examples, six diagrams, current ILO/Stanford/Yale/BLS/WEF evidence boundaries and an executable Java 21 contract. This exhausts only the selected source analysis; wider confirmed intake and the live placeholder backlog remain incomplete.

Validation: all ten employment-impact Java contracts, including `BottomLineContracts.java`, each passed 20 deterministic groups, 20,000 seeded trials and 80,000 checks under Java 21 source-file launch. Two Pandoc builds produced the same reader. The HTML recovered the exact 134,257-byte Markdown payload at SHA-256 `bae6e113c41576b2126b93fd3dd94428f2a1b5585320c70e34898fcafa444ce6`; all 215 IDs were unique, all 188 fragment links resolved, all six Java relative links resolved, thirteen search entries parsed, 172 fence markers were balanced, 55 Mermaid sources were retained, classic and module JavaScript syntax passed, responsive controls were present, and `git diff --check` passed. The deterministic HTML SHA-256 is `deecf058a5103d87f9815e6e74063aa1cbe7d3320db108cb49180be7039a5178`. Standalone `javac`, browser, assistive-technology and rendered Mermaid visual QA were unavailable. The fresh live literal-marker audit remains 170 placeholders (51 graph, 27 hashing, 27 linked list, 18 stack/queue and 47 trees/BST); this section added none.

## AI foundations, RAG and CAG

State: **PROMOTED; deep enrichment remains in progress**.

Canonical pair:

- [Markdown](foundations-rag-cag/guide.md)
- [mobile-friendly searchable HTML](foundations-rag-cag/guide.html)

Source comparison:

- Selected `AI_RAG_CAG_Deep_Learning_Mermaid_Developer_Guide.md`, SHA-256 `d302fcc91dfc510ca514962d8fec4229c4ac418c227ca9aafd080552fbc99e08` (1,990 lines before repository additions).
- Compared `AI_RAG_CAG_Deep_Learning_Developer_Guide.docx`, SHA-256 `eb7e33869e7bd119f9b52d12ef7e9a7c301ba67065e87abf822fbd1396e51e80` (1,444 Pandoc-converted lines).
- The selected source covers 98.69% of the Word vocabulary and all its headings, with six additional headings, clickable navigation and Mermaid diagrams.
- The Word archive passed ZIP integrity and traversal checks. Two non-redundant figures—embedding space and attention heatmap—were retained under `assets/`; redundant flow diagrams were not duplicated.

Completed deep sections:

1. **RAG minimal implementation** — four requests, an authorization-aware dry run, explicit retrieval/context/citation invariants, compilable Java 17, correctness and derived output costs, adversarial tests, and 10,000 seeded tenant-isolation trials.
2. **CAG cache identity and invalidation** — four cache decisions, a version-change packet trace, length-prefixed SHA-256 keys, Java 17 validation, correctness boundaries, and 10,000 seeded invalidation trials.

Validation is recorded in the enrichment queue and the promotion commit.

Next action:

1. Rotate fairly to Arrays problem 19 after this AI-platform pass, then Spring AI/Python Section 20.
2. On the next AI-platform pass, process Chapter 21 only.
3. On a later AI-foundations pass, deepen hybrid retrieval/reranking evaluation and prompt-injection containment.
4. Keep project source code in the existing Spring Boot AI repositories; this repository holds learning documentation only.


