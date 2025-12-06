package KI_304.Zazulyak.Lab4;

/**
 * Клас {@code ExpressionCalculator} виконує обчислення виразу y = ctg(x) / sin(7x - 1).
 *
 * Містить метод {@link #calculate(double)}, який виконує математичні розрахунки
 * і може згенерувати {@link ArithmeticException}, якщо ділення на нуль або
 * некоректне значення аргументів.
 *
 * Призначений для використання у програмі-драйвері {@link CalcApp}.
 *
 * @author
 *     Зазуляк Олег, група КІ-304
 * @version
 *     1.0
 */
public class ExpressionCalculator {

    /**
     * Обчислює значення функції y = ctg(x) / sin(7x - 1)
     *
     * @param x аргумент функції
     * @return значення y
     * @throws ArithmeticException якщо sin(x) = 0 або sin(7x - 1) = 0
     */
    public double calculate(double x) throws ArithmeticException {
        double sinX = Math.sin(x);
        double cosX = Math.cos(x);
        double sin7x1 = Math.sin(7 * x - 1);

        if (Math.abs(sinX) < 1e-9)
            throw new ArithmeticException("Помилка: sin(x) = 0, неможливо обчислити ctg(x).");
        if (Math.abs(sin7x1) < 1e-9)
            throw new ArithmeticException("Помилка: sin(7x - 1) = 0, ділення на нуль.");

        double ctgX = cosX / sinX;
        return ctgX / sin7x1;
    }
}
