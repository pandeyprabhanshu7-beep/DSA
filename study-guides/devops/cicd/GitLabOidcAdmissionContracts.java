import java.util.Objects;
import java.util.Random;

public final class GitLabOidcAdmissionContracts {
    enum Decision {
        ALLOW,
        DENY_ID_TOKEN_NOT_REQUESTED,
        DENY_ISSUER_MISMATCH,
        DENY_AUDIENCE_MISMATCH,
        DENY_SUBJECT_MISMATCH,
        DENY_NAMESPACE_ID_MISMATCH,
        DENY_PROJECT_ID_MISMATCH,
        DENY_REF_UNPROTECTED,
        DENY_ENVIRONMENT_UNPROTECTED,
        DENY_PIPELINE_SOURCE_MISMATCH,
        DENY_RUNNER_ENVIRONMENT_MISMATCH,
        DENY_RUNNER_UNPROTECTED,
        DENY_ROLE_MISMATCH,
        DENY_ACCOUNT_MISMATCH,
        DENY_DIGEST_MISSING
    }

    record Policy(
            String issuer,
            String audience,
            String subject,
            String namespaceId,
            String projectId,
            String pipelineSource,
            String runnerEnvironment,
            String roleArn,
            String accountId) {
        Policy {
            requireText(issuer, "issuer");
            requireText(audience, "audience");
            requireText(subject, "subject");
            requireText(namespaceId, "namespaceId");
            requireText(projectId, "projectId");
            requireText(pipelineSource, "pipelineSource");
            requireText(runnerEnvironment, "runnerEnvironment");
            requireText(roleArn, "roleArn");
            requireText(accountId, "accountId");
        }
    }

    record Evidence(
            boolean idTokenRequested,
            String issuer,
            String audience,
            String subject,
            String namespaceId,
            String projectId,
            boolean refProtected,
            boolean environmentProtected,
            String pipelineSource,
            String runnerEnvironment,
            boolean runnerProtected,
            String roleArn,
            String accountId,
            boolean digestRecorded) {
        Evidence {
            requireText(issuer, "issuer");
            requireText(audience, "audience");
            requireText(subject, "subject");
            requireText(namespaceId, "namespaceId");
            requireText(projectId, "projectId");
            requireText(pipelineSource, "pipelineSource");
            requireText(runnerEnvironment, "runnerEnvironment");
            requireText(roleArn, "roleArn");
            requireText(accountId, "accountId");
        }
    }

    static Decision evaluate(Policy policy, Evidence evidence) {
        Objects.requireNonNull(policy, "policy");
        Objects.requireNonNull(evidence, "evidence");
        if (!evidence.idTokenRequested()) return Decision.DENY_ID_TOKEN_NOT_REQUESTED;
        if (!policy.issuer().equals(evidence.issuer())) return Decision.DENY_ISSUER_MISMATCH;
        if (!policy.audience().equals(evidence.audience())) return Decision.DENY_AUDIENCE_MISMATCH;
        if (!policy.subject().equals(evidence.subject())) return Decision.DENY_SUBJECT_MISMATCH;
        if (!policy.namespaceId().equals(evidence.namespaceId())) return Decision.DENY_NAMESPACE_ID_MISMATCH;
        if (!policy.projectId().equals(evidence.projectId())) return Decision.DENY_PROJECT_ID_MISMATCH;
        if (!evidence.refProtected()) return Decision.DENY_REF_UNPROTECTED;
        if (!evidence.environmentProtected()) return Decision.DENY_ENVIRONMENT_UNPROTECTED;
        if (!policy.pipelineSource().equals(evidence.pipelineSource())) return Decision.DENY_PIPELINE_SOURCE_MISMATCH;
        if (!policy.runnerEnvironment().equals(evidence.runnerEnvironment())) return Decision.DENY_RUNNER_ENVIRONMENT_MISMATCH;
        if (!evidence.runnerProtected()) return Decision.DENY_RUNNER_UNPROTECTED;
        if (!policy.roleArn().equals(evidence.roleArn())) return Decision.DENY_ROLE_MISMATCH;
        if (!policy.accountId().equals(evidence.accountId())) return Decision.DENY_ACCOUNT_MISMATCH;
        if (!evidence.digestRecorded()) return Decision.DENY_DIGEST_MISSING;
        return Decision.ALLOW;
    }

    private static void requireText(String value, String name) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(name + " must be nonblank");
    }

    private static final Policy POLICY = new Policy(
            "https://gitlab.com",
            "sts.amazonaws.com",
            "project_path:mygroup/atlas:ref_type:branch:ref:main",
            "12345",
            "67890",
            "push",
            "gitlab-hosted",
            "arn:aws:iam::111122223333:role/AtlasReleaseRole",
            "111122223333");

    private static Evidence validEvidence() {
        return new Evidence(true, POLICY.issuer(), POLICY.audience(), POLICY.subject(),
                POLICY.namespaceId(), POLICY.projectId(), true, true, POLICY.pipelineSource(),
                POLICY.runnerEnvironment(), true, POLICY.roleArn(), POLICY.accountId(), true);
    }

    private static Evidence mutate(Evidence e, int gate) {
        return new Evidence(
                gate != 0 && e.idTokenRequested(),
                gate == 1 ? "https://gitlab.example.com" : e.issuer(),
                gate == 2 ? "https://gitlab.com" : e.audience(),
                gate == 3 ? "project_path:other/atlas:ref_type:branch:ref:main" : e.subject(),
                gate == 4 ? "99999" : e.namespaceId(),
                gate == 5 ? "99117" : e.projectId(),
                gate != 6 && e.refProtected(),
                gate != 7 && e.environmentProtected(),
                gate == 8 ? "merge_request_event" : e.pipelineSource(),
                gate == 9 ? "self-hosted" : e.runnerEnvironment(),
                gate != 10 && e.runnerProtected(),
                gate == 11 ? "arn:aws:iam::111122223333:role/Admin" : e.roleArn(),
                gate == 12 ? "999900001111" : e.accountId(),
                gate != 13 && e.digestRecorded());
    }

    private static Decision expected(int gate) {
        return switch (gate) {
            case 0 -> Decision.DENY_ID_TOKEN_NOT_REQUESTED;
            case 1 -> Decision.DENY_ISSUER_MISMATCH;
            case 2 -> Decision.DENY_AUDIENCE_MISMATCH;
            case 3 -> Decision.DENY_SUBJECT_MISMATCH;
            case 4 -> Decision.DENY_NAMESPACE_ID_MISMATCH;
            case 5 -> Decision.DENY_PROJECT_ID_MISMATCH;
            case 6 -> Decision.DENY_REF_UNPROTECTED;
            case 7 -> Decision.DENY_ENVIRONMENT_UNPROTECTED;
            case 8 -> Decision.DENY_PIPELINE_SOURCE_MISMATCH;
            case 9 -> Decision.DENY_RUNNER_ENVIRONMENT_MISMATCH;
            case 10 -> Decision.DENY_RUNNER_UNPROTECTED;
            case 11 -> Decision.DENY_ROLE_MISMATCH;
            case 12 -> Decision.DENY_ACCOUNT_MISMATCH;
            case 13 -> Decision.DENY_DIGEST_MISSING;
            default -> throw new IllegalArgumentException("unknown gate " + gate);
        };
    }

    private static void check(String name, Decision expected, Decision actual) {
        if (expected != actual) throw new AssertionError(name + ": expected " + expected + ", got " + actual);
    }

    public static void main(String[] args) {
        Evidence valid = validEvidence();
        check("approved production publication", Decision.ALLOW, evaluate(POLICY, valid));
        check("wrong STS audience", Decision.DENY_AUDIENCE_MISMATCH, evaluate(POLICY, mutate(valid, 2)));
        check("wrong stable project identity", Decision.DENY_PROJECT_ID_MISMATCH, evaluate(POLICY, mutate(valid, 5)));
        check("unprotected ref", Decision.DENY_REF_UNPROTECTED, evaluate(POLICY, mutate(valid, 6)));

        Random random = new Random(0x27_03_2026L);
        for (int trial = 0; trial < 20_000; trial++) {
            int gate = random.nextInt(14);
            check("seeded first-failed-gate trial " + trial, expected(gate), evaluate(POLICY, mutate(valid, gate)));
        }
        System.out.println("GitLab OIDC admission contracts passed: 4 named decisions + 20000 seeded first-failed-gate checks");
    }
}
