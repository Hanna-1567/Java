package opg.example;

public abstract class  Calculator {

    public static double add(double a, double b) {
        validateInputs(a, b);
        return a + b;
    }

    public static double subtract(double a, double b) {
        validateInputs(a, b);
        return a - b;
    }

    public static double multiply(double a, double b) {
        validateInputs(a, b);
        return a * b;
    }

    public static double divide(double a, double b) {
        validateInputs(a, b);

        try {
            // Для double ділення на нуль не викидає виняток самостійно,
            // тому перевіряємо ділитель явно.
            if (b == 0.0) {
                throw new ArithmeticException("ділення на нуль");
            }
            return a / b;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Помилка ділення: " + e.getMessage());
        }
    }

    public static double sqrt(double a) {
        validateInputs(a);

        if (a < 0) {
            throw new InvalidInputException("Квадратний корінь із від'ємного числа не визначений: " + a);
        }
        return Math.sqrt(a);
    }

    private static void validateInputs(double... values) {
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new InvalidInputException("Некоректне вхідне значення: " + value);
            }
        }
    }
}
