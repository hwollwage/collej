import java.util.Scanner;

public class WeeklyGrades15 {

    static int[][] grades = new int[5][7];
    static String[] students = { "Sari", "Rina", "Yani", "Dwi", "Lusi" };

    static void inputGrades() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter grades for " + students[i] + ":");
            for (int j = 0; j < 7; j++) {
                System.out.print("Week " + (j + 1) + ": ");
                grades[i][j] = sc.nextInt();
            }
        }
    }

    static void displayGrades() {
        System.out.println("\nStudent Grades:");
        for (int i = 0; i < 5; i++) {
            System.out.print(students[i] + ": ");
            for (int j = 0; j < 7; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void highestGradeWeek() {
        int highestGrade = -1;
        int highestWeek = -1;

        for (int j = 0; j < 7; j++) {
            int weekGrade = 0;
            for (int i = 0; i < 5; i++) {
                weekGrade += grades[i][j];
            }
            if (weekGrade > highestGrade) {
                highestGrade = weekGrade;
                highestWeek = j;
            }
        }

        System.out.println("\nThe week with the highest grade is Week " + (highestWeek + 1) + " with a total grade of "
                + highestGrade);
    }

    static void highestGradeStudent() {
        int highestStudentGrade = -1;
        int highestStudent = -1;

        for (int i = 0; i < 5; i++) {
            int totalGrade = 0;
            for (int j = 0; j < 7; j++) {
                totalGrade += grades[i][j];
            }
            if (totalGrade > highestStudentGrade) {
                highestStudentGrade = totalGrade;
                highestStudent = i;
            }
        }

        System.out.print("\nThe student with the highest grade is " + students[highestStudent] + " with weekly grades: ");
        for (int j = 0; j < 7; j++) {
            if (j > 0) {
                System.out.print(" + ");
            }
            System.out.print(grades[highestStudent][j]);
        }
        System.out.println("\nTotal grade: " + highestStudentGrade);
    }

    public static void main(String[] args) {
        inputGrades();
        displayGrades();
        highestGradeWeek();
        highestGradeStudent();
    }
}
