import java.util.Scanner;

public class CinemaWithScanner15X {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row;
        int column;
        String name;
        String next;
        String[][] audience = new String[4][2];

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Input audience data");
            System.out.println("2. Show audience list");
            System.out.println("3. Exit");
            System.out.print("\nEnter an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    while (true) {
                        System.out.print("Enter a name: ");
                        name = sc.nextLine();

                        boolean seat = false;

                        while (!seat) {
                            
                            while (true) {
                                System.out.print("Enter row number (1-4): ");
                                row = sc.nextInt();
                                if (row < 1 || row > 4) {
                                    System.out.println("Row number is not available. Please enter a number between 1 and 4.");
                                } else {
                                    break;
                                }
                            }

                            while (true) {
                                System.out.print("Enter column number (1-2): ");
                                column = sc.nextInt();
                                if (column < 1 || column > 2) {
                                    System.out.println("Coulmn number is not available. Please enter a number between 1 and 2.");
                                } else {
                                    break;
                                }
                            }

                            sc.nextLine();

                            if (audience[row - 1][column - 1] != null) {
                                System.out.println("Warning: This seat is already taken by someone.");
                                System.out.println("Please choose a different seat.");
                            } else {
                                audience[row - 1][column - 1] = name;
                                System.out.println("Audience added successfully.");
                                seat = true;
                            }
                        }

                        System.out.print("\nAre there any other audiences to be added? (y/n): ");
                        next = sc.nextLine();
                        if (next.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nAudience List:");
                    boolean empty = true;
                    for (int i = 0; i < audience.length; i++) {
                        for (int j = 0; j < audience[i].length; j++) {
                            String seat = (audience[i][j] == null) ? "***" : audience[i][j];
                            System.out.println("Row " + (i + 1) + ", Column " + (j + 1) + ": " + seat);
                            empty = false;
                        }
                    }
                    if (empty) {
                        System.out.println("No audience data available.");
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using Cinema15. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please choose between 1 and 3.");
                    break;
            }
        }
    }
}
