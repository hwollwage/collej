import java.util.Scanner;

public class DiagonalMatrix15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size : ");
        int size = sc.nextInt();

        int[][] matrix = new int[size][size];
        int primaryDiagonalTotal = 0;
        int secondaryDiagonalTotal = 0;

        System.out.println("Enter your " + size + "x" + size + " elements : ");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("Enter elements position (" + i + "," + j + ") : ");
                matrix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < size; i++) {
            primaryDiagonalTotal += matrix[i][i];
        }

        for (int i = 0; i < size; i++) {
            secondaryDiagonalTotal += matrix[i][size - i - 1];
        }

        boolean isSymmetric = true;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
            if (!isSymmetric) {
                break;
            }
        }

        System.out.println("\nMatrix results :");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j]);
                if (j < size - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }

        System.out.println("Total of primary diagonal: " + primaryDiagonalTotal);
        System.out.println("Total of secondary diagonal: " + secondaryDiagonalTotal);
        System.out.println("Is the matrix symmetric? " + (isSymmetric ? "Yes" : "No"));

        sc.close();

    }
}
