# Evidence-Gated Technical Project Workflow

- [Canonical Markdown](guide.md)
- [Searchable responsive HTML](guide.html)
- [Executable Java contract](java/WorkflowGateContracts.java)
- [Validation and continuation](STATUS.md)

The guide promotes only `MASTER_PROMPT.md` lines 11–21: the reusable project workflow. It turns the source checklist into a fail-closed, evidence-carrying delivery loop without duplicating the repository's AI, backend, DevOps, or project-specific guides.

Build the HTML from the repository root:

```bash
python3 study-guides/study-workflows/build_guide.py
```

Run the dependency-free contract with a Java 17+ source-file launcher:

```bash
java study-guides/study-workflows/java/WorkflowGateContracts.java
```
