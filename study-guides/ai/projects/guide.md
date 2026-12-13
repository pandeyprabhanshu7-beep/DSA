# AI Project Labs — Evidence and Data Boundaries

> **Incremental status:** Labs 1–3 promote and deepen the confirmed prompt-evaluation, redacted-summarizer, and semantic-search projects from `spring-boot-ai-labs.zip`. The archive contains five labs; chat memory and tool calling remain unprocessed. This guide is the canonical learning layer for project evidence and boundary contracts, not a copy of the source repository.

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
