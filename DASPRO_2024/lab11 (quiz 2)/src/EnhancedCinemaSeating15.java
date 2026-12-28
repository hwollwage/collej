import java.util.Scanner;

public class EnhancedCinemaSeating15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row;
        int column;

        int[][] seats = new int[5][5];
        // CHANGES. Add the 1d array for the vip,regular,and economy prices. Or we just declared 1by1
        // 20 for vip, 15 for regular, and 10 for economy
        int[] seatPrices = { 20, 15, 10 };
        int seatPrice = 0;
        
        int totalBookedSeats = 0;
        int totalAvailableSeats = 25;
        int totalEarnings = 0;

        do {
            System.out.println("\nCurrent Available Seats : ");
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print(seats[i][j] + " ");
                }
                System.out.println();
            }
            // CHANGES. Add print out for total booked seats, available seats, and earning
            System.out.println("Total Booked Seats: " + totalBookedSeats);
            System.out.println("Total Available Seats: " + totalAvailableSeats);
            System.out.println("Total Earnings: $" + totalEarnings);

            System.out.println("\nMenu:");
            System.out.println("1. Book a seat");
            System.out.println("2. Cancel a booking");
            System.out.println("3. Exit");
            System.out.print("Choose an option : ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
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
                            // CHANGES. Add increment if someone booked a seat, and decrement for available seat every time someone book
                            totalBookedSeats++;
                            totalAvailableSeats--;
                            // CHANGES. Add if else statement for every vip,reg., and economy seats with array above
                            // index 0 for vip, index 1 for regular, and index 2 for economy
                            if (row == 0 || row == 1) {
                                seatPrice = seatPrices[0];
                            } else if (row == 2 || row == 3) {
                                seatPrice = seatPrices[1];
                            } else if (row == 4) {
                                seatPrice = seatPrices[2];
                            }
                            // CHANGES. Add an earning when someone is getting a seat or book
                            totalEarnings += seatPrice;
                            System.out.println("Seat successfully booked.");
                        }
                        break;
                    }
                    break;

                case 2:
                    while (true) {
                        System.out.print("Enter row number (0-4): ");
                        row = sc.nextInt();
                        System.out.print("Enter column number (0-4): ");
                        column = sc.nextInt();

                        if (row < 0 || row > 4 || column < 0 || column > 4) {
                            System.out.println("Invalid seat location.");
                        } else {
                            if (seats[row][column] == 0) {
                                System.out.println("Seat is not booked. Nothing to cancel.");
                            } else {
                                seats[row][column] = 0;
                                // same with case 1, but if someone cancel number of booked seats will be decrese, and if number of available seats will be added again
                                totalBookedSeats--;
                                totalAvailableSeats++;
                                // same with case 1, it's for the prices for row
                                if (row == 0 || row == 1) {
                                    seatPrice = seatPrices[0];
                                } else if (row == 2 || row == 3) {
                                    seatPrice = seatPrices[1];
                                } else if (row == 4) {
                                    seatPrice = seatPrices[2];
                                }
                                // CHANGES. When someone cancel a seats the earnings will decrease
                                totalEarnings -= seatPrice;
                                System.out.println("Booking successfully canceled.");
                            }
                        }
                        break;
                    }
                    break;

                case 3:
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
