package labcat;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the student's score (0-100): ");
        
        if (input.hasNextDouble()) {
            double score = input.nextDouble();
            char grade;

            if (score < 0 || score > 100) {
                System.out.println("Invalid score! Please enter a value between 0 and 100.");
                return;
            } else if (score >= 90) {
                grade = 'A';
            } else if (score >= 80) {
                grade = 'B';
            } else if (score >= 70) {
                grade = 'C';
            } else if (score >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("The student's grade is: " + grade);
        } else {
            System.out.println("Error: Please enter a valid numerical score.");
        }

        input.close();
    }
}