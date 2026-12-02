import java.util.Scanner;

public class Bankaccountcalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter initial bank balance: ");
        double initialBalance = scanner.nextDouble();

        System.out.print("Enter deposited amount: ");
        double depositedAmount = scanner.nextDouble();

        System.out.print("Enter withdrawn amount: ");
        double withdrawnAmount = scanner.nextDouble();

        double finalBalance = initialBalance + depositedAmount - withdrawnAmount;

        System.out.println("Final balance: " + finalBalance);
        scanner.close();
    }
}
