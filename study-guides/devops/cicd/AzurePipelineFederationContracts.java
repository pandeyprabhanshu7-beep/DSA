import java.util.List;
import java.util.Objects;
import java.util.Random;

/** Executable study contract for Azure Pipelines ARM workload federation. */
public final class AzurePipelineFederationContracts {
    enum Decision {
        ALLOW,
        NOT_WORKLOAD_FEDERATED,
        PIPELINE_UNAUTHORIZED,
        RESOURCE_CHECK_FAILED,
        CONNECTION_REFERENCE_MISMATCH,
        ISSUER_MISMATCH,
        SUBJECT_MISMATCH,
        TENANT_MISMATCH,
        ROLE_SCOPE_TOO_BROAD,
        SUBSCRIPTION_MISMATCH,
        DIGEST_EVIDENCE_MISSING
    }

    record Policy(
            String connectionName,
            String issuer,
            String subject,
            String tenantId,
            String subscriptionId) {
        Policy {
            connectionName = required(connectionName, "connectionName");
            issuer = required(issuer, "issuer");
            subject = required(subject, "subject");
            tenantId = required(tenantId, "tenantId");
            subscriptionId = required(subscriptionId, "subscriptionId");
        }
    }

    record Evidence(
            boolean workloadFederated,
            boolean pipelineAuthorized,
            boolean resourceChecksPassed,
            String connectionReference,
            String issuer,
            String subject,
            String tenantId,
            boolean roleScopeApproved,
            String resolvedSubscriptionId,
            boolean immutableDigestRecorded) {
        Evidence {
            connectionReference = required(connectionReference, "connectionReference");
            issuer = required(issuer, "issuer");
            subject = required(subject, "subject");
            tenantId = required(tenantId, "tenantId");
            resolvedSubscriptionId = required(resolvedSubscriptionId, "resolvedSubscriptionId");
        }
    }

    static Decision admit(Policy policy, Evidence evidence) {
        Objects.requireNonNull(policy, "policy");
        Objects.requireNonNull(evidence, "evidence");
        if (!evidence.workloadFederated()) return Decision.NOT_WORKLOAD_FEDERATED;
        if (!evidence.pipelineAuthorized()) return Decision.PIPELINE_UNAUTHORIZED;
        if (!evidence.resourceChecksPassed()) return Decision.RESOURCE_CHECK_FAILED;
        if (!policy.connectionName().equals(evidence.connectionReference())) {
            return Decision.CONNECTION_REFERENCE_MISMATCH;
        }
        if (!policy.issuer().equals(evidence.issuer())) return Decision.ISSUER_MISMATCH;
        if (!policy.subject().equals(evidence.subject())) return Decision.SUBJECT_MISMATCH;
        if (!policy.tenantId().equals(evidence.tenantId())) return Decision.TENANT_MISMATCH;
        if (!evidence.roleScopeApproved()) return Decision.ROLE_SCOPE_TOO_BROAD;
        if (!policy.subscriptionId().equals(evidence.resolvedSubscriptionId())) {
            return Decision.SUBSCRIPTION_MISMATCH;
        }
        if (!evidence.immutableDigestRecorded()) return Decision.DIGEST_EVIDENCE_MISSING;
        return Decision.ALLOW;
    }

    private static String required(String value, String name) {
        Objects.requireNonNull(value, name);
        if (value.isBlank()) throw new IllegalArgumentException(name + " must not be blank");
        return value;
    }

    private static Evidence good() {
        return new Evidence(
                true,
                true,
                true,
                "atlas-release-federated",
                "https://login.microsoftonline.com/tenant-7/v2.0",
                "sc://octo/atlas/atlas-release-federated",
                "tenant-7",
                true,
                "subscription-9",
                true);
    }

    private static Evidence failAt(Evidence base, int gate) {
        return switch (gate) {
            case 0 -> new Evidence(false, base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 1 -> new Evidence(base.workloadFederated(), false, base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 2 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), false,
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 3 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    "another-connection", base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 4 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), "https://vstoken.dev.azure.com/legacy", base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 5 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), "sc://octo/atlas/feature", base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 6 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), "tenant-other",
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 7 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    false, base.resolvedSubscriptionId(), base.immutableDigestRecorded());
            case 8 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), "subscription-other", base.immutableDigestRecorded());
            case 9 -> new Evidence(base.workloadFederated(), base.pipelineAuthorized(), base.resourceChecksPassed(),
                    base.connectionReference(), base.issuer(), base.subject(), base.tenantId(),
                    base.roleScopeApproved(), base.resolvedSubscriptionId(), false);
            default -> throw new IllegalArgumentException("gate");
        };
    }

    private static Decision decisionForGate(int gate) {
        return List.of(
                Decision.NOT_WORKLOAD_FEDERATED,
                Decision.PIPELINE_UNAUTHORIZED,
                Decision.RESOURCE_CHECK_FAILED,
                Decision.CONNECTION_REFERENCE_MISMATCH,
                Decision.ISSUER_MISMATCH,
                Decision.SUBJECT_MISMATCH,
                Decision.TENANT_MISMATCH,
                Decision.ROLE_SCOPE_TOO_BROAD,
                Decision.SUBSCRIPTION_MISMATCH,
                Decision.DIGEST_EVIDENCE_MISSING).get(gate);
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        Policy policy = new Policy(
                "atlas-release-federated",
                "https://login.microsoftonline.com/tenant-7/v2.0",
                "sc://octo/atlas/atlas-release-federated",
                "tenant-7",
                "subscription-9");
        Evidence allowed = good();

        check(admit(policy, allowed) == Decision.ALLOW, "approved production release");
        check(admit(policy, failAt(allowed, 1)) == Decision.PIPELINE_UNAUTHORIZED,
                "unapproved pipeline");
        check(admit(policy, failAt(allowed, 4)) == Decision.ISSUER_MISMATCH,
                "unmigrated issuer");
        check(admit(policy, failAt(allowed, 8)) == Decision.SUBSCRIPTION_MISMATCH,
                "wrong resolved subscription");

        Random random = new Random(0xA2F1D3L);
        int checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int first = random.nextInt(10);
            Evidence mutated = failAt(allowed, first);
            check(admit(policy, mutated) == decisionForGate(first), "trial " + trial);
            checks++;
        }

        check(admit(policy, allowed) == Decision.ALLOW, "policy remains immutable");
        System.out.println(
                "Azure pipeline federation contracts passed: 4 examples + 20000 seeded first-failed-gate checks ("
                        + checks + " checks)");
    }
}
