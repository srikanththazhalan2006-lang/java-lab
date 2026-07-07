import java.util.Scanner;

public class SparseMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;

        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int[][] a = new int[rows][cols];
        int[][] b = new int[rows][cols];

        System.out.println("Enter first matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter second matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        System.out.println("Non-zero elements of first matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (a[i][j] != 0) {
                    System.out.println("Row: " + i +
                                       " Col: " + j +
                                       " Value: " + a[i][j]);
                }
            }
        }

        System.out.println("Non-zero elements of second matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (b[i][j] != 0) {
                    System.out.println("Row: " + i +
                                       " Col: " + j +
                                       " Value: " + b[i][j]);
                }
            }
        }

        boolean same = true;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (a[i][j] != b[i][j]) {
                    same = false;
                    break;
                }
            }
        }

        if (same) {
            System.out.println("Sparse matrices are equal");
        } else {
            System.out.println("Sparse matrices are not equal");
        }

        sc.close();
    }
}