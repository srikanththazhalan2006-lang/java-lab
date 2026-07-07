import java.util.Scanner;

import library.MCA;

public MCA1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int rollNo, m1, m2, m3;

        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();

        System.out.print("Enter mark 1: ");
        m1 = sc.nextInt();

        System.out.print("Enter mark 2: ");
        m2 = sc.nextInt();

        System.out.print("Enter mark 3: ");
        m3 = sc.nextInt();

        Student s = new Student(name, rollNo,
                                m1, m2, m3);

        int total = m1 + m2 + m3;

        double percentage = total / 3.0;

        System.out.println();

        s.display();

        System.out.println("Total Marks = " + total);

        System.out.println("Percentage = "
                + percentage);

        sc.close();
    }
}