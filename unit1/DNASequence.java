import java.util.Scanner;

public class DNASequence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1, n2;

        System.out.print("Enter size of first DNA sequence: ");
        n1 = sc.nextInt();

        char[] dna1 = new char[n1];

        System.out.println("Enter characters:");

        for (int i = 0; i < n1; i++) {
            dna1[i] = sc.next().charAt(0);
        }

        System.out.print("Enter size of second DNA sequence: ");
        n2 = sc.nextInt();

        char[] dna2 = new char[n2];

        System.out.println("Enter characters:");

        for (int i = 0; i < n2; i++) {
            dna2[i] = sc.next().charAt(0);
        }

        String longest = "";

        for (int i = 0; i < n1; i++) {

            for (int j = 0; j < n2; j++) {

                int k = 0;

                while (i + k < n1 &&
                       j + k < n2 &&
                       dna1[i + k] == dna2[j + k]) {

                    k++;
                }

                if (k > longest.length()) {

                    longest = "";

                    for (int x = 0; x < k; x++) {
                        longest = longest + dna1[i + x];
                    }
                }
            }
        }

        System.out.println("Longest common subsequence: " + longest);

        sc.close();
    }
}