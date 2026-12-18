import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

/** Dependency-free Java 17 teaching contract for a bounded tool-execution boundary. */
public class ToolCallingBoundaryContracts {
    enum Effect { READ_ONLY, MUTATING }
    enum Outcome { EXECUTED, REPLAYED, REJECTED }

    record ToolDefinition(String name, String capability, Effect effect, Set<String> arguments) {
        ToolDefinition {
            arguments = Set.copyOf(arguments);
        }
    }

    record Request(String callId, String tool, Map<String, String> arguments, String idempotencyKey) {
        Request {
            arguments = Map.copyOf(arguments);
        }
    }

    record Approval(String callId, String requestDigest, long expiresAtEpochSecond) { }

    record Context(Set<String> allowedTools, Set<String> capabilities, int maxExecutions,
                   long nowEpochSecond) {
        Context {
            allowedTools = Set.copyOf(allowedTools);
            capabilities = Set.copyOf(capabilities);
            if (maxExecutions < 0) throw new IllegalArgumentException("negative budget");
        }
    }

    record Decision(Outcome outcome, String reason, String result) { }
    record Replay(String digest, String result) { }

    static final class Executor {
        private static final BigDecimal MAX_OPERAND = new BigDecimal("1000000000");
        private static final BigDecimal MAX_LIMIT = new BigDecimal("1000000");
        private final Map<String, ToolDefinition> definitions = Map.of(
                "calculate", new ToolDefinition("calculate", "math", Effect.READ_ONLY,
                        Set.of("operation", "a", "b")),
                "set_limit", new ToolDefinition("set_limit", "billing:write", Effect.MUTATING,
                        Set.of("account", "limit")));
        private final Map<String, Replay> replayLedger = new LinkedHashMap<>();
        private final Map<String, String> limits = new LinkedHashMap<>();
        private int executions;

        Decision execute(Context context, Request request, Approval approval) {
            if (executions >= context.maxExecutions()) return reject("execution-budget");
            if (request.callId() == null || request.callId().isBlank()) return reject("call-id");

            ToolDefinition definition = definitions.get(request.tool());
            if (definition == null || !context.allowedTools().contains(request.tool())) {
                return reject("tool-allowlist");
            }
            if (!context.capabilities().contains(definition.capability())) {
                return reject("authorization");
            }
            if (!request.arguments().keySet().equals(definition.arguments())) {
                return reject("argument-shape");
            }

            String normalized;
            try {
                normalized = validateAndNormalize(definition, request.arguments());
            } catch (IllegalArgumentException rejected) {
                return reject("argument-value");
            }

            String digest = digest(definition.name() + "\n" + normalized);
            if (definition.effect() == Effect.MUTATING) {
                if (request.idempotencyKey() == null || request.idempotencyKey().isBlank()) {
                    return reject("idempotency-key");
                }
                Replay prior = replayLedger.get(request.idempotencyKey());
                if (prior != null) {
                    return prior.digest().equals(digest)
                            ? new Decision(Outcome.REPLAYED, "exact-replay", prior.result())
                            : reject("idempotency-conflict");
                }
                if (approval == null
                        || !request.callId().equals(approval.callId())
                        || !digest.equals(approval.requestDigest())
                        || approval.expiresAtEpochSecond() < context.nowEpochSecond()) {
                    return reject("approval");
                }
            }

            executions++;
            if (definition.name().equals("calculate")) {
                BigDecimal a = decimal(request.arguments().get("a"), MAX_OPERAND, 6, 18);
                BigDecimal b = decimal(request.arguments().get("b"), MAX_OPERAND, 6, 18);
                BigDecimal value = request.arguments().get("operation").equals("add")
                        ? a.add(b) : a.multiply(b);
                return new Decision(Outcome.EXECUTED, "ok", value.stripTrailingZeros().toPlainString());
            }

            String account = request.arguments().get("account");
            String value = decimal(request.arguments().get("limit"), MAX_LIMIT, 2, 9)
                    .stripTrailingZeros().toPlainString();
            limits.put(account, value);
            replayLedger.put(request.idempotencyKey(), new Replay(digest, value));
            return new Decision(Outcome.EXECUTED, "ok", value);
        }

        String mutationDigest(Request request) {
            ToolDefinition definition = definitions.get(request.tool());
            if (definition == null) throw new IllegalArgumentException("unknown tool");
            return digest(definition.name() + "\n" + validateAndNormalize(definition, request.arguments()));
        }

        int executions() { return executions; }
        String limit(String account) { return limits.get(account); }

        private static String validateAndNormalize(ToolDefinition definition, Map<String, String> args) {
            TreeMap<String, String> normalized = new TreeMap<>();
            if (definition.name().equals("calculate")) {
                String operation = args.get("operation");
                if (!Set.of("add", "multiply").contains(operation)) throw new IllegalArgumentException();
                normalized.put("operation", operation);
                normalized.put("a", decimal(args.get("a"), MAX_OPERAND, 6, 18).toPlainString());
                normalized.put("b", decimal(args.get("b"), MAX_OPERAND, 6, 18).toPlainString());
            } else {
                String account = args.get("account");
                if (account == null || !account.matches("acct-[0-9]{4}")) throw new IllegalArgumentException();
                normalized.put("account", account);
                normalized.put("limit", decimal(args.get("limit"), MAX_LIMIT, 2, 9).toPlainString());
            }
            return normalized.entrySet().stream()
                    .map(entry -> entry.getKey().length() + ":" + entry.getKey() + "="
                            + entry.getValue().length() + ":" + entry.getValue())
                    .reduce((left, right) -> left + "\n" + right).orElseThrow();
        }

        private static BigDecimal decimal(String text, BigDecimal maximum, int scale, int precision) {
            if (text == null || !text.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]{1," + scale + "})?")) {
                throw new IllegalArgumentException();
            }
            BigDecimal value = new BigDecimal(text);
            if (value.precision() > precision || value.abs().compareTo(maximum) > 0) {
                throw new IllegalArgumentException();
            }
            return value;
        }
    }

    static Decision reject(String reason) {
        return new Decision(Outcome.REJECTED, reason, "");
    }

    static String digest(String text) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(text.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception impossible) {
            throw new IllegalStateException(impossible);
        }
    }

    static int checks;
    static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }

    static Map<String, String> calculateArgs(String operation, String a, String b) {
        return Map.of("operation", operation, "a", a, "b", b);
    }

    static String oracleReason(Context context, Request request) {
        if (context.maxExecutions() == 0) return "execution-budget";
        if (request.callId() == null || request.callId().isBlank()) return "call-id";
        if (!request.tool().equals("calculate") || !context.allowedTools().contains("calculate")) {
            return "tool-allowlist";
        }
        if (!context.capabilities().contains("math")) return "authorization";
        if (!request.arguments().keySet().equals(Set.of("operation", "a", "b"))) return "argument-shape";
        String operation = request.arguments().get("operation");
        if (!Set.of("add", "multiply").contains(operation)) return "argument-value";
        try {
            String a = request.arguments().get("a"), b = request.arguments().get("b");
            if (a == null || b == null || !a.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]{1,6})?")
                    || !b.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]{1,6})?")) return "argument-value";
            BigDecimal av = new BigDecimal(a), bv = new BigDecimal(b);
            if (av.precision() > 18 || bv.precision() > 18
                    || av.abs().compareTo(new BigDecimal("1000000000")) > 0
                    || bv.abs().compareTo(new BigDecimal("1000000000")) > 0) return "argument-value";
        } catch (RuntimeException rejected) {
            return "argument-value";
        }
        return "ok";
    }

    static void exampleOneAllowlistAndAuthorization() {
        Context context = new Context(Set.of("calculate"), Set.of("math"), 1, 100);
        Executor executor = new Executor();
        Decision unknown = executor.execute(context,
                new Request("c1", "run_shell", Map.of(), ""), null);
        check(unknown.reason().equals("tool-allowlist"), "unknown tool must stop at allowlist");
        Decision denied = executor.execute(new Context(Set.of("calculate"), Set.of(), 1, 100),
                new Request("c2", "calculate", calculateArgs("add", "1", "2"), ""), null);
        check(denied.reason().equals("authorization"), "missing capability must reject");
        check(executor.executions() == 0, "rejected calls must not execute");
    }

    static void exampleTwoExactArguments() {
        Context context = new Context(Set.of("calculate"), Set.of("math"), 2, 100);
        Executor executor = new Executor();
        Decision exact = executor.execute(context,
                new Request("c1", "calculate", calculateArgs("add", "0.1", "0.2"), ""), null);
        check(exact.outcome() == Outcome.EXECUTED && exact.result().equals("0.3"), "decimal result");
        Map<String, String> extra = new LinkedHashMap<>(calculateArgs("add", "1", "2"));
        extra.put("debug", "true");
        check(executor.execute(context, new Request("c2", "calculate", extra, ""), null)
                .reason().equals("argument-shape"), "extra field must reject");
    }

    static void exampleThreeApprovalAndIdempotency() {
        Context context = new Context(Set.of("set_limit"), Set.of("billing:write"), 2, 1_000);
        Executor executor = new Executor();
        Request request = new Request("call-7", "set_limit",
                Map.of("account", "acct-0042", "limit", "250.00"), "idem-7");
        check(executor.execute(context, request, null).reason().equals("approval"), "approval required");
        String digest = executor.mutationDigest(request);
        Approval approval = new Approval("call-7", digest, 1_030);
        Decision first = executor.execute(context, request, approval);
        check(first.outcome() == Outcome.EXECUTED && executor.limit("acct-0042").equals("250"), "mutation");
        check(executor.execute(context, request, null).outcome() == Outcome.REPLAYED, "exact replay");
        Request conflict = new Request("call-8", "set_limit",
                Map.of("account", "acct-0042", "limit", "300.00"), "idem-7");
        check(executor.execute(context, conflict, null).reason().equals("idempotency-conflict"), "conflict");
        check(executor.executions() == 1, "replay and conflict must not mutate");
    }

    static void exampleFourBudget() {
        Context context = new Context(Set.of("calculate"), Set.of("math"), 1, 100);
        Executor executor = new Executor();
        check(executor.execute(context, new Request("c1", "calculate",
                calculateArgs("multiply", "-3", "4"), ""), null).result().equals("-12"), "first call");
        check(executor.execute(context, new Request("c2", "calculate",
                calculateArgs("add", "1", "2"), ""), null).reason().equals("execution-budget"), "budget");
    }

    static void seededFirstFailedGateTrials() {
        Random random = new Random(0x7A11C411L);
        for (int trial = 0; trial < 10_000; trial++) {
            int mutation = random.nextInt(8);
            int budget = mutation == 0 ? 0 : 1;
            String callId = mutation == 1 ? "" : "call-" + trial;
            String tool = mutation == 2 ? "run_shell" : "calculate";
            Set<String> allowed = mutation == 3 ? Set.of() : Set.of("calculate");
            Set<String> capabilities = mutation == 4 ? Set.of() : Set.of("math");
            Map<String, String> args = switch (mutation) {
                case 5 -> Map.of("operation", "add", "a", "1");
                case 6 -> calculateArgs("divide", "1", "2");
                case 7 -> calculateArgs("add", "1000000001", "2");
                default -> calculateArgs(random.nextBoolean() ? "add" : "multiply",
                        Integer.toString(random.nextInt(2001) - 1000),
                        Integer.toString(random.nextInt(2001) - 1000));
            };
            Context context = new Context(allowed, capabilities, budget, 100);
            Request request = new Request(callId, tool, args, "");
            Decision actual = new Executor().execute(context, request, null);
            String expected = oracleReason(context, request);
            check(actual.reason().equals(expected), "trial " + trial + ": " + expected + " != " + actual.reason());
        }
    }

    public static void main(String[] args) {
        exampleOneAllowlistAndAuthorization();
        exampleTwoExactArguments();
        exampleThreeApprovalAndIdempotency();
        exampleFourBudget();
        seededFirstFailedGateTrials();
        System.out.println("PASS: 4 named examples + 10,000 seeded first-failed-gate trials; "
                + checks + " checks");
    }
}
