# CI/CD and Kubernetes: AWS, Azure, TeamCity, Jenkins and Delivery Protocols

**Standalone guide · For experienced Java engineers building reliable AI applications**  
Research checked: 16–17 September 2026. Expanded standalone edition. Examples are teaching workloads with explicit production extensions. Capacity numbers are assumptions to calculate with, not vendor benchmarks.

> **Provenance.** The canonical source is `cicd_aws_azure_teamcity_jenkins_guide.md` from Library bundle `ai_cicd_spring_python_guides_complete.zip` (bundle SHA-256 `c52c8295ae7ff7d08013e30a8d7097480719db78104a91b79e367a382465dd31`; source SHA-256 `10deac7075831e2c2fbd88757ead4e284c7ff0fcd4ab3e9693553502be91919e`; retrieved 2026-10-08). Its generated HTML is byte-identical to the separately stored `cicd_aws_azure_teamcity_jenkins_guide.html` (SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`). Nine original topic figures are retained under `images/`. Blocks labelled **Teaching addition** are repository-authored enrichment.

## 1. The system we will build and operate

Our running example is **Atlas**, an internal knowledge assistant. An employee asks, “How do I roll back a failed payment-service release?” Atlas authenticates the employee, retrieves approved runbook passages, optionally reads a deployment status through MCP, and returns an answer with references. Java or Python can implement the API. Parsing and embedding documents run as asynchronous workers. PostgreSQL stores source metadata and, in the production design, vectors. A model service generates the answer.

Start with measurable requirements: 30 requests/second at peak; 1,000 concurrently connected users; a 10-second answer deadline; no retrieval across tenant boundaries; published documents searchable within five minutes; deployments must preserve in-flight requests when possible. These requirements imply different controls. A replica count helps availability; it does not enforce tenant isolation. A retry helps transient errors; it does not create additional model quota.

![Atlas platform and deployment boundaries](images/platform.png)

```mermaid
flowchart TD
    U[Employee] --> G[Authenticated gateway]
    G --> A[Atlas API]
    A --> R[Retrieval service]
    A --> M[Model endpoint]
    R --> D[Document and vector store]
    W[Ingestion workers] --> D
    Q[Document events] --> W
    A --> T[Scoped MCP tools]
```

Keep a **control plane** and a **data plane** mentally separate. Git, CI, the container registry, deployment controllers and Kubernetes manage what runs. Employee questions, document chunks, model requests and answers are application data. A failed Git server should not stop existing Pods from answering questions. Conversely, a healthy GitOps dashboard does not prove answers are correct.

The three books share this architecture. the CI/CD guide makes releases and runtime behavior understandable. the AI platform guide explains the retrieval and tool protocols. the Spring AI/Python guide implements the language-specific pieces. The code bundle contains an offline retrieval lab, optional model-backed applications, manifests, and a CI skeleton. The supplied Kubernetes manifests are templates for your registry and environment, not a deployment performed on your behalf.

## 2. CI, delivery, deployment and GitOps are different responsibilities

**Continuous integration** establishes evidence about a candidate change: it compiles, passes tests, adheres to policy and can produce an artifact. **Continuous delivery** keeps an approved artifact ready to release; production may have an explicit approval. **Continuous deployment** automatically releases candidates that satisfy the defined gates. **GitOps** repeatedly compares a declarative desired state in version control with observed cluster state.

Consider commit `c42` changing both an API and its prompt. CI produces image digest `sha256:d42` and an evaluation report. Staging and production should run that same digest. Rebuilding “the same commit” in production can change dependencies, base images or generated files. Artifact promotion keeps the object being promoted identical, while configuration varies deliberately.

| Object | Identifies | Example failure if confused |
|---|---|---|
| Git commit | Source snapshot | Does not uniquely identify an image built with moving dependencies |
| Image tag | Mutable registry reference | `latest` points to different bytes during rollback |
| Image digest | Content-addressed manifest | Correct image still uses a wrong database URL |
| Environment commit | Desired deployed configuration | Manual cluster patch is overwritten by reconciliation |
| Release record | Code, prompt, schema and model contract | Good code paired with incompatible embeddings |

For Atlas, a release record contains the image digest, prompt version, retrieval configuration, embedding-model identifier, index generation, model-generation identifier and evaluation dataset revision. Not every change must deploy a container, but every behavior-changing change needs provenance.

![Build once and promote through evidence gates](images/pipeline.png)

```mermaid
flowchart TD
    C[Source change] --> T[Build and test]
    T --> E[Retrieval and answer evaluation]
    E --> I[Immutable image]
    I --> S[Staging configuration]
    S --> V[Smoke and load checks]
    V --> P[Production configuration]
    P --> O[Observe and compare]
    O -->|Regression| B[Restore prior release]
```

### 2.1 Gates should answer specific questions

A unit test can show that a tenant predicate is generated correctly. An integration test shows the actual database honors the query with the actual schema and driver. A retrieval evaluation shows relevant evidence was found. An answer evaluation checks grounding, correctness and abstention. A canary tests behavior under real load. Passing one cannot substitute for the others.

For a prompt change, run a fixed set of answerable, unanswerable, ambiguous and adversarial questions. For a dependency update, run protocol contracts and serialization tests. For a chunking change, rebuild a staging index and compare retrieval quality before promoting. For an infrastructure change, check scheduling, permissions and traffic routing.

### 2.2 The trust boundary around pull requests

Pull-request code is code execution. A malicious dependency install, build plugin or test can read credentials available to its runner. Therefore untrusted PR checks get read-only repository access and no production credentials. Publishing and deployment run only from a trusted revision in a separate job/environment. Avoid workflows that execute untrusted checkout code with privileged event contexts.

Pin third-party actions to reviewed full commit SHAs for an immutable reference; use an updater to propose reviewed upgrades. A cache accelerates rebuilding; it is not an authoritative release artifact. Key caches by dependency-lock inputs and keep trust domains separate. GitHub documents action pinning, script-injection risks and workflow-token permissions in its [secure-use guidance](https://docs.github.com/en/actions/reference/security/secure-use).

### 2.3 OIDC: temporary credentials with a narrow trust policy

A CI job requests an identity token. A cloud security-token service validates its issuer, audience and subject against a trust policy, then issues short-lived credentials. Limit the subject to the intended repository, branch or deployment environment. “Any workflow in this organization” is usually much broader than necessary. The token lifetime does not compensate for a role with administrator privileges. See [GitHub Actions OIDC](https://docs.github.com/en/actions/concepts/security/openid-connect).

For example, the production publish job may write one repository in a registry and propose an environment manifest change. It does not need permission to list every secret or delete a cluster. The cluster's GitOps controller has a separate identity. A compromise in one role should not automatically provide both artifact production and unrestricted deployment powers.

## 3. Containers: what actually gets packaged

An image is a collection of filesystem layers plus runtime metadata. A container is a process with isolation and resource controls, running against that image and a writable layer. It is not a small virtual machine with its own independent kernel. Namespaces affect visibility; cgroups account for and constrain resources. Images improve packaging reproducibility, but host architecture, kernel behavior and external services still matter.

### 3.1 Java image design

Use a build stage containing a JDK and Maven, then a runtime stage with only the application and required runtime. Maven dependencies are resolved during build, not at API startup. Run as a non-root user. Make temporary write locations explicit. A read-only root filesystem works only if the application has writable mounts for necessary temporary files.

```dockerfile
# Teaching baseline: replace reviewed tags with verified digests in release builds.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /work
COPY pom.xml .
COPY src src
RUN mvn -B -ntp package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /work/target/atlas.jar /app/atlas.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=60", "-jar", "/app/atlas.jar"]
```

The 60% heap limit is an initial budget, not a universal tuning rule. A 1 GiB container also needs metaspace, code cache, thread stacks, direct buffers, native libraries and JVM overhead. A heap maximum of 1 GiB inside a 1 GiB container leaves no room for these. Measure resident memory and GC under representative concurrency.

### 3.2 Python image design

Create an isolated virtual environment or install from a resolved lock file into a controlled image. Native packages may require compiler libraries during build and runtime shared objects afterward. CPU/GPU wheel variants and system libraries must match. A single Uvicorn process is often easier to size per Pod; multiple workers multiply model and cache memory unless sharing is explicitly supported.

For example, four Python workers each loading a 2 GiB embedding model can consume roughly four copies of model state, with platform-specific sharing behavior. “Four cores, four workers” is not sufficient reasoning. Separate heavy embedding inference into a bounded inference service when it improves batching and memory use.

Docker's [multi-stage build documentation](https://docs.docker.com/build/building/multi-stage/) explains artifact transfer between stages. The architectural choice is to ship the runtime dependency closure, rather than the compiler, package-manager cache and build credentials.

### 3.3 Supply-chain evidence

Generate a software bill of materials, scan dependencies and image layers, record build provenance and verify release signatures according to your organization’s policy. A signature answers who attested to particular bytes; it does not prove the code is safe. A clean vulnerability scan does not prove no vulnerabilities exist. These checks complement tests and least privilege.

Build-time secrets must not be embedded in Docker `ARG`, copied files, generated config or committed layers. Removing a secret in a later layer does not reliably erase it from earlier layers. Use the builder’s secret facilities for private dependency access, then inspect the resulting image and history.

## 4. Kubernetes internals through a deployment trace

Suppose desired state says “run three Atlas API replicas.” The API server authenticates and authorizes the request, admission applies checks/defaults, and persistent cluster state records the object. Controllers observe the Deployment and reconcile ReplicaSets and Pods. The scheduler assigns unscheduled Pods to suitable nodes. Each node's kubelet asks its container runtime to realize assigned workloads. Networking and storage plugins handle their respective integrations.

![Desired state, reconciliation and node execution](images/k8s_control.png)

```mermaid
flowchart TD
    G[GitOps controller] --> A[API server]
    A --> E[etcd state]
    C[Deployment controller] --> A
    S[Scheduler] --> A
    A --> K[Kubelet]
    K --> R[Container runtime]
    R --> P[Atlas Pod]
```

The arrows summarize responsibilities, not every network connection. Components commonly watch API state rather than receive a direct command from one another. If the scheduler is unavailable, existing Pods can continue but new unscheduled Pods cannot be placed. If a worker fails, replacement needs spare capacity and functioning control-plane reconciliation. “Self-healing” is conditional on those prerequisites. The [Kubernetes architecture documentation](https://kubernetes.io/docs/concepts/architecture/) is the authoritative component reference.

### 4.1 Pod, ReplicaSet, Deployment, Job, StatefulSet and DaemonSet

| Resource | What it controls | Atlas example | Important limit |
|---|---|---|---|
| Pod | One scheduling unit with shared network and selected volumes | API container plus a tightly coupled helper | A replaced Pod has a new identity |
| ReplicaSet | Desired number of matching Pods | Three API replicas | Usually managed by Deployment |
| Deployment | ReplicaSet revisions and rollout | Stateless query API | Does not migrate a database |
| Job | Work expected to finish | Backfill an embedding index | Work must tolerate retries |
| CronJob | Scheduled Job creation | Periodic source reconciliation | Prevent duplicate effects |
| StatefulSet | Stable ordinal identity and storage association | Specialized stateful service | Does not implement replication or backups |
| DaemonSet | Node-level agents on selected nodes | Telemetry or networking agent | Consumes resources on each selected node |

A sidecar is appropriate when lifecycle and locality need to be coupled, such as a local proxy. It is a poor substitute for an independently scaled parser worker. Sharing a Pod couples resource placement and failure handling: you cannot scale just one container by changing the replica count.

### 4.2 Labels are part of the architecture

Service selectors, policy selectors and workload selectors depend on labels. A typo can yield a healthy Service with zero endpoints. Reusing a broad label can accidentally route traffic to a different version or grant a network path to unrelated Pods. Treat label schemas as contracts: `app=atlas-api`, `component=query`, `environment=staging`.

Namespaces organize names, quotas and policy scope; they do not by themselves establish complete tenant isolation. Cluster-scoped permissions, network access and shared nodes remain relevant.

## 5. Scheduling and resource math

Requests guide scheduling and, for CPU utilization autoscaling, the denominator of utilization. Limits constrain consumption using resource-specific mechanisms. CPU can be throttled. Exceeding available memory or a memory limit can trigger termination; memory is not simply slowed down. Use the [resource-management reference](https://kubernetes.io/docs/concepts/configuration/manage-resources-containers/) for precise semantics and version-specific options.

### 5.1 Worked capacity example

Assume each API Pod requests 500 millicores and 768 MiB. A node has 4 allocatable CPU cores and 7 GiB allocatable memory after system reservations. CPU permits eight such Pods; memory permits floor(7168 / 768) = nine. CPU is the tighter scheduler bound, before other workloads and placement rules.

That does **not** prove eight Pods meet latency targets. If each can burst to two cores, all eight cannot simultaneously sustain that demand on four cores. Requests express reserved scheduling capacity; actual performance requires load testing and headroom. Include surge Pods during rollouts and replacement capacity during a zone failure.

### 5.2 Scheduling constraints and deadlocks

Node affinity selects compatible hardware or node pools. Taints repel Pods unless they tolerate them. Toleration permits placement; it does not force placement. Topology spread constraints distribute replicas across nodes or zones. An overly strict constraint can leave Pods Pending when one zone lacks capacity.

For three replicas spread over three zones, losing one zone should leave two serving. But a rollout with `maxUnavailable: 0` and `maxSurge: 1` requires somewhere to schedule the extra Pod. If every node is full, the rollout stalls. This is a capacity-design issue, not a broken Deployment controller.

### 5.3 GPU inference is a separate sizing problem

GPU memory must accommodate model weights, KV cache, runtime buffers and batching. Approximate weight storage is `parameters × bytes per parameter`; 8 billion parameters at 2 bytes require about 16 GB decimal just for weights. Quantization reduces weight memory but does not remove KV-cache and runtime overhead. Context length and active requests often dominate marginal memory.

A CPU-based HPA cannot infer GPU memory pressure or a growing token queue. Scale inference using suitable queue, latency and accelerator metrics, with model warm-up time included. More API replicas will not fix one overloaded model replica or an exhausted hosted-model token quota.

## 6. Networking: follow one request

An external client resolves a public DNS name. A load balancer or gateway accepts traffic and routes an HTTP request to a Kubernetes Service's selected endpoints. A Service provides a stable abstraction over changing Pod addresses. Cluster DNS maps service names to discoverable addresses. The installed network implementation determines packet forwarding details.

![External routing and service selection](images/network.png)

```mermaid
flowchart TD
    C[Client] --> L[External load balancer]
    L --> G[Gateway controller]
    G --> S[Atlas Service]
    S --> A[Ready Pod A]
    S --> B[Ready Pod B]
    A --> D[Database service]
    B --> D
```

### 6.1 Service types and routes

A `ClusterIP` Service is for internal discovery. `NodePort` exposes a port on nodes. `LoadBalancer` asks an implementation/provider for external balancing. A headless Service exposes endpoint discovery without a normal virtual cluster IP. These are different from application-layer URL routing.

Ingress and Gateway API describe routing; a controller must implement them. A manifest alone does not install a working proxy. Gateway API separates infrastructure ownership from route ownership more explicitly; verify which resources and features your controller supports. The sample bundle uses a ClusterIP Service and local port-forwarding so it does not assume an installed public gateway. See [Kubernetes Services](https://kubernetes.io/docs/concepts/services-networking/service/).

### 6.2 Streaming changes proxy behavior

An AI answer may arrive incrementally over SSE. Disable inappropriate response buffering at the chosen proxy, set an intentional idle timeout, and pass cancellation downstream. Long connections are not redistributed midstream when new Pods appear. A load balancer with three Pods does not guarantee equal numbers of active token streams.

Distinguish time to first token, token rate and time to complete. A server can emit one token quickly and then take 90 seconds to finish. Streaming improves perceived responsiveness but does not eliminate work or model latency.

### 6.3 NetworkPolicy and egress

NetworkPolicy selects Pods and allowed traffic; enforcement requires a network implementation that supports it. Policies are additive and apply independently to ingress and egress. A default-deny policy needs explicit allowances for DNS and approved destinations. Native policies are not generally a portable hostname-based firewall for changing public model IPs. Use a controlled egress proxy or supported implementation-specific mechanism when hostname policies are required. See [NetworkPolicy semantics](https://kubernetes.io/docs/concepts/services-networking/network-policies/).

Test policy behavior with real connections, including DNS over both expected protocols. A YAML file accepted by the API server is not evidence that your network plugin enforces it.

## 7. Health checks, shutdown and rolling updates

### 7.1 Three probes, three decisions

| Probe | Decision | Good Atlas check | Bad check |
|---|---|---|---|
| Startup | Has initialization completed? | Server initialized and essential local state loaded | Arbitrarily short timeout while a model downloads |
| Readiness | Should new traffic be routed here? | This instance can accept bounded work | Expensive full end-to-end generation on every probe |
| Liveness | Is restarting this process useful? | Process cannot make progress | Hosted model provider is temporarily unavailable |

If all liveness probes depend on a failed database, Kubernetes restarts every API Pod precisely when the system needs stable connections and controlled recovery. Decide whether a dependency failure should mark readiness false or be handled by a degraded response. For Atlas, an unavailable optional MCP tool should not remove the RAG API from service.

Startup probes defer readiness/liveness probe execution until startup succeeds. Readiness failures remove the instance from eligible traffic handling, subject to propagation. Liveness failures can restart a container. The [probe documentation](https://kubernetes.io/docs/tasks/configure-pod-container/configure-liveness-readiness-startup-probes/) explains thresholds and timing.

### 7.2 Termination is a race with multiple participants

![Rollout with readiness and connection draining](images/rollout.png)

```mermaid
sequenceDiagram
    participant D as Deployment
    participant N as New Pod
    participant R as Routing
    participant O as Old Pod
    D->>N: Start candidate
    N->>N: Initialize and pass startup
    N-->>R: Become ready
    D->>O: Begin termination
    R->>R: Stop selecting old endpoint
    O->>O: Reject new work and drain requests
    O-->>D: Exit before grace deadline
```

Endpoint changes and process termination are not one atomic operation. During propagation, some traffic may reach a terminating Pod. The server should handle graceful shutdown and stop accepting new work while completing in-flight work within a deadline. A short `preStop` delay can help propagation in some installations, but it consumes the same overall termination budget. It is not proof of zero dropped requests.

If generation has a 10-second deadline, allow additional time for routing propagation and cleanup. A 45-second Pod grace period and a 20-second application shutdown phase are reasonable initial **lab assumptions**, not global defaults. Test by terminating a Pod during a stream and observing the client outcome.

### 7.3 Rollout controls and disruption budgets

For three replicas, `maxUnavailable: 0` keeps the controller from intentionally reducing available replicas during rollout, while `maxSurge: 1` permits a fourth candidate. `minReadySeconds` helps avoid treating a briefly healthy Pod as stable. `progressDeadlineSeconds` reports a stalled rollout; a Deployment does not automatically implement your desired rollback policy.

A PodDisruptionBudget constrains eligible voluntary evictions such as a node drain. It does not guarantee survival of hardware failure and does not replace Deployment rollout settings. A single replica with `minAvailable: 1` can block a drain indefinitely. See [Deployments](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/) and [disruptions](https://kubernetes.io/docs/concepts/workloads/pods/disruptions/).

### 7.4 Probe-driven rollout diagnosis: find the first failed gate

> **Teaching addition (2026-12-13).** The confirmed Library HTML was refreshed at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d` and compared with this richer canonical guide. The source names the major failure classes; this section adds a bounded evidence-first diagnostic method, four worked incidents and an executable classifier contract. It follows the current Kubernetes documentation for [Deployments](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/), [container probes](https://kubernetes.io/docs/concepts/workloads/pods/probes/), [Pod conditions](https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle/#pod-conditions), [EndpointSlices](https://kubernetes.io/docs/concepts/services-networking/endpoint-slices/) and [debugging running Pods](https://kubernetes.io/docs/tasks/debug/debug-application/debug-running-pod/).

**Requirements.** Diagnose one immutable candidate revision, not whichever Pod name happens to be first. Capture the Deployment generation and observed generation, new ReplicaSet, candidate image digest, Pod conditions, container `state` and `lastState`, restart count, recent events, probe configuration and matching EndpointSlice entries. Stop at the earliest failed gate. Do not edit thresholds until the evidence identifies which gate failed. Events are useful but retained for a limited time; copy the relevant reason, message and timestamp into the incident record without secrets.

```mermaid
flowchart TD
    A[Candidate revision observed] --> B{Pod created?}
    B -- No --> C[Admission, quota or ReplicaSet failure]
    B -- Yes --> D{Pod scheduled and sandbox ready?}
    D -- No --> E[Capacity, policy, volume or CNI evidence]
    D -- Yes --> F{Image and process started?}
    F -- No --> G[Pull, config, init or runtime evidence]
    F -- Yes --> H{Startup gate passed?}
    H -- No --> I[Startup budget or initialization defect]
    H -- Yes --> J{Liveness stable?}
    J -- No --> K[Restart loop; inspect last termination]
    J -- Yes --> L{Readiness and gates true?}
    L -- No --> M[No Service traffic; inspect probe and gate]
    L -- Yes --> N[Verify EndpointSlice, smoke test and SLO]
```

The order matters. A Pending Pod has not failed a readiness probe because the kubelet has not started that container. If a startup probe is configured, liveness and readiness do not run until startup succeeds. A readiness failure removes the Pod from eligible Service endpoints but does not restart its container. A liveness failure can restart the container; `lastState.terminated`, exit reason and previous logs then carry more information than the current `Running` state. A Deployment that exceeds `progressDeadlineSeconds` reports `ProgressDeadlineExceeded`; Kubernetes reports the stall but does not automatically choose the application's rollback policy.

Use a bounded evidence capture before making changes:

```bash
NS=atlas
APP=atlas-api
kubectl -n "$NS" get deployment "$APP" -o yaml
kubectl -n "$NS" get rs,pod -l app=atlas-api -o wide
kubectl -n "$NS" get pod -l app=atlas-api \
  -o jsonpath='{range .items[*]}{.metadata.name}{"\t"}{.status.conditions}{"\t"}{.status.containerStatuses}{"\n"}{end}'
kubectl -n "$NS" get endpointslice -l kubernetes.io/service-name=atlas-api -o yaml
kubectl -n "$NS" get events --sort-by=.lastTimestamp
# For a restarting candidate, select its exact Pod and container:
kubectl -n "$NS" logs "$POD" -c atlas-api --previous --tail=200
```

Do not pipe this collection into a public paste service. Deployment environment values, event messages and logs can expose registry names, configuration keys, tenant identifiers or request material.

#### Four worked incidents

| Incident | Candidate evidence | First failed gate | Correct next action | Misleading action |
|---|---|---|---|---|
| 1. Surge Pod stays `Pending` | `PodScheduled=False`; event says `Insufficient cpu`; no container state and no probe result | Scheduling | Free/add capacity, lower justified requests or choose an intentional rollout strategy | Relax readiness thresholds; they have not run |
| 2. Slow model load restarts | Container starts; startup probe reaches its failure threshold; restart count rises; liveness/readiness never begin | Startup | Measure initialization, repair it or set a startup budget from observed worst-case time | Add a huge liveness delay and leave startup ambiguous |
| 3. Candidate runs but receives no traffic | `Running`, restart count `0`, startup passed, readiness returns `503`; EndpointSlice entry is not ready; old Pods remain ready | Readiness | Fix the readiness dependency/path or the candidate configuration, then verify endpoint eligibility | Grant the CI role more permissions or restart healthy old Pods |
| 4. Pod was ready, then cycles | Readiness had passed; restart count rises; `lastState.terminated` and previous logs show a deadlock-triggered liveness failure | Liveness/application progress | Repair the deadlock and confirm the probe represents unrecoverable local failure | Treat the current `Running` state as proof the rollout recovered |

**Trace for incident 3.** The Deployment controller creates candidate ReplicaSet `atlas-api-7d9`; its Pod is scheduled, the image starts, and the startup probe succeeds. The readiness endpoint returns `503` because a required configuration record is absent. The kubelet keeps the container running but reports it unready. The EndpointSlice controller marks the candidate endpoint ineligible, so the Service continues selecting only the old revision. `availableReplicas` can therefore remain nonzero while `updatedReplicas` never becomes ready. After the progress deadline, the Deployment condition exposes the stall; it does not prove that the old revision is unhealthy.

```mermaid
sequenceDiagram
    participant D as Deployment
    participant K as Kubelet
    participant A as Candidate app
    participant E as EndpointSlice
    participant S as Service traffic
    D->>K: Create candidate Pod
    K->>A: Start container
    K->>A: Startup probe succeeds
    K->>A: Readiness probe
    A-->>K: 503 not ready
    K-->>E: Ready false
    E-->>S: Exclude candidate endpoint
    D->>D: Progress deadline exceeded
```

The diagnostic rule can be made testable. [`ProbeRolloutDiagnosisContracts.java`](ProbeRolloutDiagnosisContracts.java) models only the evidence-ordering contract; it does not replace `kubectl`, controller status or application telemetry.

```java
Decision decision = diagnose(new Evidence(
    true, true, true, true,  // created, scheduled, image started, startup passed
    true, false, 0, false    // liveness stable, ready, restarts, endpoint ready
));
// READINESS: a running candidate is intentionally excluded from Service traffic.
```

The invariant is monotonic: the classifier returns the earliest false gate in creation → scheduling → image/process start → startup → liveness → readiness → endpoint publication order. Later symptoms cannot mask earlier missing evidence. For example, an absent endpoint cannot reclassify an unscheduled Pod as a readiness failure. This prevents speculative fixes and keeps retry/rollback decisions attached to the actual candidate revision.

Complexity for the pure classifier is `O(1)` time and `O(1)` space. Collecting cluster evidence is `O(P + E)` in the number of selected candidate Pods `P` and matching endpoint records `E`; event and log volume should be bounded by selector, time window and line count.

**Edge cases and interview variations.** A custom readiness gate can keep `Ready=False` even when `ContainersReady=True`. A sidecar can make a multi-container Pod unready while the main application probe passes. A missing Secret or denied admission may prevent Pod creation entirely. A successful readiness probe does not establish user-facing correctness, latency or authorization; finish with a digest-aware smoke test and SLO checks. If the candidate has already published an external side effect, do not infer rollback from a failed CI connection—reconcile the immutable release record first.

## 8. Autoscaling with queueing theory

Use Little's Law, `L = λW`, for a stable system. If 30 requests/second spend an average of 4 seconds in flight, average concurrency is about 120. If each Pod deliberately permits 20 model requests concurrently, six Pods cover the arithmetic average, with additional headroom needed for burstiness, tails and failures. This is a concurrency estimate, not a throughput benchmark.

![Autoscaling and downstream limits](images/scaling.png)

```mermaid
flowchart TD
    Q[Arrival rate and queue] --> M[Metrics]
    M --> H[Autoscaler]
    H --> P[API replicas]
    P --> L[Global provider quota]
    L --> R[Model requests]
    R --> M
    N[Node capacity] --> P
```

For a CPU-based HPA, a simplified calculation is `desired replicas = ceil(current replicas × measured utilization / target utilization)`. Three replicas at 90% measured utilization against a 60% target suggest five replicas. Real HPA behavior includes tolerances, missing metrics, readiness handling and stabilization; the formula alone is not its complete algorithm. See [HPA behavior](https://kubernetes.io/docs/concepts/workloads/autoscaling/horizontal-pod-autoscale/).

### 8.1 Why I/O-heavy AI APIs need extra metrics

An API awaiting model responses can have low CPU and high queue latency. Prefer in-flight request counts, queue age or pending work, together with provider rate limits. If a provider permits 60 requests/second globally, scaling from 6 to 60 Pods must not give each Pod a separate 60 requests/second allowance.

Use admission control: reject or defer new work before unbounded queues form. Establish a maximum pending count and queue-wait budget. Return a retryable overload response with appropriate retry guidance. An ingestion queue can tolerate minutes of delay; an interactive answer usually cannot.

### 8.2 HPA, node autoscaling and vertical changes

HPA creates more Pod demand. A node autoscaler can add suitable compute when Pods cannot be scheduled. Startup time includes node provisioning, image pull, model loading and readiness. None is instantaneous. Vertical changes resize resources and can interact with CPU utilization targets; avoid having independent controllers fight over the same request settings.

For document workers, queue depth alone is misleading if one document is 50 pages and another 50,000 pages. Track estimated work units, oldest-message age, throughput and retry rates. Separate poison documents into a dead-letter workflow with source IDs and error reasons.

## 9. Configuration, identity and persistent state

ConfigMaps hold non-secret configuration. Secrets carry sensitive configuration, but base64 is encoding, not encryption. Configure encryption at rest and access control, and use workload identity or an external secret mechanism where appropriate. Mount only what a workload needs. Rotating a Secret does not guarantee every process rereads it; environment variables are captured at process creation.

### 9.1 Service accounts and cloud identities

A Kubernetes service account is an application identity for Kubernetes-related authentication. A cloud workload-identity integration maps a workload to cloud permissions without distributing a long-lived access key. These roles are conceptually separate from employee identity. Atlas needs both: the workload may access a document bucket, but each employee must still be authorized for individual documents.

The query API does not need to modify Deployments. A read-only status MCP server might need narrowly scoped `get` access to selected resources. A documentation tool should not inherit the CI deployer's credentials. Disable automatic service-account token mounting where a workload does not use it.

### 9.2 Persistent volumes do not equal data durability

A PersistentVolumeClaim requests storage; a provisioner/StorageClass determines how it is supplied. Access modes, zone affinity, reclaim behavior and driver capabilities affect recovery. A database Pod can be replaced while its disk persists, but that does not create a second synchronized database copy. Snapshots need application-consistent recovery procedures. See [persistent-volume concepts](https://kubernetes.io/docs/concepts/storage/persistent-volumes/).

For Atlas, managed PostgreSQL is often a sensible first production choice because backups, upgrades and failover require operational expertise. Running it inside Kubernetes is possible, but requires a suitable operator, tested restoration, topology design and a clear owner. Kubernetes is an orchestration substrate, not a database recovery algorithm.

### 9.3 Expand–migrate–contract schema changes

Version 1 reads `body`; version 2 needs `body_normalized`. First add the new nullable field. Deploy code compatible with both. Backfill in bounded batches with restartable checkpoints. Switch reads after validation. Remove the old field only after the rollback window and old consumers expire.

An image rollback cannot restore a dropped column or undo corrupted embeddings. Index generations need the same care: build generation B alongside A, evaluate B, atomically switch the active-generation pointer, retain A for rollback, and only later remove A. This is a data rollout as well as a code rollout.

## 10. GitOps, canaries and recovery

Argo CD compares repository desired state with live resources and can reconcile automatically. Automated sync, pruning and self-healing are independent choices; configure them intentionally. A manually edited Deployment can be changed back by reconciliation. Roll back by changing the source of truth to a known-good release, rather than creating an undocumented fight with the controller. See [Argo CD automated sync](https://argo-cd.readthedocs.io/en/stable/user-guide/auto_sync/).

### 10.1 Rolling, blue–green and canary

| Strategy | Mechanism | Benefit | Main risk |
|---|---|---|---|
| Rolling | Replace subsets of replicas | Moderate extra capacity | Old and new versions coexist |
| Blue–green | Maintain two environments and switch traffic | Fast traffic rollback | Double capacity; data compatibility remains |
| Canary | Route a measured subset to candidate | Detect real regressions early | Small samples or biased cohorts mislead |
| Shadow | Copy requests without using candidate responses | Compare behavior safely for reads | Extra cost and potential side effects |

An ordinary Deployment does not implement percentage-based canary traffic by itself. Use a suitable rollout controller and routing integration. Ten percent of Pods is not reliably ten percent of requests with long-lived connections and uneven workloads.

For AI canaries, measure authorization failures, evidence recall on monitored tasks, abstention, token cost and completion latency. A candidate can return HTTP 200 while citing the wrong policy. Shadow traffic must disable mutating tools and protect user data just like live traffic.

### 10.2 Recovery runbook: the new release returns 503

1. Determine the scope: all routes, one tenant, one availability zone, one model provider, or only new Pods.
2. Inspect rollout status, Pod events and readiness. A missing Secret and a broken image produce different evidence.
3. Compare candidate and prior release using request metrics and logs keyed by release ID.
4. Stop promotion. Restore the prior environment digest if it remains schema/index compatible.
5. Confirm traffic health and answer behavior after recovery. A completed rollback command is not the success criterion.
6. Preserve a concise incident record: triggering change, observed impact, recovery action and follow-up control.

Useful diagnostic commands, run against your intended context:

```bash
kubectl config current-context
kubectl -n atlas get pods,svc,endpointslices
kubectl -n atlas describe deployment atlas-api
kubectl -n atlas get events --sort-by=.lastTimestamp
kubectl -n atlas logs deployment/atlas-api --tail=200
kubectl -n atlas rollout status deployment/atlas-api --timeout=120s
```

Do not paste production tokens, full prompts or confidential retrieved chunks into incident channels. Prefer trace IDs and redacted context with controlled access to detailed evidence.

## 11. AWS, Azure, GCP and independent alternatives

These are **capability mappings**, not claims that products have identical semantics or that one vendor leads every category. Compare region availability, identity integration, quotas, operating burden and exit cost against your requirements.

| Capability | AWS | Azure | Google Cloud | Independent / self-managed examples |
|---|---|---|---|---|
| Managed Kubernetes | EKS | AKS | GKE | Red Hat OpenShift; Rancher-managed clusters |
| Container registry | ECR | ACR | Artifact Registry | Harbor; GitHub Container Registry |
| Build / release platform | CodeBuild and CodePipeline | Azure Pipelines | Cloud Build and Cloud Deploy | GitHub Actions; GitLab CI; Jenkins; Tekton |
| Kubernetes GitOps | Install chosen controller | Install/integrate chosen controller | Install/integrate chosen controller | Argo CD; Flux |
| Object storage | S3 | Blob Storage | Cloud Storage | Compatible object-store products; verify API semantics |
| Managed model access | Bedrock | Microsoft Foundry ecosystem | Google managed AI platform | Anthropic API; independent inference providers |
| Self-hosted inference | Compute/GPU platform | Compute/GPU platform | Compute/GPU platform | vLLM; Ollama for development and suitable deployments |

EKS, AKS and GKE manage varying parts of a Kubernetes platform, with additional modes and integrations. They do not remove application-level reliability work. Verify node responsibility, upgrade policies, networking and identity in the respective [EKS](https://docs.aws.amazon.com/eks/latest/userguide/what-is-eks.html), [AKS](https://learn.microsoft.com/en-us/azure/aks/what-is-aks) and [GKE](https://cloud.google.com/kubernetes-engine/docs/concepts/kubernetes-engine-overview) documentation.

**Decision example:** a Java team already operating Azure identity and PostgreSQL may get more value from AKS plus managed dependencies than from changing clouds for one attractive model. A small team with modest traffic may prefer a managed container service instead of Kubernetes. A regulated team with established cluster operations may value private inference. The “best” platform is the one whose capabilities fit the constraints and whose failure modes the team can operate.

For CI, GitHub Actions is convenient when code and review already live on GitHub. GitLab CI offers tight integration in GitLab. Jenkins provides extensive control but requires plugin and controller operations. Tekton expresses pipeline execution as Kubernetes resources and suits platform teams prepared to own that infrastructure. Argo CD deploys/reconciles; it is not a general replacement for every build task.

## 12. Hands-on progression and interview reasoning

### Lab A: build and identify an artifact

Run the offline tests in the bundle. Inspect the Maven build and Python package inputs. Build one image in an environment with Docker and dependencies. Record its digest. Change a runtime configuration value and explain why the digest need not change. Then alter source and observe that the image identity changes. Explain which evidence ties the image to its source and dependency resolution.

### Lab B: observe recovery rather than assume it

Deploy a locally adapted manifest to a disposable cluster. Port-forward the Service. Delete one Pod and watch the replacement. Introduce a wrong readiness path and observe why the rollout stops receiving new ready replicas. Restore the path. Compare an application crash, a failed image pull and a Pending Pod: each is a different lifecycle problem.

### Lab C: test load and a bottleneck

Cap model concurrency at four calls per Pod and simulate two-second calls. Increase traffic past the service rate. Measure queue delay, rejection rate and completion time. Add Pods, then impose a global model quota. Explain why API scaling stops helping. This exercise is more useful than memorizing autoscaler YAML.

### Questions with answer direction

**Why not put every dependency in liveness?** Restarting the caller does not restore a failed dependency and may amplify reconnection load. Separate process recovery from dependency degradation.

**Why can a rollout stall with all current Pods healthy?** There may be no capacity for surge, an unsatisfied topology constraint, an unpullable image, or a readiness failure in the candidate. Inspect events before changing replica counts.

**What makes rollback safe?** A retained artifact plus compatible schema, index generation, configuration and external contracts. Code rollback alone is insufficient.

**Why do 20 replicas overload PostgreSQL?** Each may have its own pool. At 20 maximum connections per replica, 20 replicas permit 400 client connections, before workers and operational clients. Budget concurrency end to end.

**What would you monitor first?** User-visible error and latency distributions, then queue age, in-flight work, model quotas, readiness, restarts and database saturation. A CPU dashboard alone cannot explain answer correctness.

The mastery exercise is to draw Atlas from source commit to running request, then explain what persists, what retries, what authorizes and what can fail at every boundary.

## 13. Configuration packaging: Helm, Kustomize and rendered evidence

Copying an entire Deployment into `dev.yaml`, `staging.yaml` and `prod.yaml` creates drift. One file gains a probe fix while another retains the old path. Solve this with a shared base and explicit environment variation, then review the resulting manifests rather than only the template source.

**Kustomize** applies overlays and transformations to Kubernetes resources. It works well when the resource shapes are mostly stable and differences are image names, resource budgets, labels or selected fields. **Helm** renders charts using templates and values, which is useful for packaging configurable applications and dependencies. Both can generate a bad manifest from valid inputs. See [Kustomize](https://kubernetes.io/docs/tasks/manage-kubernetes-objects/kustomization/) and [Helm templates](https://helm.sh/docs/chart_template_guide/).

### 13.1 Worked overlay

A Kustomize overlay can select the verified image and increase memory without duplicating the full application spec:

```yaml
apiVersion: kustomize.config.k8s.io/v1beta1
kind: Kustomization
resources:
  - ../../base
images:
  - name: registry.example.com/atlas
    newName: registry.example.com/atlas
    newTag: approved-release-example
patches:
  - target:
      kind: Deployment
      name: atlas-api
    patch: |-
      - op: replace
        path: /spec/template/spec/containers/0/resources/requests/memory
        value: 1Gi
```

For a real release, replace a mutable tag with the verified digest using the supported image transformation. The numeric container index in this illustrative JSON patch assumes the API is container zero; a structural reordering would invalidate that assumption. Prefer selectors/patch forms that remain robust under your expected changes, and inspect rendered output in CI.

Render with `kubectl kustomize path/to/overlay` or `helm template` for a chart. Validate against the target cluster's supported APIs and admission policies. A YAML parser catches malformed indentation; it does not know that a removed API version or forbidden security context will be rejected by your cluster. Server-side dry runs add relevant validation when a representative cluster is available.

### 13.2 Avoid shared-field controller conflicts

If HPA controls replica count, configure GitOps so routine reconciliation does not repeatedly force a different count. If an operator owns a child resource, do not patch the child independently while expecting the operator to preserve it. Identify field ownership explicitly: the API server stores fields, while controllers continuously make decisions based on them.

Helm values are configuration inputs, not a safe place to commit plaintext secrets. A generated manifest may still contain a secret even when the template looks harmless. Review rendered artifacts with appropriate access controls and redaction.

## 14. Narrow permissions for a live deployment-status tool

The training MCP tool returns synthetic data. A live implementation could read one Deployment's status through a separate service account. Grant only the necessary namespaced action instead of attaching the application's general administrator identity.

```yaml
apiVersion: rbac.authorization.k8s.io/v1
kind: Role
metadata:
  name: read-payments-status
  namespace: payments
rules:
  - apiGroups: [apps]
    resources: [deployments]
    resourceNames: [payments-api]
    verbs: [get]
---
apiVersion: rbac.authorization.k8s.io/v1
kind: RoleBinding
metadata:
  name: atlas-status-reader
  namespace: payments
subjects:
  - kind: ServiceAccount
    name: atlas-status-reader
    namespace: atlas
roleRef:
  apiGroup: rbac.authorization.k8s.io
  kind: Role
  name: read-payments-status
```

Create and configure the separate service account and authenticated client deliberately; this excerpt does not modify the API service account in the supplied manifest. The role allows a named `get`, not arbitrary list/watch or modification. Kubernetes authorization and employee authorization are both required: a backend credential capable of reading the object does not imply every employee may invoke that read. See [Kubernetes RBAC](https://kubernetes.io/docs/reference/access-authn-authz/rbac/).

For the returned status, include observed generation, desired/ready/available replica counts and the observation timestamp. “3 ready” may describe the old generation while the new rollout is stuck. Compare `status.observedGeneration` with the resource's generation and explain the distinction in the tool response. A model should receive structured fields and freshness context rather than a misleading single `healthy=true` boolean.

### 14.1 ResourceQuota and LimitRange

A namespace ResourceQuota can prevent a team from consuming all cluster resources; a LimitRange can provide bounds/defaults for workload resource declarations. They are resource governance, not workload sizing algorithms. If a rollout needs one surge Pod but the namespace quota has no spare capacity, admission may reject it even when a node has room.

Plan quota for steady state, rollout surge, Jobs and recovery. For AI ingestion, batch workloads should not starve interactive serving. Separate queues and resource pools, use suitable priorities and make overload behavior explicit. Priority/preemption is a last-resort scheduling policy, not an alternative to capacity planning.

### 14.2 An effective disaster-recovery drill

Choose a failure boundary: one Pod, one node, one zone, the database or the entire region. State the recovery-point objective (acceptable data loss) and recovery-time objective (acceptable outage). Restore from an actual backup into a separate environment, validate document revisions and ACLs, rebuild or restore vector indexes, and run a small known-answer dataset. Record how long each stage takes.

Infrastructure recreation alone is not recovery. A restored API that retrieves old permissions or references missing source revisions is still incorrect. The recovery exercise should include application-level evidence as well as healthy Kubernetes objects.

## 15. The complete delivery connection model

This section expands the previous Kubernetes foundation into a practical cloud delivery reference. We will release a Spring Boot application named `atlas-api` through **TeamCity or Jenkins**, push its image into **ECR or ACR**, and deploy the verified image digest to **EKS or AKS**. The same boundary model applies when the application is a Python API.

There are six different identities in a typical delivery system: the developer, the Git integration, the CI controller, the build agent, the deployment principal and the running workload. Combining all six into one administrator credential makes troubleshooting easy only until the first incident.

| Connection | Initiator → target | Typical protocol | Identity or credential | What success proves |
|---|---|---|---|---|
| Change notification | Git provider → CI | HTTPS webhook, JSON, provider signature | Webhook secret/app installation | CI received a change signal |
| Checkout | Controller or agent → Git | Git over HTTPS or SSH | Scoped app token or SSH key | Source can be read |
| Work assignment | CI agent ↔ controller | Product-specific authenticated transport over TLS | Agent authorization | The runner can receive trusted work |
| Cloud login | Agent → STS or Entra | HTTPS; AWS Query API or OAuth token request | Workload identity/assertion | A principal obtained scoped credentials |
| Registry push | Agent → ECR/ACR registry | HTTPS registry API | Registry login credential/token | Image blobs/manifests may be uploaded |
| Cluster discovery | Agent → EKS/ARM management API | Signed HTTPS or OAuth bearer HTTPS | Cloud deployment principal | Endpoint/kubeconfig can be retrieved |
| Kubernetes change | Agent/GitOps controller → API server | HTTPS REST/watch | EKS exec token or Entra token | Kubernetes authorization allowed a change |
| Runtime pull | Node/runtime → registry | HTTPS registry API | Node/kubelet pull identity | The cluster can pull the image |
| Application traffic | Client → ingress → Pod | HTTPS/HTTP, sometimes gRPC | Employee/workload identity | The service handles requests |

**Important worked distinction:** Jenkins successfully pushes an image to ECR, but EKS Pods show `ImagePullBackOff`. The push role was valid; the **node pull identity**, registry network path, image reference or architecture may still be wrong. Increasing the Jenkins role's permissions does not fix that runtime boundary.

![Cloud delivery separates identity, registry and cluster access](images/cloud_boundaries.png)

```mermaid
flowchart TD
    G[Git change] --> C[CI controller]
    C --> A[Trusted build agent]
    A --> I[Cloud identity service]
    A --> R[Container registry]
    A --> K[Kubernetes API]
    K --> N[Node and runtime]
    N --> R
    N --> P[Application Pod]
```

All messages below are **redacted, illustrative protocol examples**, not captured credentials or a claim that a deployment was performed. The scripts in the companion bundle use CLIs/SDK credential providers to implement signing and token refresh. Do not replace those providers with copied token strings.

## 16. From Git commit to an authorized build

### 16.1 Webhook delivery is a signal, not the source of truth

A Git provider sends an HTTPS POST containing repository and commit metadata. CI checks the signature/token using the provider's documented scheme, checks the repository/ref against configured rules and schedules a build. It should fetch the exact authorized revision from Git rather than executing arbitrary shell text in the payload.

```http
POST /configured-webhook-endpoint HTTP/1.1
Host: ci.example.com
Content-Type: application/json
X-Provider-Delivery: delivery-42
X-Provider-Signature: REDACTED_PROVIDER_SPECIFIC_SIGNATURE

{"repository":"engineering/atlas","ref":"refs/heads/main","after":"COMMIT_SHA"}
```

Header names here intentionally describe the concept; GitHub, GitLab, Azure Repos and CI plugins use their own exact endpoint/header contracts. Do not implement a handler that assumes these illustrative names are a standard.

Duplicate delivery is normal in a retrying system. Deduplicate by delivery ID where useful and make build scheduling/promotion robust to duplicate events. A webhook acknowledgement means “event accepted,” not “deployment completed.” Polling can recover missed notifications if the integration supports it.

### 16.2 Git transport and dependency transport

Git over HTTPS typically authenticates using a scoped token/app credential; SSH authenticates a user/key and validates the server's host key. Disabling host-key validation to “fix checkout” removes a meaningful server-authentication check. Maven/Python dependency downloads are separate HTTPS connections with their own repositories and credentials.

A build can have a valid Git token yet fail because an internal Maven repository certificate is not trusted by the JVM. Compare OS trust, Java trust and container trust; they may not be identical. Similarly, an HTTP proxy that works for `curl` may not be configured for Maven, Docker's daemon or the cloud CLI.

### 16.3 Agent trust and ephemeral execution

Use isolated agents for untrusted pull requests and trusted releases. A temporary credential still grants access to malicious code while it is valid. Destroy or scrub workspaces, Docker credentials and cloud CLI state after a privileged build. Avoid concurrent untrusted builds under the same OS account or on a shared privileged Docker socket.

Agents usually need outbound access to the controller, Git, package repositories, identity endpoints and artifact services. Inbound ports depend on how the controller launches/connects agents. Jenkins supports multiple agent connection models, including SSH launch and inbound agent connections; inspect the installed configuration rather than assuming one fixed “Jenkins port.” See [Jenkins agents](https://www.jenkins.io/doc/book/using/using-agents/).

### 16.4 Claim-bound release authorization

> **Teaching addition — temporary is not the same as authorized.** A five-minute token issued to an untrusted pull request is dangerous for five minutes. The invariant is: **the cloud role is issued only when every identity claim required by policy matches the protected release context**. GitHub documents job-specific OIDC claims, and AWS STS validates a web-identity token against the trusted identity provider and role policy before returning temporary credentials. Use the actual claim format emitted for your repository; GitHub's defaults and customization options can change. See [GitHub OIDC](https://docs.github.com/en/actions/concepts/security/openid-connect) and [AWS STS `AssumeRoleWithWebIdentity`](https://docs.aws.amazon.com/STS/latest/APIReference/API_AssumeRoleWithWebIdentity.html).

#### Four authorization decisions

| Request | Claims / context | Decision | Reason |
|---|---|---|---|
| Protected production job | Expected issuer, audience, exact configured subject, repository ID and environment; token unexpired | Allow role exchange | Every trust predicate matches. |
| Pull-request test | Subject/ref identifies PR execution | Deny | Tests may run, but PR code cannot obtain the release role. |
| Correct repository, wrong audience | Token was minted for another relying party | Deny | Audience prevents replay to a different recipient. |
| Correct claims, expired token | `exp ≤ now` | Deny and request a new token | Extending/replaying an expired assertion bypasses intended lifetime. |

#### Token-to-cloud packet trace

```mermaid
sequenceDiagram
    participant J as Protected release job
    participant I as OIDC issuer
    participant S as Cloud STS
    participant R as Registry
    J->>I: Request job identity token for expected audience
    I-->>J: Signed JWT with issuer, subject, repository and expiry claims
    J->>S: Exchange JWT for release role
    S->>S: Verify signature, issuer, audience, expiry and trust conditions
    S-->>J: Short-lived scoped credentials
    J->>R: Signed request limited to approved repository
```

The webhook is not in this trust chain. It schedules work; it does not prove that the checkout is protected or that the job is allowed to publish. Re-fetch the exact revision, evaluate branch/environment protection, and let the identity provider plus cloud trust policy make an independent decision.

#### Executable Java 17 policy model

```java
// file: OidcPolicyDemo.java
import java.time.Instant;
import java.util.Random;

public final class OidcPolicyDemo {
    record Claims(String issuer, String audience, String subject, String repositoryId,
                  String environment, String runId, long expiresAtEpochSecond) {}

    record Policy(String issuer, String audience, String subject,
                  String repositoryId, String environment) {
        boolean allows(Claims c, long nowEpochSecond) {
            return c != null
                    && issuer.equals(c.issuer())
                    && audience.equals(c.audience())
                    && subject.equals(c.subject())
                    && repositoryId.equals(c.repositoryId())
                    && environment.equals(c.environment())
                    && c.runId() != null && !c.runId().isBlank()
                    && c.expiresAtEpochSecond() > nowEpochSecond;
        }
    }

    static Claims valid(long now) {
        // Use the exact subject observed/configured for the real repository.
        return new Claims("https://token.actions.githubusercontent.com", "sts.amazonaws.com",
                "repo:acme/atlas:environment:production", "74", "production",
                "run-42", now + 300);
    }

    public static void main(String[] args) {
        long now = Instant.parse("2026-10-08T12:33:40Z").getEpochSecond();
        Policy policy = new Policy("https://token.actions.githubusercontent.com", "sts.amazonaws.com",
                "repo:acme/atlas:environment:production", "74", "production");
        if (!policy.allows(valid(now), now)) throw new AssertionError("protected job denied");

        Claims v = valid(now);
        Claims pullRequest = new Claims(v.issuer(), v.audience(), "repo:acme/atlas:pull_request",
                v.repositoryId(), v.environment(), v.runId(), v.expiresAtEpochSecond());
        if (policy.allows(pullRequest, now)) throw new AssertionError("PR obtained release role");
        Claims wrongAudience = new Claims(v.issuer(), "vault.example", v.subject(), v.repositoryId(),
                v.environment(), v.runId(), v.expiresAtEpochSecond());
        if (policy.allows(wrongAudience, now)) throw new AssertionError("audience replay accepted");
        Claims expired = new Claims(v.issuer(), v.audience(), v.subject(), v.repositoryId(),
                v.environment(), v.runId(), now);
        if (policy.allows(expired, now)) throw new AssertionError("expired token accepted");

        Random random = new Random(20261008L);
        for (int i = 0; i < 10_000; i++) {
            Claims mutated = switch (random.nextInt(5)) {
                case 0 -> new Claims(v.issuer() + "/evil", v.audience(), v.subject(), v.repositoryId(), v.environment(), v.runId(), v.expiresAtEpochSecond());
                case 1 -> new Claims(v.issuer(), v.audience() + "/other", v.subject(), v.repositoryId(), v.environment(), v.runId(), v.expiresAtEpochSecond());
                case 2 -> new Claims(v.issuer(), v.audience(), v.subject() + ":pr", v.repositoryId(), v.environment(), v.runId(), v.expiresAtEpochSecond());
                case 3 -> new Claims(v.issuer(), v.audience(), v.subject(), v.repositoryId() + "9", v.environment(), v.runId(), v.expiresAtEpochSecond());
                default -> new Claims(v.issuer(), v.audience(), v.subject(), v.repositoryId(), "staging", v.runId(), v.expiresAtEpochSecond());
            };
            if (policy.allows(mutated, now)) throw new AssertionError("mutated claim accepted: " + mutated);
        }
        System.out.println("OIDC policy checks passed: four explicit cases + 10,000 claim mutations");
    }
}
```

**Correctness argument.** `allows` is a conjunction. Returning true therefore implies that every policy identity field equals the supplied claim, the run identifier is present and the token is not expired. Changing any required field makes at least one conjunct false. This local model deliberately does not validate JWT signatures: the issuer and STS libraries/services must do cryptographic verification, key rotation and token parsing.

**Cost and boundaries.** Comparing the five bounded claims costs O(c) time for `c` total claim characters and O(1) additional space; logging a redacted decision costs O(o) for `o` output bytes. Real verification additionally downloads/caches issuer keys, verifies a signature and evaluates cloud policy. Do not decode an unsigned JWT and treat its JSON as verified; do not log the token; do not use a branch name supplied by the webhook as a substitute for signed claims; and do not give untrusted and release jobs the same runner workspace or credential cache.

## 17. AWS identity: credential provider chains and STS

### 17.1 Three practical ways a build gets AWS credentials

| Build location | Initial identity | Exchange | Good use |
|---|---|---|---|
| Trusted EC2 agent | Instance profile via IMDSv2 | Optional `AssumeRole` into target account | Jenkins/TeamCity agents hosted in AWS |
| CI with a supported OIDC issuer | Signed workload JWT | `AssumeRoleWithWebIdentity` | GitHub/GitLab or another explicitly configured issuer |
| TeamCity AWS connection | Configured connection/provider chain | TeamCity obtains credentials for selected role | Centralized TeamCity project integration |

These are alternatives. A generic Jenkins job or TeamCity build does **not** automatically receive a trustworthy OIDC token just because GitHub Actions does. You must have a real issuer and configure its trust relationship. For a first implementation, a narrowly privileged AWS-hosted agent plus role assumption is often easier to explain and operate.

The SDK/CLI credential chain can find environment credentials, a shared credentials/config file, web-identity configuration, container credentials or instance credentials depending on tool/version. Stale environment variables can take precedence over the intended instance profile. Check `aws sts get-caller-identity` and the configured profile when the principal is unexpected; do not print credential values.

### 17.2 IMDSv2: the local metadata boundary

An EC2 process first obtains an IMDSv2 session token using a local HTTP PUT, then presents that token to metadata GET requests. The metadata token is **not** an AWS API access token. A role-credentials response contains an access-key ID, secret access key, session token and expiration; the SDK uses those for later API signing. IMDS is a link-local service, and hop-limit/container/network configuration affects reachability. See [EC2 IMDSv2](https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/configuring-instance-metadata-service.html).

```http
PUT /latest/api/token HTTP/1.1
Host: 169.254.169.254
X-aws-ec2-metadata-token-ttl-seconds: 21600

HTTP/1.1 200 OK

REDACTED_IMDS_SESSION_TOKEN
```

The next request carries `X-aws-ec2-metadata-token` and asks for the configured IAM-role metadata. Require IMDSv2 and restrict which workloads can reach credentials. A process that can access a powerful instance profile can act with that power even if its CI job did not explicitly bind a secret.

### 17.3 Cross-account role assumption

Account A runs the CI agent under `CiAgentBootstrap`. Account B holds the ECR repository and EKS cluster. Bootstrap policy permits only `sts:AssumeRole` on `AtlasReleaseRole` in B. B's role trust policy permits that principal, optionally with the configured external-ID condition. The release role's permissions determine allowed API actions after assumption.

```json
{
  "Version": "2012-10-17",
  "Statement": [{
    "Effect": "Allow",
    "Principal": {"AWS": "arn:aws:iam::111122223333:role/CiAgentBootstrap"},
    "Action": "sts:AssumeRole",
    "Condition": {"StringEquals": {"sts:ExternalId": "configured-project-external-id"}}
  }]
}
```

The external ID is a confused-deputy control, not a password that replaces principal validation. Role chaining can constrain session duration; set durations according to the actual assumption path and API rules. Build time and credential lifetime must be compatible, or the release can fail after tests finish but before deployment begins.

### 17.4 OIDC to AWS: the precise exchange

A CI issuer signs a JWT. AWS checks its issuer, signature, audience, expiry and configured subject conditions against the IAM OIDC provider and role trust policy. `AssumeRoleWithWebIdentity` returns temporary AWS credentials; the original JWT is not sent as a Bearer token to ECR or EKS management APIs. See [STS web-identity API](https://docs.aws.amazon.com/STS/latest/APIReference/API_AssumeRoleWithWebIdentity.html).

```http
POST / HTTP/1.1
Host: sts.us-east-1.amazonaws.com
Content-Type: application/x-www-form-urlencoded

Action=AssumeRoleWithWebIdentity&Version=2011-06-15&RoleArn=URL_ENCODED_ROLE_ARN&RoleSessionName=atlas-build-42&WebIdentityToken=REDACTED_JWT
```

```xml
<AssumeRoleWithWebIdentityResponse>
  <AssumeRoleWithWebIdentityResult>
    <Credentials>
      <AccessKeyId>REDACTED</AccessKeyId>
      <SecretAccessKey>REDACTED</SecretAccessKey>
      <SessionToken>REDACTED</SessionToken>
      <Expiration>ILLUSTRATIVE_EXPIRATION</Expiration>
    </Credentials>
  </AssumeRoleWithWebIdentityResult>
</AssumeRoleWithWebIdentityResponse>
```

This simplified XML omits namespaces and other response elements. The AWS CLI can display JSON even when the underlying API uses an XML response. CLI output format and wire protocol are different layers.

For GitHub, restrict the role trust to the intended repository and branch or protected environment, with the expected audience. An environment-based subject differs from a branch-based subject; use the actual claim shape. See [GitHub OIDC to AWS](https://docs.github.com/en/actions/how-tos/secure-your-work/security-harden-deployments/oidc-in-aws).

## 18. AWS request signing, ECR and registry messages

### 18.1 What SigV4 does

AWS Signature Version 4 authenticates requests by signing a canonical representation. Conceptually: normalize method/path/query/selected headers and payload hash; hash that canonical request; construct a string-to-sign including timestamp and credential scope; derive a signing key through date, region and service; compute the signature. Temporary credentials additionally require the session token. TLS still protects transport confidentiality and server identity. See [AWS request signing](https://docs.aws.amazon.com/IAM/latest/UserGuide/reference_sigv-create-signed-request.html).

```http
POST / HTTP/1.1
Host: api.ecr.us-east-1.amazonaws.com
Content-Type: application/x-amz-json-1.1
X-Amz-Target: AmazonEC2ContainerRegistry_V20150921.GetAuthorizationToken
X-Amz-Date: 20260917T120000Z
X-Amz-Security-Token: REDACTED_SESSION_TOKEN
Authorization: AWS4-HMAC-SHA256 Credential=REDACTED/20260917/us-east-1/ecr/aws4_request, SignedHeaders=REDACTED, Signature=REDACTED

{}
```

This header is intentionally not a valid signature example. In production use the AWS CLI/SDK. Common signature failures include wrong region/service, clock skew, a changed signed header, wrong payload bytes and missing session token. A proxy that rewrites signed content can break an otherwise valid request.

### 18.2 ECR login is another credential exchange

ECR returns an authorization token and proxy endpoint. The token represents registry credentials, and its validity is documented as 12 hours; permissions remain tied to the IAM principal. The Docker username is `AWS`, and the password is obtained through `aws ecr get-login-password`. Do not confuse that password with the IAM secret access key. See [ECR GetAuthorizationToken](https://docs.aws.amazon.com/AmazonECR/latest/APIReference/API_GetAuthorizationToken.html).

```bash
aws ecr get-login-password --region "$AWS_REGION" |
  docker login --username AWS --password-stdin "$ECR_REGISTRY"
```

`--password-stdin` avoids embedding the password in command-line arguments. Keep shell tracing off and use a build-specific Docker config directory. A Docker config file may contain reusable authentication material, so it must not be archived with build outputs.

### 18.3 Image push: blobs first, manifest last

An image consists of content-addressed blobs and a manifest that references them. Registry API clients often check whether blobs already exist, initiate uploads only for missing data, upload bytes and commit a manifest. Actual exchanges vary with chunking, redirects, cross-repository mounts and registry implementation. The [Distribution API](https://distribution.github.io/distribution/spec/api/) defines the underlying concepts.

| Step | Illustrative message | Typical successful meaning |
|---|---|---|
| Check blob | `HEAD /v2/atlas/blobs/sha256:DIGEST` | `200`: blob exists; `404`: upload needed |
| Start upload | `POST /v2/atlas/blobs/uploads/` | `202` and upload location |
| Send bytes | `PATCH <upload-location>` | Upload offset/location advances |
| Commit blob | `PUT <upload-location>?digest=sha256:DIGEST` | `201`: content verified/committed |
| Commit image | `PUT /v2/atlas/manifests/COMMIT_TAG` | Manifest stored, digest available |

A layer upload can succeed while manifest publication fails. Do not mark the release published until the manifest/image digest is confirmed. The companion script resolves the ECR image digest after push and writes `release-image.txt`; deployment consumes that immutable reference.

### 18.4 Least-privilege push permissions

ECR push typically needs layer-upload operations, layer availability checks and `PutImage` on the selected repository. `GetAuthorizationToken` uses resource `*`; repository-specific operations can be scoped. The example script also uses `DescribeImages` to resolve the digest, which must be allowed. Include pull/read operations only where required by the client/build workflow. See [ECR push IAM permissions](https://docs.aws.amazon.com/AmazonECR/latest/userguide/image-push-iam.html).

Do not grant `ecr:*` across every repository merely because `GetAuthorizationToken` is unscoped. IAM authorization is evaluated per action/resource, not as one global “registry login permission.”

## 19. EKS connectivity: discovery, authentication and authorization

![AWS role to ECR and EKS request flow](images/aws_delivery.png)

```mermaid
sequenceDiagram
    participant A as Release agent
    participant S as AWS identity and APIs
    participant R as ECR registry
    participant K as EKS API server
    participant N as Cluster node
    A->>S: Obtain or assume release credentials
    A->>S: Signed ECR authorization request
    S-->>A: Registry login material
    A->>R: Push image and confirm digest
    A->>S: DescribeCluster
    S-->>A: Endpoint and CA information
    A->>K: Kubernetes request with exec token
    K->>K: Authenticate and authorize
    K-->>A: Accepted object state
    N->>R: Pull image with node identity
```

### 19.1 `update-kubeconfig` does not grant cluster permissions

`aws eks update-kubeconfig` discovers cluster endpoint/certificate information and writes a kubeconfig containing an exec authentication command. It does not grant Kubernetes access. Cloud permission to describe the cluster, network reachability, authentication and Kubernetes authorization are four distinct prerequisites. See [EKS kubeconfig setup](https://docs.aws.amazon.com/eks/latest/userguide/create-kubeconfig.html).

```bash
aws eks update-kubeconfig \
  --region "$AWS_REGION" \
  --name "$EKS_CLUSTER" \
  --kubeconfig "$KUBECONFIG"
kubectl --namespace atlas auth can-i patch deployments
```

Use a per-build kubeconfig path. Shared `~/.kube/config` files allow concurrent jobs to overwrite contexts and accidentally target the wrong cluster.

### 19.2 The EKS token is not a generic OAuth token

`aws eks get-token` produces an `ExecCredential` response for kubectl. Its bearer token uses the `k8s-aws-v1.` format around an encoded, presigned STS request. The authenticator validates the AWS identity; the cluster identifier participates in replay protection. The implementation background is documented by [AWS IAM Authenticator](https://github.com/kubernetes-sigs/aws-iam-authenticator).

```json
{
  "apiVersion": "client.authentication.k8s.io/v1beta1",
  "kind": "ExecCredential",
  "status": {
    "expirationTimestamp": "ILLUSTRATIVE_EXPIRATION",
    "token": "k8s-aws-v1.REDACTED"
  }
}
```

Do not manually cache this token indefinitely. Let the exec plugin and supported clients handle renewal. A successful `get-token` command means token construction succeeded, not that the API server will authorize the desired operation.

### 19.3 Access entries and namespace permission

Modern EKS access entries connect IAM principals to cluster access configuration; details depend on the cluster's authentication mode and configured access policies/groups. A release principal should have the intended namespace/workload privileges, not an unrestricted administrator mapping. See [EKS access entries](https://docs.aws.amazon.com/eks/latest/userguide/access-entries.html).

For a narrow updater, Kubernetes permissions might include `get`, `patch` and `watch` for the intended Deployment plus reads needed to verify rollout. Creating Secrets, RBAC bindings or privileged Pods can indirectly grant broader powers; deploy rights are security-sensitive even if no IAM administrator role is involved.

### 19.4 The Kubernetes request and asynchronous outcome

```http
PATCH /apis/apps/v1/namespaces/atlas/deployments/atlas-api HTTP/1.1
Host: CLUSTER_ENDPOINT
Authorization: Bearer REDACTED_EXEC_TOKEN
Content-Type: application/strategic-merge-patch+json

{"spec":{"template":{"spec":{"containers":[{"name":"api","image":"REGISTRY/atlas@sha256:VERIFIED_DIGEST"}]}}}}
```

This is an illustrative patch shape, not a claim that every kubectl command emits exactly these headers. A `200` means the API update was accepted. Controllers still need to create Pods, nodes must pull images, the process must start and readiness must pass. `kubectl rollout status` observes progress; an application-level smoke test and quality checks establish the user-facing result.

## 20. Azure identity: managed identity and workload federation

### 20.1 Four Azure identifiers people confuse

| Identifier | Meaning | Typical use |
|---|---|---|
| Tenant ID | Entra directory | Token authority selection |
| Subscription ID | Azure resource-management boundary | Select target subscription/resource IDs |
| Client/application ID | Application or managed-identity client identifier | Select identity at login |
| Principal/object ID | Directory object used for role assignment | Grant resource permissions |

An Azure DevOps repository token is not automatically a token for Azure Resource Manager. An Entra token for ARM is not automatically an AKS API token or a registry access token. The intended audience/resource and role assignments must match the target service.

### 20.2 Azure-hosted Jenkins or TeamCity agent

A dedicated Azure VM agent can use managed identity. The VM metadata endpoint issues a token for a requested resource. A user-assigned managed identity is selected explicitly when multiple identities are present. The local metadata call uses HTTP with the `Metadata: true` header; it is not a public endpoint and should not be routed through an external proxy. See [VM managed-identity token flow](https://learn.microsoft.com/en-us/entra/identity/managed-identities-azure-resources/how-to-use-vm-token).

```http
GET /metadata/identity/oauth2/token?api-version=2018-02-01&resource=https%3A%2F%2Fmanagement.azure.com%2F&client_id=CLIENT_ID HTTP/1.1
Host: 169.254.169.254
Metadata: true
```

```json
{"access_token":"REDACTED","expires_in":"ILLUSTRATIVE_SECONDS","token_type":"Bearer","resource":"https://management.azure.com/"}
```

In a pipeline, use `az login --identity --client-id "$AZURE_CLIENT_ID"` and then `az account set --subscription "$AZURE_SUBSCRIPTION_ID"`. Assign the identity to the VM beforehand; the login command cannot create that trust relationship. Give untrusted PR agents a different identity or none.

### 20.3 External workload assertion to Entra token

For a supported external CI issuer, configure an Entra federated identity credential matching **issuer, subject and audience**. The CI-issued JWT is supplied as a client assertion in an OAuth client-credentials token request. Entra validates that assertion and issues an access token for the requested scope/resource. See [Microsoft client-credentials flow](https://learn.microsoft.com/en-us/entra/identity-platform/v2-oauth2-client-creds-grant-flow).

```http
POST /TENANT_ID/oauth2/v2.0/token HTTP/1.1
Host: login.microsoftonline.com
Content-Type: application/x-www-form-urlencoded

client_id=CLIENT_ID&grant_type=client_credentials&scope=https%3A%2F%2Fmanagement.azure.com%2F.default&client_assertion_type=urn%3Aietf%3Aparams%3Aoauth%3Aclient-assertion-type%3Ajwt-bearer&client_assertion=REDACTED_EXTERNAL_JWT
```

The external assertion audience commonly used by Azure federation is `api://AzureADTokenExchange`; the resulting ARM access token has a different intended resource. Do not confuse the assertion's audience with the token you are asking Entra to issue. Exact supported federation features differ by identity type and CI integration.

For GitHub use the supported Azure login action and configured federation; for Azure Pipelines use a workload-identity-federated ARM service connection. Neither requires inventing a long-lived client secret for the build. Sources: [GitHub to Azure OIDC](https://learn.microsoft.com/en-us/azure/developer/github/connect-from-azure-openid-connect) and [Azure Pipelines ARM service connections](https://learn.microsoft.com/en-us/azure/devops/pipelines/library/connect-to-azure?view=azure-devops).

## 21. ACR: Entra authentication becomes registry authorization

An ACR login uses Entra authentication and registry-specific token exchanges. A client may first receive a registry Bearer challenge, exchange an Entra token for an ACR refresh token, and request a repository-scoped access token. These registry tokens have different roles from an ARM management token. The official [ACR OAuth walkthrough](https://github.com/Azure/acr/blob/main/docs/AAD-OAuth.md) documents that separation.

```http
GET /v2/ HTTP/1.1
Host: exampleacr.azurecr.io

HTTP/1.1 401 Unauthorized
WWW-Authenticate: Bearer realm="https://exampleacr.azurecr.io/oauth2/token",service="exampleacr.azurecr.io"
```

```http
POST /oauth2/exchange HTTP/1.1
Host: exampleacr.azurecr.io
Content-Type: application/x-www-form-urlencoded

grant_type=access_token&service=exampleacr.azurecr.io&tenant=TENANT_ID&access_token=REDACTED_ENTRA_TOKEN
```

```http
POST /oauth2/token HTTP/1.1
Host: exampleacr.azurecr.io
Content-Type: application/x-www-form-urlencoded

grant_type=refresh_token&service=exampleacr.azurecr.io&scope=repository%3Aatlas%3Apull%2Cpush&refresh_token=REDACTED_ACR_REFRESH_TOKEN
```

A `401` challenge at the first registry probe is often a normal part of authentication. A repeated `401` after the token exchange is a failure. The push itself then uses the registry blob/manifest operations already explained for ECR.

For practical builds, use `az acr login --name "$ACR_NAME"`, which integrates with Docker. If you use `--expose-token`, treat the output as a secret and avoid printing the returned JSON. The normal login path is simpler when Docker is available. See [ACR managed-identity authentication](https://learn.microsoft.com/en-us/azure/container-registry/container-registry-authentication-managed-identity).

### 21.1 Registry roles depend on the permission mode

Traditional registry RBAC commonly uses `AcrPush` and `AcrPull`. Registries configured for repository-level ABAC use a different role model, including repository reader/writer roles and applicable conditions; do not blindly copy an `AcrPush` assignment into a different permission mode. Confirm the registry mode and required actions in [ACR role documentation](https://learn.microsoft.com/en-us/azure/container-registry/container-registry-rbac-built-in-roles-overview).

The publisher identity needs push access. AKS's kubelet/runtime identity needs pull access. Granting one does not grant the other. A private registry additionally requires a working network/DNS path from the node, not only from the CI agent.

## 22. AKS: ARM discovery, kubelogin and cluster authorization

![Azure identity to ACR and AKS request flow](images/azure_delivery.png)

```mermaid
sequenceDiagram
    participant A as Release agent
    participant E as Entra and ARM
    participant R as ACR
    participant K as AKS API server
    participant N as Cluster node
    A->>E: Managed identity or federated login
    E-->>A: Resource-scoped credentials
    A->>R: Registry authentication and image push
    A->>E: Request cluster-user connection configuration
    E-->>A: Kubeconfig and cluster endpoint
    A->>E: kubelogin obtains AKS token
    A->>K: Authorized Kubernetes change
    K-->>A: Accepted resource state
    N->>R: Pull with kubelet identity
```

### 22.1 Three permissions, not one

1. **Management plane:** permission to retrieve cluster-user credentials/configuration from the AKS resource.
2. **Authentication:** a valid Entra token for the AKS API's expected audience.
3. **Authorization:** either the configured Azure authorization integration or Kubernetes RBAC permits the requested action.

The Azure Kubernetes Service Cluster User Role facilitates obtaining user kubeconfig; it is not a synonym for unrestricted Kubernetes administrator. The cluster's authorization mode controls how subsequent API actions are permitted. See [AKS authorization](https://learn.microsoft.com/en-us/azure/aks/manage-azure-rbac).

```bash
az aks get-credentials \
  --resource-group "$AKS_RESOURCE_GROUP" \
  --name "$AKS_CLUSTER" \
  --file "$KUBECONFIG" --overwrite-existing
kubelogin convert-kubeconfig -l azurecli
kubectl --namespace atlas auth can-i patch deployments
```

This flow assumes the build has already authenticated with Azure CLI and the cluster supports the selected Entra flow. `kubelogin` must be installed. For managed-identity or workload-identity-specific modes, choose and test the documented mode deliberately. Avoid `--admin` as a shortcut around identity design. See [AKS kubelogin](https://learn.microsoft.com/en-us/azure/aks/kubelogin-authentication).

### 22.2 Management request versus Kubernetes request

The management API includes an operation shaped like:

```http
POST /subscriptions/SUBSCRIPTION/resourceGroups/GROUP/providers/Microsoft.ContainerService/managedClusters/CLUSTER/listClusterUserCredential?api-version=SUPPORTED_VERSION HTTP/1.1
Host: management.azure.com
Authorization: Bearer REDACTED_ARM_TOKEN
```

The later workload update goes to the cluster API endpoint, not `management.azure.com`, and carries an AKS-valid token. An ARM `403` and a Kubernetes `403` are different authorization failures. Capture the target host, operation, principal and correlation ID to determine which permission is missing.

## 23. Network connectivity: private does not mean automatically reachable

DNS resolution, routing, firewall rules, TLS trust and service authorization all have to work. Test them in that order when a connection never reaches application authentication. A hosted public CI runner cannot necessarily reach a private cluster endpoint; place a controlled self-hosted agent on an approved network path or use a supported private-network integration.

| Dependency | AWS example | Azure example | Frequent failure |
|---|---|---|---|
| Identity API | Regional STS endpoint | Entra endpoint / VM metadata | Egress blocked or proxy misconfigured |
| Registry control/auth | ECR API endpoint | ACR authentication endpoint | Private DNS missing |
| Registry image data | ECR registry plus required storage path | ACR registry/data endpoints | Login works but layers cannot transfer |
| Cluster management | EKS service API | ARM | IAM/RBAC or network deny |
| Cluster data plane | EKS API endpoint | AKS API endpoint | Private route absent |
| Runtime pull | Node network to ECR/storage | Node network to ACR | CI can reach it, nodes cannot |

For private ECR access, account for the ECR API and Docker registry endpoints and required S3 access for layers, according to your runtime/setup. For private ACR, configure the required private endpoint DNS and registry/data endpoint paths. Sources: [ECR VPC endpoints](https://docs.aws.amazon.com/AmazonECR/latest/userguide/vpc-endpoints.html), [ACR private endpoints](https://learn.microsoft.com/en-us/azure/container-registry/container-registry-private-link).

### 23.1 A useful diagnostic trace

Suppose `docker login` works but `docker push` times out during layer upload. Check the upload location returned by the registry, the destination hostname after redirects, proxy behavior and storage endpoint routing. Do not immediately rotate credentials: the successful authentication provides evidence that the first boundary worked.

Suppose `kubectl` hangs rather than returns `401/403`. Check cluster DNS and TCP/TLS reachability before RBAC. Suppose it returns `403 Forbidden` naming your expected principal: transport and authentication likely succeeded; inspect authorization. Error classification is faster than changing every permission at once.

## 24. TeamCity: controller settings, agents, build chains and messages

### 24.1 What runs where

The TeamCity server manages projects, VCS roots, configuration, queueing and build records. Agents execute build steps in workspaces and report progress. A VCS root describes source access; an AWS connection describes AWS access; an agent cloud profile provisions execution capacity. These objects solve different problems.

Kotlin DSL is configuration-as-code evaluated to create TeamCity settings. It is not the shell executing inside the build. Runtime work belongs in build steps/scripts. Use the DSL version and generated Maven project that match your server. Current TeamCity documentation also describes newer pipeline configuration formats; this guide uses classic BuildType/Kotlin DSL for an explicit, recognizable model. See [TeamCity Kotlin DSL](https://www.jetbrains.com/help/teamcity/kotlin-dsl.html).

### 24.2 AWS connection to build credentials

Configure an AWS connection backed by a narrowly privileged role/provider chain, allow the intended builds to use it, then add the **AWS Credentials** build feature. TeamCity makes credentials available through a build-specific file referenced by `AWS_SHARED_CREDENTIALS_FILE`; profiles matter if multiple connections are injected. Temporary credential session duration must cover the privileged phase. See [AWS Credentials build feature](https://www.jetbrains.com/help/teamcity/aws-credentials.html).

```kotlin
import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildFeatures.provideAwsCredentials
import jetbrains.buildServer.configs.kotlin.buildSteps.script

version = "2025.11" // Use the version exported by your installed server.

project { buildType(AtlasAwsRelease) }

object AtlasAwsRelease : BuildType({
    name = "Atlas - trusted AWS release"
    vcs { root(DslContext.settingsRoot) }
    artifactRules = "release-image.txt"
    params {
        param("env.AWS_REGION", "us-east-1")
        param("env.AWS_ACCOUNT_ID", "111122223333")
        param("env.ECR_REPOSITORY", "atlas")
        param("env.LOCAL_IMAGE", "atlas-ci:candidate")
    }
    features {
        provideAwsCredentials { awsConnectionId = "AtlasReleaseRoleConnection" }
    }
    steps {
        script {
            name = "Build, test and publish"
            scriptContent = """
                set -eu
                python3 -m unittest discover -s code/python -p 'test_*.py'
                java code/java-core/AtlasCore.java
                docker build -t atlas-ci:candidate code/spring
                export IMAGE_TAG="%build.vcs.number%"
                bash delivery/publish_aws.sh
            """.trimIndent()
        }
    }
})
```

This expects the source bundle layout, installed tools and a preconfigured connection ID. It is an adaptation template, not a complete TeamCity server configuration. Grant release builds only to trusted refs/settings and use an isolated trusted agent pool. Do not enable this credential feature for untrusted pull-request code.

### 24.3 Azure connection choices in TeamCity

An Azure DevOps VCS connection gives TeamCity source/project access; it does not automatically authorize Azure subscription resources. For release steps on a trusted Azure VM agent, use managed identity and the `az` CLI. For an external agent, use a deliberately configured federation mechanism supported by your installation, or a scoped, rotated credential stored as a protected parameter. Do not assume a built-in generic TeamCity OIDC issuer from an unrelated plugin example. See [TeamCity connection types](https://www.jetbrains.com/help/teamcity/configuring-connections.html).

The Azure build step can run the same test/build operations and then `bash delivery/publish_azure.sh`. Set `AZURE_CLIENT_ID`, `AZURE_SUBSCRIPTION_ID`, `ACR_NAME`, `ACR_LOGIN_SERVER`, `ACR_REPOSITORY` and the candidate image/tag as non-secret configuration. The managed-identity assignment and role permissions are provisioned separately.

### 24.4 Snapshot dependencies versus artifact dependencies

A snapshot dependency coordinates compatible revisions/build ordering across a chain. An artifact dependency transfers selected outputs from an upstream build. Use both appropriately: “deploy after tests” is not enough if deployment downloads an unrelated last-successful artifact. Tie the release image/digest and evaluation report to the exact approved upstream run. See [TeamCity build chains](https://www.jetbrains.com/help/teamcity/build-chain.html).

For a large image, use the registry as the artifact store and pass a small signed/verified release record. Passing a gigabyte Docker tar through every CI server can become a bottleneck. The record should include source revision, image digest, evaluation revision and target-compatible schema/index contract.

### 24.5 TeamCity service messages are a log protocol

Build scripts can emit specially formatted service messages that TeamCity interprets as structured events. These are neither AWS API messages nor generic shell comments. A test adapter can report a test start/failure/end, attach artifacts or report statistics. See [TeamCity service messages](https://www.jetbrains.com/help/teamcity/service-messages.html).

```text
##teamcity[testStarted name='retrieval.tenantIsolation']
##teamcity[testFailed name='retrieval.tenantIsolation' message='Unexpected document' details='Expected acme-only evidence']
##teamcity[testFinished name='retrieval.tenantIsolation' duration='12']
##teamcity[buildStatisticValue key='rag.recallAt5' value='0.92']
```

Escape untrusted attribute text. The important escape sequences include `||` for a literal pipe, `|'` for a quote, `|n` for newline, `|r` for carriage return and `|[`/`|]` for brackets. The companion `teamcity_messages.py` implements and tests escaping. Without it, document text or test names can accidentally become control messages. Test execution should still exit nonzero when required checks fail; reporting a statistic alone is not a quality gate.

## 25. Jenkins: controller, agents, credentials and the Jenkinsfile

### 25.1 Pipeline execution model

The controller loads the Jenkinsfile and coordinates pipeline state; agents execute workspace steps. Declarative pipeline defines stages, conditions and post-actions. External scripts keep cloud commands testable outside Jenkins. Plugin steps add behavior but also a compatibility/security maintenance responsibility. The [Jenkinsfile guide](https://www.jenkins.io/doc/book/pipeline/jenkinsfile/) explains the model.

A trusted AWS agent can use its instance role/provider chain without storing IAM access keys in Jenkins. A trusted Azure VM agent can use managed identity. Restrict which jobs can run on those agents: labels are scheduling selectors, not a complete authorization boundary. Configure job/folder permissions and agent isolation accordingly.

### 25.2 AWS Jenkinsfile

```groovy
pipeline {
  agent { label 'trusted-aws-release' }
  options {
    timestamps()
    disableConcurrentBuilds()
    timeout(time: 30, unit: 'MINUTES')
  }
  environment {
    AWS_REGION = 'us-east-1'
    AWS_ACCOUNT_ID = '111122223333'
    ECR_REPOSITORY = 'atlas'
    LOCAL_IMAGE = 'atlas-ci:candidate'
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Contracts') {
      steps {
        sh 'python3 -m unittest discover -s code/python -p "test_*.py"'
        sh 'java code/java-core/AtlasCore.java'
      }
    }
    stage('Build candidate') {
      steps {
        script { env.IMAGE_TAG = sh(script: 'git rev-parse HEAD', returnStdout: true).trim() }
        sh 'docker build -t "$LOCAL_IMAGE" code/spring'
      }
    }
    stage('Publish') { steps { sh 'bash delivery/publish_aws.sh' } }
  }
  post {
    success { archiveArtifacts artifacts: 'release-image.txt', fingerprint: true }
    always { deleteDir() }
  }
}
```

This is a **trusted release job**, not a permission design for arbitrary multibranch PR execution. Run publication only after the repository/job policy admits the revision. It intentionally stops at publication; a protected deployment job or GitOps promotion consumes the digest. `disableConcurrentBuilds` serializes this job, not every deployment job in the organization.

The Docker build runs Maven through the supplied multi-stage Dockerfile. Image tags based on commit are easy to correlate, but enforce immutability and resolve the digest; a commit tag can still be overwritten in a mutable registry.

### 25.3 Azure Jenkinsfile variation

Select a trusted Azure-hosted agent, set Azure/ACR parameters and call `publish_azure.sh` after the same candidate build. That script calls managed-identity login and ACR login before push. Do not carry cached Azure CLI sessions from one job to the next: use a job-specific `AZURE_CONFIG_DIR` and clean it.

If a deployment is part of Jenkins, use a distinct protected job with a release ID/digest input drawn from an approved artifact. Avoid asking a production deploy job to check out and execute arbitrary scripts from an untrusted branch. The release's deployment logic is itself privileged code.

### 25.4 Plugin credentials versus native CLI identity

The Pipeline AWS Steps plugin provides operations such as `withAWS` and role assumption. Credential lookup can occur on the controller or node depending on configuration; inspect `useNode` and global settings for the installed plugin. Do not assume the agent's instance role is used when the plugin is resolving controller credentials. See [Pipeline AWS Steps](https://plugins.jenkins.io/pipeline-aws/).

For generic secret binding, `withCredentials` scopes environment access but is not a sandbox against malicious build code. Prefer shell expansion inside single-quoted Groovy script strings so Groovy does not interpolate secrets into step arguments. Avoid `set -x`; masking is best-effort and cannot prevent deliberate exfiltration. See [Jenkins credentials binding](https://www.jenkins.io/doc/pipeline/steps/credentials-binding/) and [credential security](https://www.jenkins.io/doc/book/security/credentials/).

### 25.5 Agent isolation is an admission and lifecycle contract

An agent label or pool answers **where may the scheduler place this job?** It does not prove that the revision is trusted, the machine is clean or another process cannot read the credentials. Treat scheduling as one input to an admission decision and make the entire decision before checkout or secret injection.

| Gate | Evidence to require | Reject or quarantine when |
|---|---|---|
| Revision trust | Protected ref/review policy admits the exact revision and pipeline definition | A pull request can change the privileged pipeline or select its own release agent |
| Exact trust zone | Job class equals the agent pool/node class | An untrusted job can land on a privileged host, even if it does not request a secret |
| Fresh lifecycle | New single-use agent, or independently attested clean image/state | A previous build could have changed tools, hooks, caches, services or home-directory state |
| Scoped authority | Short-lived credentials are issued only after the earlier gates | Static or ambient credentials exist before admission, or outlive the job |
| Job-private paths | Workspace, temporary files and AWS/Azure/Docker configuration are job-specific | Another executor or later build can read the same OS paths |
| Exclusive capability | One security principal owns the privileged agent and socket for the lease | Concurrent jobs share an OS account, Docker socket, credential directory or deployment client state |
| Immutable handoff | Deploy consumes an approved digest/provenance record, not branch scripts | A privileged deploy checks out and executes mutable untrusted code |
| Terminal cleanup | Credentials are revoked and the agent is destroyed or quarantined with evidence | Cleanup is incomplete, times out or cannot prove all persistent state is gone |

TeamCity recommends disposable, network-protected agents, clean production checkouts and separate pools for projects with different trust boundaries. It also warns that builds on one agent are not isolated. Jenkins similarly recommends zero executors on the built-in node and separate agents, while its credentials-binding documentation warns that another executor using the same account may read environment secrets. These are lifecycle and process boundaries, not merely naming conventions. See [TeamCity security notes](https://www.jetbrains.com/help/teamcity/security-notes.html), [TeamCity agent pools](https://www.jetbrains.com/help/teamcity/configuring-agent-pools.html), [Jenkins controller isolation](https://www.jenkins.io/doc/book/security/controller-isolation/) and [Jenkins agents](https://www.jenkins.io/doc/book/using/using-agents/).

#### Four admission examples

1. **Untrusted pull request asks for `trusted-release`.** The requested label matches a privileged node, but the revision and pipeline definition are not admitted. Reject before checkout; a label chosen by job code cannot grant trust.
2. **Protected release uses a new one-shot agent.** The exact revision is approved, the agent is in the matching privileged zone, its workspace/configuration paths are private, no other executor shares its identity or socket, and credentials are minted only after admission. Allow the lease, then destroy the agent after revocation.
3. **Correct label, dirty prior state.** A trusted job finds cached cloud sessions, a modified tool or an unexplained daemon from an earlier build. Quarantine the agent. A clean source checkout deletes the checkout directory; it does not establish that the operating-system account, home directory or services are clean.
4. **Two privileged jobs share an OS account.** Both revisions are trusted, but they overlap on the same Docker socket and credential/configuration paths. Reject or serialize at the resource boundary. Jenkins `disableConcurrentBuilds()` serializes one job definition; it does not prove organization-wide exclusivity.

```mermaid
flowchart TD
    J[Exact revision and pipeline] --> T{Trusted for requested action?}
    T -- no --> R[Reject before checkout]
    T -- yes --> Z{Exact agent trust zone?}
    Z -- no --> R
    Z -- yes --> F{Fresh and exclusive lease?}
    F -- no --> Q[Quarantine or replace agent]
    F -- yes --> C[Mint short-lived credentials]
    C --> X[Run, revoke and destroy]
```

#### First-failed-gate trace

Evaluate the gates in a fixed order so the decision has one actionable cause. Do not "repair" a later gate while an earlier trust boundary is still false.

| Step | Protected release on fresh one-shot agent | Pull request requesting privileged label | Dirty privileged agent |
|---:|---|---|---|
| 1. exact zone | Pass: privileged job and agent match | Fail: review job requested privileged zone | Pass |
| 2. trusted revision/pipeline | Pass | Not evaluated | Pass |
| 3. fresh lifecycle | Pass: newly provisioned | Not evaluated | Fail: prior state not attested |
| 4. private paths and exclusive capability | Pass | Not evaluated | Not evaluated |
| 5. credential timing | Mint after admission | Never mint | Never mint |
| Result | `ALLOW` | `REJECT` | `QUARANTINE` |

```mermaid
stateDiagram-v2
    [*] --> Fresh: provision and attest
    Fresh --> Leased: admit exact job
    Leased --> Dirty: job starts
    Dirty --> Destroyed: revoke and terminate
    Dirty --> Quarantined: cleanup uncertain
    Quarantined --> Destroyed: preserve evidence, replace
    Destroyed --> [*]
```

The companion [`AgentIsolationAdmissionContracts.java`](AgentIsolationAdmissionContracts.java) makes the ordering executable. It requires an exact trust-zone match, a fresh agent, a protected revision for privileged work, private paths, exclusive identity/capability ownership, delayed credential issuance and an immutable deploy input. Four named examples and 20,000 seeded cases compare the implementation with an independent first-failed-gate oracle.

**Proof sketch.** Credentials cannot reach a rejected job because issuance occurs only after every admission predicate. Exact zone equality prevents a low-trust job from using a high-capability host. Freshness plus exclusive ownership removes the specified cross-job read/write paths during the lease. Destruction after revocation prevents this lease from authorizing the next one. Therefore an allowed privileged job has the required revision, agent state and authority for the bounded lease.

**Boundary.** The model cannot prove that the base image, hypervisor, plugin, controller or credential issuer is uncompromised. A clean checkout is useful but does not clean arbitrary host state. Long-lived agents need additional attestation and reimaging controls; if those controls cannot establish freshness, fail closed and replace the agent. Keep evidence of the exact revision, policy result, agent identity/image, credential session, artifact digest and terminal disposition.

## 26. Practical publisher/deployer scripts and their contracts

The companion `delivery/` directory contains four executable Bash scripts. They require pre-provisioned resources and trusted runner identities. They are syntax-checked locally, not cloud-executed. Run them first in a disposable environment after filling the documented parameters.

| Script | Input contract | Output | Deliberate boundary |
|---|---|---|---|
| `publish_aws.sh` | Local candidate image, region/account/repository/tag, working AWS identity | `release-image.txt` with ECR digest reference | Does not create IAM roles or registry |
| `publish_azure.sh` | Local candidate image, managed identity, subscription and ACR parameters | ACR digest reference | Assumes Azure VM identity assignment |
| `deploy_eks.sh` | Approved digest, cluster, namespace, Deployment/container | Rollout observation | Does not bootstrap namespace/RBAC |
| `deploy_aks.sh` | Approved digest, Azure identity and cluster parameters | Rollout observation | Uses user kubeconfig, not admin bypass |

The separation permits a release manager or GitOps controller to approve an immutable object rather than rebuilding source during deployment. The scripts validate basic input shapes and isolate credential/configuration files, but organization-specific policy must also verify registry allowlists, provenance, signatures, environment approvals and schema/index compatibility.

### 26.1 Promotion messages

```json
{
  "release_id": "atlas-42",
  "source_revision": "COMMIT_SHA",
  "image": "registry.example.com/atlas@sha256:VERIFIED_DIGEST",
  "prompt_version": "rollback-v4",
  "index_contract": "embedding-generation-g17",
  "evaluation_revision": "eval-2026-09-17",
  "target_environment": "production"
}
```

Sign or otherwise protect the release record according to your delivery system. A digest proves content identity; it does not prove that the artifact passed evaluation or that the requesting user may deploy it.

### 26.2 Rollback and concurrent releases

Two deployment jobs can race even if each script is correct. Use an environment-level lock or a GitOps source-of-truth workflow. Before promotion, check the expected current release, and record the transition. An older slow build must not overwrite a newer approved deployment accidentally.

After a timeout, query the actual Deployment state before retrying or rolling back. The API update might have succeeded while the client lost its response. Reapplying the same digest is usually convergent, but schema migrations, hooks and external side effects may not be. Keep those operations separately idempotent and observable.

> **Teaching addition — treat promotion as compare-and-set.** A release is a state transition from an expected immutable record to a new immutable record. The deployer must not write `next` merely because it once read `expected`; it must prove that `expected` is still current at the atomic update point. GitOps implements the same idea through a reviewed source-of-truth commit. Kubernetes documents that image tags can move while digests are immutable, so the release record must pin the digest rather than rely on `latest` or a mutable release tag. See [Kubernetes image names and digests](https://kubernetes.io/docs/concepts/containers/images/).

#### Four release races

| Situation | Expected current | Observed current | Result |
|---|---|---|---|
| Normal promotion | `d17` | `d17` | Atomically install `d18`. |
| Duplicate retry after lost response | `d17` | Exact `d18` record | Report already applied; do not rerun hooks. |
| Slow older build | `d17` | `d18` | Conflict; never overwrite with `d16`. |
| Rollback | `d18` | `d18` | Install the complete approved `d17` record, not merely its image tag. |

```mermaid
sequenceDiagram
    participant A as Release A
    participant L as Atomic release ledger
    participant B as Release B
    A->>L: CAS expected d17 to d18
    B->>L: CAS expected d17 to d19
    L-->>A: Applied
    L-->>B: Conflict: current is d18
    B->>L: Read d18 and require a new approval
```

#### Executable Java 17 release ledger

```java
// file: ReleaseLedgerDemo.java
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ReleaseLedgerDemo {
    record Release(String id, String imageDigest, String promptVersion, String indexGeneration) {
        Release {
            if (id == null || id.isBlank() || imageDigest == null || !imageDigest.startsWith("sha256:"))
                throw new IllegalArgumentException("complete immutable release required");
        }
    }
    enum Result { APPLIED, ALREADY_APPLIED, CONFLICT }

    static final class Ledger {
        private final AtomicReference<Release> current;
        Ledger(Release initial) { current = new AtomicReference<>(initial); }
        Release current() { return current.get(); }

        Result promote(String expectedDigest, Release next) {
            for (;;) {
                Release observed = current.get();
                if (observed.equals(next)) return Result.ALREADY_APPLIED;
                if (!observed.imageDigest().equals(expectedDigest)) return Result.CONFLICT;
                if (current.compareAndSet(observed, next)) return Result.APPLIED;
            }
        }
    }

    static Release release(String id, int n) {
        return new Release(id, "sha256:d" + n, "prompt-" + n, "index-" + n);
    }

    public static void main(String[] args) throws Exception {
        Release r17 = release("atlas-17", 17), r18 = release("atlas-18", 18), r19 = release("atlas-19", 19);
        Ledger retry = new Ledger(r17);
        if (retry.promote(r17.imageDigest(), r18) != Result.APPLIED) throw new AssertionError();
        if (retry.promote(r17.imageDigest(), r18) != Result.ALREADY_APPLIED) throw new AssertionError();

        Ledger race = new Ledger(r17);
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger applied = new AtomicInteger(), conflicts = new AtomicInteger();
        Thread a = new Thread(() -> runPromotion(race, r17.imageDigest(), r18, start, applied, conflicts));
        Thread b = new Thread(() -> runPromotion(race, r17.imageDigest(), r19, start, applied, conflicts));
        a.start(); b.start(); start.countDown(); a.join(); b.join();
        if (applied.get() != 1 || conflicts.get() != 1) throw new AssertionError("race was not fenced");

        Release winner = race.current();
        if (race.promote(winner.imageDigest(), r17) != Result.APPLIED || !race.current().equals(r17))
            throw new AssertionError("exact rollback failed");

        Random random = new Random(20261008L);
        for (int i = 0; i < 10_000; i++) {
            Ledger ledger = new Ledger(release("current-" + i, i + 100));
            String stale = "sha256:d" + random.nextInt(100);
            if (ledger.promote(stale, release("stale-" + i, i + 20_000)) != Result.CONFLICT)
                throw new AssertionError("stale writer accepted");
        }
        System.out.println("Release checks passed: retry + two-writer race + rollback + 10,000 stale writers");
    }

    static void runPromotion(Ledger ledger, String expected, Release next, CountDownLatch start,
                             AtomicInteger applied, AtomicInteger conflicts) {
        try { start.await(); } catch (InterruptedException e) { throw new RuntimeException(e); }
        Result result = ledger.promote(expected, next);
        if (result == Result.APPLIED) applied.incrementAndGet();
        else if (result == Result.CONFLICT) conflicts.incrementAndGet();
        else throw new AssertionError("different candidate cannot already be applied");
    }
}
```

**Invariant and proof.** `AtomicReference.compareAndSet` changes the ledger only if the exact record read by this attempt is still current. Before attempting it, the method requires the observed digest to equal the caller's expected digest. Consequently, once one racer changes the state, a competitor with the old expectation cannot overwrite it. Equality with `next` is checked first, making a retry after a lost success response idempotent.

**Derived cost.** Each uncontended promotion performs O(1) record/reference operations plus O(d) digest comparison for digest length `d`; it retains O(1) records. A persistent implementation also pays storage consensus/transaction latency and writes O(r) bytes for a release record of size `r`. Returning or auditing the record costs O(r), which must not be omitted from an end-to-end estimate.

**Boundaries and common errors:** an in-memory CAS is a teaching model, not a distributed lock; use a transactional row version, conditional object write or Git commit precondition across processes. The release record must include prompt/index/schema compatibility, approval and provenance references. Never rebuild during rollback, resolve a mutable tag after approval, treat a client timeout as definite failure, or retry non-idempotent database/hooks without an operation key and outcome reconciliation.

### 26.3 Complete publisher and deployer implementations

The shared helper contains input checks, the exact repository allowlist and the rollout operation. The Azure examples deliberately use a user-assigned managed identity on an Azure VM agent. The AWS examples use the configured provider chain. Neither silently falls back to an administrator credential.

```bash
#!/usr/bin/env bash
# Sourced helpers. Intended for trusted, isolated Linux release agents.
set -euo pipefail
umask 077

require_env() {
  local name
  for name in "$@"; do
    [[ -n "${!name:-}" ]] || { printf 'Missing variable: %s\n' "$name" >&2; exit 2; }
  done
}

require_tools() {
  local tool
  for tool in "$@"; do command -v "$tool" >/dev/null || exit 2; done
}

valid_tag() {
  [[ "$1" =~ ^[a-zA-Z0-9_][a-zA-Z0-9_.-]{0,127}$ ]] || {
    printf 'Invalid image tag\n' >&2; exit 2;
  }
}

valid_repository() {
  [[ "$1" =~ ^[a-z0-9]+([._/-][a-z0-9]+)*$ ]] || {
    printf 'Repository must use the supported lowercase path form\n' >&2; exit 2;
  }
}

read_approved_image() {
  require_env APPROVED_REPOSITORY
  local release_file="${RELEASE_FILE:-release-image.txt}"
  IMAGE=$(cat -- "$release_file")
  [[ "$IMAGE" =~ ^[a-z0-9][a-z0-9./:_-]*@sha256:[a-f0-9]{64}$ ]] || {
    printf 'Expected one immutable image digest reference\n' >&2; exit 2;
  }
  [[ "${IMAGE%@*}" == "$APPROVED_REPOSITORY" ]] || {
    printf 'Image repository is outside the configured allowlist\n' >&2; exit 2;
  }
  # APPROVED_REPOSITORY comes from protected deployment config, not PR input.
}

deploy_image() {
  require_env NAMESPACE DEPLOYMENT CONTAINER
  kubectl auth can-i patch deployments.apps --namespace "$NAMESPACE" >/dev/null
  kubectl set image "deployment/$DEPLOYMENT" "$CONTAINER=$IMAGE" --namespace "$NAMESPACE"
  kubectl rollout status "deployment/$DEPLOYMENT" --namespace "$NAMESPACE" --timeout=180s
}
```

**AWS publication:** obtain a registry password, upload the existing candidate, resolve the immutable digest and produce a release artifact.

```bash
#!/usr/bin/env bash
set -euo pipefail
source "$(dirname -- "${BASH_SOURCE[0]}")/common.sh"
require_env AWS_REGION AWS_ACCOUNT_ID ECR_REPOSITORY LOCAL_IMAGE IMAGE_TAG
require_tools aws docker mktemp
[[ "$AWS_ACCOUNT_ID" =~ ^[0-9]{12}$ ]] || exit 2
[[ "$AWS_REGION" =~ ^[a-z]{2}-[a-z]+-[0-9]+$ ]] || exit 2
valid_tag "$IMAGE_TAG"
valid_repository "$ECR_REPOSITORY"
TASK_TMP=$(mktemp -d)
trap 'rm -rf -- "$TASK_TMP"' EXIT
export DOCKER_CONFIG="$TASK_TMP/docker"
mkdir -p "$DOCKER_CONFIG"
export AWS_PAGER=""
# Commercial AWS partition example; adapt endpoints for other partitions.
REGISTRY="$AWS_ACCOUNT_ID.dkr.ecr.$AWS_REGION.amazonaws.com"
REMOTE_IMAGE="$REGISTRY/$ECR_REPOSITORY:$IMAGE_TAG"
aws ecr get-login-password --region "$AWS_REGION" |
  docker login --username AWS --password-stdin "$REGISTRY"
docker tag "$LOCAL_IMAGE" "$REMOTE_IMAGE"
docker push "$REMOTE_IMAGE"
DIGEST=$(aws ecr describe-images --region "$AWS_REGION" \
  --registry-id "$AWS_ACCOUNT_ID" --repository-name "$ECR_REPOSITORY" \
  --image-ids "imageTag=$IMAGE_TAG" --query 'imageDetails[0].imageDigest' --output text)
[[ "$DIGEST" =~ ^sha256:[a-f0-9]{64}$ ]] || exit 3
# Registry tag immutability is a prerequisite for resolving this tag safely.
printf '%s@%s\n' "$REGISTRY/$ECR_REPOSITORY" "$DIGEST" > release-image.txt
printf 'Published immutable reference to release-image.txt\n'
```

**Azure publication:** isolate the CLI session, authenticate with the VM identity, verify the registry hostname, push and resolve the digest. Registry metadata read and image metadata read are prerequisites in addition to push.

```bash
#!/usr/bin/env bash
set -euo pipefail
source "$(dirname -- "${BASH_SOURCE[0]}")/common.sh"
require_env AZURE_CLIENT_ID AZURE_SUBSCRIPTION_ID ACR_NAME ACR_LOGIN_SERVER ACR_REPOSITORY LOCAL_IMAGE IMAGE_TAG
require_tools az docker mktemp
[[ "$ACR_NAME" =~ ^[a-zA-Z0-9]{5,50}$ ]] || exit 2
[[ "$ACR_LOGIN_SERVER" =~ ^[a-z0-9.-]+\.azurecr\.io$ ]] || exit 2
valid_tag "$IMAGE_TAG"
valid_repository "$ACR_REPOSITORY"
TASK_TMP=$(mktemp -d)
trap 'rm -rf -- "$TASK_TMP"' EXIT
export DOCKER_CONFIG="$TASK_TMP/docker"
export AZURE_CONFIG_DIR="$TASK_TMP/azure"
mkdir -p "$DOCKER_CONFIG" "$AZURE_CONFIG_DIR"
# User-assigned managed identity attached to this trusted Azure VM agent.
az login --identity --client-id "$AZURE_CLIENT_ID" --output none --only-show-errors
az account set --subscription "$AZURE_SUBSCRIPTION_ID"
ACTUAL_SERVER=$(az acr show --name "$ACR_NAME" --query loginServer --output tsv)
[[ "$ACTUAL_SERVER" == "$ACR_LOGIN_SERVER" ]] || exit 3
az acr login --name "$ACR_NAME" --only-show-errors
REMOTE_IMAGE="$ACR_LOGIN_SERVER/$ACR_REPOSITORY:$IMAGE_TAG"
docker tag "$LOCAL_IMAGE" "$REMOTE_IMAGE"
docker push "$REMOTE_IMAGE"
DIGEST=$(az acr repository show --name "$ACR_NAME" \
  --image "$ACR_REPOSITORY:$IMAGE_TAG" --query digest --output tsv)
[[ "$DIGEST" =~ ^sha256:[a-f0-9]{64}$ ]] || exit 3
# Enforce unique, non-overwritable release tags through registry/release policy.
printf '%s@%s\n' "$ACR_LOGIN_SERVER/$ACR_REPOSITORY" "$DIGEST" > release-image.txt
printf 'Published immutable reference to release-image.txt\n'
```

**EKS deployment:** discover the cluster using the configured deployment identity, create an isolated kubeconfig, enforce the configured repository and observe the update.

```bash
#!/usr/bin/env bash
set -euo pipefail
source "$(dirname -- "${BASH_SOURCE[0]}")/common.sh"
require_env AWS_REGION EKS_CLUSTER NAMESPACE DEPLOYMENT CONTAINER
require_tools aws kubectl mktemp
read_approved_image
TASK_TMP=$(mktemp -d)
trap 'rm -rf -- "$TASK_TMP"' EXIT
export KUBECONFIG="$TASK_TMP/kubeconfig"
export AWS_PAGER=""
# Existing AWS provider chain must resolve to the protected deployment role.
aws eks update-kubeconfig --region "$AWS_REGION" --name "$EKS_CLUSTER" \
  --kubeconfig "$KUBECONFIG" >/dev/null
deploy_image
```

**AKS deployment:** log in as the deployment VM identity, obtain non-admin kubeconfig, use the Azure CLI token flow through kubelogin, then update and observe the workload.

```bash
#!/usr/bin/env bash
set -euo pipefail
source "$(dirname -- "${BASH_SOURCE[0]}")/common.sh"
require_env AZURE_CLIENT_ID AZURE_SUBSCRIPTION_ID AKS_RESOURCE_GROUP AKS_CLUSTER NAMESPACE DEPLOYMENT CONTAINER
require_tools az kubelogin kubectl mktemp
read_approved_image
TASK_TMP=$(mktemp -d)
trap 'rm -rf -- "$TASK_TMP"' EXIT
export AZURE_CONFIG_DIR="$TASK_TMP/azure"
export KUBECONFIG="$TASK_TMP/kubeconfig"
mkdir -p "$AZURE_CONFIG_DIR"
az login --identity --client-id "$AZURE_CLIENT_ID" --output none --only-show-errors
az account set --subscription "$AZURE_SUBSCRIPTION_ID"
# Managed Entra integration is assumed. Never request --admin here.
az aks get-credentials --resource-group "$AKS_RESOURCE_GROUP" --name "$AKS_CLUSTER" \
  --file "$KUBECONFIG" --overwrite-existing --only-show-errors
kubelogin convert-kubeconfig -l azurecli
deploy_image
```

The scripts resolve a tag immediately after pushing. This requires protected, non-overwritable release tags and no conflicting publishers; otherwise another writer could change the tag before resolution. A stronger artifact workflow records the pushed manifest digest directly and verifies the release signature/provenance. Repository allowlisting in these examples does not replace that verification. The ACR metadata command is documented in [Azure CLI repository operations](https://learn.microsoft.com/en-us/cli/azure/acr/repository?view=azure-cli-latest#az-acr-repository-show).

## 27. Alternatives with concrete integration choices

### 27.1 GitHub Actions

Use the workflow's OIDC token capability to authenticate to AWS or Azure without storing a long-lived cloud secret. The important distinction is **token minting versus cloud authorization**: `id-token: write` lets a job request a GitHub-signed token, but the cloud trust policy independently decides whether that token may enter a role. A correctly signed token with an over-broad subject condition is still an authorization defect.

> **Teaching addition — make federation an exact admission contract.** The production job must satisfy every gate: minimal workflow permissions; exact issuer and audience; an exact permitted subject; stable repository/workflow identity when the provider supports those claims; a protected environment; reviewed full-SHA action dependencies; and the expected cloud account after exchange. Deny on the first failed gate. Do not “fix” a subject mismatch by widening it to `repo:ORG/*`.

#### Requirements and four decisions

| # | Request / evidence | Decision | Why |
|---:|---|---|---|
| 1 | Legacy subject `repo:octo-org/atlas:environment:production`, protected environment, exact audience and reviewed workflow | Allow federation | Every configured gate matches. |
| 2 | Immutable subject `repo:octo-org@123456/atlas@456789:environment:production` for a repository using immutable claims | Allow federation | The trust policy was migrated to the repository's actual subject format. |
| 3 | Same repository but `ref:refs/heads/feature` instead of the production-environment subject | Deny: subject mismatch | A valid token from an unapproved context must not publish. |
| 4 | Correct claims but the GitHub environment has no required reviewer/deployment-branch protection | Deny: environment unprotected | Claim matching does not replace the release approval boundary. |

Repositories created after 15 July 2026 use GitHub's immutable default subject format containing owner and repository IDs; older repositories retain the earlier format unless they opt in. A rename or transfer can therefore require a trust-policy migration. Inspect the repository's actual OIDC configuration and token claims before changing the cloud policy—do not guess which format applies. If a reusable workflow is the trusted release implementation, constrain `job_workflow_ref` as well as the repository/environment identity where the provider's condition keys support it.

```mermaid
flowchart TD
    P[Minimal job permissions] --> C{Exact token claims?}
    C -->|No| D[Deny federation]
    C -->|Yes| E{Protected environment and pinned actions?}
    E -->|No| D
    E -->|Yes| S[Exchange for short-lived role credentials]
    S --> A{Expected AWS account?}
    A -->|No| D
    A -->|Yes| R[Publish immutable release evidence]
```

#### Claim-to-credential trace

| Step | Evidence to record | Failure meaning |
|---:|---|---|
| 1 | Job has `contents: read` and `id-token: write`, without unrelated write permissions | Workflow permission design is too broad or cannot mint a token. |
| 2 | JWT issuer, audience, subject, repository ID and reusable-workflow identity | The token is authentic but not from the admitted workload, or is for another audience. |
| 3 | IAM trust policy matches the exact tenancy claim and returns temporary credentials | Trust entry failed; ECR permissions cannot repair an `AssumeRoleWithWebIdentity` denial. |
| 4 | `GetCallerIdentity` / action account guard returns account `111122223333` | Credentials resolved, but for the wrong account. Stop before publication. |
| 5 | Audit session name maps to the workflow run; artifact output is an immutable digest | Identity succeeded; artifact provenance and release authorization still need their own gates. |

```mermaid
sequenceDiagram
    participant J as GitHub job
    participant O as GitHub OIDC
    participant S as AWS STS
    participant R as Registry
    J->>O: Request token for STS audience
    O-->>J: Signed JWT with workload claims
    J->>S: AssumeRoleWithWebIdentity
    S->>S: Match issuer, audience and exact subject
    S-->>J: Short-lived credentials
    J->>S: GetCallerIdentity
    S-->>J: Expected account ID
    J->>R: Publish and resolve immutable digest
```

The workflow below is a **shape**, not a copy-paste release. Replace both action placeholders with reviewed full commit SHAs. Keep `id-token: write` at the job that needs federation, use an environment whose protection rules match the trust subject, and fail if the credentials resolve outside the intended account.

```yaml
jobs:
  publish:
    permissions:
      contents: read
      id-token: write
    runs-on: ubuntu-latest
    environment: production
    steps:
      - uses: actions/checkout@REVIEWED_FULL_COMMIT_SHA
      - uses: aws-actions/configure-aws-credentials@REVIEWED_FULL_COMMIT_SHA
        with:
          role-to-assume: arn:aws:iam::111122223333:role/AtlasReleaseRole
          aws-region: us-east-1
          role-session-name: release-${{ github.run_id }}
          allowed-account-ids: "111122223333"
      - run: aws sts get-caller-identity
```

The executable [GitHub OIDC trust contract](GitHubOidcTrustContracts.java) models ten ordered gates, accepts both explicitly configured legacy and immutable production subjects, and rejects the earliest mismatch. It is intentionally stricter than signature validation alone.

**Invariant and proof.** Admission returns `ALLOW` only after every predicate is true. Each denied request returns at the first false predicate, so no later evidence can mask a missing token permission, wrong issuer/audience/subject, wrong repository or reusable workflow, unprotected environment, mutable action reference or wrong resolved account. Conversely, when all predicates match the reviewed policy, the model admits that exact workload context. The model cannot prove runner integrity or cloud-role least privilege; those remain separate controls.

**Cost and boundaries.** A fixed policy evaluates O(1) claims and retains O(s) bytes for the exact allowed subject strings. Real JWT signature validation and STS issuance belong to GitHub and AWS, not application code. Never log the JWT or temporary credentials. Treat `sub`, `repository_id` and `job_workflow_ref` as token evidence, environment protection as repository policy, full-SHA pinning as dependency integrity, and account verification as post-exchange evidence—none substitutes for another.

**Current primary references (verified 17 December 2026):**

- [GitHub: Configuring OpenID Connect in Amazon Web Services](https://docs.github.com/en/actions/how-tos/secure-your-work/security-harden-deployments/oidc-in-aws) — audience, exact subject conditions, environment subjects and protection rules.
- [GitHub: OpenID Connect reference](https://docs.github.com/en/actions/reference/security/oidc) — immutable subjects, repository claims and reusable-workflow claim customization.
- [AWS IAM: Create a role for OIDC federation](https://docs.aws.amazon.com/IAM/latest/UserGuide/id_roles_create_for-idp_oidc.html) — required GitHub tenancy controls and narrow `sub` conditions.
- [Official configure-aws-credentials action](https://github.com/aws-actions/configure-aws-credentials) — OIDC exchange, run-linked session names and `allowed-account-ids`.

**Source boundary.** The confirmed standalone Library HTML remained SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only source Section 27.1 at direct lines 1312–1329 (section SHA-256 `7ece2db02350630019330ff409a4f59a1e4b1506c005ab1d8451b4d2a265d389`) was selected. Its identity-setup example was retained as the requirements baseline; the claim gates, 2026 immutable-subject migration, examples, traces, proof and executable contract are repository-authored enrichment rather than a duplicate guide.

### 27.2 Azure Pipelines

An Azure Resource Manager service connection configured for workload identity federation supplies a workload identity to an Azure task without storing a client secret in YAML. The service connection name is only a reference: the protected-resource authorization, approvals/checks, federated credential and Azure role assignments provide the actual authority.

> **Teaching addition — admit the connection, workload and result separately.** A release is accepted only when the referenced connection is workload-federated, the exact pipeline may consume it, resource checks pass, issuer/subject/tenant match the reviewed federated credential, Azure role scope is no broader than approved, the task resolves the intended subscription, and the release records an immutable artifact digest. A correct connection name cannot repair a failed gate.

#### Requirements and four decisions

| # | Request / evidence | Decision | Why |
|---:|---|---|---|
| 1 | Approved production pipeline; WIF connection; exact Entra issuer, subject and tenant; scoped ACR role; expected subscription; digest recorded | Allow publication | Every admission and evidence gate matches. |
| 2 | Same YAML from a pipeline that was never authorized to use the service connection | Deny: pipeline unauthorized | The connection is a protected resource, not a project-wide ambient credential. |
| 3 | Connection policy expects the Microsoft Entra issuer, but evidence still presents the deprecated Azure DevOps issuer | Deny: issuer mismatch | Issuer migration must update both sides deliberately; widening trust is not a migration. |
| 4 | Authentication succeeds but `az account show` resolves a different subscription | Deny: subscription mismatch | A valid identity in the wrong subscription must stop before registry or cluster mutation. |

For eligible Azure public-cloud WIF connections, new connections use the Microsoft Entra issuer by default. Microsoft documents retirement of the older Azure DevOps issuer on **1 July 2027** and provides an update path for affected connections. Confirm the actual connection type and issuer in your tenant; non-public clouds and some multitenant configurations are excluded from that migration rule.

```mermaid
flowchart TD
    R[Reference ARM connection] --> P{Exact pipeline authorized?}
    P -->|No| D[Deny before task]
    P -->|Yes| C{Approvals and checks pass?}
    C -->|No| D
    C -->|Yes| F{Federated claims and Azure scope match?}
    F -->|No| D
    F -->|Yes| A[Run AzureCLI task]
    A --> V{Expected subscription and digest evidence?}
    V -->|No| D
    V -->|Yes| O[Publish release evidence]
```

#### Connection-to-publication trace

| Step | Evidence to record | Failure meaning |
|---:|---|---|
| 1 | Service connection authentication scheme is WIF; only the intended pipeline is authorized | A secret-backed or ambient connection was selected, or the resource boundary is too broad. |
| 2 | Resource-owner approvals/checks pass before the stage consumes the connection | YAML authors cannot bypass the independent release gate. |
| 3 | Federated issuer, subject and tenant equal the reviewed connection configuration | Token exchange belongs to another issuer, workload or tenant. |
| 4 | Azure role assignment is limited to the required registry/resource scope | Authentication succeeded, but authorization is broader than the release needs. |
| 5 | `az account show` returns the expected tenant and subscription before mutation | Task login resolved the wrong Azure authority boundary. |
| 6 | Push result is captured as an immutable digest and associated with the run | Identity succeeded, but artifact provenance is still incomplete. |

```mermaid
sequenceDiagram
    participant P as Azure pipeline
    participant S as ARM service connection
    participant E as Microsoft Entra ID
    participant A as Azure resource
    P->>S: Request protected connection
    S->>S: Check pipeline permission and approvals
    S->>E: Exchange federated workload assertion
    E-->>S: Short-lived Azure access token
    S-->>P: Authenticated AzureCLI context
    P->>P: Verify tenant and subscription
    P->>A: Publish within approved role scope
    A-->>P: Immutable artifact digest
```

The YAML remains intentionally small. `AzureCLI@2` performs login using the named ARM connection. Keep `addSpnToEnvironment` off unless a script truly needs the exposed identity fields/token, retain the task's isolated CLI configuration, and rely on exit codes rather than failing on every stderr line.

```yaml
steps:
  - task: AzureCLI@2
    inputs:
      azureSubscription: atlas-release-federated
      scriptType: bash
      scriptLocation: inlineScript
      inlineScript: |
        set -euo pipefail
        test "$(az account show --query tenantId -o tsv)" = "$EXPECTED_TENANT_ID"
        test "$(az account show --query id -o tsv)" = "$EXPECTED_SUBSCRIPTION_ID"
        az acr login --name "$ACR_NAME"
        # Push by immutable release identity, then record the returned manifest digest.
    env:
      ACR_NAME: exampleacr
      EXPECTED_TENANT_ID: tenant-7
      EXPECTED_SUBSCRIPTION_ID: subscription-9
```

Do not call a VM-managed-identity login script inside this task unless managed identity is deliberately the selected and documented authentication path. The task owns login for its ARM service connection; the script owns post-login evidence and publication. A display name copied into another project does not carry the original connection, permissions, checks, federated credential or role assignments.

The executable [Azure Pipelines federation contract](AzurePipelineFederationContracts.java) models ten ordered gates and returns the first failed boundary. It deliberately treats authentication, authorization, post-login subscription evidence and artifact evidence as separate facts.

**Invariant and proof.** `ALLOW` is returned only after all ten gates pass. Every denial returns at the first false predicate, so a later successful login, subscription check or digest cannot mask an unauthorized pipeline, failed approval, mismatched claim or broad role. Conversely, evidence matching the complete reviewed policy reaches `ALLOW`. The model does not verify a real JWT signature, Azure role assignment or registry digest; Microsoft Entra, Azure Resource Manager and the registry own those production facts.

**Complexity and boundaries.** A fixed policy evaluates O(1) gates and stores O(s) bytes for the exact connection and identity strings. Avoid `Grant access permission to all pipelines` unless that broad authorization is explicitly reviewed. Checks are administered on the protected resource rather than in YAML, so a pipeline edit cannot remove them. Never log a federated token or enable identity exposure merely for debugging.

**Current primary references (verified 18 December 2026):**

- [Azure Resource Manager service connections](https://learn.microsoft.com/en-us/azure/devops/pipelines/library/connect-to-azure?view=azure-devops) — WIF recommendation, issuer transition and conversion constraints.
- [Azure Pipelines service connections](https://learn.microsoft.com/en-us/azure/devops/pipelines/library/service-endpoints?tabs=yaml&view=azure-devops) — per-pipeline authorization, connection names, usage history and checks.
- [AzureCLI@2 task reference](https://learn.microsoft.com/en-us/azure/devops/pipelines/tasks/reference/azure-cli-v2?view=azure-pipelines) — ARM connection input, task-owned login and optional identity environment exposure.
- [Approvals and checks](https://learn.microsoft.com/en-us/azure/devops/pipelines/process/approvals?view=azure-devops) — resource-owner gates outside pipeline YAML.

**Source boundary.** The confirmed standalone Library HTML remained 194,744 bytes at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only Section 27.2 at direct lines 1330–1345 (section SHA-256 `273fdaa55559186cdc4e240d444e5c8e412ce309dc32736c76f20f21f44db897`) was selected. Its WIF service-connection baseline and `AzureCLI@2` shape were retained; the exact admission gates, four decisions, issuer-migration warning, traces, proof and executable contract are repository-authored enrichment.

### 27.3 GitLab CI

GitLab jobs can request OIDC ID tokens with an audience configured for the cloud trust relationship. AWS STS validates the registered issuer plus the role's claim conditions before returning temporary credentials. The `id_tokens` keyword is the supported interface; `CI_JOB_JWT` and `CI_JOB_JWT_V2` were removed in GitLab 17.0. A token is authentication evidence, not permission to publish.

> **Teaching addition — bind the release to stable project identity and post-exchange evidence.** A production job is admitted only when the exact issuer, audience and subject match; GitLab.com stable `namespace_id` and `project_id` conditions match; the ref, environment, pipeline source and runner are approved; the requested AWS role and resolved account are expected; and publication records an immutable digest. Deny on the first failed boundary.

#### Requirements and four decisions

| # | Request / evidence | Decision | Why |
|---:|---|---|---|
| 1 | GitLab.com project `67890` in namespace `12345`; protected `main`; push pipeline; protected production environment and runner; exact STS audience/subject; approved role; expected account; digest recorded | Allow publication | Every workload, execution and result gate matches. |
| 2 | The same job requests `aud: https://gitlab.com`, while the IAM provider and trust policy require `sts.amazonaws.com` | Deny: audience mismatch | A valid token for another audience is not an STS credential request. |
| 3 | Path-based subject still says `mygroup/atlas`, but `project_id` is `99117` instead of `67890` | Deny: project ID mismatch | A familiar path cannot replace stable project identity on GitLab.com. |
| 4 | Claims match, but an unprotected merge-request ref reaches an unprotected runner | Deny: ref unprotected | Privileged execution must not be reachable from untrusted change code. |

GitLab.com and self-managed GitLab do not expose identical AWS condition keys. GitLab.com supports AWS trust conditions including stable `namespace_id` and `project_id`; self-managed and Dedicated deployments use the provider's supported `sub` and `aud` conditions. Do not copy a GitLab.com trust policy into a self-managed issuer and assume unsupported keys are enforced. If paths may be renamed or projects transferred, prefer stable identifiers where the provider supports them and treat an intentional namespace transfer as a trust-policy change.

```mermaid
flowchart TD
    T[Request GitLab ID token] --> C{Exact issuer, audience and project claims?}
    C -->|No| D[Deny federation]
    C -->|Yes| P{Protected ref, environment and runner?}
    P -->|No| D
    P -->|Yes| S[Exchange through AWS STS]
    S --> A{Expected role and account?}
    A -->|No| D
    A -->|Yes| R[Publish and record immutable digest]
```

#### Claim-to-publication trace

| Step | Evidence to record | Failure meaning |
|---:|---|---|
| 1 | The job explicitly requests one ID token with the reviewed STS audience | A legacy/ambient token or a token intended for another relying party was selected. |
| 2 | Issuer, subject, namespace ID, project ID, protected-ref flag and pipeline source match policy | The JWT may be authentic, but it belongs to another project or execution context. |
| 3 | Production environment and runner are protected; untrusted merge-request code cannot enter this job | Correct claims are executing on an unapproved or reusable privileged compute boundary. |
| 4 | STS accepts only the approved role; session name identifies project and pipeline | Trust entry succeeded for the intended deployment authority and is auditable. |
| 5 | `aws sts get-caller-identity` returns account `111122223333` | Credentials are valid but resolved to the wrong AWS account. Stop before mutation. |
| 6 | Registry publication returns an immutable digest linked to the pipeline/release record | Federation succeeded, but artifact identity and replay-safe release evidence are incomplete. |

```mermaid
sequenceDiagram
    participant J as GitLab job
    participant G as GitLab OIDC issuer
    participant S as AWS STS
    participant R as Registry
    J->>G: Request ID token for STS audience
    G-->>J: Signed JWT with project and ref claims
    J->>S: AssumeRoleWithWebIdentity
    S->>S: Verify issuer and exact trust conditions
    S-->>J: Short-lived role credentials
    J->>S: GetCallerIdentity
    S-->>J: Expected account ID
    J->>R: Publish reviewed artifact
    R-->>J: Immutable digest
```

The YAML below is a teaching shape. It requests the token only in the protected publication job, exchanges it without printing it, checks the resolved account and leaves digest capture to the registry-specific publication command. Keep role and account identifiers in reviewed configuration; do not store long-lived AWS keys as a fallback.

```yaml
publish:
  stage: release
  environment:
    name: production
  rules:
    - if: '$CI_COMMIT_BRANCH == $CI_DEFAULT_BRANCH && $CI_PIPELINE_SOURCE == "push"'
  id_tokens:
    AWS_ID_TOKEN:
      aud: sts.amazonaws.com
  script:
    - set -eu
    - test -n "${AWS_ID_TOKEN:-}"
    - |
      read -r AWS_ACCESS_KEY_ID AWS_SECRET_ACCESS_KEY AWS_SESSION_TOKEN <<EOF
      $(aws sts assume-role-with-web-identity
        --role-arn "$RELEASE_ROLE_ARN"
        --role-session-name "GitLab-${CI_PROJECT_ID}-${CI_PIPELINE_ID}"
        --web-identity-token "$AWS_ID_TOKEN"
        --duration-seconds 3600
        --query 'Credentials.[AccessKeyId,SecretAccessKey,SessionToken]'
        --output text)
      EOF
      export AWS_ACCESS_KEY_ID AWS_SECRET_ACCESS_KEY AWS_SESSION_TOKEN
    - test "$(aws sts get-caller-identity --query Account --output text)" = "$EXPECTED_AWS_ACCOUNT_ID"
    - ./publish-reviewed-artifact-and-record-digest.sh
```

The executable [GitLab OIDC admission contract](GitLabOidcAdmissionContracts.java) models fourteen ordered gates and returns the earliest failed boundary. It treats GitLab token claims, protected execution, AWS authority and artifact evidence as distinct facts.

**Invariant and proof.** `ALLOW` is returned only after all fourteen predicates pass. Every denial returns immediately at the first false predicate, so a later successful STS exchange, correct account or recorded digest cannot mask a wrong project, unprotected ref or untrusted runner. Conversely, evidence matching the complete reviewed policy reaches `ALLOW`. The model cannot validate a JWT signature, GitLab protection setting, runner host, IAM trust policy or registry digest; GitLab, AWS and the registry own those production facts.

**Complexity and boundaries.** A fixed policy evaluates O(1) gates and stores O(s) bytes for exact claim and authority strings. Never echo the ID token or exported credentials. Protected variables/runners in merge-request pipelines have additional eligibility rules and should not be treated as a general approval bypass. The shell executor has a particularly broad host boundary; isolate privileged jobs and avoid reusing untrusted workspaces. A short credential lifetime limits exposure duration but does not repair an over-broad trust policy or role.

**Current primary references (verified 18 December 2026):**

- [GitLab: Configure OIDC in AWS](https://docs.gitlab.com/ci/cloud_services/aws/) — ID-token replacement for legacy job JWTs, provider/audience setup, stable GitLab.com condition keys and STS exchange.
- [GitLab CI/CD YAML: `id_tokens`](https://docs.gitlab.com/ci/yaml/#id_tokens) — job token declaration and required audience configuration.
- [GitLab: ID token authentication](https://docs.gitlab.com/ci/secrets/id_token_authentication/) — ID-token claims, protected-ref/environment evidence and third-party authentication boundary.
- [AWS IAM and STS condition keys](https://docs.aws.amazon.com/IAM/latest/UserGuide/reference_policies_iam-condition-keys.html#condition-keys-wif) — GitLab.com OIDC claim-to-condition mapping and stable-identifier guidance.
- [GitLab runner security](https://docs.gitlab.com/runner/security/) — executor, reusable-workspace and protected-runner boundaries.

**Source boundary.** The confirmed standalone Library HTML remained 194,744 bytes at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only Section 27.3 at direct lines 1346–1356 (section SHA-256 `f2adbec02075bb780046e0e4478d79bb739ae6291249e962b48432be88dc4280`) was selected. Its `id_tokens`/audience baseline and protected-runner warning were retained; the stable-identity gates, four decisions, traces, executable contract, proof and current offering-specific boundaries are repository-authored enrichment.

### 27.4 CodeBuild, CodePipeline, Argo CD, Flux and Tekton

CodeBuild runs builds under a configured service role; its buildspec describes phases and artifacts. CodePipeline coordinates release stages. AWS-native integration can reduce external credential plumbing, but it does not prove that a build was isolated, that an image is immutable or that a production approval refers to the same pipeline execution. The service role is an authority boundary: grant the build only the dependent-service actions it needs and do not treat a broad role as convenience configuration.

Argo CD and Flux reconcile Kubernetes desired state from repositories; they complement a CI builder rather than necessarily replacing it. Tekton expresses `Task`, `Pipeline` and run objects as Kubernetes resources and can standardize in-cluster execution. These products occupy different layers. A sound design names the owner of build workers, credentials, artifact storage, desired-state review, controller scope, health observation and recovery instead of assuming that “GitOps” moves all of those duties into one product.

#### 27.4.1 Requirements: one artifact, one reviewed intent, one scoped reconciler

Use an immutable artifact digest as the join key between CI evidence and deployment intent. A tag such as `production` or `latest` can move after approval; `sha256:…` identifies the published bytes. Record the source revision, build identity, digest and provenance result with the pipeline execution. Then change the designated desired-state repository through review so that its manifest pins that same digest. A controller may reconcile only the reviewed repository, expected cluster and intended namespace under its approved identity.

The executable admission model evaluates fourteen gates in this order:

| Boundary | Required evidence | Failure meaning |
|---|---|---|
| Build input | Exact source revision | The build is not the reviewed source |
| Build authority | Expected CodeBuild role or equivalent identity | The build used unintended cloud authority |
| Build isolation | Approved isolated worker boundary | Untrusted or reusable state may have influenced the artifact |
| Artifact identity | Registry digest with the `sha256:` algorithm and 64 lowercase hex digits | A mutable tag or absent digest cannot bind later approval |
| Artifact provenance | Provenance/attestation verification succeeded under the organization policy | A digest identifies bytes but does not establish how they were built |
| Release approval | Approval is bound to this pipeline execution | A valid approval for another execution is not transferable |
| Desired-state source | Exact designated repository | A personal fork or second configuration source is not authoritative |
| Desired-state review | Required review and policy checks completed | CI must not silently self-approve production intent |
| Manifest identity | Manifest digest exactly equals the built digest | The reconciler would deploy different bytes |
| Destination cluster | Exact intended cluster | Valid intent is being aimed at the wrong control plane |
| Destination namespace | Exact intended namespace | A broad destination can cross a tenant/application boundary |
| Controller identity | Expected reconciler service account/identity | An unexpected or over-broad controller is acting |
| Reconciliation result | Observed sync and workload health meet the release policy | Desired state has not converged safely |
| Recovery source of truth | A rollback is committed/reviewed in the authoritative source | A direct cluster edit will be overwritten or leave Git lying about production |

These are teaching requirements, not claims that one vendor emits every field. CodeBuild, a registry, CodePipeline, repository protections and the GitOps controller each own different observations. Preserve their identifiers so an audit can connect them without trusting a hand-written success message.

```mermaid
sequenceDiagram
    participant B as Isolated builder
    participant R as Registry
    participant P as Release pipeline
    participant G as Desired-state repository
    participant C as GitOps controller
    participant K as Target cluster
    B->>R: Publish artifact from reviewed revision
    R-->>B: Immutable digest and provenance reference
    B->>P: Record revision, role, digest and verification
    P->>P: Bind approval to this execution
    P->>G: Propose reviewed manifest with the same digest
    G-->>C: Approved desired-state revision
    C->>K: Reconcile scoped cluster and namespace
    K-->>C: Sync and workload-health observations
    C-->>P: Correlated reconciliation result
```

The builder does not need write authority to the cluster. The controller does not need the builder's registry-push authority. The release pipeline may open a desired-state change, but repository protection should decide whether it is accepted. Separating these capabilities limits the effect of one compromised component and makes the artifact-to-intent transition visible.

#### 27.4.2 Four worked decisions and traces

Assume the policy expects source revision `4fbc37…`, `AtlasCodeBuildRole`, the platform desired-state repository, production EKS cluster, namespace `atlas-production` and the approved Argo CD controller service account.

| Case | Evidence trace | Decision |
|---|---|---|
| Reviewed production promotion | All fourteen gates match; manifest and registry both name digest `sha256:5c76…`; controller reports the reviewed revision healthy | `ALLOW` |
| Mutable artifact reference | Source and role match, but CI reports `latest` instead of a valid digest | `DENY_ARTIFACT_DIGEST_MISSING` at gate 4; later approval cannot repair missing artifact identity |
| Wrong namespace | Build, provenance, approval and desired-state review pass; destination is `default` rather than `atlas-production` | `DENY_TARGET_NAMESPACE_MISMATCH` at gate 11; a healthy sandbox/default rollout is irrelevant |
| Console rollback only | The controller reports a healthy older ReplicaSet after an operator edit, but authoritative Git still requests the failed digest | `DENY_ROLLBACK_NOT_IN_SOURCE` at gate 14; commit/review the recovery intent before calling it durable |

The first-failed-gate rule keeps diagnosis deterministic. For example, if a manifest has both the wrong digest and wrong namespace, fix the digest boundary first and re-evaluate; do not describe the later namespace result as proof that the artifact was approved.

```mermaid
flowchart TD
    A[Build reviewed revision] --> B{Digest and provenance verified?}
    B -- No --> X[Deny before promotion]
    B -- Yes --> C{Reviewed desired state pins digest?}
    C -- No --> X
    C -- Yes --> D{Scoped reconcile becomes healthy?}
    D -- Yes --> E[Allow and retain evidence]
    D -- No --> F[Commit reviewed recovery intent]
    F --> D
```

That recovery loop is deliberate. With automated sync, a direct `kubectl` or console rollback can be temporary because the controller continues comparing the cluster with the repository. Pause/recovery mechanisms differ by product and version, but the durable principle is stable: make the authoritative source describe the intended recovered state and retain the incident exception separately.

#### 27.4.3 Implementation shape

A buildspec should make the evidence hand-off explicit. The fragment below is intentionally registry-neutral: organization scripts perform the actual build, publication and provenance verification, then write a machine-readable evidence file. The commands must fail closed; never synthesize a digest from a tag or mark verification successful merely because publication succeeded.

```yaml
version: 0.2

phases:
  pre_build:
    commands:
      - set -eu
      - test -n "${CODEBUILD_RESOLVED_SOURCE_VERSION:-}"
      - ./ci/assert-approved-build-environment.sh
  build:
    commands:
      - ./ci/build-and-test.sh
      - ./ci/publish-artifact-and-write-digest.sh artifact.digest
  post_build:
    commands:
      - grep -Eq '^sha256:[0-9a-f]{64}$' artifact.digest
      - ./ci/verify-provenance.sh "$(cat artifact.digest)"
      - ./ci/write-release-evidence.sh \
          "$CODEBUILD_RESOLVED_SOURCE_VERSION" \
          "$(cat artifact.digest)" release-evidence.json

artifacts:
  files:
    - artifact.digest
    - release-evidence.json
```

CodePipeline can stop at a manual approval action, but the review URL/message and surrounding automation must identify the exact execution and evidence being approved. Approval means “this execution may advance”; it does not independently validate the container, repository change or cluster health. After approval, update the desired-state repository through its normal review path. A Kubernetes workload should pin the digest, for example:

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: atlas-api
  namespace: atlas-production
spec:
  template:
    spec:
      containers:
        - name: api
          image: 111122223333.dkr.ecr.us-east-1.amazonaws.com/atlas-api@sha256:5c76f0f83a1b9ca16cd772d44f63610a635752a33f1058db38d97385f81e4501
```

For Argo CD, use dedicated projects with explicit source and destination permissions rather than the permissive default project. For Flux image automation, understand that the controller can write selected image-policy updates back to Git; repository review and branch policy must match that chosen ownership model. For Tekton, a `PipelineRun` instantiates a pipeline on-cluster and records run/task status, but cluster placement does not automatically make a build hermetic. Workspace bindings determine whether runs share a PVC, an ephemeral `emptyDir`, credentials or configuration; scope service accounts and writable workspaces accordingly.

The executable [GitOps promotion admission contract](GitOpsPromotionAdmissionContracts.java) implements the fourteen ordered gates, four named decisions and 20,000 seeded first-failed-gate mutations. It validates an exact digest shape and equality between artifact and manifest digests; it does not contact AWS, a registry, Git, Kubernetes or a controller.

**Invariant and proof.** `ALLOW` is returned only after every predicate succeeds. Each failure returns immediately, so a healthy reconciliation cannot mask an unreviewed repository, wrong namespace or mismatched artifact. Conversely, evidence matching the complete policy reaches `ALLOW`. The proof covers the model's ordering and completeness, not the truth of external evidence; cryptographic verification, IAM evaluation, repository protection and Kubernetes health remain production-system responsibilities.

**Complexity and boundaries.** A fixed policy checks O(1) gates and stores O(s) bytes for identifiers/digests. Real reconciliation time and rollout observation are external and potentially unbounded, so use explicit timeouts and preserve the distinction between `Progressing`, `Degraded`, unreachable and denied. A digest prevents tag drift but not a malicious build. Provenance verification does not repair a broad role. A manual approval does not make a wrong target safe. A green controller condition does not prove application-level correctness unless the release policy includes suitable health and functional signals.

The selection table still helps at the ownership level:

| Choice | Strong fit | Operational cost to account for |
|---|---|---|
| TeamCity | Existing JetBrains/enterprise build-chain ecosystem | Server/agent upgrades, connection and DSL governance |
| Jenkins | Flexible established plugin/shared-library ecosystem | Controller/plugin security and agent isolation |
| GitHub Actions | GitHub-centered review and OIDC releases | Runner trust and action dependency management |
| Azure Pipelines | Azure DevOps repos and protected service connections | Connection permissions and task/runtime versions |
| GitLab CI | Integrated GitLab pipeline/registry workflow | Runner boundary and token claim design |
| AWS-native pipeline | AWS-centric deployment estate | Service-role boundaries and pipeline coupling |
| GitOps controller | Auditable declarative cluster promotion | Reconciliation ownership and emergency-change process |

**Current primary references (verified 18 December 2026):**

- [AWS CodeBuild build specification reference](https://docs.aws.amazon.com/codebuild/latest/userguide/build-spec-ref.html) — build phases, commands, artifacts and supported secret-value mappings.
- [AWS CodeBuild service role](https://docs.aws.amazon.com/codebuild/latest/userguide/setting-up-service-role.html) — dependent-service authority and least-privilege warning.
- [AWS CodePipeline manual approval actions](https://docs.aws.amazon.com/codepipeline/latest/userguide/approvals.html) — execution stop, authorized approval/rejection and failure on rejection or expiry.
- [Argo CD automated sync policy](https://argo-cd.readthedocs.io/en/latest/user-guide/auto_sync/) — desired-state reconciliation and rollback interaction under automated sync.
- [Argo CD projects](https://argo-cd.readthedocs.io/en/latest/user-guide/projects/) — explicit repository, cluster, namespace and resource permissions.
- [Flux image update automation](https://fluxcd.io/flux/components/image/imageupdateautomations/) — policy-selected manifest updates and commits back to the configured Git source.
- [Tekton PipelineRuns](https://tekton.dev/docs/pipelines/pipelineruns/) — per-execution `PipelineRun`, child task status and recorded pipeline specification.
- [Tekton Workspaces](https://tekton.dev/docs/pipelines/workspaces/) — volume, credential, shared-PVC and isolated-workspace boundaries.

**Source boundary.** The confirmed standalone Library HTML remained 194,744 bytes at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only Section 27.4 at direct lines 1357–1403 (section SHA-256 `4f6280bba4b2732a812afb1a8bda9a3c1da4045af799a9688db2b58ddb4a2bc7`) was selected. Its CodeBuild/CodePipeline, GitOps/Tekton and tool-choice baseline was retained; the fourteen-gate promotion model, four decisions, diagrams, implementation shapes, executable contract, proof and current primary-reference boundaries are repository-authored enrichment.

## 28. Troubleshooting workbook: reason from the failed boundary

### 28.1 Diagnostic contract: classify the first failed boundary

Start with the **exact failed operation**, not a broad symptom such as “deployment broken.” Record the principal, target account/region/registry/cluster/namespace, immutable artifact digest, credential expiration and the unedited error or status reason. Then test dependencies from left to right. Evidence from one boundary must not be promoted into proof of a later one: registry login proves authentication, not repository push authorization; kubeconfig retrieval proves discovery access, not Kubernetes RBAC; a completed rollout proves available replicas, not correct model/index/prompt behavior.

The workbook assumes a read-only diagnosis pass. Do not “test” a theory by granting administrator, exporting temporary credentials, disabling probes or overwriting desired state. Any repair should be the narrowest policy/configuration change at the failed boundary, followed by a fresh evaluation from that boundary.

| Source case | Last confirmed boundary | First boundary to inspect | Evidence that decides it |
|---:|---|---|---|
| 1. STS `AccessDenied` | source identity is known | source `sts:AssumeRole` permission, then target trust/conditions and explicit denies | caller ARN, target role ARN, request context and decoded denial when available |
| 2. credentials vanish after tests | an earlier temporary session worked | session expiration/acquisition timing | credential expiration and privileged-step timestamp; never persist the secret as an artifact |
| 3. ECR login works, push fails | registry authentication | repository upload/`PutImage` authorization and exact registry host | resolved principal, repository ARN, account, region and denied action |
| 4. Azure login works, ACR push fails | Microsoft Entra authentication | ACR repository authorization under the registry's permission mode | object ID, registry/repository, role or ABAC/scope-map condition and propagation state |
| 5. `get-credentials` works, `kubectl` is Forbidden | cluster discovery and client configuration | Kubernetes API authentication, then requested verb/resource/namespace authorization | API user identity plus `auth can-i`-equivalent evidence and EKS access entry or AKS/Kubernetes RBAC binding |
| 6. update works, rollout stalls | API authorization and accepted Deployment update | image pull, scheduling, startup, then readiness in that order | Deployment conditions, ReplicaSet/Pod events, container state/logs and probe result |
| 7. rollback is available but answers are wrong | workload availability | release-state compatibility outside the image | image digest plus prompt, model, index, schema/config and cache generation identifiers |

### 28.2 Four requirement-clarifying examples

| # | Observed facts | Diagnosis | Repair boundary |
|---:|---|---|---|
| 1 | caller is `build-role`; `AssumeRole` is denied; target role also lacks the expected external-ID condition | inspect source STS permission first; target trust is a later failure | add only the required call permission, re-run, then evaluate trust with the exact request context |
| 2 | ECR authorization-token request and Docker login succeed; upload fails on `ecr:PutImage` for `payments/api` | repository authorization, not authentication | grant the upload actions only on the intended repository ARN and verify account/region hostname |
| 3 | `aws eks update-kubeconfig` succeeds; API identifies the role; creating a Deployment in `payments` returns Forbidden | cluster authorization | repair the EKS access association or Kubernetes Role/RoleBinding for the exact verb, resource and namespace |
| 4 | digest-pinned Deployment reaches Available; smoke response uses index generation `g42` while release evidence requires `g43` | behavioral release-state mismatch | restore/promote the compatible index generation; another image rollback alone is insufficient |

```mermaid
flowchart TD
    A[Exact failed operation] --> B{Credential fresh and authenticated?}
    B -- No --> X[Repair identity or session boundary]
    B -- Yes --> C{Action authorized on exact target?}
    C -- No --> Y[Repair least-privilege policy or binding]
    C -- Yes --> D{Artifact starts and becomes ready?}
    D -- No --> Z[Inspect pull, schedule, startup, readiness]
    D -- Yes --> E{Behavioral generations compatible?}
    E -- No --> W[Restore complete release state]
    E -- Yes --> H[Healthy evidence chain]
```

### 28.3 Exact rollout trace

For a rollout timeout, preserve the revision and inspect one chain. Do not jump directly from “update accepted” to “probe bug.”

| Step | Evidence | Result | Next legal question |
|---:|---|---|---|
| 1 | API accepted Deployment digest `sha256:5c76…` in namespace `payments` | cluster authorization passed | did the new ReplicaSet create Pods? |
| 2 | Pod event reports `FailedScheduling: insufficient cpu` | scheduling failed | adjust measured requests/capacity; stop—the container has not started |
| 3 | after capacity repair, Pod reports `ErrImagePull: pull access denied` | image-pull boundary now fails | inspect node/workload pull identity and exact registry target |
| 4 | after pull repair, container starts but readiness `/ready` returns 503 | readiness fails | inspect application dependencies and probe contract; do not grant more registry permission |
| 5 | readiness passes and the required prompt/index generations match release evidence | rollout and behavioral state pass | retain evidence and close the incident |

```mermaid
sequenceDiagram
    participant C as CI principal
    participant K as Kubernetes API
    participant S as Scheduler
    participant N as Node and registry
    participant A as Application
    C->>K: Apply digest-pinned Deployment
    K-->>C: Authorized and accepted
    K->>S: Create pending Pod
    S-->>K: Bind only if capacity fits
    N->>N: Pull exact image with node/workload identity
    N->>A: Start container
    K->>A: Startup and readiness probes
    A-->>K: Ready only after dependencies load
```

### 28.4 Executable first-failed-boundary model

```java
static Diagnosis diagnose(Operation operation, Evidence e) {
    if (operation == Operation.ASSUME_ROLE) {
        if (!e.sourceMayAssumeRole()) return Diagnosis.SOURCE_STS_PERMISSION;
        if (!e.targetTrustAccepts()) return Diagnosis.TARGET_ROLE_TRUST;
        return Diagnosis.HEALTHY;
    }
    if (!e.sessionFresh()) return Diagnosis.SESSION_EXPIRED;
    if (operation == Operation.REGISTRY_PUSH) {
        if (!e.registryAuthenticated()) return Diagnosis.REGISTRY_AUTHENTICATION;
        if (!e.registryAuthorized()) return Diagnosis.REGISTRY_AUTHORIZATION;
        return Diagnosis.HEALTHY;
    }
    if (!e.clusterAuthenticated()) return Diagnosis.CLUSTER_AUTHENTICATION;
    if (!e.clusterAuthorized()) return Diagnosis.CLUSTER_AUTHORIZATION;
    if (operation == Operation.KUBECTL_WRITE) return Diagnosis.HEALTHY;
    if (!e.imagePulled()) return Diagnosis.IMAGE_PULL;
    if (!e.podScheduled()) return Diagnosis.SCHEDULING;
    if (!e.containerStarted()) return Diagnosis.STARTUP;
    if (!e.readinessHealthy()) return Diagnosis.READINESS;
    if (operation == Operation.BEHAVIOR_CHECK && !e.releaseStateCompatible()) {
        return Diagnosis.RELEASE_STATE;
    }
    return Diagnosis.HEALTHY;
}
```

The executable [TroubleshootingBoundaryContracts.java](TroubleshootingBoundaryContracts.java) supplies the full immutable evidence record, four named incidents and 20,000 seeded single-failure checks across AssumeRole, registry push, Kubernetes write, rollout and behavior validation.

**Correctness argument.** Each operation owns a dependency-ordered list of gates. `diagnose` returns immediately at the first false predicate, so a later success cannot hide an earlier missing permission, expired session or failed runtime boundary. If every applicable predicate is true, the operation's complete modeled dependency chain has passed and `HEALTHY` is returned. This proves the classifier, not the truth of its inputs; production evidence still comes from cloud audit events, unedited API errors, Kubernetes status/events and versioned release metadata.

**Complexity and retry boundary.** The fixed model checks O(1) predicates and stores O(1) evidence. A real incident may require many API/event records, but collection should remain bounded by one release identity and time window. Retry only after classifying the outcome: read-only inspection is safe; an idempotent apply with the same desired digest can be safe; image publication, database migration, payment or non-idempotent external actions require their own replay key and reconciliation contract. A timeout is unknown completion, not proof of failure; a denial is a completed authorization decision.

**Current primary references (verified 19 December 2026 ET):**

- [AWS IAM access-denied troubleshooting](https://docs.aws.amazon.com/IAM/latest/UserGuide/troubleshoot_access-denied.html) distinguishes implicit and explicit denies and identifies role-trust-policy failures.
- [Amazon ECR push permissions](https://docs.aws.amazon.com/AmazonECR/latest/userguide/image-push-iam.html) separates `GetAuthorizationToken` from repository-scoped layer-upload and `PutImage` actions.
- [Amazon EKS troubleshooting](https://docs.aws.amazon.com/eks/latest/userguide/troubleshooting.html) separates kubeconfig/principal mismatches, access entries and Kubernetes object permission failures.
- [Azure Container Registry authentication troubleshooting](https://learn.microsoft.com/troubleshoot/azure/azure-container-registry/authentication-required) separates credential/token exchange from repository authorization and permission-mode conditions.
- [Kubernetes Deployment status](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/) lists image-pull, scheduling/resource, permission, runtime and readiness failures behind stalled progress.
- [Kubernetes probes](https://kubernetes.io/docs/concepts/workloads/pods/probes/) defines startup, liveness and readiness responsibilities; readiness controls traffic eligibility rather than granting registry or API authorization.

**Source boundary.** The confirmed standalone Library HTML remained 194,744 bytes at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only Section 28 at direct lines 1404–1413 (section SHA-256 `45a8ce34b3df7a34997c71fe431b9be3a43ac829dcc468260da9cae1fb4ca41a`) was selected. Its seven incidents and interview exercise were retained; the dependency contract, exact evidence requirements, four worked examples, rollout trace, diagrams, executable classifier, proof, retry boundary and current-reference annotations are repository-authored enrichment.

## 29. Under the agent connection: admission, liveness and unknown outcomes

An agent connection is not one boolean. Treat it as an ordered contract: **route → endpoint identity → transport negotiation → agent authentication → workload compatibility → executor capacity → channel liveness**. Only then may the controller dispatch work. After dispatch, a second contract owns the business outcome: a lost control channel does not prove that `docker push`, a deployment, or another external side effect failed.

### 29.1 Requirements and trust boundaries

1. **Pin the direction and transport.** TeamCity's normal control path is agent-initiated HTTP(S) polling. A Jenkins inbound agent initiates TCP or WebSocket toward the controller, while an SSH-launched Jenkins agent reverses the direction: the controller reaches the agent's SSH service. Firewall evidence for one mode proves nothing about another.
2. **Verify the endpoint before agent credentials cross it.** For HTTPS, verify the certificate chain and the configured hostname; for SSH, verify the expected host key. TLS encryption without endpoint identification can protect a connection to the wrong peer. A reverse proxy that terminates TLS is the endpoint whose identity and idle policy affect an HTTPS/WebSocket agent.
3. **Separate transport from agent authorization.** A successful TCP handshake, TLS handshake, or HTTP `101 Switching Protocols` proves transport progress—not that the controller accepted the agent secret, that its Remoting version is compatible, or that the agent is authorized.
4. **Separate compatibility from capacity.** An online TeamCity agent can remain idle because requirements or pool assignments reject it. A connected Jenkins node can have no free executor or be offline because a node monitor crossed a threshold.
5. **Bound liveness without erasing evidence.** Record the last authenticated application heartbeat, controller session identity, transport mode, agent identity, job/step identity, and timestamps. A proxy timeout, process death, controller restart, and network partition can all look like a disconnect but require different repairs.
6. **Reconcile before replay.** If dispatch may have reached an external system, inspect immutable state by operation ID, image digest, deployment revision, or release record. Retry only when the operation contract is idempotent or when evidence proves it never began.

```mermaid
flowchart TD
    R[Route reachable] --> I[Endpoint identity verified]
    I --> T[Transport negotiated]
    T --> A[Agent authenticated]
    A --> C[Compatible and capacity available]
    C --> L[Authenticated channel live]
    L --> D[Dispatch operation with stable ID]
```

The TLS 1.3 exchange below deliberately ends before application authorization. The server certificate/signature authenticates the TLS peer under the client's trust and hostname rules; the later agent token authenticates the agent to the CI product. Session resumption can change the handshake shape but does not remove hostname or application-authorization requirements.

```mermaid
sequenceDiagram
    participant A as Agent
    participant P as Proxy or controller endpoint
    participant C as CI controller
    A->>P: TCP connect and TLS ClientHello
    P-->>A: TLS 1.3 server flight and certificate
    A->>A: Verify chain and configured hostname
    A->>P: Finished; encrypted application data
    A->>C: Product protocol plus agent identity
    C-->>A: Authorized channel or explicit rejection
```

### 29.2 Product-specific connection modes

| Mode | Initiator | Network contract | Identity contract | Typical first evidence |
|---|---|---|---|---|
| TeamCity polling | agent | outbound HTTP(S) to configured `serverUrl`; no normal inbound agent port | TLS endpoint plus TeamCity agent authorization token | agent log, server Agents page, compatibility reason |
| Jenkins inbound TCP | agent | controller's configured inbound-agent listener, which may be disabled, random, or fixed | controller instance identity/protocol plus agent secret | controller node log and listener diagnostic response |
| Jenkins inbound WebSocket | agent | controller HTTP(S) endpoint, proxy must preserve upgrade and long-lived traffic | HTTPS endpoint plus Jenkins agent secret | HTTP/TLS trace, proxy log, node log, Remoting log |
| Jenkins SSH launch | controller | controller reaches agent SSH port | verified SSH host key and configured SSH credential | launcher log and SSH server log |

For TeamCity, `serverUrl` is the HTTP(S) server or reverse-proxy URL. The agent polls that server for commands, so opening a generic inbound “agent port” is not a remedy. Keep `authorizationToken` out of images and source control. If the agent is authorized but a build stays queued, inspect requirements, pool-to-project assignment, compatible agents, and available executors before changing networking.

```properties
# Non-secret shape only; provision authorizationToken separately.
serverUrl=https://teamcity.example.com/
name=isolated-release-agent-42
workDir=../work
tempDir=../temp
systemDir=../system
```

For Jenkins, port `50000` is an image convention, not a universal service requirement. The TCP listener is independently configurable, whereas inbound WebSocket uses the controller's HTTP(S) endpoint. WebSocket authentication is not defined by RFC 6455 itself; use the Jenkins-supplied launcher and its actual Remoting protocol rather than inventing endpoints or headers. A `101` response proves only that the WebSocket upgrade succeeded.

### 29.3 Four worked decisions

**Example 1 — TeamCity is online but the release remains queued.** The agent reaches the correct HTTPS `serverUrl`, authenticates, and polls successfully. The queue reports no compatible agent because the build requires `docker.server.version` and the agent does not publish it. Result: `INCOMPATIBLE`; do not open firewall ports or rotate the agent token. Repair the declared capability or the reviewed requirement.

**Example 2 — Jenkins WebSocket drops during an image push.** TLS, upgrade, agent authentication, and dispatch succeeded. The proxy closes the long-lived connection while the registry already contains manifest digest `sha256:5c76…`, but no release record exists. Result: control outcome is unknown and an external side effect is observed. Do not blindly rerun the whole release; reconcile the digest, provenance and intended release identity, then resume the idempotent next transition.

**Example 3 — Jenkins inbound TCP cannot connect.** DNS and route to the controller work, but the installation has disabled its TCP agent listener because agents use WebSocket. Result: `TRANSPORT_NEGOTIATION`, not bad credentials. Either launch the agent with the supported WebSocket mode or deliberately configure and firewall a fixed TCP listener.

**Example 4 — SSH launcher sees a changed host key.** The controller reaches port 22, but the presented key differs from the approved fingerprint. Result: `ENDPOINT_IDENTITY`; fail closed. Rebuilding an agent can legitimately rotate a key, but the new key must be verified through the provisioning authority before updating trust. Disabling host-key verification converts a detectable identity change into silent peer substitution.

### 29.4 First-failed-gate trace

Preserve evidence for one agent and one operation. Stop at the first failed connection gate; after dispatch, switch to outcome reconciliation rather than pretending that the connection ladder still answers the business question.

| Step | Evidence | Decision | Next legal action |
|---:|---|---|---|
| 1 | agent resolves `jenkins.example.com` and reaches the proxy | route passed | inspect TLS peer identity |
| 2 | chain is trusted and SAN matches `jenkins.example.com` | endpoint identity passed | inspect HTTP upgrade |
| 3 | proxy returns `101`, then Jenkins accepts the agent secret and Remoting version | transport/authentication passed | inspect compatibility and executor admission |
| 4 | executor dispatches release operation `rel-842` | dispatch established | correlate controller, agent and external-system evidence by `rel-842` |
| 5 | channel dies; registry contains the expected digest, release record absent | side effect occurred, completion unknown | verify provenance and atomically resume/reconcile; do not rebuild the image |

```mermaid
stateDiagram-v2
    [*] --> NotDispatched
    NotDispatched --> Running: authenticated dispatch
    Running --> Confirmed: terminal acknowledgement
    Running --> Unknown: channel lost
    Unknown --> Confirmed: immutable record found
    Unknown --> Reconcile: side effect found
    Unknown --> RetryEligible: authority proves no start
    Reconcile --> Confirmed: idempotent transition committed
```

### 29.5 Executable connection and reconciliation contract

```java
static Admission admit(Evidence e) {
    if (!e.routeReachable()) return Admission.ROUTE_UNREACHABLE;
    if (!e.endpointIdentityVerified()) return Admission.ENDPOINT_IDENTITY;
    if (!e.transportNegotiated()) return Admission.TRANSPORT_NEGOTIATION;
    if (!e.agentAuthenticated()) return Admission.AGENT_AUTHENTICATION;
    if (!e.workloadCompatible()) return Admission.INCOMPATIBLE;
    if (!e.capacityAvailable()) return Admission.NO_CAPACITY;
    if (!e.channelFresh()) return Admission.STALE_CHANNEL;
    return Admission.READY;
}

static Recovery reconcile(Observation o) {
    if (!o.dispatched()) return Recovery.SAFE_TO_RETRY;
    if (o.terminalSuccess()) return Recovery.COMPLETE;
    if (o.releaseRecordCommitted()) return Recovery.COMPLETE_FROM_RECORD;
    if (o.externalSideEffectObserved()) return Recovery.RECONCILE_SIDE_EFFECT;
    return Recovery.INSPECT_AUTHORITATIVE_STATE;
}
```

The executable [AgentConnectionContracts.java](AgentConnectionContracts.java) contains the full immutable records, validates impossible observation combinations, covers the four named decisions, and checks 20,000 seeded single-gate admission failures plus 20,000 seeded unknown-outcome reconciliations.

**Correctness argument.** `admit` checks the dependency order and returns at the first false predicate; therefore a later fact such as free capacity cannot mask a wrong endpoint or rejected agent identity. `READY` is returned only when every modeled pre-dispatch gate is true. `reconcile` never converts a dispatched operation with missing terminal evidence into `SAFE_TO_RETRY`; an immutable release record proves completion, an observed side effect requires reconciliation, and absence of both remains unknown until an authoritative system proves otherwise. The model proves decision consistency, not the accuracy of supplied evidence.

**Complexity and operational bounds.** Both classifiers inspect a fixed record in O(1) time and O(1) space. Production collection should be bounded by one agent/controller session and one stable operation identity. Retain logs long enough to bridge proxy, controller and agent clocks; compare monotonic durations where possible. Cap reconnect backoff and jitter, but do not use reconnect attempts as business-operation retries.

**Current primary references (verified 20 December 2026 ET):**

- [TLS 1.3, RFC 8446](https://datatracker.ietf.org/doc/html/rfc8446) defines the authenticated handshake and application-traffic protection; higher-level identity policy remains the application's responsibility.
- [WebSocket, RFC 6455](https://datatracker.ietf.org/doc/html/rfc6455) defines the upgrade/framing protocol and explicitly leaves client authentication to generic HTTP/TLS mechanisms.
- [TeamCity Build Agent Basics](https://www.jetbrains.com/help/teamcity/install-and-start-teamcity-agents.html) documents agent-to-server HTTP(S) polling and the data carried by that channel; [Configure Agent Installation](https://www.jetbrains.com/help/teamcity/configure-agent-installation.html) documents `serverUrl`, authorization tokens and the lack of normal inbound agent ports.
- [TeamCity Agent Requirements](https://www.jetbrains.com/help/teamcity/configuring-agent-requirements.html) and [Build Queue](https://www.jetbrains.com/help/teamcity/working-with-build-queue.html) distinguish compatibility from idle-agent selection and capacity.
- [Jenkins Using Agents](https://www.jenkins.io/doc/book/using/using-agents/) distinguishes inbound TCP/WebSocket from controller-initiated SSH; [Exposed Services and Ports](https://www.jenkins.io/doc/book/security/services/) documents the independently configured TCP listener and WebSocket alternative.
- [Jenkins Monitoring](https://www.jenkins.io/doc/book/system-administration/monitoring/) documents Remoting channel pings, while the [Jenkins Remoting inbound-agent specification](https://github.com/jenkinsci/remoting/blob/master/docs/inbound-agent.md) documents the supported launcher shape and single WebSocket connection.
- [Java 21 `SSLContext`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/javax/net/ssl/SSLContext.html) distinguishes the TLS context/engine from application policy; the JSSE guide requires explicit peer credential and hostname checks when raw `SSLSocket`/`SSLEngine` APIs are used.

**Source boundary.** The confirmed standalone Library HTML remained 194,744 bytes at SHA-256 `a78c3ee9f83d6970c9fc55e81d6b355cfb66c13e798ed27bc487fc39aeee1f4d`. Only final Section 29 at direct lines 1414–1495 (section SHA-256 `1a2f3c906f1c41130d178b9ecc0bdd1992840933af587ccc21230555322eaf57`) was selected. Its TLS, TeamCity polling, Jenkins transport and ambiguous-timeout baseline was retained; the ordered admission contract, four decisions, exact reconciliation trace, diagrams, executable classifier, proof and current-reference annotations are repository-authored enrichment. The selected CI/CD source is now exhausted at its final teaching section; the wider intake and live-placeholder backlog remain open.

