package KI_304.Zazulyak.Lab6;

public class Clothes implements Comparable<Clothes> {
    private String name;
    private int size;

    public Clothes(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public int compareTo(Clothes other) {
        return Integer.compare(this.size, other.size);
    }

    @Override
    public String toString() {
        return name + " (розмір " + size + ")";
    }
}
