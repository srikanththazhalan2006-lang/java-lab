import java.util.Scanner;

public class Sentence{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Split sentence into words
        String words[] = sentence.split(" ");

        // Count words
        int count = words.length;

        // Find longest word
        String longest = words[0];

        for (int i = 1; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        // Reverse word order
        String reverse = "";

        for (int i = words.length - 1; i >= 0; i--) {
            reverse = reverse + words[i] + " ";
        }

        // Output
        System.out.println("Number of words: " + count);

        System.out.println("Longest word: " + longest);

        System.out.println("Reversed sentence: " + reverse);
    }
}
