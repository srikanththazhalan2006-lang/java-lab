import java.util.Scanner;

import library.Calculator;

public class Calc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        Calculator c = new Calculator();

        System.out.println("Addition = "
                + c.add(a, b));

        System.out.println("Subtraction = "
                + c.subtract(a, b));

        System.out.println("Multiplication = "
                + c.multiply(a, b));

        System.out.println("Division = "
                + c.divide(a, b));

        System.out.println("Modulus = "
                + c.modulus(a, b));

        sc.close();
    }
}