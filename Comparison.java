import java.util.Scanner;

public class Comparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = scanner.nextInt();

        System.out.print("Enter second number: ");
        int second = scanner.nextInt();

        System.out.println("First number greater than second: " + (first > second));
        System.out.println("First number less than second: " + (first < second));
        System.out.println("Both numbers equal: " + (first == second));
        System.out.println("Both numbers not equal: " + (first != second));

        scanner.close();
    }
}
