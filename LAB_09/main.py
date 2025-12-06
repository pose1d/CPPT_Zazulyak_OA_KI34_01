"""
Головний модуль програми. Демонструє роботу базового та похідного класів.
"""

from my_computers.computer import Computer
from my_computers.laptop import Laptop


def main():
    # Створення об'єкта базового класу
    pc = Computer("Dell", "Intel i5", 8)
    print("=== Стаціонарний комп'ютер ===")
    pc.show_info()
    print("Оновлюємо ОЗП +8 ГБ...")
    pc.upgrade_ram(8)
    pc.show_info()

    print("\n=== Ноутбук ===")
    laptop = Laptop("HP", "Ryzen 5", 16, 6.5)
    laptop.show_info()

    print("\nНоутбук попрацював 2 години...")
    laptop.use_battery(2)
    laptop.show_info()


if __name__ == "__main__":
    main()
