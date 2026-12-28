import java.util.Scanner;

public class ArrayAverageScore15x {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] score = new int[10];
        double total = 0;
        double average;
        int passed = 0;

        for (int i = 0; i < score.length; i++) {
            System.out.print("Enter student score " + (i + 1) + ": ");
            score[i] = sc.nextInt();
        }

        for (int i = 0; i < score.length; i++) {
            total += score[i];
            if (score[i] > 70) {
                passed++;
                System.out.println("Student "+(i + 1)+ " passed with score " + score[i]);
            }
        }

        average = total / score.length;
        System.out.println("The class average score is " + average);
        System.out.println("The number of students who passed: " + passed);
        
        sc.close();
    }
}
