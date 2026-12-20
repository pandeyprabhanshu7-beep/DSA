import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.StringJoiner;
import java.util.regex.Pattern;

/** Converts one whitespace-tokenized binary postfix expression to prefix. */
public final class PostfixToPrefix {
    private static final Set<String> OPERATORS = Set.of("+", "-", "*", "/", "^");
    private static final List<String> OPERATOR_LIST = List.of("+", "-", "*", "/", "^");
    private static final Pattern OPERAND =
            Pattern.compile("(?:[A-Za-z_][A-Za-z0-9_]*|[+-]?[0-9]+)");

    private sealed interface Expr permits Operand, Binary {}

    private record Operand(String token) implements Expr {
        private Operand {
            if (!OPERAND.matcher(token).matches()) {
                throw new IllegalArgumentException("invalid operand: " + token);
            }
        }
    }

    private record Binary(String operator, Expr left, Expr right) implements Expr {
        private Binary {
            if (!OPERATORS.contains(operator) || left == null || right == null) {
                throw new IllegalArgumentException("invalid binary expression");
            }
        }
    }

    private PostfixToPrefix() {}

    public static String convert(String postfix) {
        String[] tokens = tokenize(postfix);
        Deque<Expr> expressions = new ArrayDeque<>();

        for (String token : tokens) {
            if (OPERATORS.contains(token)) {
                if (expressions.size() < 2) {
                    throw new IllegalArgumentException("operator missing operand: " + token);
                }
                Expr right = expressions.pop();
                Expr left = expressions.pop();
                expressions.push(new Binary(token, left, right));
            } else if (OPERAND.matcher(token).matches()) {
                expressions.push(new Operand(token));
            } else {
                throw new IllegalArgumentException("unsupported token: " + token);
            }
        }

        if (expressions.size() != 1) {
            throw new IllegalArgumentException("postfix must contain exactly one expression");
        }
        return toPrefix(expressions.pop());
    }

    private static String[] tokenize(String postfix) {
        if (postfix == null || postfix.isBlank()) {
            throw new IllegalArgumentException("postfix must not be null or blank");
        }
        return postfix.trim().split("\\s+");
    }

    private static String toPrefix(Expr root) {
        Deque<Expr> pending = new ArrayDeque<>();
        StringJoiner output = new StringJoiner(" ");
        pending.push(root);

        while (!pending.isEmpty()) {
            Expr expression = pending.pop();
            if (expression instanceof Operand operand) {
                output.add(operand.token());
            } else {
                Binary binary = (Binary) expression;
                output.add(binary.operator());
                pending.push(binary.right());
                pending.push(binary.left());
            }
        }
        return output.toString();
    }

    public static void main(String[] args) {
        long checks = 0;
        checks += requireEquals("+ A * B C", convert("A B C * +"), "nested right subtree");
        checks += requireEquals(
                "- / 20 5 ^ 2 3",
                convert("20 5 / 2 3 ^ -"),
                "two compound children");
        checks += requireEquals(
                "* + rate 7 - total 3",
                convert("rate 7 + total 3 - *"),
                "identifier tokens");
        checks += requireEquals("- -12 5", convert("-12 5 -"), "signed operand");

        for (String invalid : new String[] {"", "A +", "A B", "A ?", "A B + +"}) {
            checks += requireRejected(invalid);
        }
        checks += requireNullRejected();

        StringBuilder skewed = new StringBuilder("1 1 +");
        for (int i = 0; i < 9_999; i++) {
            skewed.append(" 1 +");
        }
        String deepPrefix = convert(skewed.toString());
        String[] deepTokens = deepPrefix.split(" ");
        checks += require(deepTokens.length == 20_001, "deep token count");
        checks += require(deepPrefix.startsWith("+ + +"), "left-skew operators first");
        checks += require(deepPrefix.endsWith("1 1 1"), "left-skew operands last");

        Random random = new Random(0x50F1C0DEL);
        for (int trial = 0; trial < 10_000; trial++) {
            Expr expression = randomExpression(random, 0);
            String postfix = postfixOracle(expression);
            String expected = prefixOracle(expression);
            checks += requireEquals(expected, convert(postfix), "seeded tree " + trial);
        }

        System.out.println(
                "PostfixToPrefix passed 4 examples + 6 malformed inputs"
                        + " + one 20,001-token skewed expression"
                        + " + 10,000 seeded trees (" + checks + " checks)");
    }

    private static Expr randomExpression(Random random, int depth) {
        if (depth >= 8 || (depth > 0 && random.nextInt(100) < 42)) {
            if (random.nextBoolean()) {
                return new Operand("v" + random.nextInt(40));
            }
            return new Operand(Integer.toString(random.nextInt(2001) - 1000));
        }
        return new Binary(
                OPERATOR_LIST.get(random.nextInt(OPERATOR_LIST.size())),
                randomExpression(random, depth + 1),
                randomExpression(random, depth + 1));
    }

    private static String postfixOracle(Expr expression) {
        StringJoiner output = new StringJoiner(" ");
        writePostfix(expression, output);
        return output.toString();
    }

    private static void writePostfix(Expr expression, StringJoiner output) {
        if (expression instanceof Operand operand) {
            output.add(operand.token());
            return;
        }
        Binary binary = (Binary) expression;
        writePostfix(binary.left(), output);
        writePostfix(binary.right(), output);
        output.add(binary.operator());
    }

    private static String prefixOracle(Expr expression) {
        StringJoiner output = new StringJoiner(" ");
        writePrefix(expression, output);
        return output.toString();
    }

    private static void writePrefix(Expr expression, StringJoiner output) {
        if (expression instanceof Operand operand) {
            output.add(operand.token());
            return;
        }
        Binary binary = (Binary) expression;
        output.add(binary.operator());
        writePrefix(binary.left(), output);
        writePrefix(binary.right(), output);
    }

    private static long requireEquals(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
        return 1;
    }

    private static long requireRejected(String input) {
        try {
            convert(input);
        } catch (IllegalArgumentException expected) {
            return 1;
        }
        throw new AssertionError("expected rejection: " + input);
    }

    private static long requireNullRejected() {
        try {
            convert(null);
        } catch (IllegalArgumentException expected) {
            return 1;
        }
        throw new AssertionError("expected null rejection");
    }

    private static long require(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label);
        }
        return 1;
    }
}
