import java.util.Scanner;

public class Meetingrooms {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.printf("Enter number of meetings: ");
        int n = sc.nextInt();

        int[][] meetings = new int[n][2];

        // Input meeting timings
        for (int i = 0; i < n; i++) {

            System.out.printf("\nMeeting %d\n", i + 1);

            System.out.printf("Enter start time: ");
            meetings[i][0] = sc.nextInt();

            System.out.printf("Enter end time: ");
            meetings[i][1] = sc.nextInt();
        }

        int maxRooms = 0;

        // Checking overlaps
        for (int i = 0; i < n; i++) {

            int rooms = 1;

            for (int j = i + 1; j < n; j++) {

                if (meetings[j][0] < meetings[i][1]) {
                    rooms++;
                }
            }

            if (rooms > maxRooms) {
                maxRooms = rooms;
            }
        }

        System.out.printf("\nMinimum meeting rooms required: %d\n", maxRooms);

        sc.close();
    }
}