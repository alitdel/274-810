
import java.util.Scanner;

public class SmartKioskCheckout {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double price = 0;
        double discount = 0;

        // Display items
        System.out.println("1. Book - UGX 5000");
        System.out.println("2. Bag - UGX 10000");
        System.out.println("3. Laptop - UGX 25000");

        // Select item
        System.out.print("Choose an item: ");
        int choice = input.nextInt();

        // Switch statement
        switch (choice) {

            case 1:
                price = 5000;
                break;

            case 2:
                price = 10000;
                break;

            case 3:
                price = 25000;
                break;

            default:
                System.out.println("Invalid choice. Exiting.");
                input.close();
                return;
        }

        // Check student status
        System.out.print("Are you a verified student? (true/false): ");
        boolean verifiedStudent = input.nextBoolean();

        // Enter wallet balance
        System.out.print("Enter wallet balance: UGX ");
        double wallet = input.nextDouble();

        // Calculate discount
        if (verifiedStudent && price >= 10000) {
            discount = price * 0.12;
        }

        // Calculate final price
        double finalPrice = price - discount;

        // Display payment details
        System.out.println("\nOriginal Price: UGX " + price);
        System.out.println("Discount: UGX " + discount);
        System.out.println("Final Price: UGX " + finalPrice);

        // Check wallet balance
        if (wallet >= finalPrice) {

            wallet = wallet - finalPrice;

            System.out.println("Payment successful.");
            System.out.println("Remaining Wallet: UGX " + wallet);

        } else {

            System.out.println("Insufficient wallet balance.");
        }

        input.close();
    }
}

