import java.util.Scanner;
import java.util.Arrays;

public class ElectionResult {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of votes: ");
        n = sc.nextInt();

        String[] votes1 = new String[n];
        String[] votes2 = new String[n];

        System.out.println("Enter votes for Polling Station 1:");

        for (int i = 0; i < n; i++) {
            votes1[i] = sc.next();
        }

        System.out.println("Enter votes for Polling Station 2:");

        for (int i = 0; i < n; i++) {
            votes2[i] = sc.next();
        }

        Arrays.sort(votes1);
        Arrays.sort(votes2);

        boolean same = true;

        for (int i = 0; i < n; i++) {

            if (!votes1[i].equals(votes2[i])) {
                same = false;
                break;
            }
        }

        if (same) {
            System.out.println("Both polling stations have same vote distribution");
        } else {
            System.out.println("Vote distribution is different");
        }

        sc.close();
    }
}
