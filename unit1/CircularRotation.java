import java.util.Scanner;

public class CircularRotation {

    // Method to check circular rotation
    public static boolean checkRotation(int[] a, int[] b, int n) {

        for (int shift = 0; shift < n; shift++) {

            boolean same = true;

            for (int i = 0; i < n; i++) {

                if (a[i] != b[(i + shift) % n]) {
                    same = false;
                    break;
                }
            }

            if (same) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter size of arrays: ");
        n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter first array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second array:");

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        boolean result = checkRotation(a, b, n);

        if (result) {
            System.out.println("Second array is a circular rotation");
        } else {
            System.out.println("Second array is not a circular rotation");
        }

        sc.close();
    }
}