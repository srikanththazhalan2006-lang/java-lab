package library;

public class Student {

    String name;
    int rollNo;
    int marks[];

    // Constructor
    public Student(String name,
                   int rollNo,
                   int marks[]) {

        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Total marks
    public int calculateTotal() {

        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total;
    }

    // Average marks
    public double calculateAverage() {

        return calculateTotal() / 5.0;
    }

    // Grade
    public String calculateGrade() {

        double avg = calculateAverage();

        if (avg >= 90) {
            return "A";
        }

        else if (avg >= 75) {
            return "B";
        }

        else if (avg >= 60) {
            return "C";
        }

        else if (avg >= 40) {
            return "D";
        }

        else {
            return "Fail";
        }
    }

    // Display
    public void display() {

        System.out.println("Name = " + name);

        System.out.println("Roll Number = "
                           + rollNo);

        System.out.println("Total Marks = "
                           + calculateTotal());

        System.out.println("Average = "
                           + calculateAverage());

        System.out.println("Grade = "
                           + calculateGrade());
    }
}
