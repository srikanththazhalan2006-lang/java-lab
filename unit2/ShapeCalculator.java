class ShapeCalculator {

    double calculateArea(double length, double width) {
        return length * width;
    }

    double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    double calculateArea(double base, double height, int x) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        ShapeCalculator s = new ShapeCalculator();

        System.out.println(s.calculateArea(5.0, 4.0));

        System.out.println(s.calculateArea(3.0));

        System.out.println(s.calculateArea(6.0, 4.0, 1));
    }
}
