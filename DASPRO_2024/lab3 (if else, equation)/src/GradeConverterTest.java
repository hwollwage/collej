import java.util.Scanner;

public class GradeConverterTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numerical grade: ");
        int numericalGrade = sc.nextInt();
        String grade;

        if (numericalGrade >= 80 && numericalGrade <= 100) {
            grade = "A";
        } else if (numericalGrade >= 73 && numericalGrade <= 80) {
            grade = "B+";
        } else if (numericalGrade >= 65 && numericalGrade <= 73) {
            grade = "B";
        } else if (numericalGrade >= 60 && numericalGrade <= 65) {
            grade = "C+";
        } else if (numericalGrade >= 50 && numericalGrade <= 60) {
            grade = "C";
        } else if (numericalGrade >= 39 && numericalGrade <= 50) {
            grade = "D";
        } else if (numericalGrade >= 0 && numericalGrade <= 38) {
            grade = "E";
        } else {
            grade = "Invalid grade"; 
        }

        System.out.println("Alphabetical grade: " + grade);

        sc.close();
    }
}
