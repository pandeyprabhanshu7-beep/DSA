# AI Project Labs — Evidence and Data Boundaries

> **Incremental status:** Labs 1–5 promote and deepen all five confirmed project labs from `spring-boot-ai-labs.zip`: prompt evaluation, redacted summarization, semantic search, chat memory, and tool calling. The selected archive is exhausted, but the wider project intake and repository placeholder backlog remain open. This guide is the canonical learning layer for project evidence and boundary contracts, not a copy of the source repository.

## Contents

- [1. Prompt evaluation: turn a demo score into release evidence](#1-prompt-evaluation-turn-a-demo-score-into-release-evidence)
  - [Requirements before the first model call](#requirements-before-the-first-model-call)
  - [Example 1 — lexical success can still be factually wrong](#example-1--lexical-success-can-still-be-factually-wrong)
  - [Example 2 — preserved names do not prove a faithful summary](#example-2--preserved-names-do-not-prove-a-faithful-summary)
  - [Example 3 — compare prompt variants with paired repeated trials](#example-3--compare-prompt-variants-with-paired-repeated-trials)
  - [Example 4 — provider failures are missing evidence, not model failures](#example-4--provider-failures-are-missing-evidence-not-model-failures)
  - [Traces and release decision](#traces-and-release-decision)
  - [Executable Java contract](#executable-java-contract)
  - [Validation boundaries](#validation-boundaries)
- [2. Redaction before summarization: minimize data before the provider boundary](#2-redaction-before-summarization-minimize-data-before-the-provider-boundary)
  - [Requirements and threat boundary](#requirements-and-threat-boundary)
  - [Four worked examples](#four-worked-examples)
  - [End-to-end trace](#end-to-end-trace)
  - [Executable boundary contract](#executable-boundary-contract)
  - [What this contract proves—and does not](#what-this-contract-provesand-does-not)
- [3. Semantic search: bind vectors to the behavior that produced them](#3-semantic-search-bind-vectors-to-the-behavior-that-produced-them)
  - [Requirements and invariant](#requirements-and-invariant)
  - [Four worked examples](#four-worked-examples-1)
  - [Cold-cache, warm-cache, and migration trace](#cold-cache-warm-cache-and-migration-trace)
  - [Executable semantic-search contract](#executable-semantic-search-contract)
  - [Evidence boundary](#evidence-boundary)
- [4. Bounded chat memory: commit complete scoped turns](#4-bounded-chat-memory-commit-complete-scoped-turns)
  - [Requirements and project boundary](#requirements-and-project-boundary)
  - [Four worked examples](#four-worked-examples-2)
  - [Reserve, call, and commit trace](#reserve-call-and-commit-trace)
  - [Executable chat-memory contract](#executable-chat-memory-contract)
  - [Evidence and migration boundary](#evidence-and-migration-boundary)
- [5. Tool calling: admit a proposal before any capability executes](#5-tool-calling-admit-a-proposal-before-any-capability-executes)
  - [Requirements and gate order](#requirements-and-gate-order)
  - [Four worked examples](#four-worked-examples-3)
  - [Proposal, admission, execution, and result trace](#proposal-admission-execution-and-result-trace)
  - [Executable tool boundary](#executable-tool-boundary)
  - [Evidence boundary](#evidence-boundary-1)
- [References and provenance](#references-and-provenance)

## 1. Prompt evaluation: turn a demo score into release evidence

The source lab makes one valuable move: it scores observable requirements in ordinary Java instead of deciding that an answer “looks good.” Its three demo fixtures also state their limit honestly: a contrived `0/3` versus `3/3` result demonstrates the pipeline, not real prompt superiority.

The production step is to preserve that clarity while removing four shortcuts. A release evaluation needs a versioned dataset, paired and repeated runs, separate scorer evidence, and an explicit treatment of missing runs. A single pass rate must never hide which cases ran, which scorer made each decision, or whether critical behavior regressed.

### Requirements before the first model call

| Requirement | Evidence to record | Reject or stop when |
|---|---|---|
| immutable case set | dataset digest, case ID, slice, input and rubric revision | a case changes without a new digest |
| complete run identity | prompt digest, provider/model snapshot, decoding options, application revision and trial number | a result cannot be reproduced as the same configuration |
| paired comparison | baseline and candidate use the same case/trial matrix | one variant receives easier cases or fewer trials |
| repeated trials | a predeclared trial count for every case and variant | a variable model is judged from one lucky response |
| layered scoring | deterministic checks, calibrated model-judge result, and human review stay distinguishable | one noisy score is relabelled “correctness” |
| missing-run accounting | completed, timed-out, rejected and provider-error counts share one denominator | infrastructure failures disappear from the report |
| slice gates | critical-case regressions block promotion even when the aggregate rises | an average masks a safety or authorization failure |
| controlled evidence | sensitive inputs are minimized/redacted; raw outputs have access and retention rules | evaluation becomes an unreviewed data exfiltration path |

The dataset digest should bind semantics, not merely a filename. Canonicalize stable fields, length-prefix variable text, sort by case ID, and hash the resulting bytes. Record the digest with every run. A cryptographic digest identifies bytes; it does not certify that the rubric is wise, representative, or safe.

```mermaid
flowchart TD
  A[Versioned case] --> B[Prompt variant]
  B --> C[Model call]
  C --> D{Terminal outcome}
  D -->|completed| E[Deterministic checks]
  D -->|error or timeout| F[Missing-evidence ledger]
  E --> G[Optional calibrated judge]
  G --> H[Human-labelled audit slice]
  H --> I[Evidence packet]
```

OpenAI's current evaluation guidance emphasizes task-specific tests, representative distributions, automation where suitable, and human calibration. Spring AI exposes model-based relevancy and fact-checking evaluators, but those are additional model measurements—not deterministic truth or replacements for human-labelled business cases. NIST's Generative AI Profile places evaluation inside lifecycle risk management rather than treating one benchmark score as deployment approval.

### Example 1 — lexical success can still be factually wrong

Case: “Explain HTTP 404 in one short sentence.” Required phrase: `not found`. Forbidden phrase: `server error`. Limit: 30 words.

Candidate answer: “HTTP 404 means the requested database row was not found.”

The source-style checker passes: the required phrase exists, the forbidden phrase does not, and the answer is short. The answer is still misleading because HTTP 404 is about a target resource, not specifically a database row. Record the deterministic result as `LEXICAL_PASS`, then require a reference-grounded or human semantic verdict before calling the case correct.

```mermaid
flowchart LR
  A[Answer text] --> B[Required phrase]
  B --> C[Forbidden phrase]
  C --> D[Word limit]
  D --> E[Lexical pass]
  E --> F{Meaning supported?}
  F -->|yes| G[Case pass]
  F -->|no or unknown| H[Fail or review]
```

**Trace:** case `http-404@3` → dataset `sha256:d1…` → candidate prompt `sha256:9a…` → trial `2` → completed output → lexical checks pass → semantic audit fails → final case outcome `FAIL`. Both observations remain in the evidence packet.

### Example 2 — preserved names do not prove a faithful summary

Input: “Maya will review the API by Friday.” Required terms: `Maya`, `Friday`; forbidden term: `Monday`.

Candidate answer: “Maya approved the API and will deploy it Friday.”

Names and dates are preserved, yet “approved” and “deploy” are invented. Add a claim-support rubric against the supplied note:

1. split the answer into material claims;
2. label each claim `SUPPORTED`, `CONTRADICTED`, or `NOT_IN_SOURCE`;
3. fail the case if any material claim is contradicted or absent;
4. retain the lexical score as a diagnostic, not the final label.

For an automated judge, store judge model/configuration, rubric revision, raw verdict and calibration-set agreement. Audit a fixed human-labelled slice and stop promotion if judge agreement falls below the predeclared threshold. Do not ask the same prompt/model to generate and silently certify its own answer.

### Example 3 — compare prompt variants with paired repeated trials

Suppose the dataset has four cases and the plan declares three trials. Run exactly 24 cells: `4 cases × 3 trials × 2 variants`. Pair each baseline response with the candidate response for the same case and trial. Keep model snapshot and decoding configuration fixed; the prompt digest is the intended treatment difference.

| Pair outcome | Count | Interpretation |
|---|---:|---|
| both pass | 6 | no observed difference |
| baseline fails, candidate passes | 3 | candidate win |
| baseline passes, candidate fails | 1 | candidate regression |
| both fail | 2 | unresolved weakness |

Aggregate rates are baseline `7/12` and candidate `9/12`, but the decision also depends on the one regression. If it is a critical no-invention case, promotion stops even though the aggregate rises. If it is noncritical, the declared policy may allow promotion only after review and a minimum paired improvement threshold. Choose the policy before seeing results.

```mermaid
flowchart TD
  A[Case and trial] --> B[Baseline prompt]
  A --> C[Candidate prompt]
  B --> D[Baseline outcome]
  C --> E[Candidate outcome]
  D --> F[Paired comparison]
  E --> F
  F --> G[Slice and aggregate gates]
```

Repeated trials characterize the configured system; they do not create independence automatically. Shared outages, cached responses, dataset leakage, or changing provider snapshots can correlate results. Record timestamps and configuration identities, and rerun a frozen release set when any behavior-defining component changes.

### Example 4 — provider failures are missing evidence, not model failures

A 12-cell candidate run returns nine completed responses, two timeouts, and one provider rejection. Reporting `9/9 = 100%` hides 25% missing coverage. Reporting `9/12 = 75% correctness` falsely says infrastructure failures were incorrect answers.

Report both dimensions:

- semantic score: `9/9 completed responses passed`;
- coverage: `9/12 planned responses completed`;
- terminal outcomes: `9 completed, 2 timed out, 1 provider-rejected`;
- gate: `INCONCLUSIVE` because the predeclared matrix is incomplete.

Retry only under a declared attempt/deadline policy and retain every attempt. Replacing a failed first attempt with a successful retry without recording both creates survivorship bias. If production traffic includes these failures, operational reliability is a separate release gate alongside answer quality.

### Traces and release decision

Use one append-only record per attempt and derive summaries. Never overwrite the previous outcome.

```text
run_id=eval-2026-12-12-0042
case_id=missing-deadline@4  slice=no-invention  critical=true
dataset_sha256=…  prompt_sha256=…  app_revision=…
variant=candidate  trial=2  attempt=1
model_snapshot=provider/model/revision  decoding={temperature:0.2,max_output:120}
terminal=COMPLETED  latency_ms=842
lexical=PASS  grounded_claims=FAIL  final=FAIL
```

```mermaid
flowchart TD
  A[Planned matrix complete?] -->|no| X[Inconclusive]
  A -->|yes| B[Critical candidate failure?]
  B -->|yes| Y[Reject]
  B -->|no| C[Critical paired regression?]
  C -->|yes| Y
  C -->|no| D[Minimum candidate gain met?]
  D -->|no| Z[Hold]
  D -->|yes| E[Promote with evidence]
```

The gate order matters. Coverage is checked before score arithmetic; critical slices are checked before the average; and a candidate must meet the predeclared gain rather than merely look better after rounding. Store the evidence packet and decision policy with the release.

### Executable Java contract

[`PromptEvaluationLabContracts.java`](PromptEvaluationLabContracts.java) is a dependency-free Java 17 contract for the bookkeeping boundary:

- stable, length-prefixed SHA-256 identities for datasets and prompts;
- Unicode-normalized phrase checks that match token sequences rather than regex substrings;
- explicit `COMPLETED`, `TIMEOUT`, `PROVIDER_ERROR`, and `REJECTED` outcomes;
- exact paired matrix validation before scoring;
- critical-slice and minimum-gain release gates;
- 26 named scenario checks and 10,000 seeded token-boundary trials.

Run it from the repository root:

```bash
java study-guides/ai/projects/PromptEvaluationLabContracts.java
```

Core usage:

```java
var policy = new GatePolicy(3, 1, true);
GateDecision decision = evaluate(cases, runs, policy);
if (decision.outcome() != GateOutcome.PROMOTE) {
    throw new IllegalStateException(decision.reasons().toString());
}
```

The `minimumCandidateGain` is an absolute count of paired wins minus regressions in this teaching contract. A real program should predeclare an effect measure and uncertainty method appropriate to its dataset, repeated structure, and risk. Do not retrofit statistical language to a tiny convenience sample.

### Validation boundaries

The executable contract proves deterministic identity, phrase-boundary, matrix-completeness, and gate-order rules. It does **not**:

- contact a model provider or prove any model's quality;
- show that the four teaching cases represent production traffic;
- turn phrase matching into factual or semantic verification;
- calibrate a model judge or establish human inter-rater agreement;
- prove statistical significance, independence, fairness, privacy, latency, or cost;
- compile or run the archived Spring Boot project.

Those require controlled provider fixtures, a versioned representative dataset, human-labelled calibration, privacy review, repeated live runs, and integration/load tests. The source lab remains useful as a local demo; this section adds the evidence rules required before its score can support a release claim.

## 2. Redaction before summarization: minimize data before the provider boundary

The source lab correctly separates deterministic contact replacement from AI summarization: Java redacts input, only the transformed text enters the provider request, and generated text is redacted again before the API returns it. Its README also states the essential limitation: two regular expressions are not a comprehensive sensitive-data detector.

The production lesson is therefore **not** “regex makes text safe.” It is: classify the intended data, minimize it before any external boundary, make the release decision fail closed, verify the exact provider payload, treat model output as another disclosure surface, and retain evidence without retaining the raw secret.

### Requirements and threat boundary

| Requirement | Concrete contract | Fail closed when |
|---|---|---|
| explicit data classes | caller declares `PUBLIC`, `CONTACT`, `OTHER_SENSITIVE`, or `UNKNOWN` | a class is absent, unknown, or outside the approved policy |
| bounded input | nonblank input with at most 8,000 Unicode code points in this teaching contract | size/blank validation fails before detection |
| versioned detection | rule-set ID and test-corpus revision accompany the release | detector behavior changes without new evidence |
| transform before transport | the provider adapter accepts only a `Prepared` value, never the raw request | raw text can reach request construction, logs, traces, or exceptions |
| coverage-aware policy | email/phone replacement handles only declared common contact formats | the use case needs names, addresses, account IDs, credentials, international formats, or free-form secrets |
| output control | generated text is considered untrusted and passes through the same policy | a response is returned before output inspection/redaction |
| minimal evidence | record policy/rule IDs, counts, decision and digests—not the original sensitive value | auditability would require retaining raw content without a separate approved control |
| provider-specific handling | deployment reviews endpoint retention, application-state, sharing, region, and account configuration | policy assumptions are copied from a different endpoint or account configuration |

```mermaid
flowchart LR
  A[Raw request] --> B[Validate and classify]
  B --> C{Policy permits external processing?}
  C -->|no| X[Block before provider]
  C -->|yes| D[Deterministic redaction]
  D --> E[Prepared provider payload]
  E --> F[External summarizer]
  F --> G[Output redaction and validation]
  G --> H[Sanitized API response]
```

The most important type boundary is between `String rawText` and `Prepared providerPayload`. A provider client that accepts an arbitrary string allows later code to bypass redaction accidentally. The teaching contract exposes only the prepared value to the simulated provider boundary.

### Four worked examples

#### Example 1 — supported contact formats are removed before transport

Input: `Contact maya@example.com on (404) 555-1212. Deployment is delayed.`

Declared class: `CONTACT`

Prepared provider text:

```text
Contact [EMAIL] on [PHONE]. Deployment is delayed.
```

Evidence records `emails=1`, `phones=1`, the rule-set revision and an allowed decision. It must not record `maya@example.com` or the phone number merely to prove replacement occurred.

#### Example 2 — an unknown sensitive format is a policy decision, not a regex challenge

Input: `Send the report to maya at example dot com; customer AC-8831 lives at 12 Oak Street.`

The source patterns do not match the obfuscated email, name, customer identifier, or street address. If the caller declares `UNKNOWN` or `OTHER_SENSITIVE`, the request is blocked before transport. Silently declaring it `PUBLIC` to make the call succeed would be a classification failure, not a detector success.

```mermaid
flowchart TD
  A[No regex match] --> B{Declared and approved as public?}
  B -->|yes, with evidence| C[May continue]
  B -->|no or unknown| D[Block or human review]
```

#### Example 3 — false positives are also correctness failures

Input: `Order reference 404-555-1212 is delayed.`

The phone-shaped order identifier becomes `[PHONE]`. That protects against one disclosure pattern but may destroy the fact needed for summarization. Measure both false negatives and false positives on a labelled corpus. For identifiers that must retain stable co-reference, use an approved tokenization service or scoped surrogate mapping; do not improvise reversible mappings in prompts or logs.

#### Example 4 — the model can introduce new contact-shaped text

Prepared input contains only placeholders, but a generated answer says `Call 212-555-0199 for details.` The output boundary produces `Call [PHONE] for details.` before returning the API response.

Output redaction is defense in depth, not proof that the model did not disclose something else. Names, secrets, memorized text, tool results, citations, logs and telemetry remain separate disclosure surfaces. Prompt instructions such as “never reconstruct contact details” do not enforce a security boundary.

### End-to-end trace

| Stage | Owned value | Allowed observation | Rejection condition |
|---:|---|---|---|
| 1 | raw HTTP body | length and declared classes | blank, oversized, unknown or prohibited class |
| 2 | detector result | rule ID plus replacement counts | transformation error or residual supported pattern |
| 3 | `Prepared` value | sanitized payload digest and policy decision | provider adapter receives anything but `Prepared` |
| 4 | provider call | endpoint/model identity, timing and terminal status | deadline, provider rejection, incompatible retention policy |
| 5 | generated text | output detector counts and sanitized result | blank/oversized output or failed output policy |
| 6 | API response | sanitized input, sanitized summary, counts | raw input or raw model output appears in response/log evidence |

```mermaid
sequenceDiagram
  participant API
  participant Policy
  participant Provider
  API->>Policy: raw text + declared classes
  Policy-->>API: Prepared(sanitized text, counts)
  API->>Provider: prepared text only
  Provider-->>API: untrusted generated text
  API->>Policy: inspect/redact output
  Policy-->>API: sanitized response or block
```

Two independent reviews are required. The **content policy** decides whether the declared data may leave the application after transformation. The **provider policy** verifies the actual endpoint and account configuration. OpenAI's current API data-control documentation says API data is not used for model training by default unless the organization opts in, while default abuse-monitoring logs may retain customer content for up to 30 days; endpoint application-state and eligible retention controls vary. Those facts must be checked against the deployed endpoint and organization rather than converted into a blanket “nothing is retained” claim.

### Executable boundary contract

[`RedactedSummarizationBoundaryContracts.java`](RedactedSummarizationBoundaryContracts.java) is a dependency-free Java contract that:

- requires explicit data classes and rejects `UNKNOWN`/`OTHER_SENSITIVE` before external processing;
- bounds input by Unicode code points and rejects blank values;
- applies the source lab's common-email and separated-US-phone patterns;
- rejects undeclared detected contact data and checks that supported patterns do not remain;
- exposes a `Prepared` provider value without the raw input;
- re-applies redaction to generated output;
- verifies idempotence, supported examples, policy rejection, false-positive behavior and 10,000 seeded generated contact cases.

Run it from the repository root:

```bash
java study-guides/ai/projects/RedactedSummarizationBoundaryContracts.java
```

Core shape:

```java
Prepared prepared = prepare(
        rawText,
        Set.of(DataClass.CONTACT),
        Policy.contactDemo());

String generated = provider.summarize(prepared.providerText());
String response = sanitizeGeneratedOutput(generated, 8_000);
```

The real Spring application should make the same architectural constraint explicit—for example, a provider port whose method accepts a prepared/sanitized type rather than `String`. Unit tests should capture the serialized outbound request, logging/tracing configuration and error paths, not just the final HTTP response.

### What this contract proves—and does not

The executable checks deterministic control flow for declared classes and the selected regex rules. It can prove that generated supported examples do not cross the simulated boundary in raw form. It cannot prove:

- comprehensive PII/sensitive-data discovery or legal anonymization;
- resistance to re-identification or linkage with external data;
- correct caller classification when the caller lies or lacks context;
- absence of raw data from framework access logs, proxies, exception capture, APM, backups, crash dumps or provider systems;
- protection against prompt injection, memorized content, tool-output leakage or non-contact secrets;
- the deployed provider's retention, region, subprocessor, access-control or account-specific settings;
- model-summary faithfulness, because privacy controls and answer-quality evaluation are separate gates.

For real sensitive data, use a reviewed data inventory, purpose/authority decision, data-minimization design, labelled detector corpus, approved tokenization or DLP service where appropriate, end-to-end telemetry tests, incident procedures, and legal/security/privacy review. Redaction lowers risk; it does not erase responsibility.

## 3. Semantic search: bind vectors to the behavior that produced them

The source lab is deliberately honest: its offline 256-bucket vectors are lexical fixtures, live mode calls an embedding model, cosine similarity is not a confidence percentage, and three in-memory documents are not a vector database. It also validates vector dimensions and finite values, caches document vectors, and uses document ID to break score ties.

The production gap is **identity across time**. A vector is meaningful only with the text revision, provider/model, output dimension, preprocessing, distance function, and embedding revision that produced it. Two models can return arrays of the same length and still inhabit incompatible spaces. A cache hit based only on document ID can therefore be syntactically valid and semantically stale.

### Requirements and invariant

| Requirement | Concrete evidence | Reject or rebuild when |
|---|---|---|
| explicit vector kind | `LEXICAL_DEMO` or `MODEL_EMBEDDING` in every response/evaluation row | demo fixtures are presented as live semantic behavior |
| complete embedding specification | provider, model, dimension, metric, preprocessing/revision | any behavior-defining field is absent or changes |
| immutable document identity | document ID plus content revision/digest | text changes while an old vector remains addressable |
| numerical admission | exact dimension, finite components, explicit zero-vector policy | length differs or any component is NaN/infinite |
| one-space comparison | query and candidate vectors share the exact same specification | vectors merely have the same length |
| deterministic ranking | score descending, stable document-ID tie break, declared threshold and `k` | ordering depends on map iteration or an implicit cutoff |
| bounded cache ownership | key is `(document ID, document revision, embedding spec)` | lookup uses document ID alone |
| relevance evidence | versioned queries, relevance labels and retrieval metrics by slice | positive cosine is relabelled “relevant” without judgments |

> **Invariant:** every score compares two admitted vectors from one declared embedding space, and every cached document vector is reachable only through the exact document revision and embedding specification that created it.

```mermaid
flowchart LR
  A[Query text] --> B[Embed with active spec]
  C[Document revision] --> D{Exact cache key?}
  D -->|miss| E[Embed and store]
  D -->|hit| F[Admit stored vector]
  B --> G[Cosine score]
  E --> G
  F --> G
  G --> H[Score desc, ID tie-break]
```

OpenAI's current embedding documentation defines an embedding as a floating-point vector whose distance represents relatedness, supports configurable dimensions for current embedding models, and presents search as a ranking use case. That supports recording model and dimensions; it does not make a similarity value a calibrated probability. pgvector likewise distinguishes exact search from approximate indexes that trade recall for speed, so an index migration needs its own recall evidence rather than inheriting the exact-search result.

### Four worked examples

#### Example 1 — lexical demo success is narrow evidence

Documents include `D1: Password resets require a verified account email.` Query: `password reset`; `k=1`. The source-style lexical vector overlaps on both terms, so `D1` ranks first. The valid conclusion is: **the deterministic demo pipeline and ranking rule work for this fixture**. It does not establish live-model quality, synonym handling, or production recall.

#### Example 2 — no overlap exposes the mode boundary

Query: `forgot credentials`. A human may relate it to password recovery, but the lexical fixture intentionally encodes no synonym knowledge. With a positive-score threshold, the demo returns no hit. Do not patch the expected result to imitate a semantic model. Record `vectorKind=LEXICAL_DEMO`, then evaluate live embeddings on a labelled pair such as `(forgot credentials, D1, relevant)` before claiming semantic retrieval.

#### Example 3 — equal scores need a total order

`A: reset password` and `B: reset password` receive equal vectors and equal cosine scores. Ranking by score alone leaves output dependent on input or map order. The contract sorts by score descending and then document ID ascending, producing `[A, B]` on every run. Oracle's Java 17 `Comparator` contract requires a transitive ordering; `thenComparing(Hit::id)` supplies the deterministic tie-break.

#### Example 4 — same dimension does not permit model reuse

Stored vector: document `D9@r7`, spec `(provider, embed-a, 3, cosine, 2026-01)`. New index: `(provider, embed-b, 3, cosine, 2026-12)`. Both arrays contain three finite numbers, but their model/revision identities differ. The new index rejects the stored vector and schedules a rebuild; it does not compare it with new query vectors.

```mermaid
stateDiagram-v2
  [*] --> Building
  Building --> Ready: all vectors admitted
  Ready --> Ready: exact-spec query
  Ready --> Rebuild: text or spec changes
  Rebuild --> Ready: new generation published
  Ready --> Rejected: mixed-space vector
```

### Cold-cache, warm-cache, and migration trace

For the three source documents, the first query requires one query embedding plus three document embeddings. The next query still embeds the query but reuses exactly three admitted document vectors.

| Step | Input identity | Cache decision | Embedding calls this step | Safe observation |
|---:|---|---|---:|---|
| 1 | query `password reset`, spec `demo-v1` | query is never in document cache | 1 | query vector admitted |
| 2 | `D1@r1`, `demo-v1` | miss | 1 | vector stored under full key |
| 3 | `D2@r1`, `demo-v1` | miss | 1 | vector stored under full key |
| 4 | `D3@r1`, `demo-v1` | miss | 1 | cold search used four calls total |
| 5 | query `deployment`, spec `demo-v1` | document keys hit | 1 | warm search used one new call |
| 6 | active spec changes to `model-v2` | all old keys incompatible | 0 until rebuild starts | no mixed-space score is emitted |

```mermaid
sequenceDiagram
  participant API
  participant Index
  participant Embedder
  API->>Index: search(query, active spec)
  Index->>Embedder: embed query
  loop each document
    Index->>Index: key(id, text revision, spec)
    alt cache miss
      Index->>Embedder: embed document
      Index->>Index: validate then cache
    else exact hit
      Index->>Index: reuse admitted vector
    end
  end
  Index-->>API: deterministic ranked hits + vector kind
```

### Executable semantic-search contract

[`SemanticSearchBoundaryContracts.java`](SemanticSearchBoundaryContracts.java) is a dependency-free Java 17 contract for the boundary above. It includes:

- immutable `EmbeddingSpec`, document revision and stored-vector identities;
- dimension and finite-number admission plus defensive array copies;
- a full cache key and stale-spec seed rejection;
- exact cosine scoring with explicit zero-vector behavior;
- score-descending/document-ID ordering;
- four named examples and 10,000 seeded vector-pair comparisons against an independent two-pass numerical oracle.

Run it from the repository root:

```bash
java study-guides/ai/projects/SemanticSearchBoundaryContracts.java
```

The key is intentionally more specific than the source lab's in-memory `Map<documentId, vector>`:

```java
record CacheKey(String documentId,
                String documentRevision,
                EmbeddingSpec spec) { }
```

A durable system should publish a complete new vector generation before switching readers, retain the old generation for rollback, and keep authorization filters outside the embedding as explicit query constraints. If approximate search is introduced, compare it with the exact baseline on the same labelled query set and report recall/latency by slice.

### Evidence boundary

The executable proves deterministic identity, admission, caching, cosine, ordering, and selected migration rules. It does **not**:

- call an embedding provider or prove that one model understands synonyms;
- establish that cosine similarity is calibrated relevance or confidence;
- evaluate recall, precision, nDCG, fairness, multilingual behavior, drift, latency, cost, or authorization;
- test an approximate index, database durability, concurrent rebuild, or atomic generation cutover;
- compile or run the archived Spring Boot application.

Those claims require a versioned query/relevance dataset, live provider fixtures, exact-versus-approximate comparison, failure and concurrency tests, and a controlled migration rehearsal. This section keeps the source's compact teaching pipeline while making the identity boundary executable.

## 4. Bounded chat memory: commit complete scoped turns

The source lab makes three sound teaching choices: application memory is Java resending prior messages, trimming removes complete user/assistant pairs, and a failed provider call does not append a partial turn. It also names its deliberate limits. The in-memory store has no persistence or TTL, the supplied session ID is not authorization, and one `synchronized` method holds a global monitor while the responder runs—so even unrelated conversations are serialized.

This section keeps the compact learning model but moves the provider call outside the state lock. It does not reproduce the durable history, token-budget selection, summary lineage, or deletion design already owned by [AI Platform Engineering Chapter 17](../platform/guide.md#17-conversation-state-and-durable-history-keep-storage-order-context-and-deletion-separate). Its narrower job is executable: prove that a small adapter forms complete, scoped turns under failure, replay, trimming, and concurrent requests.

### Requirements and project boundary

| Requirement | Minimal contract | Reject or stop when |
|---|---|---|
| server-derived scope | key state by `(verified tenant, authenticated owner, conversation)` | a client-supplied tenant or session slug is treated as authorization proof |
| bounded complete turns | retain at most `K` whole user/assistant pairs | trimming could leave an orphan user or assistant message |
| short reservation | reserve an operation and capture a version while holding the state lock briefly | the provider call or network wait occurs inside that lock |
| explicit overlap policy | allow one in-flight operation per conversation; unrelated keys may progress independently | two requests could silently fork from the same committed version |
| success-only commit | append the user and assistant together after a successful provider response | a timeout, rejection, cancellation, or blank answer mutates committed history |
| semantic idempotency | bind an operation ID to its first request body and replay its completed answer | the same ID arrives with different text |
| explicit request state | send the selected prior turns and current user text to the model | application memory is mistaken for model-weight training or hidden provider memory |
| honest durability boundary | label this store volatile and bounded | it is presented as an audit log, cross-instance history, crash recovery, or deletion proof |

The candidate model context is not necessarily the durable record. Here it is the last `K - 1` committed turns plus the new user message, leaving room for the pending answer to produce a `K`-turn window. Production context selection also needs token accounting, system/developer instructions, safety rules, tool results, and model-specific limits; those belong to the platform chapter rather than this lab.

```mermaid
flowchart TD
  A[Authenticated request] --> B[Derive scoped key]
  B --> C[Reserve operation]
  C --> D[Call provider outside lock]
  D -->|success| E[Commit complete pair]
  D -->|failure| F[Abort reservation]
  E --> G[Bounded history]
  F --> G
```

### Four worked examples

#### Example 1 — memory is explicit prior messages

Maya's first request is `My name is Maya`. With no committed history, the candidate context is only `[user: My name is Maya]`. After the answer `Hello Maya` commits, her second request `What name did I tell you?` receives exactly:

1. `user: My name is Maya`
2. `assistant: Hello Maya`
3. `user: What name did I tell you?`

Nothing was added to model weights. The adapter selected and resent one complete prior turn. If that earlier turn is later evicted, not loaded, or outside the authenticated scope, the model must not be expected to remember it.

#### Example 2 — a public conversation slug is not an owner

Alice and Bob both send `conversation=demo` in tenant `acme`. Authentication establishes subjects `alice` and `bob`; verified membership establishes tenant `acme`. The server derives keys `(acme, alice, demo)` and `(acme, bob, demo)`, so their histories cannot collide. Alice selecting `tenant=other` without verified membership is rejected before state lookup.

```mermaid
flowchart LR
  A[Alice + demo] --> KA[acme / alice / demo]
  B[Bob + demo] --> KB[acme / bob / demo]
  KA --> HA[Alice history]
  KB --> HB[Bob history]
```

The client may choose a conversation selector; it may not choose the authoritative owner. This is the same multi-tenant distinction OWASP draws between a selector used to locate data and server-side authorization used to permit access.

#### Example 3 — failure does not become memory

Suppose one pair is already committed. Operation `op-2` reserves user text `retry safely`, but the provider times out. Abort clears only the reservation; history and version remain unchanged. A retry with the same operation ID and same body may reserve again and, after success, commit one pair. A later exact replay returns the recorded answer without appending another pair. Reusing `op-2` with `different body` is rejected rather than silently returning an answer for a different semantic request.

| Event | Version | Committed pairs | Pending | Outcome |
|---|---:|---:|---|---|
| existing successful turn | 1 | 1 | none | stable history |
| reserve `op-2` | 1 | 1 | `op-2` | provider may run |
| provider timeout, abort | 1 | 1 | none | no memory mutation |
| retry and complete `op-2` | 2 | 2 | none | one complete pair added |
| exact replay `op-2` | 2 | 2 | none | prior answer, no duplicate |
| `op-2` + different body | 2 | 2 | none | reject key misuse |

#### Example 4 — concurrency is scoped and trimming is pairwise

Conversation A reserves `a-1`; conversation B can still reserve and complete `b-1` because no provider call owns a global store lock. A second distinct operation for A is rejected as busy until `a-1` completes or aborts. With `K = 3`, completing A's turns `a1` through `a4` leaves `(a2,A2)`, `(a3,A3)`, `(a4,A4)`: six messages, never an unmatched half-turn.

```mermaid
sequenceDiagram
  participant A as Conversation A
  participant S as Store
  participant B as Conversation B
  A->>S: reserve a-1
  S-->>A: version 0 + context
  B->>S: reserve b-1
  S-->>B: version 0 + context
  B->>S: commit b-1 / B1
  A->>S: commit a-1 / A1
```

The in-memory implementation uses short synchronized state transitions for clarity. A per-key lock or concurrent map can reduce contention in one process, but neither establishes distributed correctness. Multiple instances need a shared store with compare-and-set/version fencing or another explicit ownership protocol.

### Reserve, call, and commit trace

The essential boundary is visible in the call order. `begin` copies immutable candidate context and returns; only then does the network call occur. `complete` rechecks reservation ownership and expected version before publishing a complete pair. Every terminal failure path calls `fail`.

```java
Start start = store.begin(key, operationId, userText);
if (start.replayed()) return start.replayAnswer();

Reservation reservation = start.reservation();
try {
    String answer = provider.respond(reservation.candidateContext()); // no state lock held
    return store.complete(reservation, answer);                       // short commit
} catch (RuntimeException failure) {
    store.fail(reservation);                                         // no partial turn
    throw failure;
}
```

Cancellation and process death require more than `catch`: a durable implementation needs a reservation lease or reconciliation job so an abandoned in-flight marker cannot block the conversation forever. The teaching store intentionally does not claim that capability.

```mermaid
stateDiagram-v2
  [*] --> Idle
  Idle --> Reserved: begin
  Reserved --> Committed: complete pair
  Reserved --> Idle: fail
  Committed --> Committed: exact replay
  Committed --> Reserved: next operation
```

For a bounded window of `K` turns, `begin` and `complete` each copy at most `K` turns: time and transient space are `O(K)`. Lookup is average `O(1)` in the teaching map. Stored memory is `O(S × (K + R))` for `S` sessions and a bounded replay ledger `R`; these are implementation bounds, not token-budget or durable-retention guarantees.

### Executable chat-memory contract

[`ChatMemoryBoundaryContracts.java`](ChatMemoryBoundaryContracts.java) is a dependency-free Java 17 contract containing:

- server-derived tenant/owner/conversation scope and membership denial;
- immutable messages, turns, histories, and candidate contexts;
- whole-pair trimming with a configurable session/turn bound;
- reserve/complete/fail transitions with version and reservation checks;
- one in-flight turn per conversation while distinct conversations progress;
- operation replay bound to the original request body;
- four named examples and 10,000 seeded failure, pair-trimming, replay, and independent-oracle traces.

Run it from the repository root in a Java 17+ environment:

```bash
java study-guides/ai/projects/ChatMemoryBoundaryContracts.java
```

The source lab's tests establish basic session isolation, bounded pairs, failure non-mutation, and capacity reuse after deletion. This contract adds the scoped identity, replay-body binding, short critical section, explicit same-conversation overlap, and seeded transition oracle that its compact demo deliberately omits.

### Evidence and migration boundary

This contract can demonstrate deterministic state transitions; it cannot compile or exercise the archived Spring application in an environment without its Gradle/runtime dependencies, and it does **not** prove:

- live OpenAI request behavior, model quality, provider retention, or token-limit handling;
- database durability, TTL expiry, crash recovery, multi-instance concurrency, or lease reconciliation;
- real authentication, membership lookup, authorization-policy correctness, rate limiting, or deletion propagation;
- Spring AI framework integration, browser accessibility, or rendered Mermaid appearance.

The source uses explicit `messages` with Chat Completions, which remains useful for showing exactly what history is resent. OpenAI's current documentation recommends Responses for new projects and offers provider-managed conversation state as a separate design option; migrating must not erase the application's scope, authorization, deletion, and evidence duties. Current Spring AI documentation similarly distinguishes memory from full history and now directs new work from the deprecated `ChatMemory` abstraction toward Session Memory. Treat either migration as a behavior change with its own tests, not as a reason to duplicate the platform-wide conversation-state chapter here.

## 5. Tool calling: admit a proposal before any capability executes

The source lab is deliberately narrow: a model may propose one `calculate` call, Java validates exactly three arguments, `Calculator` performs only addition or multiplication with bounded `BigDecimal` values, and the second model request receives no tools. Its strict JSON Schema improves argument shape; `parallel_tool_calls: false` limits the reply to zero or one call. The tests correctly reject an unknown tool and an extra argument before the second model request.

The production lesson is stronger than “use strict schemas.” A tool call is an **untrusted proposal**. The application—not the model, prompt, schema, or transcript—must derive the available tool set from the authenticated request, authorize the current principal at execution time, validate exact arguments, enforce a call/deadline budget, and require action-bound approval and idempotency for mutations. Only then may a small adapter invoke a capability.

### Requirements and gate order

| Gate | Server-owned evidence | Reject or stop when |
|---|---|---|
| execution budget | remaining calls, deadline and cancellation state for this turn | the next attempt would exceed any bound |
| call identity | nonblank provider call ID tied to the current response | a result could not be correlated safely |
| tool allowlist | tools selected by server policy for this principal and turn | the model names an unknown or unavailable tool |
| authorization | current tenant, subject, resource and capability decision | the caller lacks permission now, even if an earlier message claimed approval |
| exact argument shape | required names, no extra names, expected primitive/container types | parsing is ambiguous or fields are missing/extra |
| semantic validation | units, ranges, precision, resource ownership and cross-field invariants | schema-valid values violate application rules |
| mutation controls | action-bound approval, expiry, idempotency key and request digest | approval is stale/mismatched or a key is reused for different semantics |
| bounded adapter | parameterized API call with timeout and least privilege | arbitrary code, shell, URL or query text would be executed |
| result boundary | typed status, safe output and audit event | raw provider bodies, credentials or sensitive backend errors would escape |

Evaluate gates before the side effect and in a stable order. A strict schema can make `{"account":"acct-0042","limit":"250.00"}` well formed; it cannot establish that the caller owns that account, may change the limit, intended this exact value, or has not already caused the mutation.

```mermaid
flowchart TD
  A[Model proposes call] --> B[Budget and call ID]
  B --> C[Allowlist and authorization]
  C --> D[Shape and semantic validation]
  D --> E{Mutating?}
  E -->|no| F[Bounded adapter]
  E -->|yes| G[Approval and idempotency]
  G --> F
  F --> H[Typed result and audit]
```

OpenAI's current function-calling documentation recommends strict mode, explains that a response may contain zero, one, or many calls, and makes the application responsible for checking task limits before executing each function. Spring AI likewise states that the application owns execution: the model requests a call but never receives direct access to the underlying API. Current Spring AI also exposes explicit maximum-call controls and confirmation for risky tools; those framework features still require application authorization and argument policy.

### Four worked examples

#### Example 1 — an unknown tool stops before dispatch

The authenticated turn exposes only `calculate`, but the model returns `run_shell`. Reject at the allowlist gate. Do not attempt to deserialize shell arguments, do not send a synthetic success result, and do not continue a tool loop that assumes the call ran. Record only safe metadata such as turn ID, proposed tool name, policy revision and `TOOL_NOT_ALLOWED`.

This is the source lab's most important test generalized into a rule: dispatch must be a lookup in a server-constructed map of small adapters, never reflection over arbitrary class or method names. Tool descriptions influence model selection; they are not authority.

#### Example 2 — exact decimals pass; extra or ambiguous values fail

For `calculate(operation=add,a=0.1,b=0.2)`, parse the original decimal strings with `BigDecimal(String)` and return `0.3`. Reject an added `debug=true` field even if the provider said the schema was strict. Also reject exponent notation if the application contract permits only plain decimals, more than six fractional digits, precision over 18, magnitude over `1,000,000,000`, or an operation outside `add|multiply`.

| Proposal | Admission | Reason |
|---|---|---|
| `add, 0.1, 0.2` | execute | exact shape and bounded decimal values |
| `add, 1, 2, debug=true` | reject | unexpected field |
| `divide, 1, 2` | reject | operation not allow-listed |
| `add, 1000000001, 2` | reject | magnitude bound exceeded |

The deterministic `toolResult` is the application's evidence of the calculation. A later model explanation may still misstate it, so clients that need the numeric answer should consume the typed result rather than scrape prose.

#### Example 3 — a mutation needs fresh, action-bound approval

Suppose a later lab adds `set_limit(account, limit)`. The model proposes `acct-0042, 250.00`; it does not authorize the change. The server first verifies `billing:write` for that account, canonicalizes the validated request, and computes a digest. Human approval must bind the call ID and digest, expire promptly, and be checked immediately before execution.

Approval for `250.00` must not permit `300.00`, another account, or another call. A transcript sentence such as “approved” is untrusted conversation content. OWASP's current prompt-injection guidance explicitly recommends execution-time permission checks, tool-specific validation and action-specific approval outside the model.

```mermaid
sequenceDiagram
  participant M as Model
  participant P as Policy boundary
  participant H as Human
  participant T as Tool adapter
  M->>P: set_limit proposal
  P->>P: authorize and validate
  P-->>H: exact action + digest
  H-->>P: approve call + digest
  P->>P: recheck expiry and identity
  P->>T: execute once
  T-->>P: typed result
```

#### Example 4 — idempotency and budgets bound repeated execution

The first approved `set_limit` with key `idem-7` executes and stores `(key, request digest, result)`. An exact replay returns the stored result without another mutation. Reusing `idem-7` for `300.00` is a conflict, not a new request. Authorization and validated semantics are still checked before replay so a stale key is not an access bypass.

For the source calculator, set a one-execution budget and disable tools on the final explanation request. If the first response contains more than one call, the call ID is missing, or a second call appears after the budget is consumed, stop. A retry policy belongs outside the model loop and needs its own deadline and attempt ledger; silent autonomous retries can multiply side effects.

```mermaid
stateDiagram-v2
  [*] --> Proposed
  Proposed --> Rejected: any gate fails
  Proposed --> Approved: all gates pass
  Approved --> Executed: adapter succeeds
  Executed --> Replayed: same key + digest
  Executed --> Conflict: same key + different digest
  Rejected --> [*]
  Replayed --> [*]
  Conflict --> [*]
```

### Proposal, admission, execution, and result trace

Keep the audit trace separate from model-visible prose and redact sensitive values. A useful record names the first failed gate without persisting credentials or raw provider bodies.

```text
turn=turn-184  provider_call=call-7  principal=tenant/acme/user/42
policy=tools@19  tool=set_limit  request_sha256=…  idempotency=idem-7
budget_before=1  authorization=ALLOW  validation=PASS
approval=human/87  approval_expires=2026-12-18T15:04:00Z
terminal=EXECUTED  backend_status=OK  budget_after=0
```

The model receives only the minimum typed result needed to continue, for example `{"status":"updated","limit":"250"}`. Do not return stack traces, internal URLs, SQL, authorization rationale, secrets, or a backend response body. Treat tool output as untrusted input on the next model turn: it may contain retrieved prompt injection or hostile markup even when the adapter executed correctly.

For `N` proposed calls and at most `A` argument fields per call, admission is `O(N × A)` plus authorization/backend costs. Configure a small `N`; do not advertise an unbounded loop. The source's `N = 1` is an excellent learning default.

### Executable tool boundary

[`ToolCallingBoundaryContracts.java`](ToolCallingBoundaryContracts.java) is a dependency-free Java 17 contract containing:

- a server-owned tool registry and per-turn allowlist;
- execution-time capability checks before argument parsing or dispatch;
- exact argument-name, operation, decimal syntax, precision and range validation;
- exact `BigDecimal` arithmetic for the source calculator;
- action-digest approval plus expiry for a teaching mutation;
- idempotent replay and conflicting-key rejection;
- a per-turn execution budget;
- four named examples and 10,000 seeded first-failed-gate comparisons against a separate oracle.

Run it from the repository root in a Java 17+ environment:

```bash
java study-guides/ai/projects/ToolCallingBoundaryContracts.java
```

The mutating `set_limit` adapter is a documentation-only extension used to make approval and idempotency executable; it is not copied from or claimed to exist in the calculator project. The actual source implementation and its tests remain in their project repository.

### Evidence boundary

The contract proves deterministic gate order, exact-decimal handling, approval binding, replay/conflict behavior and execution budgeting for an in-process teaching adapter. It does **not** prove:

- that a model selects the correct tool or extracts the intended operands;
- live OpenAI or Spring AI request/response compatibility;
- real authentication, account ownership, policy-engine correctness or approval UX;
- transactional idempotency across crashes, multiple instances or a real backend;
- prompt-injection resistance, safe rendering of tool output, rate limiting, privacy, latency or cost;
- compilation or integration of the archived Spring Boot/Gradle project.

Those claims need provider fixtures, authorization integration tests, a durable transactional idempotency store, harmless adversarial tool substitutes, failure injection and controlled live evaluations. Finishing this section exhausts the selected five-lab archive; it does not complete the wider AI-project intake or the repository's DSA backlog.

## References and provenance

### Lab 1 references verified on 12 December 2026 ET

- OpenAI, [Evaluation best practices](https://developers.openai.com/api/docs/guides/evaluation-best-practices) — task-specific evals, representative distributions, automation, nondeterminism and human calibration.
- Spring AI, [Evaluation Testing](https://docs.spring.io/spring-ai/reference/api/testing.html) — `Evaluator`, relevancy evaluation and fact-checking evaluation; model-based evaluators remain measurements to calibrate.
- NIST, [Artificial Intelligence Risk Management Framework: Generative Artificial Intelligence Profile](https://www.nist.gov/publications/artificial-intelligence-risk-management-framework-generative-artificial-intelligence) — lifecycle testing, evaluation, verification and validation within risk management.
- Oracle, [Java 17 `MessageDigest`](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/security/MessageDigest.html) — required SHA-256 support and digest semantics used by the executable contract.

Source provenance:

- Library archive `spring-boot-ai-labs.zip`, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; ZIP integrity, traversal, absolute-path and symlink checks passed for 104 entries before extraction.
- Selected member `04-prompt-evaluation/README.md`, 192 lines, SHA-256 `ea63cb1ae889b337232a0e1945154d34ea9b81d13621d87e145a494f0ce9982d`.
- Compared code members `TextChecks.java`, SHA-256 `effe15227f76aef3be53d58b3b4b5c58c725ac089a5f6f207a12050b78717b76`, and `Api.java`, SHA-256 `7d438e2826e6c950cf51a3cc959b9f4e3f78dbe8318ad6e55da64a88135ff9c7`.
- Existing AI foundations, AI platform, and Spring AI/Python guides were compared. Their conceptual evaluation sections remain canonical for platform-wide release metrics; this project-lab section owns the runnable prompt-variant evidence workflow and does not duplicate those guides.

### Lab 2 references verified on 13 December 2026 ET

- OpenAI, [Data controls in the OpenAI platform](https://developers.openai.com/api/docs/guides/your-data) — current training-use defaults, abuse-monitoring retention, application-state differences and endpoint-specific retention-control eligibility.
- NIST SP 800-122, [Guide to Protecting the Confidentiality of Personally Identifiable Information](https://www.nist.gov/publications/guide-protecting-confidentiality-personally-identifiable-information-pii) — context-based identification, protection and incident-response guidance for PII confidentiality.
- NIST SP 800-188, [De-Identifying Government Datasets](https://www.nist.gov/news-events/news/2023/09/de-identifying-government-datasets-techniques-and-governance-nist-publishes) — governance plus limitations of traditional de-identification compared with formal privacy methods.
- OWASP GenAI Security Project, [LLM02:2026 Sensitive Information Disclosure](https://genai.owasp.org/llm2026/llm022026-sensitive-information-disclosure/) and [LLM01:2026 Prompt Injection](https://genai.owasp.org/llm2026/llm012026-prompt-injection/) — disclosure surfaces beyond final text and the absence of a reliable prompt-only injection boundary.
- Oracle, [Java 17 `Pattern`](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/regex/Pattern.html) — compiled regex semantics and thread-safety used by the executable contract.

Lab 2 source provenance:

- Refreshed Library archive `spring-boot-ai-labs.zip`, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; all 104 paths passed traversal/absolute-path screening before selected-member reads.
- Selected member `05-redacted-summarizer/README.md`, lines 1–160, SHA-256 `c4ff27965d56c386835c1e4e7cd295fb84fdb1af2dd5a8a88bf380e09ffa4f67`.
- Compared code members `Redactor.java` (`a8df34d5cf1e082528e57fd51f666bbad7cf281444e52335aa22a7e5a6927b2b`), `Api.java` (`ca8189b1527399527912fca014e87b8444ebb22e34278ff3ad9c777cfb642843`) and `AiGateway.java` (`81fcd135aa2fd491bd82c01ab775b8d1a323dfbc62f95e3667d483ccec66218e`), plus boundary test `RedactionBoundaryTest.java` (`2a8b19044f165b6f2a40a7132157579a56b92b6c7e2d01d7a8a57d8116d17dfc`). The project code remains in its source repository; this guide retains only the distinct teaching contract.
- Existing AI privacy/security sections were compared. They remain canonical for platform-wide authorization, prompt-injection and provider-governance design; this section owns the runnable redacted-summarization boundary and does not create a competing guide.
- Next bounded AI-project source section after fair-domain rotation: `01-semantic-search/README.md`. Chat memory and tool calling also remain unprocessed; the archive, wider intake and placeholder backlog are incomplete.

### Lab 3 references verified on 13 December 2026 ET

- OpenAI, [Vector embeddings](https://developers.openai.com/api/docs/guides/embeddings) and [Create embeddings](https://developers.openai.com/api/reference/resources/embeddings/methods/create) — embeddings as floating-point vectors, search/ranking use, model identity, output dimensions and response metadata.
- pgvector, [official project documentation](https://github.com/pgvector/pgvector) — exact and approximate nearest-neighbor search, cosine distance, finite vector elements, and the recall/speed trade-off of HNSW and IVFFlat.
- Oracle, [Java 17 `Double`](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Double.html) — `isFinite` admission for NaN/infinity rejection.
- Oracle, [Java 17 `Comparator`](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Comparator.html) — total-order and comparator-composition requirements used for deterministic ranking.

Lab 3 source provenance:

- Refreshed Library archive `spring-boot-ai-labs.zip`, 342,166 bytes, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; all 104 paths passed traversal and absolute-path screening.
- Selected member `01-semantic-search/README.md`, lines 1–165, SHA-256 `a08f4723468ae15d295bfcd6605e7e3f4364e46884c3b43978a6820f33a937bf`.
- Compared source members `SearchIndex.java` (`2566669023d354fcc74ff2186a4662bad68adad253419e8a5546548acaeae6ab`), `VectorMath.java` (`1672878cd5e8473e25f670f2efc7aa93383b0c4d898983ef4f02fdac745d7c89`), `DemoVectors.java` (`0df7fea0c40335b0c8c1ae7cc5c47761f80a8d827ce5891f6bdb2ced0514ebc2`), `AiGateway.java` (`81fcd135aa2fd491bd82c01ab775b8d1a323dfbc62f95e3667d483ccec66218e`) and `Api.java` (`b9e48dfe752e8189da1b80b70e565556a0500728ad6ba7252e288d41c69943b6`), plus `VectorMathTest.java` (`c473397a63a8de67a2a9dc400a42ea89a6a790613b637951b1068f75b6c2442f`) and `ApiTest.java` (`2a8bb93d627151330924269463b87f7f7f67d113998b71150adff580ebedd675`). The project code remains in its source repository; this guide retains only the distinct executable teaching boundary.
- Existing AI foundations/platform retrieval chapters remain canonical for production-wide hybrid retrieval, authorization, ranking and evaluation. This project-lab section owns the compact source comparison and migration-safe embedding/cache identity contract; it does not duplicate those guides.
- Next bounded AI-project source section after fair-domain rotation: the confirmed chat-memory project. Tool calling remains after it; the archive, wider intake and placeholder backlog are incomplete.

### Lab 4 references verified on 17 December 2026 ET

- OpenAI, [Conversation state](https://developers.openai.com/api/docs/guides/conversation-state) and [Chat Completions](https://developers.openai.com/api/reference/resources/chat/completions/methods/create) — manual message-history state, provider-managed alternatives, and the current recommendation to use Responses for new projects.
- Spring AI, [Chat Memory](https://docs.spring.io/spring-ai/reference/api/chat-memory.html) — memory versus full history, explicit conversation IDs, whole-message-window eviction, server-derived per-user identity, and the current deprecation notice in favor of Session Memory.
- Oracle, [Java 21 concurrent collections](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) — concurrent collection and synchronization building blocks; using them does not by itself provide compound or distributed transaction correctness.
- OWASP, [Multi-Tenant Security Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Multi_Tenant_Security_Cheat_Sheet.html) — tenant context must come from verified authentication/authorization context rather than trusted client selectors.

Lab 4 source provenance:

- Refreshed Library archive `spring-boot-ai-labs.zip`, 342,166 bytes, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; all 104 paths passed traversal and absolute-path screening.
- Selected member `02-chat-memory/README.md`, lines 1–159, SHA-256 `959f8e7ede9b4c2c27730c0e6a0c8fea372d1fb1f9934e9d963bba5651828e22`.
- Compared source members `SessionStore.java` (`24bed5361555e0cf84194d49e0e8e123f51da91183104d7d048bbcced39342d5`), `Api.java` (`6ee96e50c665c09d68e46f1c4e2f4851bd72e5708ca58c1d36ef5f600085c322`) and `AiGateway.java` (`81fcd135aa2fd491bd82c01ab775b8d1a323dfbc62f95e3667d483ccec66218e`), plus `SessionStoreTest.java` (`943c192bc865871a9ef36992a9fa795733719f37db2dea5f990f6180f11ccdb4`) and `ApiTest.java` (`d0208bb07eebf983f1d58892f3b222c446cc177f93edf65996d5b07b386d4bf5`). Project source remains in its source repository; this guide retains only a distinct documentation contract.
- Existing AI Platform Chapter 17 was compared and remains canonical for durable history, token-budget context selection, summary lineage, optimistic finalization, deletion, and derived-store cleanup. This section owns only the compact lab's executable scoped-turn boundary and does not copy the older or broader design.
- Next bounded AI-project source section after fair-domain rotation: `03-tool-calling/README.md`, lines 1–162, SHA-256 `ee80ff44585896945c3f18c0da3c7e37436128e7fd1a2dae0f86f78a170ece1f`. That final lab, wider intake, and the live placeholder backlog remain incomplete.

### Lab 5 references verified on 18 December 2026 ET

- OpenAI, [Function calling](https://developers.openai.com/api/docs/guides/function-calling) — strict schemas, zero/one/multiple calls, tool choice, parallel-call control and the application's duty to check task limits before execution.
- Spring AI, [Tool Calling](https://docs.spring.io/spring-ai/reference/api/tools.html), [The Tool Calling Loop](https://docs.spring.io/spring-ai/reference/tools/loop.html) and [Tool Call Confirmation](https://docs.spring.io/spring-ai/reference/api/tools/tool-call-confirmation.html) — application-owned execution, explicit loop/call limits, custom approval/budget control and stateless action confirmation.
- OWASP, [LLM Prompt Injection Prevention Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/LLM_Prompt_Injection_Prevention_Cheat_Sheet.html) — execution-time permission checks, tool-specific validation, least privilege, action-specific approval and untrusted tool output.
- Oracle, [Java 21 `BigDecimal`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html) — immutable arbitrary-precision decimal semantics and predictable string construction used by the executable contract.

Lab 5 source provenance:

- Refreshed Library archive `spring-boot-ai-labs.zip`, 342,166 bytes, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; all 104 paths passed traversal and absolute-path screening.
- Selected member `03-tool-calling/README.md`, lines 1–162, SHA-256 `ee80ff44585896945c3f18c0da3c7e37436128e7fd1a2dae0f86f78a170ece1f`.
- Compared source members `AiGateway.java` (`81fcd135aa2fd491bd82c01ab775b8d1a323dfbc62f95e3667d483ccec66218e`), `Api.java` (`3227ac4eab063fb5131a8d8a31f23a890cde3451cab9bdef24394fc460c405af`) and `Calculator.java` (`e27c89056d990498a3fff1ebbd722d5bedc87434723596adee64c473a36f2b96`), plus `ToolValidationTest.java` (`dd8c6585e000e7f52d823bb7d9119d70a4ea9763616dcf24baceefae883c2fd0`), `CalculatorTest.java` (`1364152fa6e8d8a6a616b0f2d2ddc834a7173f6a2875528b8bca1067243ed8c4`) and `ApiTest.java` (`6667a0e8d0c4ac52ac3a0d35aaa4f1412bb10acb27a2867c7233e077315a5123`). Project source remains in its source repository; this guide retains only a distinct documentation contract.
- Existing AI Platform security, authorization and idempotency chapters remain canonical for platform-wide design. This lab owns only the compact calculator comparison and executable proposal-admission boundary. The selected five-lab archive is exhausted; wider project intake and the live placeholder backlog remain incomplete.

