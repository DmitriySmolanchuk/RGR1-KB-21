package ua.rgr1;

/**
 * Простий парсер математичних виразів.
 * Підтримує: +, -, *, /, ^, дужки, x, sin, cos, tan, sqrt, log, exp.
 */
public final class ExpressionParser {

    private static String expression;
    private static int position;
    private static double xValue;

    private ExpressionParser() {
    }

    public static double evaluate(String sourceExpression, double x) {
        expression = sourceExpression.replace(" ", "").toLowerCase();
        position = 0;
        xValue = x;

        double result = parseExpression();

        if (position < expression.length()) {
            throw new RuntimeException("Зайві символи у формулі: " + expression.substring(position));
        }

        return result;
    }

    private static double parseExpression() {
        double result = parseTerm();

        while (position < expression.length()) {
            char operator = expression.charAt(position);

            if (operator == '+') {
                position++;
                result += parseTerm();
            } else if (operator == '-') {
                position++;
                result -= parseTerm();
            } else {
                break;
            }
        }

        return result;
    }

    private static double parseTerm() {
        double result = parsePower();

        while (position < expression.length()) {
            char operator = expression.charAt(position);

            if (operator == '*') {
                position++;
                result *= parsePower();
            } else if (operator == '/') {
                position++;
                result /= parsePower();
            } else {
                break;
            }
        }

        return result;
    }

    private static double parsePower() {
        double result = parseFactor();

        while (position < expression.length()) {
            char operator = expression.charAt(position);

            if (operator == '^') {
                position++;
                result = Math.pow(result, parseFactor());
            } else {
                break;
            }
        }

        return result;
    }

    private static double parseFactor() {
        if (position >= expression.length()) {
            throw new RuntimeException("Неочікуваний кінець формули");
        }

        char current = expression.charAt(position);

        if (current == '+') {
            position++;
            return parseFactor();
        }

        if (current == '-') {
            position++;
            return -parseFactor();
        }

        if (current == '(') {
            position++;
            double result = parseExpression();

            if (position >= expression.length() || expression.charAt(position) != ')') {
                throw new RuntimeException("Пропущено закриваючу дужку");
            }

            position++;
            return result;
        }

        if (Character.isDigit(current) || current == '.') {
            return parseNumber();
        }

        if (current == 'x') {
            position++;
            return xValue;
        }

        if (Character.isLetter(current)) {
            return parseFunction();
        }

        throw new RuntimeException("Невідомий символ: " + current);
    }

    private static double parseNumber() {
        int start = position;

        while (position < expression.length()
                && (Character.isDigit(expression.charAt(position))
                || expression.charAt(position) == '.')) {
            position++;
        }

        return Double.parseDouble(expression.substring(start, position));
    }

    private static double parseFunction() {
        int start = position;

        while (position < expression.length() && Character.isLetter(expression.charAt(position))) {
            position++;
        }

        String name = expression.substring(start, position);

        if (position >= expression.length() || expression.charAt(position) != '(') {
            throw new RuntimeException("Після назви функції мають бути дужки");
        }

        position++;
        double argument = parseExpression();

        if (position >= expression.length() || expression.charAt(position) != ')') {
            throw new RuntimeException("Пропущено закриваючу дужку після функції");
        }

        position++;

        if ("sin".equals(name)) {
            return Math.sin(argument);
        }

        if ("cos".equals(name)) {
            return Math.cos(argument);
        }

        if ("tan".equals(name)) {
            return Math.tan(argument);
        }

        if ("sqrt".equals(name)) {
            return Math.sqrt(argument);
        }

        if ("log".equals(name)) {
            return Math.log(argument);
        }

        if ("exp".equals(name)) {
            return Math.exp(argument);
        }

        throw new RuntimeException("Невідома функція: " + name);
    }
}
