import java.util.Objects;
import java.util.Random;

public final class GitOpsPromotionAdmissionContracts {
    enum Decision {
        ALLOW,
        DENY_SOURCE_REVISION_MISMATCH,
        DENY_BUILD_ROLE_MISMATCH,
        DENY_BUILD_NOT_ISOLATED,
        DENY_ARTIFACT_DIGEST_MISSING,
        DENY_PROVENANCE_UNVERIFIED,
        DENY_APPROVAL_NOT_BOUND_TO_EXECUTION,
        DENY_DESIRED_REPOSITORY_MISMATCH,
        DENY_REVIEW_MISSING,
        DENY_MANIFEST_DIGEST_MISMATCH,
        DENY_TARGET_CLUSTER_MISMATCH,
        DENY_TARGET_NAMESPACE_MISMATCH,
        DENY_CONTROLLER_IDENTITY_MISMATCH,
        DENY_RECONCILIATION_UNHEALTHY,
        DENY_ROLLBACK_NOT_IN_SOURCE
    }

    record Policy(
            String sourceRevision,
            String buildRoleArn,
            String desiredRepository,
            String targetCluster,
            String targetNamespace,
            String controllerIdentity) {
        Policy {
            requireText(sourceRevision, "sourceRevision");
            requireText(buildRoleArn, "buildRoleArn");
            requireText(desiredRepository, "desiredRepository");
            requireText(targetCluster, "targetCluster");
            requireText(targetNamespace, "targetNamespace");
            requireText(controllerIdentity, "controllerIdentity");
        }
    }

    record Evidence(
            String sourceRevision,
            String buildRoleArn,
            boolean buildIsolated,
            String artifactDigest,
            boolean provenanceVerified,
            boolean approvalBoundToExecution,
            String desiredRepository,
            boolean reviewApproved,
            String manifestDigest,
            String targetCluster,
            String targetNamespace,
            String controllerIdentity,
            boolean reconciliationHealthy,
            boolean rollbackCommittedToSource) {
        Evidence {
            requireText(sourceRevision, "sourceRevision");
            requireText(buildRoleArn, "buildRoleArn");
            requireText(desiredRepository, "desiredRepository");
            requireText(targetCluster, "targetCluster");
            requireText(targetNamespace, "targetNamespace");
            requireText(controllerIdentity, "controllerIdentity");
        }
    }

    static Decision evaluate(Policy policy, Evidence evidence) {
        Objects.requireNonNull(policy, "policy");
        Objects.requireNonNull(evidence, "evidence");
        if (!policy.sourceRevision().equals(evidence.sourceRevision())) return Decision.DENY_SOURCE_REVISION_MISMATCH;
        if (!policy.buildRoleArn().equals(evidence.buildRoleArn())) return Decision.DENY_BUILD_ROLE_MISMATCH;
        if (!evidence.buildIsolated()) return Decision.DENY_BUILD_NOT_ISOLATED;
        if (!isDigest(evidence.artifactDigest())) return Decision.DENY_ARTIFACT_DIGEST_MISSING;
        if (!evidence.provenanceVerified()) return Decision.DENY_PROVENANCE_UNVERIFIED;
        if (!evidence.approvalBoundToExecution()) return Decision.DENY_APPROVAL_NOT_BOUND_TO_EXECUTION;
        if (!policy.desiredRepository().equals(evidence.desiredRepository())) return Decision.DENY_DESIRED_REPOSITORY_MISMATCH;
        if (!evidence.reviewApproved()) return Decision.DENY_REVIEW_MISSING;
        if (!evidence.artifactDigest().equals(evidence.manifestDigest())) return Decision.DENY_MANIFEST_DIGEST_MISMATCH;
        if (!policy.targetCluster().equals(evidence.targetCluster())) return Decision.DENY_TARGET_CLUSTER_MISMATCH;
        if (!policy.targetNamespace().equals(evidence.targetNamespace())) return Decision.DENY_TARGET_NAMESPACE_MISMATCH;
        if (!policy.controllerIdentity().equals(evidence.controllerIdentity())) return Decision.DENY_CONTROLLER_IDENTITY_MISMATCH;
        if (!evidence.reconciliationHealthy()) return Decision.DENY_RECONCILIATION_UNHEALTHY;
        if (!evidence.rollbackCommittedToSource()) return Decision.DENY_ROLLBACK_NOT_IN_SOURCE;
        return Decision.ALLOW;
    }

    private static boolean isDigest(String value) {
        return value != null && value.matches("sha256:[0-9a-f]{64}");
    }

    private static void requireText(String value, String name) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(name + " must be nonblank");
    }

    private static final Policy POLICY = new Policy(
            "4fbc37e17ddf06c9dbe46a0c7a9dfed1a9872b11",
            "arn:aws:iam::111122223333:role/AtlasCodeBuildRole",
            "ssh://git.example.com/platform/atlas-desired-state.git",
            "arn:aws:eks:us-east-1:111122223333:cluster/atlas-production",
            "atlas-production",
            "system:serviceaccount:argocd:argocd-application-controller");

    private static final String DIGEST = "sha256:5c76f0f83a1b9ca16cd772d44f63610a635752a33f1058db38d97385f81e4501";

    private static Evidence validEvidence() {
        return new Evidence(POLICY.sourceRevision(), POLICY.buildRoleArn(), true, DIGEST, true, true,
                POLICY.desiredRepository(), true, DIGEST, POLICY.targetCluster(), POLICY.targetNamespace(),
                POLICY.controllerIdentity(), true, true);
    }

    private static Evidence mutate(Evidence e, int gate) {
        return new Evidence(
                gate == 0 ? "9bda57c5f735d18e9d05316a71d9fda92d412bed" : e.sourceRevision(),
                gate == 1 ? "arn:aws:iam::111122223333:role/Admin" : e.buildRoleArn(),
                gate != 2 && e.buildIsolated(),
                gate == 3 ? "latest" : e.artifactDigest(),
                gate != 4 && e.provenanceVerified(),
                gate != 5 && e.approvalBoundToExecution(),
                gate == 6 ? "ssh://git.example.com/personal/atlas.git" : e.desiredRepository(),
                gate != 7 && e.reviewApproved(),
                gate == 8 ? "sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" : e.manifestDigest(),
                gate == 9 ? "arn:aws:eks:us-east-1:111122223333:cluster/sandbox" : e.targetCluster(),
                gate == 10 ? "default" : e.targetNamespace(),
                gate == 11 ? "system:serviceaccount:default:cluster-admin" : e.controllerIdentity(),
                gate != 12 && e.reconciliationHealthy(),
                gate != 13 && e.rollbackCommittedToSource());
    }

    private static Decision expected(int gate) {
        return switch (gate) {
            case 0 -> Decision.DENY_SOURCE_REVISION_MISMATCH;
            case 1 -> Decision.DENY_BUILD_ROLE_MISMATCH;
            case 2 -> Decision.DENY_BUILD_NOT_ISOLATED;
            case 3 -> Decision.DENY_ARTIFACT_DIGEST_MISSING;
            case 4 -> Decision.DENY_PROVENANCE_UNVERIFIED;
            case 5 -> Decision.DENY_APPROVAL_NOT_BOUND_TO_EXECUTION;
            case 6 -> Decision.DENY_DESIRED_REPOSITORY_MISMATCH;
            case 7 -> Decision.DENY_REVIEW_MISSING;
            case 8 -> Decision.DENY_MANIFEST_DIGEST_MISMATCH;
            case 9 -> Decision.DENY_TARGET_CLUSTER_MISMATCH;
            case 10 -> Decision.DENY_TARGET_NAMESPACE_MISMATCH;
            case 11 -> Decision.DENY_CONTROLLER_IDENTITY_MISMATCH;
            case 12 -> Decision.DENY_RECONCILIATION_UNHEALTHY;
            case 13 -> Decision.DENY_ROLLBACK_NOT_IN_SOURCE;
            default -> throw new IllegalArgumentException("unknown gate " + gate);
        };
    }

    private static void check(String name, Decision expected, Decision actual) {
        if (expected != actual) throw new AssertionError(name + ": expected " + expected + ", got " + actual);
    }

    public static void main(String[] args) {
        Evidence valid = validEvidence();
        check("reviewed production promotion", Decision.ALLOW, evaluate(POLICY, valid));
        check("mutable artifact reference", Decision.DENY_ARTIFACT_DIGEST_MISSING,
                evaluate(POLICY, mutate(valid, 3)));
        check("wrong target namespace", Decision.DENY_TARGET_NAMESPACE_MISMATCH,
                evaluate(POLICY, mutate(valid, 10)));
        check("manual rollback absent from source", Decision.DENY_ROLLBACK_NOT_IN_SOURCE,
                evaluate(POLICY, mutate(valid, 13)));

        Random random = new Random(0x27_04_2026L);
        for (int trial = 0; trial < 20_000; trial++) {
            int gate = random.nextInt(14);
            check("seeded first-failed-gate trial " + trial, expected(gate), evaluate(POLICY, mutate(valid, gate)));
        }
        System.out.println("GitOps promotion admission contracts passed: 4 named decisions + 20000 seeded first-failed-gate checks");
    }
}
