interface Drawable {

    void draw();
}

// Rectangle class
class Rectangle implements Drawable {

    public void draw() {

        System.out.println(
                "Drawing Rectangle");
    }
}

// Circle class
class Circle implements Drawable {

    public void draw() {

        System.out.println(
                "Drawing Circle");
    }
}

// Triangle class
class Triangle implements Drawable {

    public void draw() {

        System.out.println(
                "Drawing Triangle");
    }
}

public class DrawableInterface {

    public static void main(String[] args) {

        Drawable d[] = new Drawable[3];

        d[0] = new Rectangle();

        d[1] = new Circle();

        d[2] = new Triangle();

        for (int i = 0; i < d.length; i++) {

            d[i].draw();
        }
    }
}