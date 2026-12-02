// 12. **Salary Calculator:** Accept basic salary, house rent allowance (HRA), and dearness allowance (DA). Calculate gross salary.

//     Formula: Gross Salary = Basic Salary + HRA + DA

import java.util.Scanner;

public class Salarycalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basicSalary = scanner.nextDouble();

        System.out.print("Enter House Rent Allowance (HRA): ");
        double hra = scanner.nextDouble();

        System.out.print("Enter Dearness Allowance (DA): ");
        double da = scanner.nextDouble();

        double grossSalary = basicSalary + hra + da;

        System.out.println("Gross Salary: " + grossSalary);

        scanner.close();
    }    
}
