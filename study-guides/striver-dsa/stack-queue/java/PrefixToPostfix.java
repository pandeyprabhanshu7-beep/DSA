import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.StringJoiner;
import java.util.regex.Pattern;

/**
 * Converts one whitespace-tokenized binary prefix expression to postfix.
 *
 * <p>Run directly with Java 21 source-file launch:
 * {@code java PrefixToPostfix.java}
 */
public final class PrefixToPostfix {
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

    private record Frame(Expr expression, boolean expanded) {}

    private PrefixToPostfix() {}

    public static String convert(String prefix) {
        String[] tokens = tokenize(prefix);
        Deque<Expr> expressions = new ArrayDeque<>();

        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (OPERATORS.contains(token)) {
                if (expressions.size() < 2) {
                    throw new IllegalArgumentException("operator missing operand: " + token);
                }
                Expr left = expressions.pop();
                Expr right = expressions.pop();
                expressions.push(new Binary(token, left, right));
            } else if (OPERAND.matcher(token).matches()) {
                expressions.push(new Operand(token));
            } else {
                throw new IllegalArgumentException("unsupported token: " + token);
            }
        }

        if (expressions.size() != 1) {
            throw new IllegalArgumentException("prefix must contain exactly one expression");
        }
        return toPostfix(expressions.pop());
    }

    private static String[] tokenize(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            throw new IllegalArgumentException("prefix must not be null or blank");
        }
        return prefix.trim().split("\\s+");
    }

    private static String toPostfix(Expr root) {
        Deque<Frame> work = new ArrayDeque<>();
        StringJoiner output = new StringJoiner(" ");
        work.push(new Frame(root, false));

        while (!work.isEmpty()) {
            Frame frame = work.pop();
            Expr expression = frame.expression();
            if (expression instanceof Operand operand) {
                output.add(operand.token());
            } else {
                Binary binary = (Binary) expression;
                if (frame.expanded()) {
                    output.add(binary.operator());
                } else {
                    work.push(new Frame(binary, true));
                    work.push(new Frame(binary.right(), false));
                    work.push(new Frame(binary.left(), false));
                }
            }
        }
        return output.toString();
    }

    public static void main(String[] args) {
        long checks = 0;
        checks += requireEquals("A B C * +", convert("+ A * B C"), "nested right subtree");
        checks += requireEquals(
                "20 5 / 2 3 ^ -",
                convert("- / 20 5 ^ 2 3"),
                "two compound children");
        checks += requireEquals(
                "rate 7 + total 3 - *",
                convert("* + rate 7 - total 3"),
                "identifier tokens");
        checks += requireEquals("-12 5 -", convert("- -12 5"), "signed operand");

        for (String invalid : new String[] {"", "+ A", "A B", "+ A ?", "+ + A B"}) {
            checks += requireRejected(invalid);
        }
        checks += requireNullRejected();

        StringBuilder skewed = new StringBuilder();
        for (int i = 0; i < 10_000; i++) {
            skewed.append("+ 1 ");
        }
        skewed.append('1');
        String deepPostfix = convert(skewed.toString());
        String[] deepTokens = deepPostfix.split(" ");
        checks += require(deepTokens.length == 20_001, "deep token count");
        checks += require(deepPostfix.startsWith("1 1 1"), "deep operands first");
        checks += require(deepPostfix.endsWith("+ + +"), "deep operators last");

        Random random = new Random(0x51A6C0DEL);
        for (int trial = 0; trial < 10_000; trial++) {
            Expr expression = randomExpression(random, 0);
            String prefix = prefixOracle(expression);
            String expected = postfixOracle(expression);
            checks += requireEquals(expected, convert(prefix), "seeded tree " + trial);
        }

        System.out.println(
                "PrefixToPostfix passed 4 examples + 6 malformed inputs"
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
