import java.util.Scanner;

public class LongestSubsequence {

    // Method to find longest subsequence
    public static int findLongest(int[] arr, int n) {

        int max = 1;
        int count = 1;

        for (int i = 1; i < n; i++) {

            if (arr[i] - arr[i - 1] == 1) {
                count++;
            } else {
                count = 1;
            }

            if (count > max) {
                max = count;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter size of array: ");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = findLongest(arr, n);

        System.out.println("Length of longest subsequence = " + result);

        sc.close();
    }
}