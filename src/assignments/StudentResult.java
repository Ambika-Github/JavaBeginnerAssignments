package assignments;

import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Scenario 1: Student Result Management System
            System.out.println("Enter marks in subject 1:");
            int sub1 = sc.nextInt();
            System.out.println("Enter marks in subject 2:");
            int sub2 = sc.nextInt();
            System.out.println("Enter marks in subject 3:");
            int sub3 = sc.nextInt();

            int total = totalMarks(sub1, sub2, sub3);
            System.out.println("Total: " + total);
            double percentage = calculatePercentage(total);
            System.out.println("Percentage:" + percentage + "%");
            displayResult(percentage);
        }
    }

    private static int totalMarks(int sub1, int sub2, int sub3) {
        return sub1 + sub2 + sub3;
    }

    private static double calculatePercentage(int total) {
        return total / 300.0 * 100;
    }

    private static void displayResult(double percentage) {
        if (percentage >= 40) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}

//Enter marks in subject 1:
//89
//Enter marks in subject 2:
//78
//Enter marks in subject 3:
//72
//Total: 239
//Percentage:79.66666666666666%
//Result: Pass
