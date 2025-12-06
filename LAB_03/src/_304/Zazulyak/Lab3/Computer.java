package _304.Zazulyak.Lab3;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Абстрактний клас Computer моделює базовий комп’ютер.
 * Містить процесор, пам’ять та накопичувач, методи управління і логування.
 */
public abstract class Computer {
    protected String processor;
    protected int memory;
    protected int storage;
    protected boolean isOn;
    protected PrintWriter logWriter;

    /**
     * Конструктор комп’ютера з параметрами.
     * @param processor модель процесора
     * @param memory обсяг пам’яті (GB)
     * @param storage обсяг накопичувача (GB)
     */
    public Computer(String processor, int memory, int storage) {
        this.processor = processor;
        this.memory = memory;
        this.storage = storage;
        initLogger();
    }

    /**
     * Ініціалізація лог-файлу.
     */
    private void initLogger() {
        try {
            logWriter = new PrintWriter(new FileWriter("computer_log.txt", true));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Логування дії.
     * @param msg повідомлення
     */
    protected void log(String msg) {
        if (logWriter != null) {
            logWriter.println(msg);
            logWriter.flush();
        }
    }

    /**
     * Закриття лог-файлу.
     */
    public void closeLogger() {
        if (logWriter != null) {
            log("Закриття логу");
            logWriter.close();
        }
    }

    /**
     * Увімкнення комп’ютера.
     */
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            log("Комп’ютер увімкнено");
        }
    }

    /**
     * Вимкнення комп’ютера.
     */
    public void turnOff() {
        if (isOn) {
            isOn = false;
            log("Комп’ютер вимкнено");
        }
    }

    /**
     * Перезапуск комп’ютера.
     */
    public void restart() {
        if (isOn) log("Перезавантаження...");
    }

    /**
     * Додавання пам’яті.
     * @param extraGb кількість GB
     */
    public void upgradeMemory(int extraGb) {
        memory += extraGb;
        log("Додано пам’яті: " + extraGb + "GB");
    }

    /**
     * Додавання накопичувача.
     * @param extraGb кількість GB
     */
    public void upgradeStorage(int extraGb) {
        storage += extraGb;
        log("Додано накопичувач: +" + extraGb + "GB");
    }

    /**
     * Зміна процесора.
     * @param newProcessor нова модель процесора
     */
    public void changeProcessor(String newProcessor) {
        log("Заміна процесора: " + processor + " -> " + newProcessor);
        processor = newProcessor;
    }

    /**
     * Показ конфігурації комп’ютера.
     */
    public void showConfig() {
        // логування дії
        log("Вивід конфігурації: " + this.processor + ", " + this.memory + "GB, " + this.storage + "GB");
        // вивід на консоль
        System.out.println(this);
    }


    public boolean isRunning() {
        return isOn;
    }

    @Override
    public String toString() {
        return "Комп’ютер:\n Процесор: " + processor +
                "\n Пам’ять: " + memory + "GB" +
                "\n Накопичувач: " + storage + "GB" +
                "\n Стан: " + (isOn ? "Увімкнений" : "Вимкнений");
    }
}
