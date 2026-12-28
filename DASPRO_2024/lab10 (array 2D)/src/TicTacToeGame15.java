import java.util.Scanner;

public class TicTacToeGame15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = {
            { '-', '-', '-' },
            { '-', '-', '-' },
            { '-', '-', '-' }
        };

        boolean isPlayerX = true;
        boolean hasWinner = false;
        boolean isDraw = false;

        while (!hasWinner && !isDraw) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();

            int row=-1;
            int col=-1;
            boolean validInput = false;

            while (!validInput) {
                System.out.print((isPlayerX ? "Player X" : "Player O") + ", enter row (0, 1, or 2): ");
                row = sc.nextInt();
                System.out.print("Enter column (0, 1, or 2): ");
                col = sc.nextInt();

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Invalid input! Row and Column must be (0,1, or 2). Try again.");
                } else if (board[row][col] != '-') {
                    System.out.println("Cell already taken! Try again.");
                } else {
                    validInput = true;
                }
            }

            board[row][col] = isPlayerX ? 'X' : 'O';
            isPlayerX = !isPlayerX;

            for (int i = 0; i < 3; i++) {
                if (board[i][0] == board[i][1] && board[i][1] == board[i][2] && board[i][0] != '-') {
                    hasWinner = true;
                }
                if (board[0][i] == board[1][i] && board[1][i] == board[2][i] && board[0][i] != '-') {
                    hasWinner = true;
                }
            }

            if (board[0][0] == board[1][1] && board[1][1] == board[2][2] && board[0][0] != '-') {
                hasWinner = true;
            }
            if (board[0][2] == board[1][1] && board[1][1] == board[2][0] && board[0][2] != '-') {
                hasWinner = true;
            }

            isDraw = true;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == '-') {
                        isDraw = false;
                    }
                }
            }
        }

        System.out.println("\nFinal Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        if (hasWinner) {
            System.out.println("We have a winner! " + (isPlayerX ? "Player O" : "Player X") + " wins!");
        } else if (isDraw) {
            System.out.println("It's a draw!");
        }

        sc.close();
    }
}
