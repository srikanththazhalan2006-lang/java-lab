class Course {

    String courseName;
    String courseCode;

    // Constructor
    Course(String courseName,
           String courseCode) {

        this.courseName = courseName;
        this.courseCode = courseCode;
    }
}

class Student {

    String studentName;
    String studentID;

    Course courses[] = new Course[3];

    int count = 0;

    // Constructor
    Student(String studentName,
            String studentID) {

        this.studentName = studentName;
        this.studentID = studentID;
    }

    // Enroll method
    void enrollInCourse(Course c) {

        // Check already enrolled
        for (int i = 0; i < count; i++) {

            if (courses[i].courseCode
                    .equals(c.courseCode)) {

                System.out.println(
                        "Already enrolled in "
                        + c.courseName);

                return;
            }
        }

        // Check array full
        if (count >= courses.length) {

            System.out.println(
                    "Course list is full");

            return;
        }

        // Add course
        courses[count] = c;

        count++;

        System.out.println(
                "Enrolled in "
                + c.courseName);
    }

    // Display courses
    void displayCourses() {

        System.out.println(
                "Courses of "
                + studentName);

        for (int i = 0; i < count; i++) {

            System.out.println(
                    courses[i].courseName
                    + " - "
                    + courses[i].courseCode);
        }
    }
}

public class Courses {

    public static void main(String[] args) {

        Course c1 =
                new Course("Java", "CS101");

        Course c2 =
                new Course("Python", "CS102");

        Course c3 =
                new Course("DBMS", "CS103");

        Course c4 =
                new Course("AI", "CS104");

        Student s =
                new Student("Rahul", "MCA01");

        s.enrollInCourse(c1);

        s.enrollInCourse(c2);

        s.enrollInCourse(c1);

        s.enrollInCourse(c3);

        s.enrollInCourse(c4);

        System.out.println();

        s.displayCourses();
    }
}