package rtree;

public class Rectangle {
    public double x1, y1, x2, y2;

    public Rectangle(double x1, double y1, double x2, double y2) {
        this.x1 = Math.min(x1, x2);
        this.y1 = Math.min(y1, y2);
        this.x2 = Math.max(x1, x2);
        this.y2 = Math.max(y1, y2);
    }

    public boolean intersects(Rectangle other) {
        return !(x2 < other.x1 || other.x2 < x1 || y2 < other.y1 || other.y2 < y1);
    }

    public boolean contains(Rectangle other) {
        return (x1 <= other.x1 && y1 <= other.y1 && x2 >= other.x2 && y2 >= other.y2);
    }

    public double area() {
        return (x2 - x1) * (y2 - y1);
    }

    public static Rectangle combine(Rectangle a, Rectangle b) {
        return new Rectangle(
                Math.min(a.x1, b.x1),
                Math.min(a.y1, b.y1),
                Math.max(a.x2, b.x2),
                Math.max(a.y2, b.y2)
        );
    }
}
