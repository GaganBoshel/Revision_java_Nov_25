package Revision;

import java.util.Scanner;
public class Studentmarks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] marks = new double[5];
        double total = 0;
        double maxMarksPerSubject = 100.0;
        double totalMaxMarks = maxMarksPerSubject * 5;
        System.out.println("Enter marks for 5 subjects (out of 100):");
        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextDouble();
            total += marks[i];
        }
        double average = total / 5.0;
        double percentage = (total / totalMaxMarks) * 100.0;
        System.out.println("\n--- Results ---");
        System.out.printf("Total Marks: %.2f / %.2f%n", total, totalMaxMarks);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        scanner.close();
    }
}
