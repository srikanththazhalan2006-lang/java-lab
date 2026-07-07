package calculator;

public class ScientificCalculator {

    // Power
    public double power(double x, double y) {

        return Math.pow(x, y);
    }

    // Square root
    public double squareRoot(double n) {

        return Math.sqrt(n);
    }

    // Factorial
    public int factorial(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    // GCD
    public int gcd(int a, int b) {

        while (b != 0) {

            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}