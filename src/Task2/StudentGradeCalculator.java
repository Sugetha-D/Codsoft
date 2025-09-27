package Task2;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("📘 Student Grade Calculator 📘");

        // Step 1: Ask how many students
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();

        // Process each student
        for (int s = 1; s <= numStudents; s++) {
            System.out.println("\n--- Student " + s + " ---");

            // Step 2: Ask number of subjects for this student
            System.out.print("Enter the number of subjects: ");
            int numSubjects = scanner.nextInt();

            int[] marks = new int[numSubjects];
            int totalMarks = 0;

            // Step 3: Input marks for each subject
            for (int i = 0; i < numSubjects; i++) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (out of 100): ");
                marks[i] = scanner.nextInt();

                // Validate marks
                if (marks[i] < 0 || marks[i] > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                    i--; // retry same subject
                } else {
                    totalMarks += marks[i];
                }
            }

            // Step 4: Calculate Average Percentage
            double averagePercentage = (double) totalMarks / numSubjects;

            // Step 5: Grade Calculation
            char grade;
            if (averagePercentage >= 90) {
                grade = 'A';
            } else if (averagePercentage >= 75) {
                grade = 'B';
            } else if (averagePercentage >= 50) {
                grade = 'C';
            } else if (averagePercentage >= 35) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            // Step 6: Display Results for this student
            System.out.println("\n===== Result for Student " + s + " =====");
            System.out.println("Total Marks: " + totalMarks + " / " + (numSubjects * 100));
            System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
            System.out.println("Grade: " + grade);
        }

        scanner.close();
        System.out.println("\n✅ All students' results calculated successfully!");
    }
}
