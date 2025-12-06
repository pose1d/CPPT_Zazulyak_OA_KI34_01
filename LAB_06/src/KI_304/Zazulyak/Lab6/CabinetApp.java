package KI_304.Zazulyak.Lab6;

/**
 * Клас-драйвер CabinetApp демонструє роботу параметризованого класу Cabinet.
 */
public class CabinetApp {
    public static void main(String[] args) {

        // Створюємо шафу для книг
        Cabinet<Book> bookCabinet = new Cabinet<>();
        bookCabinet.addItem(new Book("Володар перснів", 1201));
        bookCabinet.addItem(new Book("Місто", 350));
        bookCabinet.addItem(new Book("1984", 450));

        // Додаємо ще книги з додаткового методу
        main1();
        System.out.println("Загальна кількість книжок: " + Cabinet.getBookCount());
    }

    public static void main1() {
        Cabinet<Book> bookCabinet = new Cabinet<>();
        bookCabinet.addItem(new Book("1984", 450));
        bookCabinet.addItem(new Book("1984", 450));
        bookCabinet.addItem(new Book("1984", 450));
    }
}
