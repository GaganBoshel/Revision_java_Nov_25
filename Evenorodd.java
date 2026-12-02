import java.util.Scanner;

public class Evenorodd {
	public static void main(String[] args) {
		Scanner scanner = new java.util.Scanner(System.in);
		int number = scanner.nextInt();

		if (number % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
		scanner.close();
	}
}
