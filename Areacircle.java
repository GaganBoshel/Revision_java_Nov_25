import java.util.Scanner; 
public class Areacircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double r = input.nextDouble();
        double pi = 22.0 / 7; 
        double area = pi * r * r;
        System.out.println("Area is: " + area);
        scanner.close();
    }
}
