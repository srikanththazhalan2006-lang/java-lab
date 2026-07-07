import java.util.Scanner;

public class ImageSimilarity {

    // Method to calculate similarity
    public static double checkSimilarity(int[][] image1, int[][] image2, int rows, int cols) {

        int same = 0;
        int total = rows * cols;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (image1[i][j] == image2[i][j]) {
                    same++;
                }
            }
        }

        double similarity = (same * 100.0) / total;

        return similarity;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;

        System.out.print("Enter rows: ");
        rows = sc.nextInt();

        System.out.print("Enter columns: ");
        cols = sc.nextInt();

        int[][] image1 = new int[rows][cols];
        int[][] image2 = new int[rows][cols];

        System.out.println("Enter Image 1 pixels:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                image1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter Image 2 pixels:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                image2[i][j] = sc.nextInt();
            }
        }

        double similarity = checkSimilarity(image1, image2, rows, cols);

        System.out.printf("Similarity = %.2f%%\n", similarity);

        if (similarity >= 70) {
            System.out.println("Images are Similar");
        } else {
            System.out.println("Images are Not Similar");
        }

        sc.close();
    }
}