package rtree;

public class Entry<T> {
    public Rectangle mbr;
    public T value;

    public Entry(Rectangle mbr, T value) {
        this.mbr = mbr;
        this.value = value;
    }
}
