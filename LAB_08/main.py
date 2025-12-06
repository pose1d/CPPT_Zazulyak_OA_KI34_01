from MODULE import (
    calculate_y,
    write_text, read_text,
    write_binary, read_binary
)

x = float(input("Введіть значення x: "))

try:
    y = calculate_y(x)
    print(f"Обчислене значення y = {y}")

    # Запис у текстовий файл
    write_text("result.txt", y)
    print("Результат записано у result.txt")

    # Запис у двійковий файл
    write_binary("result.bin", y)
    print("Результат записано у result.bin")

    # Зчитування назад
    print("\nПеревірка зчитування:")
    print("З текстового файла:", read_text("result.txt"))
    print("З двійкового файла:", read_binary("result.bin"))

except ValueError as e:
    print("Помилка:", e)
