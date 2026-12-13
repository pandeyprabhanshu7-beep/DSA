# AI Project Labs — Evidence-First Evaluation

> **Incremental status:** Lab 1 promotes and deepens the confirmed `04-prompt-evaluation` project from `spring-boot-ai-labs.zip`. The archive contains five labs; semantic search, chat memory, tool calling, and redacted summarization remain unprocessed. This guide is the canonical learning layer for the project evidence, not a copy of the source repository.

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

## References and provenance

Primary references verified on 12 December 2026 ET:

- OpenAI, [Evaluation best practices](https://developers.openai.com/api/docs/guides/evaluation-best-practices) — task-specific evals, representative distributions, automation, nondeterminism and human calibration.
- Spring AI, [Evaluation Testing](https://docs.spring.io/spring-ai/reference/api/testing.html) — `Evaluator`, relevancy evaluation and fact-checking evaluation; model-based evaluators remain measurements to calibrate.
- NIST, [Artificial Intelligence Risk Management Framework: Generative Artificial Intelligence Profile](https://www.nist.gov/publications/artificial-intelligence-risk-management-framework-generative-artificial-intelligence) — lifecycle testing, evaluation, verification and validation within risk management.
- Oracle, [Java 17 `MessageDigest`](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/security/MessageDigest.html) — required SHA-256 support and digest semantics used by the executable contract.

Source provenance:

- Library archive `spring-boot-ai-labs.zip`, SHA-256 `beec87f7e441ecabc321b750164e21d4c2ec4e59763cfee2c8b4f523c78b7b09`; ZIP integrity, traversal, absolute-path and symlink checks passed for 104 entries before extraction.
- Selected member `04-prompt-evaluation/README.md`, 192 lines, SHA-256 `ea63cb1ae889b337232a0e1945154d34ea9b81d13621d87e145a494f0ce9982d`.
- Compared code members `TextChecks.java`, SHA-256 `effe15227f76aef3be53d58b3b4b5c58c725ac089a5f6f207a12050b78717b76`, and `Api.java`, SHA-256 `7d438e2826e6c950cf51a3cc959b9f4e3f78dbe8318ad6e55da64a88135ff9c7`.
- Existing AI foundations, AI platform, and Spring AI/Python guides were compared. Their conceptual evaluation sections remain canonical for platform-wide release metrics; this project-lab section owns the runnable prompt-variant evidence workflow and does not duplicate those guides.
- Next bounded source section: `05-redacted-summarizer/README.md` from the same confirmed archive, unless fair-domain rotation selects another accessible unpromoted source first. The archive, wider intake and placeholder backlog remain incomplete.
