import java.util.Scanner;

interface AdvancedArithmetic {

    int sum(int a, int b);

    int sub(int a, int b);

    int mul(int a, int b);

    int div(int a, int b);

    int divisorSum(int n);
}

class MyCalculator implements AdvancedArithmetic {

    public int sum(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        return a / b;
    }

    public int divisorSum(int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            if (n % i == 0) {
                sum = sum + i;
            }
        }

        return sum;
    }
}

public class CalculatorInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MyCalculator obj = new MyCalculator();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter number to find divisor sum: ");
        int n = sc.nextInt();

        System.out.println("\nResults:");

        System.out.println("Addition = " + obj.sum(a, b));

        System.out.println("Subtraction = " + obj.sub(a, b));

        System.out.println("Multiplication = " + obj.mul(a, b));

        System.out.println("Division = " + obj.div(a, b));

        System.out.println("Sum of divisors = " + obj.divisorSum(n));
    }
}