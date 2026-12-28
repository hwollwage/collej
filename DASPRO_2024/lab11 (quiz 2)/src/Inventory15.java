import java.util.Scanner;

public class Inventory15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] items = { "Apples", "Banana", "Cherry", "Dates", "Eggplant" };
        int[] stocks = { 50, 30, 40, 60, 20 };

        do {
            System.out.println("\nCurrent Inventory :");
            for (int i = 0; i < items.length; i++) {
                System.out.println(i + ". " + items[i] + " : " + stocks[i]);
            }

            System.out.print("\nEnter the index (0-4) to manage or 99 to exit: ");
            int indexElements = sc.nextInt();

            if (indexElements == 99) {
                System.out.println("Program terminated!");
                break;
            }

            if (indexElements < 0 || indexElements > 4) {
                System.out.println("Invalid index. Try again.");
                continue;
            }

            System.out.println("Selected item : " + items[indexElements]);
            sc.nextLine();

            System.out.print("Enter action (1: Add Stock, 2: Remove Stock) : ");
            int action = sc.nextInt();

            System.out.print("Enter quantity : ");
            int quantity = sc.nextInt();

            switch (action) {
                case 1: // add
                    stocks[indexElements] += quantity;
                    System.out.println("Stock added successfully.");
                    break;

                case 2: // remove
                    if (stocks[indexElements] >= quantity) {
                        stocks[indexElements] -= quantity;
                        System.out.println("Stock removed successfully.");
                    } else {
                        System.out.println("Not enough stock to remove.");
                    }
                    break;

                default:
                    System.out.println("Invalid action.");
            }
        } while (true);
        sc.close();
    }
}