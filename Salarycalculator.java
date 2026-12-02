import java.util.Scanner;

public class Salarycalculator {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basicSalary = scanner.nextDouble();

        System.out.print("Enter House Rent Allowance (HRA): ");
        double hra = scanner.nextDouble();

        System.out.print("Enter Dearness Allowance (DA): ");
        double da = scanner.nextDouble();

        double grossSalary = basicSalary + hra + da;

        System.out.printf("Gross Salary: %.2f%n", grossSalary);

        scanner.close();
    }
}
