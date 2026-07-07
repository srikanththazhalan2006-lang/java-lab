class InsufficientFundsException extends Exception {

    InsufficientFundsException(String message) {
        super(message);
    }
}

class Account {

    String accountNumber;
    double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient Balance");
        }

        balance = balance - amount;

        System.out.println("Withdrawal Successful");
        System.out.println("Remaining Balance: " + balance);
    }
}

public class Exception3 {

    public static void main(String[] args) {

        Account acc = new Account("A101", 5000);

        try {

            acc.withdraw(7000);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());
        }
    }
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter index: ");
        int index = sc.nextInt();

        try {

            System.out.println("Element: " + arr[index]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid Index Entered");
        }
    }
}

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String filename = sc.nextLine();

        try {

            // Open the file
            File myFile = new File(filename);

            // Read the file
            Scanner read = new Scanner(myFile);

            // Print first line
            String firstLine = read.nextLine();

            System.out.println("First Line: " + firstLine);

        } catch (FileNotFoundException e) {

            System.out.println("File not found");
        }
    }
}

import java.util.Scanner;

// Custom Exception
class NegativeValueException extends Exception {

    NegativeValueException(String message) {
        super(message);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        for (int i = 0; i < arr.length; i++) {

            try {

                System.out.print("Enter value: ");
                int value = sc.nextInt();

                // Check negative value
                if (value < 0) {

                    throw new NegativeValueException("Negative values are not allowed");
                }

                arr[i] = value;

            } catch (NegativeValueException e) {

                System.out.println(e.getMessage());

                i--; // repeat same position
            }
        }

        // Display array
        System.out.println("\nStored Values:");

        for (int i = 0; i < arr.length; i++) {

            System.out.println(arr[i]);
        }
    }
}


import java.util.Scanner;

// Custom Exception
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            // Check age
            if (age < 18) {

                throw new InvalidAgeException("Not eligible for voting");
            }

            System.out.println("Eligible to vote");

        } catch (InvalidAgeException e) {

            System.out.println(e.getMessage());
        }
    }
}



