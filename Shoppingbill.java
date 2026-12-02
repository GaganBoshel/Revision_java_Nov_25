import java.util.Scanner;

public class Shoppingbill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        System.out.print("Enter price per item: ");
        double pricePerItem = scanner.nextDouble();
        double totalPrice = quantity * pricePerItem;
        double discount = totalPrice * 0.10;
        double finalAmount = totalPrice - discount;
        System.out.println("\n--- SHOPPING BILL ---");
        System.out.println("Product:       " + productName);
        System.out.println("Quantity:      " + quantity);
        System.out.printf("Price/Item:    $%.2f%n", pricePerItem);
        System.out.printf("Total Price:   $%.2f%n", totalPrice);
        System.out.printf("Discount (10%%): -$%.2f%n", discount);
        System.out.printf("Final Amount:  $%.2f%n", finalAmount);

        scanner.close();
    }
}
