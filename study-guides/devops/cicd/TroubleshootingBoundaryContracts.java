import java.util.List;
import java.util.Objects;
import java.util.Random;

public final class TroubleshootingBoundaryContracts {
    enum Operation { ASSUME_ROLE, REGISTRY_PUSH, KUBECTL_WRITE, ROLLOUT, BEHAVIOR_CHECK }

    enum Diagnosis {
        SOURCE_STS_PERMISSION,
        TARGET_ROLE_TRUST,
        SESSION_EXPIRED,
        REGISTRY_AUTHENTICATION,
        REGISTRY_AUTHORIZATION,
        CLUSTER_AUTHENTICATION,
        CLUSTER_AUTHORIZATION,
        IMAGE_PULL,
        SCHEDULING,
        STARTUP,
        READINESS,
        RELEASE_STATE,
        HEALTHY
    }

    record Evidence(
            boolean sourceMayAssumeRole,
            boolean targetTrustAccepts,
            boolean sessionFresh,
            boolean registryAuthenticated,
            boolean registryAuthorized,
            boolean clusterAuthenticated,
            boolean clusterAuthorized,
            boolean imagePulled,
            boolean podScheduled,
            boolean containerStarted,
            boolean readinessHealthy,
            boolean releaseStateCompatible) {}

    static Diagnosis diagnose(Operation operation, Evidence e) {
        Objects.requireNonNull(operation, "operation");
        Objects.requireNonNull(e, "evidence");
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

    private static final Evidence VALID = new Evidence(
            true, true, true, true, true, true, true, true, true, true, true, true);

    private static final List<Integer> ASSUME_GATES = List.of(0, 1);
    private static final List<Integer> REGISTRY_GATES = List.of(2, 3, 4);
    private static final List<Integer> KUBECTL_GATES = List.of(2, 5, 6);
    private static final List<Integer> ROLLOUT_GATES = List.of(2, 5, 6, 7, 8, 9, 10);
    private static final List<Integer> BEHAVIOR_GATES = List.of(2, 5, 6, 7, 8, 9, 10, 11);

    private static List<Integer> gates(Operation operation) {
        return switch (operation) {
            case ASSUME_ROLE -> ASSUME_GATES;
            case REGISTRY_PUSH -> REGISTRY_GATES;
            case KUBECTL_WRITE -> KUBECTL_GATES;
            case ROLLOUT -> ROLLOUT_GATES;
            case BEHAVIOR_CHECK -> BEHAVIOR_GATES;
        };
    }

    private static Diagnosis diagnosisForGate(int gate) {
        return switch (gate) {
            case 0 -> Diagnosis.SOURCE_STS_PERMISSION;
            case 1 -> Diagnosis.TARGET_ROLE_TRUST;
            case 2 -> Diagnosis.SESSION_EXPIRED;
            case 3 -> Diagnosis.REGISTRY_AUTHENTICATION;
            case 4 -> Diagnosis.REGISTRY_AUTHORIZATION;
            case 5 -> Diagnosis.CLUSTER_AUTHENTICATION;
            case 6 -> Diagnosis.CLUSTER_AUTHORIZATION;
            case 7 -> Diagnosis.IMAGE_PULL;
            case 8 -> Diagnosis.SCHEDULING;
            case 9 -> Diagnosis.STARTUP;
            case 10 -> Diagnosis.READINESS;
            case 11 -> Diagnosis.RELEASE_STATE;
            default -> throw new IllegalArgumentException("unknown gate " + gate);
        };
    }

    private static Evidence fail(Evidence e, int gate) {
        return new Evidence(
                gate != 0 && e.sourceMayAssumeRole(),
                gate != 1 && e.targetTrustAccepts(),
                gate != 2 && e.sessionFresh(),
                gate != 3 && e.registryAuthenticated(),
                gate != 4 && e.registryAuthorized(),
                gate != 5 && e.clusterAuthenticated(),
                gate != 6 && e.clusterAuthorized(),
                gate != 7 && e.imagePulled(),
                gate != 8 && e.podScheduled(),
                gate != 9 && e.containerStarted(),
                gate != 10 && e.readinessHealthy(),
                gate != 11 && e.releaseStateCompatible());
    }

    private static void check(String name, Diagnosis expected, Diagnosis actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        Evidence sourceAndTrustFail = fail(fail(VALID, 0), 1);
        check("source permission before target trust", Diagnosis.SOURCE_STS_PERMISSION,
                diagnose(Operation.ASSUME_ROLE, sourceAndTrustFail));
        check("ECR login but PutImage denied", Diagnosis.REGISTRY_AUTHORIZATION,
                diagnose(Operation.REGISTRY_PUSH, fail(VALID, 4)));
        check("kubeconfig succeeds but namespace write forbidden", Diagnosis.CLUSTER_AUTHORIZATION,
                diagnose(Operation.KUBECTL_WRITE, fail(VALID, 6)));
        check("available image but incompatible index generation", Diagnosis.RELEASE_STATE,
                diagnose(Operation.BEHAVIOR_CHECK, fail(VALID, 11)));

        for (Operation operation : Operation.values()) {
            check(operation + " healthy", Diagnosis.HEALTHY, diagnose(operation, VALID));
        }

        Random random = new Random(0x28_2026L);
        Operation[] operations = Operation.values();
        int trials = 20_000;
        for (int trial = 0; trial < trials; trial++) {
            Operation operation = operations[random.nextInt(operations.length)];
            List<Integer> applicable = gates(operation);
            int failedGate = applicable.get(random.nextInt(applicable.size()));
            check("seeded single-failure " + trial, diagnosisForGate(failedGate),
                    diagnose(operation, fail(VALID, failedGate)));
        }

        System.out.println("Troubleshooting boundary contracts passed: 4 incidents + 5 healthy operations + "
                + trials + " seeded single-failure checks");
    }
}
