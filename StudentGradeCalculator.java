import java.util.Scanner;

public class StudentGradeCalculator {

    private static final int MAX_MARKS = 100;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("====================================");

        System.out.print("Enter number of subjects: ");
        int subjects = scanner.nextInt();

        int totalMarks = 0;

        for (int i = 1; i <= subjects; i++) {
            int marks;

            while (true) {
                System.out.print("Enter marks for subject " + i + " (0–100): ");
                marks = scanner.nextInt();

                if (marks >= 0 && marks <= MAX_MARKS) {
                    break;
                } else {
                    System.out.println("Invalid marks! Please enter between 0 and 100.");
                }
            }

            totalMarks += marks;
        }

        double averagePercentage = (double) totalMarks / subjects;

        char grade = calculateGrade(averagePercentage);

        System.out.println("\n========== RESULT ==========");
        System.out.println("Total Marks       : " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade             : " + grade);
        System.out.println("============================");

        scanner.close();
    }
    private static char calculateGrade(double percentage) {

        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';
        } else if (percentage >= 50) {
            return 'E';
        } else {
            return 'F';
        }
    }
}
