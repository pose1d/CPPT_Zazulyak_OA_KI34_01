package KI_304.Zazulyak.Lab6;

import java.util.ArrayList;
import java.util.List;

public class Cabinet<T extends Comparable<T>> {

    private final List<T> items;
    private static int bookCount = 0;

    public Cabinet() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {

        if (item instanceof Book book) {
            if (book.getPages() % 2 != 0) {
                System.out.println("Книгу \"" + book.getTitle() +
                        "\" пропущено (непарна кількість сторінок)");
                return;
            }
            bookCount++;
        }

        items.add(item);
    }

    public void showContents() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    public static int getBookCount() {
        return bookCount;
    }

    public T findMax() {
        if (items.isEmpty()) return null;

        T max = items.get(0);
        for (T item : items) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}

