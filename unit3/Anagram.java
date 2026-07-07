import java.util.Arrays;

class AnagramChecker {

    boolean areAnagrams(String s1, String s2) {

        // Remove spaces and special characters
        s1 = s1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        s2 = s2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Convert to char array
        char a[] = s1.toCharArray();
        char b[] = s2.toCharArray();

        // Sort arrays
        Arrays.sort(a);
        Arrays.sort(b);

        // Compare
        return Arrays.equals(a, b);
    }
}

public class Anagram {

    public static void main(String[] args) {

        AnagramChecker obj = new AnagramChecker();

        String str1 = "rail safety";
        String str2 = "fairy tales";

        if (obj.areAnagrams(str1, str2)) {

            System.out.println("Anagrams");

        } else {

            System.out.println("Not Anagrams");
        }
    }
}
