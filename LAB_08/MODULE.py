"""
Модуль містить функції для обчислення виразу y = ctg(x) / sin(7x - 1)
а також функції для читання та запису даних у текстові та двійкові файли.
"""

import math
import struct


def calculate_y(x: float) -> float:
    """
    Обчислює значення y = ctg(x) / sin(7x - 1)
    :param x: значення аргументу
    :return: значення y
    """
    # ctg(x) = cos(x) / sin(x)
    if math.sin(x) == 0:
        raise ValueError("ctg(x) не існує, бо sin(x) = 0")

    denominator = math.sin(7 * x - 1)
    if denominator == 0:
        raise ValueError("sin(7x - 1) = 0 → ділення на нуль неможливе")

    ctg_x = math.cos(x) / math.sin(x)
    y = ctg_x / denominator

    return y


# ---------------- ТЕКСТОВИЙ ФАЙЛ ----------------

def write_text(filename: str, value: float):
    """
    Записує результат у текстовий файл.
    """
    with open(filename, "w", encoding="utf-8") as f:
        f.write(str(value))


def read_text(filename: str) -> float:
    """
    Зчитує число з текстового файла.
    """
    with open(filename, "r", encoding="utf-8") as f:
        return float(f.read())


# ---------------- ДВІЙКОВИЙ ФАЙЛ ----------------

def write_binary(filename: str, value: float):
    """
    Записує число у двійковий файл.
    format 'd' означає double (8 байт)
    """
    with open(filename, "wb") as f:
        f.write(struct.pack('d', value))


def read_binary(filename: str) -> float:
    """
    Зчитує число з двійкового файла.
    """
    with open(filename, "rb") as f:
        return struct.unpack('d', f.read())[0]
