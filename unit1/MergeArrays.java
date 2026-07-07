import java.util.Scanner;
import java.util.Arrays;

public class MergeArrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1, n2;

        System.out.print("Enter size of first array: ");
        n1 = sc.nextInt();

        int[] a = new int[n1];

        System.out.println("Enter first array elements:");

        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        n2 = sc.nextInt();

        int[] b = new int[n2];

        System.out.println("Enter second array elements:");

        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        // Merge arrays manually
        int[] merged = new int[n1 + n2];

        for (int i = 0; i < n1; i++) {
            merged[i] = a[i];
        }

        for (int i = 0; i < n2; i++) {
            merged[n1 + i] = b[i];
        }

        // Remove duplicates manually
        int[] unique = new int[n1 + n2];
        int k = 0;

        for (int i = 0; i < merged.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < k; j++) {

                if (merged[i] == unique[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                unique[k] = merged[i];
                k++;
            }
        }

        System.out.println("Unique elements:");

        for (int i = 0; i < k; i++) {
            System.out.print(unique[i] + " ");
        }

        System.out.println();

        // Sort using predefined method
        Arrays.sort(unique, 0, k);

        System.out.println("Sorted array:");

        for (int i = 0; i < k; i++) {
            System.out.print(unique[i] + " ");
        }

        System.out.println();

        // Find sum, max, min
        int sum = 0;
        int max = unique[0];
        int min = unique[0];

        for (int i = 0; i < k; i++) {

            sum += unique[i];

            if (unique[i] > max) {
                max = unique[i];
            }

            if (unique[i] < min) {
                min = unique[i];
            }
        }

        System.out.println("Sum = " + sum);
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);

        sc.close();
    }
}
