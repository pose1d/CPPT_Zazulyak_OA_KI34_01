package _304.Zazulyak.Lab2;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Клас Computer моделює комп'ютер з процесором, пам’яттю та накопичувачем.
 */
public class Computer {
    // --- Поля ---
    private String processor;
    private int memory;
    private int storage;

    private boolean isOn;
    private PrintWriter logWriter;

    // --- Конструктори ---
    public Computer(String processor, int memory, int storage) {
        this.processor = processor;
        this.memory = memory;
        this.storage = storage;
        initLogger();
    }

    public Computer() {
        this("Intel i5", 8, 512);
    }

    // --- Логування ---
    private void initLogger() {
        try {
            logWriter = new PrintWriter(new FileWriter("computer_log.txt", true));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void log(String msg) {
        if (logWriter != null) {
            logWriter.println(msg);
            logWriter.flush();
        }
    }

    public void closeLogger() {
        if (logWriter != null) {
            log("Закриття логу");
            logWriter.close();
        }
    }

    // --- Методи ---
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            log("Комп’ютер увімкнено");
        }
    }

    public void turnOff() {
        if (isOn) {
            isOn = false;
            log("Комп’ютер вимкнено");
        }
    }

    public void restart() {
        if (isOn) {
            log("Перезавантаження...");
        }
    }

    public void upgradeMemory(int extraGb) {
        memory += extraGb;
        log("Додано пам’яті: " + extraGb + "GB");
    }

    public void upgradeStorage(int extraGb) {
        storage += extraGb;
        log("Додано накопичувач: +" + extraGb + "GB");
    }

    public void changeProcessor(String newProcessor) {
        log("Заміна процесора: " + processor + " -> " + newProcessor);
        processor = newProcessor;
    }

    public void showConfig() {
        log("Вивід конфігурації");
        System.out.println(this);
    }

    public boolean isRunning() {
        return isOn;
    }

    public String getProcessor() {
        return processor;
    }

    public String getMemory() {
        return memory + "GB RAM";
    }

    public String getStorage() {
        return storage + "GB Disk";
    }

    @Override
    public String toString() {
        return "Комп’ютер:\n Процесор: " + processor +
                "\n Пам’ять: " + memory + "GB" +
                "\n Накопичувач: " + storage + "GB" +
                "\n Стан: " + (isOn ? "Увімкнений" : "Вимкнений");
    }
}
