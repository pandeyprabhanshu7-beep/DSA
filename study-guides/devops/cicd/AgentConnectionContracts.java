import java.util.Random;

/**
 * Executable companion for guide Section 29.
 *
 * Run with:
 *   java study-guides/devops/cicd/AgentConnectionContracts.java
 */
public final class AgentConnectionContracts {
    enum Admission {
        ROUTE_UNREACHABLE,
        ENDPOINT_IDENTITY,
        TRANSPORT_NEGOTIATION,
        AGENT_AUTHENTICATION,
        INCOMPATIBLE,
        NO_CAPACITY,
        STALE_CHANNEL,
        READY
    }

    enum Recovery {
        SAFE_TO_RETRY,
        COMPLETE,
        COMPLETE_FROM_RECORD,
        RECONCILE_SIDE_EFFECT,
        INSPECT_AUTHORITATIVE_STATE
    }

    record Evidence(
            boolean routeReachable,
            boolean endpointIdentityVerified,
            boolean transportNegotiated,
            boolean agentAuthenticated,
            boolean workloadCompatible,
            boolean capacityAvailable,
            boolean channelFresh) {
        static Evidence healthy() {
            return new Evidence(true, true, true, true, true, true, true);
        }
    }

    record Observation(
            boolean dispatched,
            boolean terminalSuccess,
            boolean releaseRecordCommitted,
            boolean externalSideEffectObserved) {
        Observation {
            if (!dispatched
                    && (terminalSuccess || releaseRecordCommitted || externalSideEffectObserved)) {
                throw new IllegalArgumentException(
                        "an operation that was never dispatched cannot have execution evidence");
            }
            if (terminalSuccess && !dispatched) {
                throw new IllegalArgumentException("terminal success requires dispatch");
            }
        }
    }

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

    static Evidence failGate(int gate) {
        if (gate < 0 || gate >= 7) throw new IllegalArgumentException("gate");
        boolean[] values = {true, true, true, true, true, true, true};
        values[gate] = false;
        return new Evidence(
                values[0], values[1], values[2], values[3],
                values[4], values[5], values[6]);
    }

    static Admission expectedGate(int gate) {
        return Admission.values()[gate];
    }

    static void expect(Object actual, Object expected, String label) {
        if (!actual.equals(expected)) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    static void namedExamples() {
        // TeamCity polls successfully, but declared agent capabilities do not satisfy the build.
        expect(
                admit(new Evidence(true, true, true, true, false, true, true)),
                Admission.INCOMPATIBLE,
                "TeamCity incompatible agent");

        // Jenkins WebSocket drops after the registry accepted the image manifest.
        expect(
                reconcile(new Observation(true, false, false, true)),
                Recovery.RECONCILE_SIDE_EFFECT,
                "WebSocket loss after image publication");

        // The controller route works, but its inbound TCP listener is disabled.
        expect(
                admit(new Evidence(true, true, false, false, true, true, false)),
                Admission.TRANSPORT_NEGOTIATION,
                "disabled Jenkins TCP listener");

        // SSH is reachable, but the host key is not the approved key.
        expect(
                admit(new Evidence(true, false, false, false, true, true, false)),
                Admission.ENDPOINT_IDENTITY,
                "SSH host-key mismatch");
    }

    static long seededAdmissionChecks() {
        Random random = new Random(0xA63E17L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int firstFailedGate = random.nextInt(7);
            boolean[] values = {true, true, true, true, true, true, true};
            values[firstFailedGate] = false;
            // Later evidence is deliberately noisy: it must not mask the first failure.
            for (int gate = firstFailedGate + 1; gate < values.length; gate++) {
                values[gate] = random.nextBoolean();
            }
            Evidence e = new Evidence(
                    values[0], values[1], values[2], values[3],
                    values[4], values[5], values[6]);
            expect(admit(e), expectedGate(firstFailedGate), "seeded admission " + trial);
            checks++;
        }
        for (int gate = 0; gate < 7; gate++) {
            expect(admit(failGate(gate)), expectedGate(gate), "exact gate " + gate);
            checks++;
        }
        expect(admit(Evidence.healthy()), Admission.READY, "healthy admission");
        return checks + 1;
    }

    static long seededRecoveryChecks() {
        Random random = new Random(0x0A7C0DEL);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            boolean terminal = random.nextBoolean();
            boolean record = random.nextBoolean();
            boolean sideEffect = random.nextBoolean();
            Observation o = new Observation(true, terminal, record, sideEffect);
            Recovery expected = terminal
                    ? Recovery.COMPLETE
                    : record
                            ? Recovery.COMPLETE_FROM_RECORD
                            : sideEffect
                                    ? Recovery.RECONCILE_SIDE_EFFECT
                                    : Recovery.INSPECT_AUTHORITATIVE_STATE;
            expect(reconcile(o), expected, "seeded recovery " + trial);
            checks++;
        }
        expect(
                reconcile(new Observation(false, false, false, false)),
                Recovery.SAFE_TO_RETRY,
                "never dispatched");
        checks++;
        try {
            new Observation(false, false, false, true);
            throw new AssertionError("impossible observation was accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        namedExamples();
        long checks = 4 + seededAdmissionChecks() + seededRecoveryChecks();
        System.out.println(
                "AgentConnectionContracts passed 4 named examples + "
                        + "20,000 admission trials + 20,000 recovery trials ("
                        + checks + " checks)");
    }
}
