import java.util.Arrays;
import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Remove spaces and special characters
        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Palindrome check
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        if (str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        // Anagram half check
        int mid = str.length() / 2;

        String firstHalf = str.substring(0, mid);
        String secondHalf;

        if (str.length() % 2 == 0) {
            secondHalf = str.substring(mid);
        } else {
            secondHalf = str.substring(mid + 1);
        }

        char a[] = firstHalf.toCharArray();
        char b[] = secondHalf.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("First half is an anagram of second half");
        } else {
            System.out.println("First half is NOT an anagram of second half");
        }
    }
}
