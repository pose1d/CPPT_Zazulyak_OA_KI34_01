package KI_304.Zazulyak.Lab5;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Клас {@code CalcApp} демонструє роботу {@link ExpressionCalculator} та {@link FileHandler}.
 * <p>
 * Послідовність роботи програми:
 * <ul>
 *   <li>Зчитує значення x з клавіатури</li>
 *   <li>Обчислює y = ctg(x) / sin(7x - 1)</li>
 *   <li>Записує результат у текстовий і двійковий файли</li>
 *   <li>Зчитує результати назад і виводить у консоль</li>
 * </ul>
 * </p>
 */
public class CalcApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpressionCalculator calc = new ExpressionCalculator();
        FileHandler fileHandler = new FileHandler();

        try {
            System.out.print("Введіть значення x: ");
            double x = sc.nextDouble();

            double y = calc.calculate(x);
            System.out.println("Результат: y = " + y);

            // Запис і читання текстового файлу
            fileHandler.writeText(x, y, "result.txt");
            fileHandler.readText("result.txt");

            // Запис і читання двійкового файлу
            fileHandler.writeBinary(y, "result.bin");
            fileHandler.readBinary("result.bin");

        } catch (InputMismatchException e) {
            System.err.println("Помилка: введено нечислове значення!");
        } catch (ArithmeticException e) {
            System.err.println("Математична помилка: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Помилка введення/виведення: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Програма завершила роботу.");
        }
    }
}
