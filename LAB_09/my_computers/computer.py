"""
Модуль містить базовий клас Computer.
"""


class Computer:
    """
    Базовий клас, що описує комп'ютер.
    """

    def __init__(self, brand: str, cpu: str, ram: int):
        """
        Ініціалізація параметрів комп'ютера.

        :param brand: виробник
        :param cpu: процесор
        :param ram: обсяг оперативної пам'яті (ГБ)
        """
        self.brand = brand
        self.cpu = cpu
        self.ram = ram

    def show_info(self):
        """Вивести інформацію про комп'ютер."""
        print(f"Бренд: {self.brand}")
        print(f"Процесор: {self.cpu}")
        print(f"ОЗП: {self.ram} ГБ")

    def upgrade_ram(self, amount: int):
        """
        Збільшити обсяг оперативної пам'яті.

        :param amount: на скільки додати (ГБ)
        """
        self.ram += amount
