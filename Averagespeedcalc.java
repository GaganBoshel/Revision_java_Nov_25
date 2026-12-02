
import java.util.Scanner;

public class Averagespeedcalc {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Distance:");
        double distance =scanner.nextDouble();
        System.out.println("Enter time:");
        double time= scanner.nextDouble();
        if(time >0){
            double speed= (distance/time);
            System.out.println("Average speed of "+ distance + "distance" +"and" + time +"time" +"Speed is: " +speed);
        }else{
            System.out.println("Invalid number");
        }
        
        
    }
}
