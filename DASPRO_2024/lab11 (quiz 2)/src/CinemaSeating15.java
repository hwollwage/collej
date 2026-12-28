import java.util.Scanner;

public class CinemaSeating15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row;
        int column;
        int[][] seats = new int[5][5];

        do {
            System.out.println("\nCurrent Available Seats : ");
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print(seats[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("\nMenu:");
            System.out.println("1. Book a seat");
            System.out.println("2. Cancel a booking");
            System.out.println("3. Exit");
            System.out.print("Choose an option : ");
            int option = sc.nextInt();

            switch (option) {
                case 1: // book
                    while (true) {
                        System.out.print("Enter row number (0-4): ");
                        row = sc.nextInt();
                        System.out.print("Enter column number (0-4): ");
                        column = sc.nextInt();

                        if (row < 0 || row > 4 || column < 0 || column > 4) {
                            System.out.println("Invalid seat location. Try again.");
                            break;
                        }

                        if (seats[row][column] == 1) {
                            System.out.println("Seat already booked. Please choose a different seat.");
                        } else {
                            seats[row][column] = 1;
                            System.out.println("Seat successfully booked.");
                        }
                        break;
                    }
                    break;

                case 2: // cancel
                    while (true) {
                        System.out.print("Enter row number (0-4): ");
                        row = sc.nextInt();
                        System.out.print("Enter column number (0-4): ");
                        column = sc.nextInt();

                        if (row < 0 || row > 4 || column < 0 || column > 4) {
                            System.out.println( "Invalid seat location.");
                        }

                        if (seats[row][column] == 0) {
                            System.out.println("Seat is not booked. Nothing to cancel.");
                        } else {
                            seats[row][column] = 0;
                            System.out.println("Booking successfully canceled.");
                        }
                        break;
                    }
                    break;

                case 3: // exit
                    System.out.println("Exiting the program. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        } while (true);
    }
}