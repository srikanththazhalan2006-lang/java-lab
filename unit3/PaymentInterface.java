import java.util.Scanner;

interface Payment {

    void pay(double amount);
}

class CreditCard implements Payment {

    double balance = 5000;

    public void pay(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            int transactionId = (int)(Math.random() * 10000);

            System.out.println("Payment Method : Credit Card");
            System.out.println("Amount Paid : " + amount);
            System.out.println("Remaining Balance : " + balance);
            System.out.println("Transaction ID : " + transactionId);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class DebitCard implements Payment {

    double balance = 3000;

    public void pay(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            int transactionId = (int)(Math.random() * 10000);

            System.out.println("Payment Method : Debit Card");
            System.out.println("Amount Paid : " + amount);
            System.out.println("Remaining Balance : " + balance);
            System.out.println("Transaction ID : " + transactionId);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class UPI implements Payment {

    double balance = 2000;

    public void pay(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            int transactionId = (int)(Math.random() * 10000);

            System.out.println("Payment Method : UPI");
            System.out.println("Amount Paid : " + amount);
            System.out.println("Remaining Balance : " + balance);
            System.out.println("Transaction ID : " + transactionId);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class NetBanking implements Payment {

    double balance = 8000;

    public void pay(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            int transactionId = (int)(Math.random() * 10000);

            System.out.println("Payment Method : Net Banking");
            System.out.println("Amount Paid : " + amount);
            System.out.println("Remaining Balance : " + balance);
            System.out.println("Transaction ID : " + transactionId);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class Wallet implements Payment {

    double balance = 1000;

    public void pay(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            int transactionId = (int)(Math.random() * 10000);

            System.out.println("Payment Method : Wallet");
            System.out.println("Amount Paid : " + amount);
            System.out.println("Remaining Balance : " + balance);
            System.out.println("Transaction ID : " + transactionId);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class PaymentInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Payment p;

        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. UPI");
        System.out.println("4. Net Banking");
        System.out.println("5. Wallet");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (choice == 1) {
            p = new CreditCard();
        }

        else if (choice == 2) {
            p = new DebitCard();
        }

        else if (choice == 3) {
            p = new UPI();
        }

        else if (choice == 4) {
            p = new NetBanking();
        }

        else {
            p = new Wallet();
        }

        p.pay(amount);
    }
}