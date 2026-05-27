package ua.rgr1;

/**
 * Клас зберігає функцію у вигляді рядка та дозволяє обчислити її значення.
 */
public class Function implements Evaluatable {

    private final String formula;

    public Function(String formula) {
        if (formula == null || formula.trim().isEmpty()) {
            throw new IllegalArgumentException("Формула не може бути порожньою");
        }

        this.formula = formula;
    }

    public String getFormula() {
        return formula;
    }

    @Override
    public double evaluate(double x) {
        return ExpressionParser.evaluate(formula, x);
    }

    @Override
    public String toString() {
        return "f(x) = " + formula;
    }
}
