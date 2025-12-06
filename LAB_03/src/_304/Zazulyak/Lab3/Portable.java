package _304.Zazulyak.Lab3;

/**
 * Інтерфейс для портативних комп’ютерів, що підтримують роботу від батареї.
 */
public interface Portable {
    /**
     * Включає режим економії батареї.
     */
    void enableBatterySaver();

    /**
     * Повертає залишок заряду батареї у відсотках.
     * @return заряд батареї (0-100%)
     */
    int getBatteryLevel();
}
