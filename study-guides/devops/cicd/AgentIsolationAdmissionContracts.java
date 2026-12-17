import java.util.Random;

/** Executable teaching contract for guide.md section 25.5. */
public final class AgentIsolationAdmissionContracts {
    enum Zone { UNTRUSTED_REVIEW, TRUSTED_BUILD, PRIVILEGED_RELEASE }
    enum AgentState { FRESH, LEASED, DIRTY, QUARANTINED, DESTROYED }
    enum Decision { ALLOW, REJECT, QUARANTINE }
    enum Gate {
        EXACT_ZONE, TRUSTED_REVISION, FRESH_AGENT, PRIVATE_PATHS,
        EXCLUSIVE_CAPABILITY, CREDENTIAL_SCOPE, DELAYED_CREDENTIALS,
        IMMUTABLE_DEPLOY_INPUT, ALL_PASSED
    }

    record Job(Zone zone, boolean trustedRevision, boolean requestsPrivilegedCredentials,
            boolean immutableDeployInput) {}

    record Agent(Zone zone, AgentState state, boolean jobPrivatePaths,
            boolean exclusiveIdentityAndCapability, boolean credentialsMintedBeforeAdmission) {}

    record Outcome(Decision decision, Gate gate) {}

    static Outcome admit(Job job, Agent agent) {
        if (job.zone() != agent.zone()) return new Outcome(Decision.REJECT, Gate.EXACT_ZONE);
        if (job.zone() == Zone.PRIVILEGED_RELEASE && !job.trustedRevision()) {
            return new Outcome(Decision.REJECT, Gate.TRUSTED_REVISION);
        }
        if (agent.state() != AgentState.FRESH) {
            return new Outcome(Decision.QUARANTINE, Gate.FRESH_AGENT);
        }
        if (!agent.jobPrivatePaths()) return new Outcome(Decision.REJECT, Gate.PRIVATE_PATHS);
        if (!agent.exclusiveIdentityAndCapability()) {
            return new Outcome(Decision.REJECT, Gate.EXCLUSIVE_CAPABILITY);
        }
        if (job.requestsPrivilegedCredentials() && job.zone() != Zone.PRIVILEGED_RELEASE) {
            return new Outcome(Decision.REJECT, Gate.CREDENTIAL_SCOPE);
        }
        if (agent.credentialsMintedBeforeAdmission()) {
            return new Outcome(Decision.QUARANTINE, Gate.DELAYED_CREDENTIALS);
        }
        if (job.zone() == Zone.PRIVILEGED_RELEASE && !job.immutableDeployInput()) {
            return new Outcome(Decision.REJECT, Gate.IMMUTABLE_DEPLOY_INPUT);
        }
        return new Outcome(Decision.ALLOW, Gate.ALL_PASSED);
    }

    static Outcome oracle(Job job, Agent agent) {
        boolean[] passes = {
            job.zone() == agent.zone(),
            job.zone() != Zone.PRIVILEGED_RELEASE || job.trustedRevision(),
            agent.state() == AgentState.FRESH,
            agent.jobPrivatePaths(),
            agent.exclusiveIdentityAndCapability(),
            !job.requestsPrivilegedCredentials() || job.zone() == Zone.PRIVILEGED_RELEASE,
            !agent.credentialsMintedBeforeAdmission(),
            job.zone() != Zone.PRIVILEGED_RELEASE || job.immutableDeployInput()
        };
        Gate[] gates = {
            Gate.EXACT_ZONE, Gate.TRUSTED_REVISION, Gate.FRESH_AGENT, Gate.PRIVATE_PATHS,
            Gate.EXCLUSIVE_CAPABILITY, Gate.CREDENTIAL_SCOPE, Gate.DELAYED_CREDENTIALS,
            Gate.IMMUTABLE_DEPLOY_INPUT
        };
        for (int i = 0; i < passes.length; i++) {
            if (!passes[i]) {
                Decision decision = (gates[i] == Gate.FRESH_AGENT || gates[i] == Gate.DELAYED_CREDENTIALS)
                        ? Decision.QUARANTINE : Decision.REJECT;
                return new Outcome(decision, gates[i]);
            }
        }
        return new Outcome(Decision.ALLOW, Gate.ALL_PASSED);
    }

    private static void check(String name, Outcome expected, Job job, Agent agent) {
        Outcome actual = admit(job, agent);
        if (!actual.equals(expected)) {
            throw new AssertionError(name + ": expected=" + expected + " actual=" + actual);
        }
    }

    public static void main(String[] args) {
        Agent freshRelease = new Agent(Zone.PRIVILEGED_RELEASE, AgentState.FRESH,
                true, true, false);
        check("pull request requests privileged label",
                new Outcome(Decision.REJECT, Gate.EXACT_ZONE),
                new Job(Zone.UNTRUSTED_REVIEW, false, false, false), freshRelease);
        check("protected release on fresh one-shot agent",
                new Outcome(Decision.ALLOW, Gate.ALL_PASSED),
                new Job(Zone.PRIVILEGED_RELEASE, true, true, true), freshRelease);
        check("dirty privileged agent",
                new Outcome(Decision.QUARANTINE, Gate.FRESH_AGENT),
                new Job(Zone.PRIVILEGED_RELEASE, true, true, true),
                new Agent(Zone.PRIVILEGED_RELEASE, AgentState.DIRTY, true, true, false));
        check("concurrent privileged identity",
                new Outcome(Decision.REJECT, Gate.EXCLUSIVE_CAPABILITY),
                new Job(Zone.PRIVILEGED_RELEASE, true, true, true),
                new Agent(Zone.PRIVILEGED_RELEASE, AgentState.FRESH, true, false, false));

        Random random = new Random(0xA63E_17L);
        int trials = 20_000;
        Zone[] zones = Zone.values();
        AgentState[] states = AgentState.values();
        for (int i = 0; i < trials; i++) {
            Job job = new Job(zones[random.nextInt(zones.length)], random.nextBoolean(),
                    random.nextBoolean(), random.nextBoolean());
            Agent agent = new Agent(zones[random.nextInt(zones.length)],
                    states[random.nextInt(states.length)], random.nextBoolean(),
                    random.nextBoolean(), random.nextBoolean());
            Outcome expected = oracle(job, agent);
            Outcome actual = admit(job, agent);
            if (!actual.equals(expected)) {
                throw new AssertionError("seeded trial " + i + ": expected=" + expected
                        + " actual=" + actual + " job=" + job + " agent=" + agent);
            }
        }
        System.out.println("Agent isolation contracts passed: 4 named + " + trials + " seeded trials");
    }
}
