"""
Модуль для генерації заштрихованої частини квадратної матриці
у вигляді зубчатого списку.
"""

def generate_matrix(rows_num: int, filler: str):
    """
    Генерує зубчатий список із заштрихованою частиною квадратної матриці:
    зліва — трикутник, який доходить до середини квадрата.

    :param rows_num: розмір квадратної матриці
    :param filler: символ-заповнювач
    :return: зубчатий список (list of lists)
    """
    lst = []
    mid = rows_num // 2  # середина квадрата

    for i in range(rows_num):
        row = []
        if i <= mid:
            # верхня половина
            for j in range(i + 1):
                row.append(filler)
        else:
            # нижня половина
            for j in range(rows_num - i):
                row.append(filler)
        lst.append(row)
    return lst


def replace_last(matrix, new_symbol):
    """
    Заміняє останній елемент кожного підмасиву на новий символ.
    """
    for row in matrix:
        if row:  # якщо рядок не пустий
            row[-1] = new_symbol


def print_matrix(matrix):
    """
    Виводить матрицю (зубчатий список) на екран.

    :param matrix: список списків
    """
    for row in matrix:
        print("".join(row))
