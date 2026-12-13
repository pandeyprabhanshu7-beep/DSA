import java.util.EnumSet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

/** Dependency-free teaching contract for a redacted external-summarization boundary. */
public final class RedactedSummarizationBoundaryContracts {
    private static final Pattern EMAIL = Pattern.compile(
            "[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}", Pattern.CASE_INSENSITIVE);
    private static final Pattern PHONE = Pattern.compile(
            "(?<!\\d)(?:\\+1[ .-]?)?\\(?\\d{3}\\)?[ .-]\\d{3}[ .-]\\d{4}(?!\\d)");
    private static long checks;

    enum DataClass { PUBLIC, CONTACT, OTHER_SENSITIVE, UNKNOWN }

    record Policy(int maxCodePoints, Set<DataClass> allowedDeclarations) {
        Policy {
            if (maxCodePoints <= 0) throw new IllegalArgumentException("positive limit required");
            allowedDeclarations = Set.copyOf(Objects.requireNonNull(allowedDeclarations));
        }

        static Policy contactDemo() {
            return new Policy(8_000, EnumSet.of(DataClass.PUBLIC, DataClass.CONTACT));
        }
    }

    record Redaction(String text, int emails, int phones) {
        Redaction {
            Objects.requireNonNull(text);
            if (emails < 0 || phones < 0) throw new IllegalArgumentException("negative count");
        }
    }

    /** This is the only value the external-provider adapter should accept. */
    record Prepared(String providerText, int emails, int phones, Set<DataClass> declarations) {
        Prepared {
            Objects.requireNonNull(providerText);
            declarations = Set.copyOf(Objects.requireNonNull(declarations));
        }
    }

    static Prepared prepare(String rawText, Set<DataClass> declarations, Policy policy) {
        validateText(rawText, policy.maxCodePoints(), "input");
        Objects.requireNonNull(declarations, "declarations");
        if (declarations.isEmpty()) throw new IllegalArgumentException("data classes required");

        Set<DataClass> snapshot = Set.copyOf(declarations);
        if (!policy.allowedDeclarations().containsAll(snapshot)) {
            throw new IllegalArgumentException("data class not approved for external processing");
        }
        if (snapshot.contains(DataClass.UNKNOWN) || snapshot.contains(DataClass.OTHER_SENSITIVE)) {
            throw new IllegalArgumentException("unknown/sensitive content requires another path");
        }

        Redaction redacted = redact(rawText);
        if (redacted.emails() + redacted.phones() > 0 && !snapshot.contains(DataClass.CONTACT)) {
            throw new IllegalArgumentException("detected contact data was not declared");
        }
        requireNoSupportedPattern(redacted.text());
        return new Prepared(redacted.text(), redacted.emails(), redacted.phones(), snapshot);
    }

    static String sanitizeGeneratedOutput(String generated, int maxCodePoints) {
        validateText(generated, maxCodePoints, "generated output");
        Redaction redacted = redact(generated);
        requireNoSupportedPattern(redacted.text());
        return redacted.text();
    }

    static Redaction redact(String text) {
        Objects.requireNonNull(text, "text");
        int emails = (int) EMAIL.matcher(text).results().count();
        String emailSafe = EMAIL.matcher(text).replaceAll("[EMAIL]");
        int phones = (int) PHONE.matcher(emailSafe).results().count();
        return new Redaction(PHONE.matcher(emailSafe).replaceAll("[PHONE]"), emails, phones);
    }

    private static void validateText(String text, int maxCodePoints, String label) {
        Objects.requireNonNull(text, label);
        if (text.isBlank()) throw new IllegalArgumentException(label + " is blank");
        if (text.codePointCount(0, text.length()) > maxCodePoints) {
            throw new IllegalArgumentException(label + " exceeds limit");
        }
    }

    private static void requireNoSupportedPattern(String text) {
        if (EMAIL.matcher(text).find() || PHONE.matcher(text).find()) {
            throw new IllegalStateException("supported pattern remains after redaction");
        }
    }

    public static void main(String[] args) {
        deterministicChecks();
        seededChecks();
        System.out.println("PASS RedactedSummarizationBoundaryContracts checks=" + checks
                + " seededTrials=10000");
    }

    private static void deterministicChecks() {
        Policy policy = Policy.contactDemo();
        Prepared sample = prepare(
                "Contact maya@example.com on (404) 555-1212. Deployment is delayed.",
                Set.of(DataClass.CONTACT), policy);
        check(sample.providerText().equals(
                "Contact [EMAIL] on [PHONE]. Deployment is delayed."), "sample redaction");
        check(sample.emails() == 1 && sample.phones() == 1, "sample counts");
        check(!sample.providerText().contains("maya@example.com"), "raw email absent");

        Prepared multiple = prepare(
                "a@example.com b@example.net +1 404-555-1212",
                Set.of(DataClass.CONTACT), policy);
        check(multiple.emails() == 2 && multiple.phones() == 1, "multiple counts");

        String output = sanitizeGeneratedOutput("Call 212-555-0199 or x@example.com", 8_000);
        check(output.equals("Call [PHONE] or [EMAIL]"), "generated output redaction");

        Prepared falsePositive = prepare(
                "Order reference 404-555-1212 is delayed.",
                Set.of(DataClass.CONTACT), policy);
        check(falsePositive.providerText().contains("[PHONE]"), "documented false positive");

        String once = redact("Maya@Example.com").text();
        check(redact(once).text().equals(once), "idempotence");
        check(prepare("public release note", Set.of(DataClass.PUBLIC), policy)
                .providerText().equals("public release note"), "public text unchanged");

        expectReject(() -> prepare("a@example.com", Set.of(DataClass.PUBLIC), policy),
                "undeclared detected contact");
        expectReject(() -> prepare("maya at example dot com", Set.of(DataClass.UNKNOWN), policy),
                "unknown format blocked by declaration");
        expectReject(() -> prepare("token sk-demo", Set.of(DataClass.OTHER_SENSITIVE), policy),
                "other sensitive blocked");
        expectReject(() -> prepare(" ", Set.of(DataClass.PUBLIC), policy), "blank input");
        expectReject(() -> prepare("a".repeat(8_001), Set.of(DataClass.PUBLIC), policy),
                "oversized input");
        expectReject(() -> sanitizeGeneratedOutput("", 8_000), "blank output");
    }

    private static void seededChecks() {
        Policy policy = Policy.contactDemo();
        Random random = new Random(0x524544414354L);
        for (int trial = 0; trial < 10_000; trial++) {
            String local = randomToken(random, 4 + random.nextInt(8));
            String domain = randomToken(random, 3 + random.nextInt(6)) + ".example";
            String email = local + "@" + domain;
            String phone = String.format("%03d-%03d-%04d",
                    200 + random.nextInt(700), random.nextInt(1_000), random.nextInt(10_000));
            String raw = "Contact " + email + " at " + phone + "; ticket " + trial;

            Prepared prepared = prepare(raw, Set.of(DataClass.CONTACT), policy);
            check(prepared.emails() == 1, "seed email count " + trial);
            check(prepared.phones() == 1, "seed phone count " + trial);
            check(!prepared.providerText().contains(email), "seed raw email absent " + trial);
            check(!prepared.providerText().contains(phone), "seed raw phone absent " + trial);
            check(!EMAIL.matcher(prepared.providerText()).find(), "seed email residual " + trial);
            check(!PHONE.matcher(prepared.providerText()).find(), "seed phone residual " + trial);
            check(redact(prepared.providerText()).text().equals(prepared.providerText()),
                    "seed idempotence " + trial);
        }
    }

    private static String randomToken(Random random, int length) {
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        char[] result = new char[length];
        for (int i = 0; i < result.length; i++) {
            result[i] = alphabet[random.nextInt(alphabet.length)];
        }
        return new String(result);
    }

    private static void expectReject(Runnable action, String label) {
        try {
            action.run();
            throw new AssertionError("expected rejection: " + label);
        } catch (IllegalArgumentException expected) {
            checks++;
        }
    }

    private static void check(boolean condition, String label) {
        checks++;
        if (!condition) throw new AssertionError(label);
    }
}
