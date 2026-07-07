class Point {

    int x;
    int y;

    // Constructor
    Point(int x, int y) {

        this.x = x;
        this.y = y;
    }
}

class Circle {

    Point center;
    int radius;

    // Constructor
    Circle(Point center, int radius) {

        this.center = center;
        this.radius = radius;
    }

    // Check point inside circle
    boolean isPointInside(Point p) {

        int dx = p.x - center.x;

        int dy = p.y - center.y;

        int distance =
                (dx * dx) + (dy * dy);

        return distance <= radius * radius;
    }
}

public class Circlepoint{

    public static void main(String[] args) {

        Point center = new Point(0, 0);

        Circle c = new Circle(center, 5);

        Point p1 = new Point(3, 4);

        Point p2 = new Point(7, 2);

        System.out.println(
                c.isPointInside(p1));

        System.out.println(
                c.isPointInside(p2));
    }
}
