"""
Модуль містить похідний клас Laptop.
"""

from .computer import Computer


class Laptop(Computer):
    """
    Клас-нащадок для портативних комп'ютерів (ноутбуків).
    """

    def __init__(self, brand: str, cpu: str, ram: int, battery_life: float):
        """
        Ініціалізація ноутбука.

        :param brand: виробник
        :param cpu: процесор
        :param ram: оперативна пам'ять
        :param battery_life: час автономної роботи (години)
        """
        super().__init__(brand, cpu, ram)
        self.battery_life = battery_life

    def show_info(self):
        """Перевизначення методу з базового класу."""
        super().show_info()
        print(f"Час роботи батареї: {self.battery_life} год.")

    def use_battery(self, hours: float):
        """
        Імітація розрядження батареї.

        :param hours: час використання в годинах
        """
        if hours > self.battery_life:
            print("Батарея повністю розряджена!")
            self.battery_life = 0
        else:
            self.battery_life -= hours
