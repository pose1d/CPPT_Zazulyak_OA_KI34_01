import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Lab1Zazulyak304
 * Реалізація програми для генерації квадратної матриці з заштрихованою
 * трикутною областю. Розмір матриці і символ-запов.
 */
public class Lab1Zazulyak304 {

    /**
     * Точка входу в програму.
     * @param args не використовуються
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Введіть розмір квадратної матриці (ціле додатнє число): ");
            String sizeLine = sc.nextLine().trim();
            if (sizeLine.isEmpty()) {
                System.err.println("Розмір не введено. Програма перервана.");
                System.exit(1);
            }
            int n;
            try {
                n = Integer.parseInt(sizeLine);
                if (n <= 0) {
                    System.err.println("Розмір має бути додатнім. Програма перервана.");
                    System.exit(1);
                }
            } catch (NumberFormatException ex) {
                System.err.println("Невірний формат розміру. Програма перервана.");
                System.exit(1);
                return;
            }

            System.out.print("Введіть символ-заповнювач (один символ): ");
            String chLine = sc.nextLine();
            if (chLine == null || chLine.trim().isEmpty() || chLine.trim().length() != 1) {
                System.err.println("Потрібно ввести рівно один символ. Програма перервана.");
                System.exit(1);
            }
            char fillChar = chLine.trim().charAt(0);

            char[][] matrix = generateTriangleMatrix(n, fillChar);

            // Вивід на екран
            System.out.println("\nСформована матриця:");
            printMatrixToConsole(matrix);

            // Запис у файл
            String outFileName = "Lab1_output.txt";
            writeMatrixToFile(matrix, outFileName);
            System.out.println("\nМатриця збережена у файл: " + outFileName);

        } finally {
            sc.close();
        }
    }

    /**
     * Генерує квадратну матрицю розміру n×n, у якій заштрихована правостороння
     * трикутна область.
     *
     * @param n розмір матриці (n &gt; 0)
     * @param fill символ-заповнювач для заштрихованої області
     * @return матриця символів
     */
    public static char[][] generateTriangleMatrix(int n, char fill) {
        char[][] mat = new char[n][n];
        double mid = (n - 1) / 2.0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                boolean inTriangle;
                if (i <= mid) {
                    inTriangle = j <= i;
                } else {
                    inTriangle = j <= (n - 1 - i);
                }
                mat[i][j] = inTriangle ? fill : ' ';
            }
        }
        return mat;
    }

    /**
     * Виводить матрицю у консоль.
     * @param mat матриця символів
     */
    public static void printMatrixToConsole(char[][] mat) {
        for (char[] row : mat) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    /**
     * Записує матрицю у текстовий файл.
     * @param mat матриця символів
     * @param filename ім'я файлу
     */
    public static void writeMatrixToFile(char[][] mat, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (char[] row : mat) {
                bw.write(row);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Помилка запису у файл: " + e.getMessage());
        }
    }
}
