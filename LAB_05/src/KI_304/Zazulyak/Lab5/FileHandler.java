package KI_304.Zazulyak.Lab5;

import java.io.*;

/**
 * Клас {@code FileHandler} забезпечує читання та запис результатів у текстовому та двійковому форматах.
 *
 * <p>Використовується для збереження результатів роботи {@link ExpressionCalculator}.</p>
 */
public class FileHandler {

    /**
     * Записує результат обчислення у текстовий файл.
     *
     * @param x аргумент
     * @param y результат
     * @param filename ім’я файлу
     * @throws IOException якщо виникла помилка запису у файл
     */
    public void writeText(double x, double y, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("x = " + x + ", y = " + y + "\n");
        }
    }

    /**
     * Зчитує результат із текстового файлу.
     *
     * @param filename ім’я файлу
     * @throws IOException якщо виникла помилка зчитування
     */
    public void readText(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            System.out.println("Зчитано з текстового файлу: " + line);
        }
    }

    /**
     * Записує результат у двійковий файл.
     *
     * @param y значення функції
     * @param filename ім’я файлу
     * @throws IOException якщо виникла помилка запису
     */
    public void writeBinary(double y, String filename) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(filename))) {
            out.writeDouble(y);
        }
    }

    /**
     * Зчитує результат із двійкового файлу.
     *
     * @param filename ім’я файлу
     * @throws IOException якщо виникла помилка зчитування
     */
    public void readBinary(String filename) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(filename))) {
            double y = in.readDouble();
            System.out.println("Зчитано з двійкового файлу: y = " + y);
        }
    }
}
