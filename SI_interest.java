// 5. **Simple Interest:** Declare variables for principal, rate, and time. Calculate simple interest.
public class SI_interest {
    public static void main(String[] args) {
        double principal = 1000.0;
        double rate = 5.0; 
        double time = 2.0; 

        // Simple Interest formula: SI = (P * R * T) / 100
        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest Calculation:");
        System.out.println("Principal: $" + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Simple Interest: $" + simpleInterest);
    }
}
