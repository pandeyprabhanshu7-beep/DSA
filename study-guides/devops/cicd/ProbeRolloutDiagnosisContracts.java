import java.util.Random;

/** Executable teaching contract for the evidence ordering in guide.md section 7.4. */
public final class ProbeRolloutDiagnosisContracts {
    enum Decision {
        CREATE_OR_ADMISSION, SCHEDULING_OR_SANDBOX, IMAGE_INIT_OR_PROCESS_START,
        STARTUP, LIVENESS, READINESS, ENDPOINT_PUBLICATION, VERIFY_APPLICATION
    }

    record Evidence(boolean podCreated, boolean scheduledAndSandboxReady,
            boolean imageInitAndProcessStarted, boolean startupPassed,
            boolean livenessStable, boolean ready, int restartCount,
            boolean endpointReady) {
        Evidence {
            if (restartCount < 0) throw new IllegalArgumentException("restartCount must be non-negative");
        }
    }

    static Decision diagnose(Evidence e) {
        if (!e.podCreated()) return Decision.CREATE_OR_ADMISSION;
        if (!e.scheduledAndSandboxReady()) return Decision.SCHEDULING_OR_SANDBOX;
        if (!e.imageInitAndProcessStarted()) return Decision.IMAGE_INIT_OR_PROCESS_START;
        if (!e.startupPassed()) return Decision.STARTUP;
        if (!e.livenessStable() || e.restartCount() > 0) return Decision.LIVENESS;
        if (!e.ready()) return Decision.READINESS;
        if (!e.endpointReady()) return Decision.ENDPOINT_PUBLICATION;
        return Decision.VERIFY_APPLICATION;
    }

    private static void check(String name, Decision expected, Evidence evidence) {
        Decision actual = diagnose(evidence);
        if (actual != expected) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
    }

    public static void main(String[] args) {
        check("surge Pod never scheduled", Decision.SCHEDULING_OR_SANDBOX,
                new Evidence(true, false, false, false, false, false, 0, false));
        check("startup budget exhausted", Decision.STARTUP,
                new Evidence(true, true, true, false, false, false, 1, false));
        check("candidate excluded by readiness", Decision.READINESS,
                new Evidence(true, true, true, true, true, false, 0, false));
        check("formerly ready process now restarts", Decision.LIVENESS,
                new Evidence(true, true, true, true, true, true, 2, true));
        check("ready but endpoint not yet published", Decision.ENDPOINT_PUBLICATION,
                new Evidence(true, true, true, true, true, true, 0, false));
        check("all platform gates passed", Decision.VERIFY_APPLICATION,
                new Evidence(true, true, true, true, true, true, 0, true));

        Random random = new Random(0x7A11_0A7L);
        int trials = 20_000;
        for (int i = 0; i < trials; i++) {
            boolean[] gates = new boolean[7];
            for (int g = 0; g < gates.length; g++) gates[g] = random.nextBoolean();
            int restarts = random.nextInt(4);
            Evidence evidence = new Evidence(gates[0], gates[1], gates[2], gates[3],
                    gates[4], gates[5], restarts, gates[6]);
            Decision expected;
            if (!gates[0]) expected = Decision.CREATE_OR_ADMISSION;
            else if (!gates[1]) expected = Decision.SCHEDULING_OR_SANDBOX;
            else if (!gates[2]) expected = Decision.IMAGE_INIT_OR_PROCESS_START;
            else if (!gates[3]) expected = Decision.STARTUP;
            else if (!gates[4] || restarts > 0) expected = Decision.LIVENESS;
            else if (!gates[5]) expected = Decision.READINESS;
            else if (!gates[6]) expected = Decision.ENDPOINT_PUBLICATION;
            else expected = Decision.VERIFY_APPLICATION;
            if (diagnose(evidence) != expected) {
                throw new AssertionError("seeded trial " + i + " violated first-failed-gate ordering");
            }
        }
        System.out.println("Probe rollout diagnosis contracts passed: 6 named + " + trials + " seeded trials");
    }
}
