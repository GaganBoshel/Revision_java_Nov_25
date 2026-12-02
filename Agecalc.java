
import java.util.Scanner;

public class Agecalc {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter your Birth year:");
        int birthyear =scanner.nextInt();
        
        System.out.println("Enter your current year:");
        int currentyear =scanner.nextInt();

        int agecalc= currentyear - birthyear;
        
        System.out.println("Your age is:" + agecalc);
        scanner.close();
    }
}
