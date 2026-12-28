import java.util.Scanner;

public class ArrayAverageScore15y {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number of students: ");
        int numberStudents = sc.nextInt();

        int[] score = new int[numberStudents];
        double totalPassed = 0;
        double totalFailed = 0;
        int passedCount = 0;
        int failedCount = 0;
        double averagePassed;
        double averageFailed;

        for (int i = 0; i < numberStudents; i++) {
            System.out.print("Enter score for student " + (i + 1) + ": ");
            score[i] = sc.nextInt();
        }

        for (int i = 0; i < numberStudents; i++) {

            if (score[i] > 70) {
                passedCount++;
                totalPassed += score[i];
            } else {
                failedCount++;
                totalFailed += score[i];
            }
        }

        if (passedCount > 0) {
            averagePassed = totalPassed / passedCount;
        } else {
            averagePassed = 0;
        }

        if (failedCount > 0) {
            averageFailed = totalFailed / failedCount;
        } else {
            averageFailed = 0;
        }

        System.out.println("The average score of students who passed is: " + averagePassed);
        System.out.println("The average score of students who failed is: " + averageFailed);
        
        sc.close();
    }
}
