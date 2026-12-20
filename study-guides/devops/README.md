# DevOps and Backend Delivery Study Guides

Canonical study material is promoted by conceptual topic. Historical standalone readers and bundles are source candidates, not competing publication versions.

## Guides

| Topic | Markdown | Searchable HTML | Status |
|---|---|---|---|
| CI/CD, Kubernetes and cloud delivery | [guide.md](cicd/guide.md) | [guide.html](cicd/guide.html) | Promoted; includes executable agent-isolation, cloud federation and build-to-GitOps promotion admission; ongoing deep enrichment |

Executable companions: [probe-rollout diagnosis](cicd/ProbeRolloutDiagnosisContracts.java), [agent-isolation admission](cicd/AgentIsolationAdmissionContracts.java), [GitHub OIDC trust admission](cicd/GitHubOidcTrustContracts.java), [Azure Pipelines federation admission](cicd/AzurePipelineFederationContracts.java), [GitLab OIDC admission](cicd/GitLabOidcAdmissionContracts.java), [build-to-GitOps promotion admission](cicd/GitOpsPromotionAdmissionContracts.java), [first-failed-boundary troubleshooting](cicd/TroubleshootingBoundaryContracts.java), and [agent-connection admission and unknown-outcome reconciliation](cicd/AgentConnectionContracts.java).

## Build

Run `python3 study-guides/devops/build_guides.py` from the repository root. The builder requires Pandoc, creates static mobile-friendly HTML, includes a section search index, and embeds the exact source Markdown as a Base64 validation payload.

See [STATUS.md](STATUS.md) for provenance, validation, and the exact continuation.

