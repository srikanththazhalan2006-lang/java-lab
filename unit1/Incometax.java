import java.util.Scanner;

public class Incometax {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double income, tax = 0;

        System.out.print("Enter annual income: ");
        income = sc.nextDouble();

        if (income > 2400000) {
            tax += (income - 2400000) * 0.30;
            income = 2400000;
        }

        if (income > 2000000) {
            tax += (income - 2000000) * 0.25;
            income = 2000000;
        }

        if (income > 1600000) {
            tax += (income - 1600000) * 0.20;
            income = 1600000;
        }

        if (income > 1200000) {
            tax += (income - 1200000) * 0.15;
            income = 1200000;
        }

        if (income > 800000) {
            tax += (income - 800000) * 0.10;
            income = 800000;
        }

        if (income > 400000) {
            tax += (income - 400000) * 0.05;
        }

        double cess = tax * 0.04;

        double totalTax = tax + cess;

        System.out.println("Income Tax = ₹" + tax);
        System.out.println("Health and Education Cess = ₹" + cess);
        System.out.println("Total Tax Payable = ₹" + totalTax);

        sc.close();
    }
}
