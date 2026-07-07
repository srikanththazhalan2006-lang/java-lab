import java.util.Scanner;
import java.util.Arrays;

public class ArrayEqual {

    public static boolean checkEqual(int[] a, int[] b, int n) {

        for (int i = 0; i < n; i++) {

            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter size of arrays: ");
        n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter first array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second array elements:");

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        
        boolean result1 = checkEqual(a, b, n);

        if (result1) {
            System.out.println("Arrays are equal (Without predefined function)");
        } else {
            System.out.println("Arrays are not equal (Without predefined function)");
        }

        
        boolean result2 = Arrays.equals(a, b);

        if (result2) {
            System.out.println("Arrays are equal (Using predefined function)");
        } else {
            System.out.println("Arrays are not equal (Using predefined function)");
        }

        sc.close();
    }
}