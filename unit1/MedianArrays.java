import java.util.Scanner;

public class MedianArrays {

    // Method to find median
    public static double findMedian(int[] arr) {

        int n = arr.length;

        if (n % 2 == 0) {
            return (arr[n / 2] + arr[(n / 2) - 1]) / 2.0;
        } else {
            return arr[n / 2];
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1, n2;

        System.out.print("Enter size of first array: ");
        n1 = sc.nextInt();

        int[] a = new int[n1];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        n2 = sc.nextInt();

        int[] b = new int[n2];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        // Combine arrays
        int[] merged = new int[n1 + n2];

        for (int i = 0; i < n1; i++) {
            merged[i] = a[i];
        }

        for (int i = 0; i < n2; i++) {
            merged[n1 + i] = b[i];
        }

        // Sort merged array
        for (int i = 0; i < merged.length; i++) {

            for (int j = i + 1; j < merged.length; j++) {

                if (merged[i] > merged[j]) {

                    int temp = merged[i];
                    merged[i] = merged[j];
                    merged[j] = temp;
                }
            }
        }

        double median = findMedian(merged);

        System.out.println("Median = " + median);

        sc.close();
    }
}