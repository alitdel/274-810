import java.util.Scanner;flast

public class TellerReceiptGenerator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final double VAT_RATE = 0.18;

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        System.out.print("Enter item name: ");
        String itemName = input.nextLine();

        System.out.print("Enter unit price: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        double subtotal = unitPrice * quantity;

        double vat = subtotal * VAT_RATE;

        double grandTotal = subtotal + vat;

        System.out.println("\nCUSTOMER RECEIPT ");

        System.out.println("Customer:\t" + customerName);
        System.out.println("Item:\t\t" + itemName);
        System.out.println("Quantity:\t" + quantity);

        System.out.printf("Unit Price:\tUGX %.2f%n", unitPrice);
        System.out.printf("Subtotal:\tUGX %.2f%n", subtotal);
        System.out.printf("VAT (18%%):\tUGX %.2f%n", vat);
        System.out.printf("Grand Total:\tUGX %.2f%n", grandTotal);

        System.out.println("=======");

        input.close();
    }
}