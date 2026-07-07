class UnitConverter {

    // Kilograms to grams
    double convert(double kg) {

        return kg * 1000;
    }

    // Meters to centimeters
    double convert(double meter, int x) {

        return meter * 100;
    }

    // Fahrenheit to Celsius
    double convert(double fahrenheit, int x, int y) {

        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        UnitConverter u = new UnitConverter();

        System.out.println("Kilograms to grams = "
                + u.convert(5.0));

        System.out.println("Meters to centimeters = "
                + u.convert(2.0, 1));

        System.out.println("Fahrenheit to Celsius = "
                + u.convert(98.0, 1, 1));
    }
}
