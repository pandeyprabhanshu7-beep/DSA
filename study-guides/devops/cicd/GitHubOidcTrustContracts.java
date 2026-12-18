import java.util.EnumSet;
import java.util.Set;

/**
 * Executable teaching model for a GitHub Actions OIDC-to-AWS admission boundary.
 *
 * <p>The cloud trust policy remains authoritative. Environment protection,
 * action pinning, and the resolved AWS account are independent evidence gates.
 */
public final class GitHubOidcTrustContracts {
    private static final String ISSUER = "https://token.actions.githubusercontent.com";
    private static final String AUDIENCE = "sts.amazonaws.com";
    private static final String LEGACY_SUBJECT =
            "repo:octo-org/atlas:environment:production";
    private static final String IMMUTABLE_SUBJECT =
            "repo:octo-org@123456/atlas@456789:environment:production";
    private static final String REPOSITORY_ID = "456789";
    private static final String WORKFLOW_REF =
            "octo-org/release-workflows/.github/workflows/publish.yml@refs/heads/main";
    private static final String ACCOUNT_ID = "111122223333";

    enum Decision {
        MISSING_ID_TOKEN_PERMISSION,
        CONTENTS_WRITE_TOO_BROAD,
        ISSUER_MISMATCH,
        AUDIENCE_MISMATCH,
        SUBJECT_MISMATCH,
        REPOSITORY_ID_MISMATCH,
        WORKFLOW_REF_MISMATCH,
        ENVIRONMENT_UNPROTECTED,
        UNPINNED_ACTION,
        ACCOUNT_MISMATCH,
        ALLOW
    }

    record Evidence(
            boolean idTokenWrite,
            boolean contentsWrite,
            String issuer,
            String audience,
            String subject,
            String repositoryId,
            String jobWorkflowRef,
            boolean environmentProtected,
            boolean actionsPinnedToFullSha,
            String resolvedAccountId) {}

    record Policy(
            String issuer,
            String audience,
            Set<String> exactSubjects,
            String repositoryId,
            String jobWorkflowRef,
            String accountId) {}

    static Decision decide(Policy policy, Evidence evidence) {
        if (!evidence.idTokenWrite()) return Decision.MISSING_ID_TOKEN_PERMISSION;
        if (evidence.contentsWrite()) return Decision.CONTENTS_WRITE_TOO_BROAD;
        if (!policy.issuer().equals(evidence.issuer())) return Decision.ISSUER_MISMATCH;
        if (!policy.audience().equals(evidence.audience())) return Decision.AUDIENCE_MISMATCH;
        if (!policy.exactSubjects().contains(evidence.subject())) return Decision.SUBJECT_MISMATCH;
        if (!policy.repositoryId().equals(evidence.repositoryId())) {
            return Decision.REPOSITORY_ID_MISMATCH;
        }
        if (!policy.jobWorkflowRef().equals(evidence.jobWorkflowRef())) {
            return Decision.WORKFLOW_REF_MISMATCH;
        }
        if (!evidence.environmentProtected()) return Decision.ENVIRONMENT_UNPROTECTED;
        if (!evidence.actionsPinnedToFullSha()) return Decision.UNPINNED_ACTION;
        if (!policy.accountId().equals(evidence.resolvedAccountId())) {
            return Decision.ACCOUNT_MISMATCH;
        }
        return Decision.ALLOW;
    }

    private static Policy policy() {
        return new Policy(
                ISSUER,
                AUDIENCE,
                Set.of(LEGACY_SUBJECT, IMMUTABLE_SUBJECT),
                REPOSITORY_ID,
                WORKFLOW_REF,
                ACCOUNT_ID);
    }

    private static Evidence allowed(String subject) {
        return new Evidence(
                true,
                false,
                ISSUER,
                AUDIENCE,
                subject,
                REPOSITORY_ID,
                WORKFLOW_REF,
                true,
                true,
                ACCOUNT_ID);
    }

    private static Evidence withFailure(Evidence base, int gate) {
        return switch (gate) {
            case 0 -> new Evidence(false, false, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 1 -> new Evidence(true, true, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 2 -> new Evidence(true, false, "https://issuer.example", base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 3 -> new Evidence(true, false, base.issuer(), "wrong-audience", base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 4 -> new Evidence(true, false, base.issuer(), base.audience(),
                    "repo:octo-org/atlas:ref:refs/heads/feature", base.repositoryId(),
                    base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 5 -> new Evidence(true, false, base.issuer(), base.audience(), base.subject(),
                    "999999", base.jobWorkflowRef(), true, true, base.resolvedAccountId());
            case 6 -> new Evidence(true, false, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), "octo-org/unreviewed/.github/workflows/publish.yml@main",
                    true, true, base.resolvedAccountId());
            case 7 -> new Evidence(true, false, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), false, true, base.resolvedAccountId());
            case 8 -> new Evidence(true, false, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, false, base.resolvedAccountId());
            case 9 -> new Evidence(true, false, base.issuer(), base.audience(), base.subject(),
                    base.repositoryId(), base.jobWorkflowRef(), true, true, "000000000000");
            default -> base;
        };
    }

    private static Decision decisionForFirstFailedGate(int gate) {
        return gate == 10 ? Decision.ALLOW : Decision.values()[gate];
    }

    private static void expect(String name, Decision expected, Evidence evidence) {
        Decision actual = decide(policy(), evidence);
        if (actual != expected) {
            throw new AssertionError(name + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        expect("legacy production environment", Decision.ALLOW, allowed(LEGACY_SUBJECT));
        expect("immutable production environment", Decision.ALLOW, allowed(IMMUTABLE_SUBJECT));
        expect("feature branch cannot publish", Decision.SUBJECT_MISMATCH,
                withFailure(allowed(LEGACY_SUBJECT), 4));
        expect("unprotected environment", Decision.ENVIRONMENT_UNPROTECTED,
                withFailure(allowed(IMMUTABLE_SUBJECT), 7));

        long state = 0x4f49444354525553L;
        EnumSet<Decision> observed = EnumSet.noneOf(Decision.class);
        for (int trial = 0; trial < 20_000; trial++) {
            state ^= state << 13;
            state ^= state >>> 7;
            state ^= state << 17;
            int firstFailure = (int) Math.floorMod(state, 11);
            Evidence evidence = withFailure(
                    allowed((trial & 1) == 0 ? LEGACY_SUBJECT : IMMUTABLE_SUBJECT),
                    firstFailure);
            Decision expected = decisionForFirstFailedGate(firstFailure);
            Decision actual = decide(policy(), evidence);
            if (actual != expected) {
                throw new AssertionError(
                        "trial " + trial + ": expected " + expected + " but got " + actual);
            }
            observed.add(actual);
        }
        if (!observed.equals(EnumSet.allOf(Decision.class))) {
            throw new AssertionError("seeded trials missed decisions: " + observed);
        }
        System.out.println(
                "GitHub OIDC trust contracts passed: 4 examples + 20000 seeded first-failed-gate trials");
    }
}
