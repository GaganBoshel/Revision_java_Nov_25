import java.util.Scanner;

public class Distanceconverter {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print("Enter the diastance in Kilometer(km): ");
        double km = scanner.nextDouble();
        System.out.println( km + "km into meter:" + (km * 1000));
        System.out.println( km + "km into centimeter:" + (km * 100000));
        scanner.close();
    }
}
