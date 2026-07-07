import java.util.Scanner;

public class InventoryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1, n2;

        System.out.print("Enter number of books in current stock: ");
        n1 = sc.nextInt();

        String[] currentStock = new String[n1];

        System.out.println("Enter current stock books:");

        for (int i = 0; i < n1; i++) {
            currentStock[i] = sc.next();
        }

        System.out.print("Enter number of books in shipment: ");
        n2 = sc.nextInt();

        String[] shipment = new String[n2];

        System.out.println("Enter shipment books:");

        for (int i = 0; i < n2; i++) {
            shipment[i] = sc.next();
        }

        System.out.println("Books not in current stock:");

        for (int i = 0; i < n2; i++) {

            boolean found = false;

            for (int j = 0; j < n1; j++) {

                if (shipment[i].equalsIgnoreCase(currentStock[j])) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(shipment[i]);
            }
        }

        sc.close();
    }
}