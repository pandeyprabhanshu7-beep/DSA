# Evidence-Gated Technical Project Workflow

This guide turns a broad “build a credible project” instruction into a bounded delivery protocol. The important result is not a large folder tree. It is a small change whose scope, assumptions, behavior, verification, and remaining limitations can be independently inspected.

> **Bounded source scope.** This pass promotes only `MASTER_PROMPT.md` lines 11–21, the `## Workflow` section. Lines 1–10, 23–29, and 31–33 remain queued. The examples, contracts, traces, and diagrams below are newly authored teaching material derived from that workflow.

## 1. Delivery contract: a claim needs matching evidence

The workflow has eight gates. A project may be useful before every gate passes, but it must not be described as complete, live, secure, or production-ready until the evidence for that claim exists.

| Gate | Required evidence | Reject or relabel when |
| --- | --- | --- |
| 1. Inspect | branch/head, existing files, build entry points, status, and unrelated-change boundary | the plan assumes a blank repository or overwrites unrelated work |
| 2. Bound | one user-visible milestone, explicit non-goals, and stop condition | the request expands into several projects or “add AI everywhere” |
| 3. Resolve | official compatibility source plus resolved JDK/build/framework identities | versions are guessed, ranged, or copied from an old article |
| 4. Separate | deterministic application contract outside the model adapter | model prose decides authorization, totals, IDs, or schema validity |
| 5. Label | offline path and live path have distinct configuration and response provenance | canned text is presented as a provider response |
| 6. Defend | input bounds, typed failures, secret boundary, privacy/cost limits, and adversarial cases | happy-path HTTP 200 is the only behavior specified |
| 7. Verify | exact commands, exit outcomes, scenario counts, artifact/revision identity, and blocked checks | an unexecuted command is described as passing |
| 8. Publish | synchronized docs, minimal diff, reviewed head, guarded write, and next limitation | history is forced, main changed unnoticed, or README claims exceed evidence |

The invariant is:

```text
allowed claim ⊆ evidence produced for the exact revision being described
```

A test double can prove application branching; it cannot prove a live provider's availability or quality. A schema validator can prove shape; it cannot prove factual support. A local build can prove that environment; it cannot prove a third-party can reproduce the artifact.

```mermaid
flowchart TD
    I["Inspect current revision"] --> B["Bound one milestone"]
    B --> R["Resolve official contracts"]
    R --> C["Implement deterministic core + adapter"]
    C --> V["Verify success and failure paths"]
    V --> D{"Evidence matches claims?"}
    D -->|no| L["Relabel, repair, or block"]
    D -->|yes| P["Publish with head guard"]
    L --> V
```

### Trace ledger

Use one row per stage rather than a narrative saying “everything works.”

| Stage | Input identity | Action | Output evidence | Terminal state |
| --- | --- | --- | --- | --- |
| inspect | branch `main`, head `H0` | inventory tracked/untracked files | paths + clean/dirty boundary | planned |
| resolve | `pom.xml`, official requirements | lock supported toolchain | JDK/framework/build identities | admitted or blocked |
| implement | milestone `M1` | modify owned files only | diff + source hash | candidate |
| verify | candidate commit/tree | run deterministic and failure checks | commands, exits, counts | accepted or rejected |
| publish | expected head `H0` | compare-and-update ref | content commit + final head | promoted or conflict |

## 2. Plan the smallest falsifiable slice

A weak approach starts by generating controllers, services, agents, vector stores, CI, dashboards, and deployment files. That maximizes the number of unverified boundaries. The bounded approach chooses one observable behavior and identifies the least evidence needed to falsify it.

For milestone `M`, write:

1. **Input:** exact request shape and maximum size.
2. **Output:** exact success shape and truthful provenance.
3. **Owned decision:** deterministic rule the application must enforce.
4. **External uncertainty:** provider, network, model, database, or human judgment.
5. **Failure outcomes:** invalid input, unavailable dependency, timeout, malformed output, and unsupported mode.
6. **Evidence:** executable scenarios and checks that justify each claim.
7. **Non-goals:** capabilities intentionally absent from this slice.
8. **Stop condition:** objective acceptance rule for ending the pass.

Let `R` be the number of declared requirements and `E` the number of evidence records. A validation pass that indexes evidence by requirement ID costs `O(R + E)` time and `O(R)` space. A naive review that rescans every evidence record for every requirement costs `O(R × E)` and makes missing evidence harder to notice. The executable contract uses the indexed approach.

## 3. Four worked examples

### Example 1 — existing REST service: add a deterministic offline summary

**Request.** Add a text-summary endpoint to an existing Spring Boot repository without requiring an API key in CI.

**Bounded milestone.** Accept 1–2,000 Unicode code points, return the first complete sentence up to 240 code points in `offline` mode, and label the response `mode=OFFLINE_RULE`. Live generation is a later milestone.

**Expected cases.**

| Input | Expected result |
| --- | --- |
| `"A short sentence. Another sentence."` | `200`, `"A short sentence."`, `mode=OFFLINE_RULE` |
| blank text | `400`, typed `INVALID_TEXT` |
| 2,001 code points | `413`, typed `TEXT_TOO_LARGE` |
| `mode=live` without configured provider | `503`, typed `LIVE_MODE_UNAVAILABLE`; never fall back silently |

**Trace.** `request → DTO bounds → mode router → deterministic summarizer → response provenance`. The test evidence proves these four application outcomes. It does **not** prove model quality, provider availability, or parity with a future live adapter.

### Example 2 — action extraction: validate syntax, shape, and business meaning

**Request.** Extract an action with `{owner, dueDate, task}` from supplied text.

**Bounded milestone.** One adapter may return JSON, but the application owns parsing and validation. `owner` must come from the request's allowed participant IDs, `dueDate` must be an ISO date inside the request's planning window, and `task` must be 1–200 code points.

**Expected cases.**

| Provider output | Expected result |
| --- | --- |
| valid JSON and all business predicates pass | typed accepted action |
| JSON syntax error | `INVALID_PROVIDER_SYNTAX` |
| syntactically valid extra field `priority` under an exact schema | `INVALID_PROVIDER_SHAPE` |
| valid shape but unknown owner | `UNSUPPORTED_OWNER`; no invented participant |

```mermaid
sequenceDiagram
    participant C as Client
    participant A as Application
    participant M as Model adapter
    C->>A: text + allowed owners + date window
    A->>A: validate request contract
    A->>M: bounded generation request
    M-->>A: untrusted JSON text
    A->>A: syntax → exact shape → business predicates
    A-->>C: accepted action or typed failure
```

The model is a candidate generator, not the authority for participant identity or date policy. Tests should include every rejection layer, because “JSON parsed” is not equivalent to “action accepted.”

### Example 3 — document Q&A: start with an honest lexical baseline

**Request.** Answer questions over four local Markdown files.

**Bounded milestone.** Split by heading, perform case-folded token intersection, return the top three authorized chunks with stable IDs, and answer only by quoting or summarizing those chunks. Call it **lexical retrieval**, not embeddings or semantic search.

**Expected cases.**

| Query/evidence state | Expected result |
| --- | --- |
| unique matching chunk | answer + that chunk ID |
| two tied chunks | stable ID tie-break; both candidates recorded |
| no authorized token match | `NO_EVIDENCE`, no guessed answer |
| a matching chunk belongs to another scope | excluded before ranking and prompt construction |

```mermaid
flowchart LR
    Q["Question + caller scope"] --> A["Authorize candidate IDs"]
    A --> T["Tokenize and score"]
    T --> K["Stable top-k evidence"]
    K --> G["Generate or deterministic compose"]
    G --> C{"Citations belong to top-k?"}
    C -->|yes| O["Answer + evidence IDs"]
    C -->|no| X["Reject output"]
```

**Trace.** `12 source chunks → 9 authorized → lexical scores [4,2,0…] → top IDs [runbook-3,faq-1] → output cites [runbook-3] → membership passes`. If the selected set is empty, generation is skipped. A future embedding milestone needs a pinned model/revision, dimension checks, retrieval evaluation, and a new claim.

### Example 4 — documentation-only repair in a live repository

**Request.** Correct setup commands and add a failure example without changing runtime code.

**Bounded milestone.** Reproduce the current failure, correct only the owned README section, run the documented commands where the runtime exists, and publish only if remote `main` still equals the expected head.

| Situation | Decision |
| --- | --- |
| command succeeds locally | record command, environment, exit, and relevant output; do not claim every OS works |
| required runtime missing | state `NOT RUN: runtime unavailable`; do not replace evidence with confidence |
| remote head advanced without overlap | reconcile, rerun checks, then use a new expected head |
| remote head advanced with conflicting edits | stop with exact continuation; never force-push |

```mermaid
stateDiagram-v2
    [*] --> Candidate
    Candidate --> Validated: declared checks pass
    Candidate --> Blocked: runtime or evidence missing
    Validated --> Promoted: expected head matches
    Validated --> Reconcile: head changed
    Reconcile --> Validated: merge and revalidate
    Reconcile --> Blocked: unsafe conflict
    Promoted --> [*]
```

## 4. Failure-first implementation pattern

Keep the deterministic application core independently executable:

```java
record Requirement(String id, boolean mandatory) {}
record Evidence(String requirementId, String revision, Outcome outcome) {}
enum Outcome { PASS, FAIL, BLOCKED }

// Admit only when every mandatory requirement has PASS evidence
// for the exact candidate revision. FAIL and BLOCKED are terminal
// for promotion but remain distinct for an honest handoff.
```

The companion [`WorkflowGateContracts.java`](java/WorkflowGateContracts.java) implements that rule, rejects duplicate requirement IDs and unknown evidence, requires revision equality, preserves `FAIL` versus `BLOCKED`, and reports missing gates in declaration order. Its test harness includes:

- four named project decisions corresponding to the examples above;
- duplicate, unknown, stale-revision, fail, blocked, and missing-evidence cases;
- a 10,000-trial monotonicity oracle: adding a passing evidence record can remove only its own missing gate and cannot turn another failed gate into success.

```mermaid
flowchart TD
    R["Requirements: unique IDs"] --> I["Index mandatory gates"]
    E["Evidence: requirement + revision + outcome"] --> V{"Known ID and exact revision?"}
    V -->|no| X["Reject malformed ledger"]
    V -->|yes| M["Merge strongest terminal outcome"]
    I --> M
    M --> G{"Every mandatory gate PASS?"}
    G -->|yes| A["ADMIT candidate revision"]
    G -->|no| B["BLOCK with ordered reasons"]
```

### Correctness argument

The gate starts with every mandatory requirement missing. It validates each evidence record against the requirement index and candidate revision, then records its outcome. A mandatory requirement is removed from the failure set only when its final outcome is `PASS`. Therefore admission implies that every mandatory requirement has exact-revision passing evidence. Conversely, if all mandatory requirements have such evidence and the ledger is well formed, each one is removed and admission follows. Because unknown IDs, duplicate declarations, stale revisions, `FAIL`, and `BLOCKED` cannot satisfy a gate, malformed or negative evidence fails closed.

## 5. Verification and truthful handoff

Report checks in three groups:

1. **Executed:** exact command, environment/tool identity, exit outcome, scenario/check count, and candidate revision.
2. **Static:** links, schemas, hashes, synchronized generated artifacts, and source recovery.
3. **Unavailable:** browser, provider credentials, paid service, container engine, target JDK, or human review—each named without implying success.

An honest handoff is short but complete:

```text
Changed: <owned paths and behavior>
Why: <one milestone and problem>
Run: <exact commands>
Evidence: <executed outcomes tied to revision>
Unavailable: <checks not performed>
Limits: <claims intentionally not made>
Next: <one bounded follow-up>
```

For generated documentation, keep one canonical Markdown source and rebuild HTML from it. Embed a digest or recoverable source payload so synchronization can be checked mechanically. A search index should target real unique heading IDs; all relative links and fragments should resolve before promotion.

## 6. Current primary references

Checked on 2026-12-13 ET:

- [Spring Boot system requirements](https://docs.spring.io/spring-boot/system-requirements.html) — the current page lists Spring Boot 4.2.0, Java 17–27 compatibility, and Maven 3.6.3+; recheck the selected release instead of treating this snapshot as a permanent version recommendation.
- [Apache Maven reproducible builds](https://maven.apache.org/guides/mini/guide-reproducible-builds.html) and [Maven Wrapper](https://maven.apache.org/tools/mavenwrapper.html) — resolved environments, reproducibility configuration, comparison, and wrapper-owned Maven selection.
- [GitHub Actions workflow syntax](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax) and [secure use reference](https://docs.github.com/en/actions/reference/security/secure-use) — explicit least-privilege `GITHUB_TOKEN` permissions and untrusted-workflow boundaries.
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches) — status checks and pull-request/review gates; a repository's actual rules remain authoritative.
- [OpenAI evaluation best practices](https://developers.openai.com/api/docs/guides/evaluation-best-practices) — variable model output needs structured application-specific evaluation rather than deterministic tests alone.
- [NIST AI RMF Generative AI Profile](https://doi.org/10.6028/NIST.AI.600-1) — lifecycle risk management and evaluation context; it is guidance, not evidence that a particular application is safe.
- [Java SE 17 language changes](https://docs.oracle.com/en/java/javase/17/language/java-language-changes-release.html) — records are permanent in Java 17 and support the compact immutable evidence types used by the companion contract.

## 7. Source provenance and next boundary

Selected source: Library `MASTER_PROMPT.md`, 4,169 bytes, SHA-256 `6b6a57a042e4efd79f3cd21c9515383bbdebb22e9df51bf2c56438ab2b951b0d`, modified 2026-10-06. Processed range: lines 11–21 only, bounded by `## My request` above and `## First portfolio sequence` below.

The workflow's inspect-first, official-documentation, runnable-files, truthful-README, executed-verification, recruiter-facing evidence, safe-publish, and honest-handoff requirements are retained. This guide adds a falsifiable gate model and examples; it does not copy project code or claim that every gate is appropriate for every repository. Source lines 1–10, 23–29, and 31–33 remain open for later fair-domain passes.
