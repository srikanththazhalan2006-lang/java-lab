import java.util.Scanner;

class SimpleStringOperations {

    // Find length
    int lengthOfString(String str) {
        return str.length();
    }

    // Convert to uppercase
    String toUpperCase(String str) {
        return str.toUpperCase();
    }

    // Convert to lowercase
    String toLowerCase(String str) {
        return str.toLowerCase();
    }

    // Reverse string
    String reverseString(String str) {

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        return rev;
    }

    // Count spaces
    int countSpaces(String str) {

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ' ') {
                count++;
            }
        }

        return count;
    }
}

public class StringOperations2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        SimpleStringOperations obj = new SimpleStringOperations();

        System.out.println("Length: " + obj.lengthOfString(input));

        System.out.println("Uppercase: " + obj.toUpperCase(input));

        System.out.println("Lowercase: " + obj.toLowerCase(input));

        System.out.println("Reverse: " + obj.reverseString(input));

        System.out.println("Number of spaces: " + obj.countSpaces(input));
    }
}