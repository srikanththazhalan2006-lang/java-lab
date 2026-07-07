class Employee {

    String empName;
    String empID;
    String address;
    String mailID;
    String mobileNo;

    Employee(String empName,
             String empID,
             String address,
             String mailID,
             String mobileNo) {

        this.empName = empName;
        this.empID = empID;
        this.address = address;
        this.mailID = mailID;
        this.mobileNo = mobileNo;
    }
}

// Programmer class
class Programmer extends Employee {

    double BP;

    Programmer(String empName,
               String empID,
               String address,
               String mailID,
               String mobileNo,
               double BP) {

        super(empName,
              empID,
              address,
              mailID,
              mobileNo);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double staffClub = 0.001 * BP;

        double grossSalary =
                BP + DA + HRA;

        double netSalary =
                grossSalary - PF - staffClub;

        System.out.println("PROGRAMMER PAY SLIP");

        System.out.println("Employee Name = "
                + empName);

        System.out.println("Employee ID = "
                + empID);

        System.out.println("Address = "
                + address);

        System.out.println("Mail ID = "
                + mailID);

        System.out.println("Mobile Number = "
                + mobileNo);

        System.out.println("Basic Pay = "
                + BP);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

// Assistant Professor
class AssistantProfessor extends Employee {

    double BP;

    AssistantProfessor(String empName,
                       String empID,
                       String address,
                       String mailID,
                       String mobileNo,
                       double BP) {

        super(empName,
              empID,
              address,
              mailID,
              mobileNo);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double staffClub = 0.001 * BP;

        double grossSalary =
                BP + DA + HRA;

        double netSalary =
                grossSalary - PF - staffClub;

        System.out.println(
                "ASSISTANT PROFESSOR PAY SLIP");

        System.out.println("Employee Name = "
                + empName);

        System.out.println("Employee ID = "
                + empID);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

// Associate Professor
class AssociateProfessor extends Employee {

    double BP;

    AssociateProfessor(String empName,
                       String empID,
                       String address,
                       String mailID,
                       String mobileNo,
                       double BP) {

        super(empName,
              empID,
              address,
              mailID,
              mobileNo);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double staffClub = 0.001 * BP;

        double grossSalary =
                BP + DA + HRA;

        double netSalary =
                grossSalary - PF - staffClub;

        System.out.println(
                "ASSOCIATE PROFESSOR PAY SLIP");

        System.out.println("Employee Name = "
                + empName);

        System.out.println("Employee ID = "
                + empID);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

// Professor
class Professor extends Employee {

    double BP;

    Professor(String empName,
              String empID,
              String address,
              String mailID,
              String mobileNo,
              double BP) {

        super(empName,
              empID,
              address,
              mailID,
              mobileNo);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double staffClub = 0.001 * BP;

        double grossSalary =
                BP + DA + HRA;

        double netSalary =
                grossSalary - PF - staffClub;

        System.out.println("PROFESSOR PAY SLIP");

        System.out.println("Employee Name = "
                + empName);

        System.out.println("Employee ID = "
                + empID);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

public class ProfessorPaySlip {

    public static void main(String[] args) {

        Programmer p =
                new Programmer(
                        "Rahul",
                        "P101",
                        "Chennai",
                        "rahul@gmail.com",
                        "9876543210",
                        50000);

        AssistantProfessor ap =
                new AssistantProfessor(
                        "Arun",
                        "AP102",
                        "Coimbatore",
                        "arun@gmail.com",
                        "9876543200",
                        60000);

        AssociateProfessor asp =
                new AssociateProfessor(
                        "Kumar",
                        "ASP103",
                        "Madurai",
                        "kumar@gmail.com",
                        "9876543100",
                        70000);

        Professor pr =
                new Professor(
                        "Suresh",
                        "PR104",
                        "Trichy",
                        "suresh@gmail.com",
                        "9876543000",
                        90000);

        p.generatePaySlip();

        System.out.println();

        ap.generatePaySlip();

        System.out.println();

        asp.generatePaySlip();

        System.out.println();

        pr.generatePaySlip();
    }
}
