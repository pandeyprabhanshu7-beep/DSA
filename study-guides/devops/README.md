# DevOps and Backend Delivery Study Guides

Canonical study material is promoted by conceptual topic. Historical standalone readers and bundles are source candidates, not competing publication versions.

## Guides

| Topic | Markdown | Searchable HTML | Status |
|---|---|---|---|
| CI/CD, Kubernetes and cloud delivery | [guide.md](cicd/guide.md) | [guide.html](cicd/guide.html) | Promoted; includes executable agent-isolation admission; ongoing deep enrichment |

Executable companions: [probe-rollout diagnosis](cicd/ProbeRolloutDiagnosisContracts.java) and [agent-isolation admission](cicd/AgentIsolationAdmissionContracts.java).

## Build

Run `python3 study-guides/devops/build_guides.py` from the repository root. The builder requires Pandoc, creates static mobile-friendly HTML, includes a section search index, and embeds the exact source Markdown as a Base64 validation payload.

See [STATUS.md](STATUS.md) for provenance, validation, and the exact continuation.
