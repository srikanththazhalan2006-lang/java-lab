import java.util.*;

class Student implements Comparable<Student> {

    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public int compareTo(Student s) {
        return s.grade - grade; // Descending order
    }
}

public class ComparableStudent {

    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Arun", 85));
        list.add(new Student("Kavin", 92));
        list.add(new Student("Priya", 78));

        Collections.sort(list);

        for (Student s : list) {
            System.out.println(s.name + " " + s.grade);
        }
    }
}
    

