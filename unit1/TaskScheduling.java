import java.util.Scanner;

public class TaskScheduling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of tasks: ");
        n = sc.nextInt();

        int[] start = new int[n];
        int[] end = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter start time: ");
            start[i] = sc.nextInt();

            System.out.print("Enter end time: ");
            end[i] = sc.nextInt();
        }

        int processors;

        System.out.print("Enter number of processors: ");
        processors = sc.nextInt();

        int[] processorEnd = new int[processors];

        int count = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < processors; j++) {

                if (start[i] >= processorEnd[j]) {

                    processorEnd[j] = end[i];
                    count++;
                    break;
                }
            }
        }

        System.out.println("Maximum tasks executed = " + count);

        sc.close();
    }
}