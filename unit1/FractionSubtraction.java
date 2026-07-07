import java.util.Scanner;

public class FractionSubtraction {

    // Method to find GCD
    public static int gcd(int a, int b) {

        while (b != 0) {

            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1, d1, n2, d2;

        System.out.print("Enter numerator of first fraction: ");
        n1 = sc.nextInt();

        System.out.print("Enter denominator of first fraction: ");
        d1 = sc.nextInt();

        System.out.print("Enter numerator of second fraction: ");
        n2 = sc.nextInt();

        System.out.print("Enter denominator of second fraction: ");
        d2 = sc.nextInt();

        // Fraction subtraction
        int numerator = (n1 * d2) - (n2 * d1);

        int denominator = d1 * d2;

        // Simplify fraction
        int gcd = gcd(numerator, denominator);

        numerator = numerator / gcd;
        denominator = denominator / gcd;

        System.out.println("Remaining sugar = "
                           + numerator + "/" + denominator);

        sc.close();
    }
}
