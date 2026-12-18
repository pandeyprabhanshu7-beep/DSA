# DevOps Enrichment Status

Last updated: 2026-12-17.

## CI/CD, Kubernetes and cloud delivery

State: **PROMOTED; deep enrichment remains in progress**.

Canonical pair:

- [Markdown](cicd/guide.md)
- [mobile-friendly searchable HTML](cicd/guide.html)
- [probe-rollout diagnostic contract](cicd/ProbeRolloutDiagnosisContracts.java)
- [agent-isolation admission contract](cicd/AgentIsolationAdmissionContracts.java)
- [GitHub OIDC trust contract](cicd/GitHubOidcTrustContracts.java)

Source comparison:

- Selected `cicd_aws_azure_teamcity_jenkins_guide.md` from `ai_cicd_spring_python_guides_complete.zip`; bundle SHA-256 `c52c8295ae7ff7d08013e30a8d7097480719db78104a91b79e367a382465dd31`, source SHA-256 `10deac7075831e2c2fbd88757ead4e284c7ff0fcd4ab3e9693553502be91919e` (1,427 lines before repository additions).
- Compared standalone `cicd_aws_azure_teamcity_jenkins_guide.html`, SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`; it is byte-identical to the generated HTML inside the bundle.
- Refreshed that standalone HTML on 2026-12-17; its 194,744 bytes and SHA-256 remained unchanged. Source chapters 24–25 at direct HTML lines 1001–1107 (section SHA-256 `dc29a838484d9b0a27fedd51471172fd66c663559cfa49ad6d3be4d6a8e8a050`) were compared before adding the repository-authored Section 25.5 rather than copying or duplicating the older source.
- Refreshed it again unchanged before selecting only Section 27.1 GitHub Actions at direct HTML lines 1312–1329 (section SHA-256 `7ece2db02350630019330ff409a4f59a1e4b1506c005ab1d8451b4d2a265d389`). The source's identity-setup baseline was retained; immutable-subject migration, exact admission gates, worked decisions, traces and the executable contract are repository-authored enrichment.
- The archive passed ZIP integrity and traversal checks. Nine CI/CD topic figures were retained; application source code stays in its dedicated repositories rather than being copied here.

Completed deep sections:

1. **Claim-bound release authorization** — four allow/deny decisions, OIDC-to-STS packet trace, exact-claim invariant, Java 17 policy model, proof, boundaries and 10,000 seeded mutations.
2. **Rollback and concurrent releases** — four race outcomes, compare-and-set trace, immutable release record, Java 17 concurrency model, proof, output-cost derivation and 10,000 stale-writer checks.
3. **Probe-driven rollout failure diagnosis** — first-failed-gate method, four incident examples, two traces, bounded evidence capture and a Java classifier with six named and 20,000 seeded cases.
4. **TeamCity/Jenkins agent isolation** — eight admission/lifecycle gates, four decisions, a first-failed-gate trace, two diagrams and a Java contract with four named and 20,000 seeded cases.
5. **GitHub Actions OIDC trust admission** — ten ordered gates, four decisions, claim/account traces, two diagrams, current immutable-subject handling and a Java contract with four named and 20,000 seeded first-failed-gate cases.

Validation recorded for this promotion:

- Both resolved Library sources were read; the ZIP was safely inspected and hashed before extraction.
- All nine retained figures passed PNG signature/dimension checks and were visually inspected as a contact sheet.
- The fresh live literal DSA Java-marker audit is 115: 0 graph, 18 stack/queue, 27 linked list, 43 trees/BST and 27 hashing. This bounded DevOps section added none. The broader intake and placeholder backlog remain incomplete.
- `GitHubOidcTrustContracts` passed four named decisions and 20,000 seeded first-failed-gate trials; agent-isolation and probe-rollout contracts remained green. Two Pandoc 3.1.11.1 builds were identical. Reader validation recovered the exact 143,666-byte Markdown at SHA-256 `12cd0608447e9f5822d7ef3e7bbc1be6db8e7d8a39d9b77e0714d09f04db99ef`; all 645 HTML IDs were unique, 30 searchable top-level sections parsed, 118 fence markers were balanced, all 12 local assets and 497 fragment links resolved, and 18 Mermaid sources remained. Both executable script blocks parsed as JavaScript. Deterministic HTML is 608,697 bytes at SHA-256 `135d48846221ef0fa420761a6f582abd62b3380b9c121c767d7d91a2f7ea3d58`.
- OpenJDK 21 source-file launch was available; standalone `javac`, live AWS/Azure/Kubernetes/TeamCity/Jenkins execution, browser/assistive-technology checks and rendered-Mermaid QA were unavailable.

Next action:

1. Re-evaluate fair-domain rotation before another DevOps pass; GitHub Actions OIDC trust admission is complete for this bounded section.
2. When DevOps rotates back, compare only source Section 27.2 Azure Pipelines at direct lines 1330–1345 (section SHA-256 `273fdaa55559186cdc4e240d444e5c8e412ce309dc32736c76f20f21f44db897`) against the canonical guide before selection.
3. Keep the bundle's AI-platform and Spring/Python guides as distinct canonical topics, not duplicate CI/CD editions.

