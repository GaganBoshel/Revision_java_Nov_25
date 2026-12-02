import java.util.Scanner;
public class Additiontwono {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first no: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second no: ");
        double b = scanner.nextDouble();
        double sum =a +b;
        System.out.println("Sum is: " + sum);
        scanner.close();
    }
}
