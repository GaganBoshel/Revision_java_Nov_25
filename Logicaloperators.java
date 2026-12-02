public class Logicaloperators {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter two integers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();

        System.out.println("Both numbers are positive: " + (first > 0 && second > 0));
        System.out.println("At least one number is positive: " + (first > 0 || second > 0));
        System.out.println("Both numbers are even: " + (first % 2 == 0 && second % 2 == 0));

        scanner.close();
    }
}
