import java.util.Scanner;

public class Arithmeticoperations {
	public static void main(String[] args) {
		Scanner scanner = new java.util.Scanner(System.in);

		System.out.print("Enter two integers: ");
		int first = scanner.nextInt();
		int second = scanner.nextInt();

		System.out.println("Addition: " + (first + second));
		System.out.println("Subtraction: " + (first - second));
		System.out.println("Multiplication: " + (first * second));

		if (second != 0) {
			System.out.println("Division: " + ((double) first / second));
			System.out.println("Modulus: " + (first % second));
		} else {
			System.out.println("Division: undefined (cannot divide by zero)");
			System.out.println("Modulus: undefined (cannot divide by zero)");
		}

		scanner.close();
	}
}
