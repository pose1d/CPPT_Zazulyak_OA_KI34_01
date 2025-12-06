package _304.Zazulyak.Lab2;

import java.util.Scanner;

/**
 * Драйвер для тестування класу Computer.
 */
public class ComputerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Скільки комп’ютерів хочете створити? ");
        int n = sc.nextInt();
        sc.nextLine(); // очищення буфера

        Computer[] computers = new Computer[n];

        // Введення параметрів комп’ютерів
        for (int i = 0; i < n; i++) {
            System.out.println("\n=== Створення комп’ютера #" + (i + 1) + " ===");

            System.out.print("Введіть модель процесора (або Enter для дефолту Intel i5): ");
            String proc = sc.nextLine();
            if (proc.isEmpty()) proc = "Intel i5";

            System.out.print("Введіть обсяг пам’яті (GB, або Enter для дефолту 8): ");
            String memInput = sc.nextLine();
            int mem = memInput.isEmpty() ? 8 : Integer.parseInt(memInput);

            System.out.print("Введіть обсяг накопичувача (GB, або Enter для дефолту 512): ");
            String storInput = sc.nextLine();
            int stor = storInput.isEmpty() ? 512 : Integer.parseInt(storInput);

            computers[i] = new Computer(proc, mem, stor);
            System.out.println("Комп’ютер створено!");
        }

        // Тестування всіх комп’ютерів
        for (int i = 0; i < n; i++) {
            Computer pc = computers[i];
            System.out.println("\n=== Тестування комп’ютера #" + (i + 1) + " ===");

            pc.turnOn();
            System.out.println("Стан після увімкнення: " + (pc.isRunning() ? "Увімкнений" : "Вимкнений"));
            pc.showConfig();

            System.out.print("\nНа скільки GB збільшити пам’ять? ");
            int addMem = sc.nextInt();
            pc.upgradeMemory(addMem);

            System.out.print("На скільки GB збільшити накопичувач? ");
            int addStor = sc.nextInt();
            pc.upgradeStorage(addStor);

            sc.nextLine(); // очищення буфера
            System.out.print("Введіть нову модель процесора: ");
            String newProc = sc.nextLine();
            pc.changeProcessor(newProc);

            System.out.println("\nОновлена конфігурація:");
            pc.showConfig();

            pc.restart();
            pc.turnOff();
            pc.closeLogger();
        }

        System.out.println("\n=== Тестування завершено. Лог збережено у computer_log.txt ===");
        sc.close();
    }
}
