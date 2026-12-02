import java.util.Scanner;
public class Electricitybillcalc {
    public static void main(String[] args) {
        Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter the number of electricity units consumed: ");
        int units = scanner.nextInt();

        if (units < 0) {
            System.out.println("Units consumed cannot be negative.");
            scanner.close();
            return;
        }

        int bill;
        if (units <= 20) {
            bill = units * 5;
        } else if (units <= 50) {
            bill = 20 * 5 + (units - 20) * 7;
        } else {
            bill = 20 * 5 + 30 * 7 + (units - 50) * 10;
        }

        System.out.println("Electricity bill: Rs. " + bill);
        scanner.close();
    }
}
