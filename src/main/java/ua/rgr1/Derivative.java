package ua.rgr1;

/**
 * Клас для чисельного обчислення похідної функції.
 */
public class Derivative implements Differentiable {

    private final Evaluatable function;
    private final double step;

    public Derivative(Evaluatable function) {
        this(function, 0.00001);
    }

    public Derivative(Evaluatable function, double step) {
        if (function == null) {
            throw new IllegalArgumentException("Функція не може бути null");
        }

        if (step <= 0) {
            throw new IllegalArgumentException("Крок має бути додатним");
        }

        this.function = function;
        this.step = step;
    }

    @Override
    public double derivative(double x) {
        double y1 = function.evaluate(x + step);
        double y2 = function.evaluate(x - step);

        return (y1 - y2) / (2 * step);
    }
}
