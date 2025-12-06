import sys
from MODULE import generate_matrix, print_matrix, replace_last

rows_num = int(input("Введіть розмір квадратної матриці: "))
filler = input("Введіть символ-заповнювач: ")

if len(filler) == 0:
    print("Не введено символ-заповнювач")
    sys.exit(1)
elif len(filler) > 1:
    print("Забагато символів-заповнювачів")
    sys.exit(1)

new_symbol = input("Введіть символ для заміни останнього елемента: ")

if len(new_symbol) == 0:
    print("Не введено символ заміни")
    sys.exit(1)
elif len(new_symbol) > 1:
    print("Забагато символів заміни")
    sys.exit(1)

# Генерація матриці
matrix = generate_matrix(rows_num, filler)

# Заміна останніх елементів
replace_last(matrix, new_symbol)

print("\nЗаштрихована область:")
print_matrix(matrix)
