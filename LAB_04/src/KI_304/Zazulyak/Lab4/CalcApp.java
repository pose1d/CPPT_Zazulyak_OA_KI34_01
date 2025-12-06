package KI_304.Zazulyak.Lab4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Клас {@code CalcApp} є програмою-драйвером для демонстрації роботи {@link ExpressionCalculator}.
 *
 * Програма виконує такі дії:
 * <ul>
 *   <li>Зчитує значення аргументу {@code x} з клавіатури,</li>
 *   <li>Обчислює вираз y = ctg(x) / sin(7x - 1),</li>
 *   <li>Обробляє можливі виключення,</li>
 *   <li>Записує результат у файл result.txt.</li>
 * </ul>
 *
 *
 * Передбачена обробка трьох типів виключень:
 * <ul>
 *   <li>{@link InputMismatchException} — якщо користувач вводить не число,</li>
 *   <li>{@link ArithmeticException} — при діленні на нуль,</li>
 *   <li>{@link IOException} — при помилці запису у файл.</li>
 * </ul>
 *
 *
 * @author
 *     Зазуляк Олег, група КІ-304
 * @version
 *     1.1
 */
public class CalcApp {

    /**
     * Точка входу в програму.
     * Виконує зчитування даних, обчислення виразу, обробку виключень і запис результату у файл.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpressionCalculator calc = new ExpressionCalculator();

        try {
            System.out.print("Введіть значення x: ");
            double x = sc.nextDouble();

            try (FileWriter writer = new FileWriter("result.txt")) {
                double y = calc.calculate(x);
                System.out.printf("Результат обчислення: y = %.6f%n", y);
                writer.write(String.format("x = %.6f; y = %.6f%n", x, y));
                System.out.println("Результат записано у файл result.txt");
            } catch (ArithmeticException e) {
                System.err.println("Математична помилка: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Помилка запису у файл: " + e.getMessage());
            }

        } catch (InputMismatchException e) {
            System.err.println("Помилка: потрібно ввести число!");
        } finally {
            sc.close();
        }
    }
}
