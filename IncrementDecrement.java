import java.util.Scanner;
public class IncrementDecrement {
	public static void main(String[] args) {
		Scanner scanner = new java.util.Scanner(System.in);
		System.out.print("Enter an integer: ");
		int a = scanner.nextInt();

		System.out.println("Starting value: " + a);
		System.out.println("a++ returns " + (a++) + "; a is now " + a);
		System.out.println("++a returns " + (++a) + "; a is now " + a);
		System.out.println("a-- returns " + (a--) + "; a is now " + a);
		System.out.println("--a returns " + (--a) + "; a is now " + a);
	}
}
