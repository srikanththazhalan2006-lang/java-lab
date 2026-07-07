class Employee {

    String name;
    String employeeID;
    String designation;

    Employee(String name,
             String employeeID,
             String designation) {

        this.name = name;
        this.employeeID = employeeID;
        this.designation = designation;
    }
}

// Manager class
class Manager extends Employee {

    double BP;

    Manager(String name,
            String employeeID,
            String designation,
            double BP) {

        super(name,
              employeeID,
              designation);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double grossSalary =
                BP + DA + HRA;

        double tax =
                0.10 * grossSalary;

        double netSalary =
                grossSalary - PF - tax;

        System.out.println("MANAGER PAY SLIP");

        System.out.println("Name = "
                + name);

        System.out.println("Employee ID = "
                + employeeID);

        System.out.println("Designation = "
                + designation);

        System.out.println("Basic Pay = "
                + BP);

        System.out.println("DA = "
                + DA);

        System.out.println("HRA = "
                + HRA);

        System.out.println("PF = "
                + PF);

        System.out.println("Tax = "
                + tax);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

// Engineer class
class Engineer extends Employee {

    double BP;

    Engineer(String name,
             String employeeID,
             String designation,
             double BP) {

        super(name,
              employeeID,
              designation);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double grossSalary =
                BP + DA + HRA;

        double tax =
                0.10 * grossSalary;

        double netSalary =
                grossSalary - PF - tax;

        System.out.println("ENGINEER PAY SLIP");

        System.out.println("Name = "
                + name);

        System.out.println("Employee ID = "
                + employeeID);

        System.out.println("Designation = "
                + designation);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

// Clerk class
class Clerk extends Employee {

    double BP;

    Clerk(String name,
          String employeeID,
          String designation,
          double BP) {

        super(name,
              employeeID,
              designation);

        this.BP = BP;
    }

    void generatePaySlip() {

        double DA = 0.97 * BP;

        double HRA = 0.10 * BP;

        double PF = 0.12 * BP;

        double grossSalary =
                BP + DA + HRA;

        double tax =
                0.10 * grossSalary;

        double netSalary =
                grossSalary - PF - tax;

        System.out.println("CLERK PAY SLIP");

        System.out.println("Name = "
                + name);

        System.out.println("Employee ID = "
                + employeeID);

        System.out.println("Designation = "
                + designation);

        System.out.println("Gross Salary = "
                + grossSalary);

        System.out.println("Net Salary = "
                + netSalary);
    }
}

public class EmployeePaySlip {

    public static void main(String[] args) {

        Manager m =
                new Manager(
                        "Rahul",
                        "M101",
                        "Manager",
                        80000);

        Engineer e =
                new Engineer(
                        "Arun",
                        "E102",
                        "Engineer",
                        60000);

        Clerk c =
                new Clerk(
                        "Kumar",
                        "C103",
                        "Clerk",
                        30000);

        m.generatePaySlip();

        System.out.println();

        e.generatePaySlip();

        System.out.println();

        c.generatePaySlip();
    }
}
