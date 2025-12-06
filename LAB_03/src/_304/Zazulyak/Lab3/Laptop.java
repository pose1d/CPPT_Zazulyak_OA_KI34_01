package _304.Zazulyak.Lab3;

/**
 * Клас Laptop моделює ноутбук, розширює абстрактний Computer і реалізує Portable.
 */
public class Laptop extends Computer implements Portable {
    private int batteryLevel; // від 0 до 100
    private boolean batterySaver;

    /**
     * Конструктор ноутбука.
     * @param processor модель процесора
     * @param memory обсяг пам’яті
     * @param storage обсяг накопичувача
     * @param batteryLevel початковий заряд батареї
     */
    public Laptop(String processor, int memory, int storage, int batteryLevel) {
        super(processor, memory, storage);
        this.batteryLevel = batteryLevel;
        this.batterySaver = false;
    }

    @Override
    public void enableBatterySaver() {
        batterySaver = true;
        log("Увімкнено режим економії батареї");
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    /**
     * Імітує витрату батареї при роботі комп’ютера.
     * @param percent відсоток зменшення заряду
     */
    public void drainBattery(int percent) {
        batteryLevel -= percent;
        if (batteryLevel < 0) batteryLevel = 0;
        log("Витрачено батареї: " + percent + "%, залишок: " + batteryLevel + "%");
    }

    @Override
    public String toString() {
        // тільки форматований текст, без логування
        return "Комп’ютер:\n Процесор: " + processor +
                "\n Пам’ять: " + memory + "GB" +
                "\n Накопичувач: " + storage + "GB" +
                "\n Стан: " + (isOn ? "Увімкнений" : "Вимкнений") +
                "\n Заряд батареї: " + batteryLevel + "%" +
                "\n Режим економії: " + (batterySaver ? "Увімкнено" : "Вимкнено");
    }

}
