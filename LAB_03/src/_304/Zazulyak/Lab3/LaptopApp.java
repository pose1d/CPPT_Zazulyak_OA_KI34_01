package _304.Zazulyak.Lab3;

import java.util.Scanner;

/**
 * Драйвер для тестування Laptop.
 */
public class LaptopApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Створення ноутбука ===");

        System.out.print("Модель процесора: ");
        String proc = sc.nextLine();

        System.out.print("Пам'ять (GB): ");
        int mem = sc.nextInt();

        System.out.print("Накопичувач (GB): ");
        int stor = sc.nextInt();

        System.out.print("Початковий заряд батареї (%): ");
        int battery = sc.nextInt();

        Laptop laptop = new Laptop(proc, mem, stor, battery);

        laptop.turnOn();
        laptop.showConfig();

        System.out.println("\nВикористання батареї на 20%");
        laptop.drainBattery(20);

        System.out.println("Увімкнення режиму економії батареї");
        laptop.enableBatterySaver();

        laptop.showConfig();
        laptop.turnOff();
        laptop.closeLogger();

        sc.close();
    }
}
