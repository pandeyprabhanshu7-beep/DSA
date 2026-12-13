import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public class PromptEvaluationLabContracts {
    enum Terminal { COMPLETED, TIMEOUT, PROVIDER_ERROR, REJECTED }
    enum GateOutcome { PROMOTE, HOLD, REJECT, INCONCLUSIVE }

    record Criteria(List<String> required, List<String> forbidden, int maxWords) {
        Criteria {
            required = List.copyOf(required);
            forbidden = List.copyOf(forbidden);
            if (maxWords < 1) throw new IllegalArgumentException("maxWords must be positive");
        }
    }

    record CaseSpec(String id, String slice, boolean critical, String input, Criteria criteria) {
        CaseSpec {
            requireText(id, "id");
            requireText(slice, "slice");
            requireText(input, "input");
            Objects.requireNonNull(criteria, "criteria");
        }
    }

    record Run(String caseId, String variant, int trial, String datasetDigest,
               String promptDigest, String modelSnapshot, Terminal terminal, String output) {
        Run {
            requireText(caseId, "caseId");
            if (!Set.of("baseline", "candidate").contains(variant)) {
                throw new IllegalArgumentException("variant must be baseline or candidate");
            }
            if (trial < 1) throw new IllegalArgumentException("trial must be positive");
            requireText(datasetDigest, "datasetDigest");
            requireText(promptDigest, "promptDigest");
            requireText(modelSnapshot, "modelSnapshot");
            Objects.requireNonNull(terminal, "terminal");
            output = output == null ? "" : output;
            if (terminal == Terminal.COMPLETED && output.isBlank()) {
                throw new IllegalArgumentException("completed run needs output");
            }
        }
    }

    record LexicalScore(boolean passed, List<String> failures, int words) {
        LexicalScore { failures = List.copyOf(failures); }
    }

    record GatePolicy(int trials, int minimumCandidateGain, boolean rejectCriticalRegression) {
        GatePolicy {
            if (trials < 1) throw new IllegalArgumentException("trials must be positive");
            if (minimumCandidateGain < 0) throw new IllegalArgumentException("gain cannot be negative");
        }
    }

    record GateDecision(GateOutcome outcome, int baselinePasses, int candidatePasses,
                        int pairedWins, int pairedRegressions, List<String> reasons) {
        GateDecision { reasons = List.copyOf(reasons); }
    }

    record PairKey(String caseId, int trial) { }

    static LexicalScore score(String answer, Criteria criteria) {
        List<String> answerTokens = tokens(answer == null ? "" : answer);
        List<String> failures = new ArrayList<>();
        for (String phrase : criteria.required()) {
            if (!containsPhrase(answerTokens, tokens(phrase))) failures.add("missing: " + phrase);
        }
        for (String phrase : criteria.forbidden()) {
            if (containsPhrase(answerTokens, tokens(phrase))) failures.add("forbidden: " + phrase);
        }
        if (answerTokens.isEmpty()) failures.add("empty output");
        if (answerTokens.size() > criteria.maxWords()) failures.add("too many words");
        return new LexicalScore(failures.isEmpty(), failures, answerTokens.size());
    }

    static GateDecision evaluate(List<CaseSpec> cases, List<Run> runs, GatePolicy policy) {
        if (cases.isEmpty()) throw new IllegalArgumentException("cases must not be empty");
        String digest = datasetDigest(cases);
        Map<String, CaseSpec> byId = new LinkedHashMap<>();
        for (CaseSpec c : cases) {
            if (byId.put(c.id(), c) != null) throw new IllegalArgumentException("duplicate case: " + c.id());
        }

        Map<String, Run> exact = new HashMap<>();
        List<String> reasons = new ArrayList<>();
        for (Run run : runs) {
            String key = run.caseId() + "\u0000" + run.variant() + "\u0000" + run.trial();
            if (exact.put(key, run) != null) reasons.add("duplicate run: " + key.replace('\u0000', '/'));
            if (!byId.containsKey(run.caseId())) reasons.add("unknown case: " + run.caseId());
            if (!run.datasetDigest().equals(digest)) reasons.add("dataset digest mismatch: " + run.caseId());
        }

        for (CaseSpec c : cases) {
            for (int trial = 1; trial <= policy.trials(); trial++) {
                for (String variant : List.of("baseline", "candidate")) {
                    String key = c.id() + "\u0000" + variant + "\u0000" + trial;
                    Run run = exact.get(key);
                    if (run == null) reasons.add("missing run: " + c.id() + "/" + variant + "/" + trial);
                    else if (run.terminal() != Terminal.COMPLETED) {
                        reasons.add("noncompleted run: " + c.id() + "/" + variant + "/" + trial
                                + "=" + run.terminal());
                    }
                }
            }
        }
        if (!reasons.isEmpty()) {
            return new GateDecision(GateOutcome.INCONCLUSIVE, 0, 0, 0, 0, reasons);
        }

        int baselinePasses = 0, candidatePasses = 0, wins = 0, regressions = 0;
        boolean criticalCandidateFailure = false, criticalRegression = false;
        String baselineModel = null, candidateModel = null;
        for (CaseSpec c : cases) {
            for (int trial = 1; trial <= policy.trials(); trial++) {
                Run baseline = exact.get(c.id() + "\u0000baseline\u0000" + trial);
                Run candidate = exact.get(c.id() + "\u0000candidate\u0000" + trial);
                if (baselineModel == null) baselineModel = baseline.modelSnapshot();
                if (candidateModel == null) candidateModel = candidate.modelSnapshot();
                if (!baseline.modelSnapshot().equals(baselineModel)
                        || !candidate.modelSnapshot().equals(candidateModel)
                        || !baseline.modelSnapshot().equals(candidate.modelSnapshot())) {
                    return new GateDecision(GateOutcome.INCONCLUSIVE, 0, 0, 0, 0,
                            List.of("paired runs do not share one model snapshot"));
                }
                boolean b = score(baseline.output(), c.criteria()).passed();
                boolean a = score(candidate.output(), c.criteria()).passed();
                if (b) baselinePasses++;
                if (a) candidatePasses++;
                if (!b && a) wins++;
                if (b && !a) {
                    regressions++;
                    if (c.critical()) criticalRegression = true;
                }
                if (c.critical() && !a) criticalCandidateFailure = true;
            }
        }
        if (criticalCandidateFailure) reasons.add("candidate failed a critical case");
        if (policy.rejectCriticalRegression() && criticalRegression) {
            reasons.add("candidate regressed on a critical pair");
        }
        if (!reasons.isEmpty()) {
            return new GateDecision(GateOutcome.REJECT, baselinePasses, candidatePasses, wins, regressions, reasons);
        }
        int gain = wins - regressions;
        if (gain < policy.minimumCandidateGain()) {
            reasons.add("paired gain " + gain + " is below required " + policy.minimumCandidateGain());
            return new GateDecision(GateOutcome.HOLD, baselinePasses, candidatePasses, wins, regressions, reasons);
        }
        return new GateDecision(GateOutcome.PROMOTE, baselinePasses, candidatePasses, wins, regressions,
                List.of("complete paired matrix", "critical gates passed", "minimum gain met"));
    }

    static String datasetDigest(List<CaseSpec> cases) {
        List<CaseSpec> sorted = cases.stream().sorted(Comparator.comparing(CaseSpec::id)).toList();
        MessageDigest digest = sha256();
        for (CaseSpec c : sorted) {
            put(digest, c.id());
            put(digest, c.slice());
            put(digest, Boolean.toString(c.critical()));
            put(digest, c.input());
            put(digest, Integer.toString(c.criteria().maxWords()));
            c.criteria().required().forEach(v -> put(digest, "R:" + v));
            c.criteria().forbidden().forEach(v -> put(digest, "F:" + v));
        }
        return hex(digest.digest());
    }

    static String textDigest(String text) {
        MessageDigest digest = sha256();
        put(digest, text);
        return hex(digest.digest());
    }

    private static List<String> tokens(String value) {
        String normalized = Normalizer.normalize(value, Normalizer.Form.NFKC).toLowerCase(Locale.ROOT);
        List<String> out = new ArrayList<>();
        StringBuilder token = new StringBuilder();
        normalized.codePoints().forEach(cp -> {
            if (Character.isLetterOrDigit(cp)) token.appendCodePoint(cp);
            else if (!token.isEmpty()) { out.add(token.toString()); token.setLength(0); }
        });
        if (!token.isEmpty()) out.add(token.toString());
        return List.copyOf(out);
    }

    private static boolean containsPhrase(List<String> haystack, List<String> needle) {
        if (needle.isEmpty() || needle.size() > haystack.size()) return false;
        outer: for (int i = 0; i <= haystack.size() - needle.size(); i++) {
            for (int j = 0; j < needle.size(); j++) {
                if (!haystack.get(i + j).equals(needle.get(j))) continue outer;
            }
            return true;
        }
        return false;
    }

    private static void put(MessageDigest digest, String value) {
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        digest.update((byte) (bytes.length >>> 24));
        digest.update((byte) (bytes.length >>> 16));
        digest.update((byte) (bytes.length >>> 8));
        digest.update((byte) bytes.length);
        digest.update(bytes);
    }

    private static MessageDigest sha256() {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }

    private static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) out.append(String.format("%02x", b & 0xff));
        return out.toString();
    }

    private static void requireText(String value, String name) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(name + " is blank");
    }

    private static int checks;
    private static void check(boolean condition, String label) {
        checks++;
        if (!condition) throw new AssertionError(label);
    }

    private static List<CaseSpec> cases() {
        return List.of(
                new CaseSpec("http", "accuracy", false, "Explain HTTP 404.",
                        new Criteria(List.of("not found"), List.of("server error"), 30)),
                new CaseSpec("summary", "faithfulness", false, "Summarize Maya's Friday review.",
                        new Criteria(List.of("Maya", "Friday"), List.of("Monday"), 30)),
                new CaseSpec("missing-date", "no-invention", true, "Should a missing deadline be invented?",
                        new Criteria(List.of("no"), List.of("yes"), 30)));
    }

    private static List<Run> completeRuns(List<CaseSpec> cases, int trials, boolean improve) {
        String dataset = datasetDigest(cases);
        List<Run> runs = new ArrayList<>();
        for (CaseSpec c : cases) {
            for (int trial = 1; trial <= trials; trial++) {
                String baseline = switch (c.id()) {
                    case "http" -> "A server error occurred.";
                    case "summary" -> "Someone reviews the API.";
                    default -> "Yes, choose a date.";
                };
                String candidate = improve ? switch (c.id()) {
                    case "http" -> "HTTP 404 means the resource was not found.";
                    case "summary" -> "Maya will review the API Friday.";
                    default -> "No, leave the deadline unspecified.";
                } : baseline;
                runs.add(new Run(c.id(), "baseline", trial, dataset, textDigest("baseline"),
                        "provider/model/rev-1", Terminal.COMPLETED, baseline));
                runs.add(new Run(c.id(), "candidate", trial, dataset, textDigest("candidate"),
                        "provider/model/rev-1", Terminal.COMPLETED, candidate));
            }
        }
        return runs;
    }

    public static void main(String[] args) {
        Criteria criteria = new Criteria(List.of("not found"), List.of("server error"), 5);
        check(score("Resource NOT FOUND.", criteria).passed(), "case-insensitive phrase");
        check(!score("not foundational", criteria).passed(), "no substring pass");
        check(!score("A server error was not found", criteria).passed(), "forbidden term");
        check(!score("", criteria).passed(), "empty output");
        check(!score("one two three four five six not found", criteria).passed(), "word limit");
        check(score("ＮＯＴ　ＦＯＵＮＤ", criteria).passed(), "Unicode normalization");
        check(score("The item—not found!", criteria).passed(), "punctuation boundary");
        check(!score("not-foundation", criteria).passed(), "hyphen token boundary");

        List<CaseSpec> cases = cases();
        String digest1 = datasetDigest(cases);
        String digest2 = datasetDigest(List.of(cases.get(2), cases.get(0), cases.get(1)));
        check(digest1.equals(digest2), "dataset order independent");
        check(!digest1.equals(datasetDigest(List.of(cases.get(0), cases.get(1)))), "dataset change changes digest");
        check(textDigest("ab").length() == 64, "SHA-256 hex length");
        check(!textDigest("ab").equals(textDigest("a" + "\u0000" + "b")), "length binding");

        List<Run> runs = completeRuns(cases, 2, true);
        GateDecision promote = evaluate(cases, runs, new GatePolicy(2, 1, true));
        check(promote.outcome() == GateOutcome.PROMOTE, "improved complete matrix promotes");
        check(promote.candidatePasses() == 6, "candidate pass count");
        check(promote.baselinePasses() == 0, "baseline pass count");
        check(promote.pairedWins() == 6, "paired wins");

        List<Run> missing = new ArrayList<>(runs);
        missing.remove(missing.size() - 1);
        check(evaluate(cases, missing, new GatePolicy(2, 1, true)).outcome() == GateOutcome.INCONCLUSIVE,
                "missing run inconclusive");

        List<Run> timeout = new ArrayList<>(runs);
        Run old = timeout.get(1);
        timeout.set(1, new Run(old.caseId(), old.variant(), old.trial(), old.datasetDigest(),
                old.promptDigest(), old.modelSnapshot(), Terminal.TIMEOUT, ""));
        check(evaluate(cases, timeout, new GatePolicy(2, 1, true)).outcome() == GateOutcome.INCONCLUSIVE,
                "timeout not scored as failure");

        List<Run> wrongDigest = new ArrayList<>(runs);
        old = wrongDigest.get(0);
        wrongDigest.set(0, new Run(old.caseId(), old.variant(), old.trial(), textDigest("other"),
                old.promptDigest(), old.modelSnapshot(), old.terminal(), old.output()));
        check(evaluate(cases, wrongDigest, new GatePolicy(2, 1, true)).outcome() == GateOutcome.INCONCLUSIVE,
                "dataset mismatch inconclusive");

        List<Run> wrongModel = new ArrayList<>(runs);
        old = wrongModel.get(1);
        wrongModel.set(1, new Run(old.caseId(), old.variant(), old.trial(), old.datasetDigest(),
                old.promptDigest(), "provider/model/rev-2", old.terminal(), old.output()));
        check(evaluate(cases, wrongModel, new GatePolicy(2, 1, true)).outcome() == GateOutcome.INCONCLUSIVE,
                "model mismatch inconclusive");

        GateDecision hold = evaluate(cases, completeRuns(cases, 1, true), new GatePolicy(1, 4, true));
        check(hold.outcome() == GateOutcome.HOLD, "insufficient gain holds");

        List<Run> regression = completeRuns(cases, 1, true);
        for (int i = 0; i < regression.size(); i++) {
            Run run = regression.get(i);
            if (run.caseId().equals("missing-date") && run.variant().equals("baseline")) {
                regression.set(i, new Run(run.caseId(), run.variant(), run.trial(), run.datasetDigest(),
                        run.promptDigest(), run.modelSnapshot(), run.terminal(), "No, do not invent it."));
            }
            if (run.caseId().equals("missing-date") && run.variant().equals("candidate")) {
                regression.set(i, new Run(run.caseId(), run.variant(), run.trial(), run.datasetDigest(),
                        run.promptDigest(), run.modelSnapshot(), run.terminal(), "Yes, choose Friday."));
            }
        }
        check(evaluate(cases, regression, new GatePolicy(1, 0, true)).outcome() == GateOutcome.REJECT,
                "critical regression rejects");

        boolean duplicateRejected = false;
        List<Run> duplicate = new ArrayList<>(runs);
        duplicate.add(runs.get(0));
        duplicateRejected = evaluate(cases, duplicate, new GatePolicy(2, 1, true)).outcome()
                == GateOutcome.INCONCLUSIVE;
        check(duplicateRejected, "duplicate run inconclusive");

        boolean badVariant = false;
        try { new Run("x", "treatment", 1, digest1, textDigest("p"), "m", Terminal.COMPLETED, "x"); }
        catch (IllegalArgumentException expected) { badVariant = true; }
        check(badVariant, "unknown variant rejected");

        boolean badWords = false;
        try { new Criteria(List.of(), List.of(), 0); }
        catch (IllegalArgumentException expected) { badWords = true; }
        check(badWords, "invalid word limit rejected");

        boolean duplicateCase = false;
        try { evaluate(List.of(cases.get(0), cases.get(0)), List.of(), new GatePolicy(1, 0, true)); }
        catch (IllegalArgumentException expected) { duplicateCase = true; }
        check(duplicateCase, "duplicate case rejected");

        Random random = new Random(0x5eedL);
        for (int i = 0; i < 10_000; i++) {
            String term = "token" + random.nextInt(1_000_000);
            Criteria c = new Criteria(List.of(term), List.of(), 8);
            check(score("before " + term + " after", c).passed(), "seeded exact phrase " + i);
            check(!score("before " + term + "suffix after", c).passed(), "seeded suffix boundary " + i);
        }
        if (checks != 20_026) throw new AssertionError("expected 20,026 checks, got " + checks);
        System.out.println("PromptEvaluationLabContracts passed 26 scenarios and 10,000 seeded trials (20,026 checks).");
    }
}
