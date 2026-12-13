import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public final class WorkflowGateContracts {
    enum Outcome { PASS, FAIL, BLOCKED }

    record Requirement(String id, boolean mandatory) {
        Requirement {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("blank requirement id");
        }
    }

    record Evidence(String requirementId, String revision, Outcome outcome) {
        Evidence {
            if (requirementId == null || requirementId.isBlank()) {
                throw new IllegalArgumentException("blank evidence id");
            }
            if (revision == null || revision.isBlank()) throw new IllegalArgumentException("blank revision");
            if (outcome == null) throw new IllegalArgumentException("null outcome");
        }
    }

    record Decision(boolean admitted, List<String> reasons) {
        Decision {
            reasons = List.copyOf(reasons);
        }
    }

    static Decision evaluate(String candidateRevision,
                             List<Requirement> requirements,
                             List<Evidence> ledger) {
        if (candidateRevision == null || candidateRevision.isBlank()) {
            throw new IllegalArgumentException("blank candidate revision");
        }

        Map<String, Requirement> index = new LinkedHashMap<>();
        for (Requirement requirement : requirements) {
            if (index.putIfAbsent(requirement.id(), requirement) != null) {
                throw new IllegalArgumentException("duplicate requirement: " + requirement.id());
            }
        }

        Map<String, Outcome> outcomes = new LinkedHashMap<>();
        for (Evidence evidence : ledger) {
            if (!index.containsKey(evidence.requirementId())) {
                throw new IllegalArgumentException("unknown evidence: " + evidence.requirementId());
            }
            if (!candidateRevision.equals(evidence.revision())) {
                throw new IllegalArgumentException("stale evidence: " + evidence.requirementId());
            }
            Outcome previous = outcomes.putIfAbsent(evidence.requirementId(), evidence.outcome());
            if (previous != null && previous != evidence.outcome()) {
                throw new IllegalArgumentException("conflicting evidence: " + evidence.requirementId());
            }
        }

        List<String> reasons = new ArrayList<>();
        for (Requirement requirement : requirements) {
            if (!requirement.mandatory()) continue;
            Outcome outcome = outcomes.get(requirement.id());
            if (outcome == null) reasons.add(requirement.id() + "=MISSING");
            else if (outcome != Outcome.PASS) reasons.add(requirement.id() + "=" + outcome);
        }
        return new Decision(reasons.isEmpty(), reasons);
    }

    static final List<Requirement> BASELINE = List.of(
            new Requirement("inspect", true),
            new Requirement("bound", true),
            new Requirement("resolve", true),
            new Requirement("separate", true),
            new Requirement("label", true),
            new Requirement("defend", true),
            new Requirement("verify", true),
            new Requirement("publish", true)
    );

    static List<Evidence> passing(String revision) {
        return BASELINE.stream().map(r -> new Evidence(r.id(), revision, Outcome.PASS)).toList();
    }

    static int checks;

    static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }

    static void expectIllegal(Runnable action, String fragment) {
        checks++;
        try {
            action.run();
            throw new AssertionError("expected IllegalArgumentException: " + fragment);
        } catch (IllegalArgumentException expected) {
            if (!expected.getMessage().contains(fragment)) throw expected;
        }
    }

    static void namedScenarios() {
        String revision = "tree-42";

        Decision offlineSummary = evaluate(revision, BASELINE, passing(revision));
        check(offlineSummary.admitted(), "offline summary should be admitted");

        List<Evidence> structured = new ArrayList<>(passing(revision));
        structured.removeIf(e -> e.requirementId().equals("defend"));
        structured.add(new Evidence("defend", revision, Outcome.FAIL));
        Decision invalidOwner = evaluate(revision, BASELINE, structured);
        check(!invalidOwner.admitted() && invalidOwner.reasons().equals(List.of("defend=FAIL")),
                "business validation failure must block");

        List<Evidence> retrieval = new ArrayList<>(passing(revision));
        retrieval.removeIf(e -> e.requirementId().equals("verify"));
        retrieval.add(new Evidence("verify", revision, Outcome.BLOCKED));
        Decision unavailableRuntime = evaluate(revision, BASELINE, retrieval);
        check(unavailableRuntime.reasons().equals(List.of("verify=BLOCKED")),
                "blocked verification must remain distinct");

        List<Evidence> docsOnly = new ArrayList<>(passing(revision));
        docsOnly.removeIf(e -> e.requirementId().equals("publish"));
        Decision advancedHead = evaluate(revision, BASELINE, docsOnly);
        check(advancedHead.reasons().equals(List.of("publish=MISSING")),
                "missing guarded publish evidence must block");

        List<Evidence> twoMissing = new ArrayList<>(passing(revision));
        twoMissing.removeIf(e -> Set.of("bound", "verify").contains(e.requirementId()));
        check(evaluate(revision, BASELINE, twoMissing).reasons()
                        .equals(List.of("bound=MISSING", "verify=MISSING")),
                "reasons must preserve requirement order");

        List<Requirement> withOptional = new ArrayList<>(BASELINE);
        withOptional.add(new Requirement("live-provider", false));
        check(evaluate(revision, withOptional, passing(revision)).admitted(),
                "missing optional evidence must not block");

        expectIllegal(() -> evaluate(revision,
                List.of(new Requirement("x", true), new Requirement("x", true)), List.of()), "duplicate");
        expectIllegal(() -> evaluate(revision, BASELINE,
                List.of(new Evidence("unknown", revision, Outcome.PASS))), "unknown");
        expectIllegal(() -> evaluate(revision, BASELINE,
                List.of(new Evidence("inspect", "old-tree", Outcome.PASS))), "stale");
        expectIllegal(() -> evaluate(revision, BASELINE,
                List.of(new Evidence("inspect", revision, Outcome.PASS),
                        new Evidence("inspect", revision, Outcome.FAIL))), "conflicting");
    }

    static void seededMonotonicity() {
        Random random = new Random(0x5EEDB0A7L);
        String revision = "candidate-r1";
        for (int trial = 0; trial < 10_000; trial++) {
            List<Evidence> before = new ArrayList<>();
            Set<String> present = new LinkedHashSet<>();
            for (Requirement requirement : BASELINE) {
                if (random.nextBoolean()) {
                    Outcome outcome = random.nextBoolean() ? Outcome.FAIL : Outcome.BLOCKED;
                    before.add(new Evidence(requirement.id(), revision, outcome));
                    present.add(requirement.id());
                }
            }

            Requirement selected = BASELINE.get(random.nextInt(BASELINE.size()));
            List<Evidence> after = new ArrayList<>(before);
            if (!present.contains(selected.id())) {
                after.add(new Evidence(selected.id(), revision, Outcome.PASS));
            }

            Decision first = evaluate(revision, BASELINE, before);
            Decision second = evaluate(revision, BASELINE, after);
            Set<String> allowedRemoval = Set.of(selected.id() + "=MISSING");
            for (String reason : first.reasons()) {
                check(second.reasons().contains(reason) || allowedRemoval.contains(reason),
                        "pass evidence removed an unrelated reason");
            }
            check(second.reasons().size() <= first.reasons().size(),
                    "pass evidence cannot add a rejection reason");
        }
    }

    public static void main(String[] args) {
        namedScenarios();
        seededMonotonicity();
        Decision finalDecision = evaluate("candidate-r1", BASELINE, passing("candidate-r1"));
        System.out.println("TRACE|REVISION=candidate-r1|GATES=8|RESULT="
                + (finalDecision.admitted() ? "ADMIT" : "BLOCK"));
        System.out.println("PASS WorkflowGateContracts checks=" + checks + " seededTrials=10000");
    }
}
