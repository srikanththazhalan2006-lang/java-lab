import java.util.Scanner;

class Addition {

    // Sum of two integers
    int add(int a, int b) {

        return a + b;
    }

    // Sum of three integers
    int add(int a, int b, int c) {

        return a + b + c;
    }

    // Sum of array elements
    int add(int arr[]) {

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return sum;
    }

    // Sum of two double values
    double add(double a, double b) {

        return a + b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Addition a = new Addition();

        // Two integers
        int x, y;

        System.out.print("Enter two integers: ");
        x = sc.nextInt();
        y = sc.nextInt();

        System.out.println("Sum of two integers = "
                + a.add(x, y));

        // Three integers
        int p, q, r;

        System.out.print("Enter three integers: ");
        p = sc.nextInt();
        q = sc.nextInt();
        r = sc.nextInt();

        System.out.println("Sum of three integers = "
                + a.add(p, q, r));

        // Array elements
        int n;

        System.out.print("Enter size of array: ");
        n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Sum of array elements = "
                + a.add(arr));

        // Double values
        double d1, d2;

        System.out.print("Enter two double values: ");
        d1 = sc.nextDouble();
        d2 = sc.nextDouble();

        System.out.println("Sum of two double values = "
                + a.add(d1, d2));

        sc.close();
    }
}
