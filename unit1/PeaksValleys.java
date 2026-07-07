import java.util.Scanner;

public class PeaksValleys {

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

        System.out.println("Peaks:");

        for (int i = 1; i < n - 1; i++) {

            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {

                System.out.println("Index " + i);
            }
        }

        System.out.println("Valleys:");

        for (int i = 1; i < n - 1; i++) {

            if (arr[i] < arr[i - 1] && arr[i] < arr[i + 1]) {

                System.out.println("Index " + i);
            }
        }

        sc.close();
    }
}
