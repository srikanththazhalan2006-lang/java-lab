import java.util.Scanner;

class Multiplication {

    // Product of two integers
    int multiply(int a, int b) {

        return a * b;
    }

    // Product of three integers
    int multiply(int a, int b, int c) {

        return a * b * c;
    }

    // Product of array elements
    int multiply(int arr[]) {

        int product = 1;

        for (int i = 0; i < arr.length; i++) {
            product *= arr[i];
        }

        return product;
    }

    // Product of two double values
    double multiply(double a, double b) {

        return a * b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Multiplication m = new Multiplication();

        // Two integers
        int x, y;

        System.out.print("Enter two integers: ");
        x = sc.nextInt();
        y = sc.nextInt();

        System.out.println("Product of two integers = "
                + m.multiply(x, y));

        // Three integers
        int p, q, r;

        System.out.print("Enter three integers: ");
        p = sc.nextInt();
        q = sc.nextInt();
        r = sc.nextInt();

        System.out.println("Product of three integers = "
                + m.multiply(p, q, r));

        // Array product
        int n;

        System.out.print("Enter size of array: ");
        n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Product of array elements = "
                + m.multiply(arr));

        // Double values
        double d1, d2;

        System.out.print("Enter two double values: ");
        d1 = sc.nextDouble();
        d2 = sc.nextDouble();

        System.out.println("Product of two double values = "
                + m.multiply(d1, d2));

        sc.close();
    }
}
