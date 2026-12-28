import java.util.InputMismatchException;
import java.util.Scanner;

public class InventoryManagement15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] itemNames = null;
        int[] itemQuantity = null;
        double[] itemPrices = null;

        int numItems = 0;
/* */
        while (true) {
            System.out.println("\nMenu: ");
            System.out.println("1. Input items");
            System.out.println("2. View all items");
            System.out.println("3. Find the most expensive value");
            System.out.println("4. Calculate total inventory value");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = getValidIntegerInput(sc);

            switch (choice) {
                case 1:
                    System.out.print("Enter the number of items to input: ");
                    numItems = getValidIntegerInput(sc);

                    itemNames = new String[numItems];
                    itemQuantity = new int[numItems];
                    itemPrices = new double[numItems];

                    inputItems(sc, itemNames, itemQuantity, itemPrices);
                    break;

                case 2:
                    if (itemNames == null) {
                        System.out.println("Inventory is empty. Please input items first.");
                    } else {
                        viewItems(itemNames, itemQuantity, itemPrices);
                    }
                    break;

                case 3:
                    if (itemNames == null) {
                        System.out.println("Inventory is empty. Please input items first.");
                    } else {
                        findMostExpensiveItem(itemNames, itemPrices);
                    }
                    break;

                case 4:
                    if (itemNames == null) {
                        System.out.println("Inventory is empty. Please input items first.");
                    } else {
                        calculateTotalValue(itemQuantity, itemPrices);
                    }
                    break;

                case 5:
                    System.out.println("Exiting the program");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Helper method to get a valid integer input from the user
    public static int getValidIntegerInput(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
                sc.next(); // clear the invalid input
            }
        }
    }

    // Helper method to get a valid double input from the user
    public static double getValidDoubleInput(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.next(); // clear the invalid input
            }
        }
    }

    // Input items from the user
    public static void inputItems(Scanner sc, String[] name, int[] quantities, double[] prices) {
        sc.nextLine(); // consume the newline left by nextInt or nextDouble

        for (int i = 0; i < name.length; i++) {
            System.out.print("Enter name for item " + (i + 1) + ": ");
            name[i] = sc.nextLine();

            // Ensure a valid quantity is entered
            System.out.print("Enter quantity for " + name[i] + ": ");
            quantities[i] = getValidIntegerInput(sc);
            while (quantities[i] < 0) {
                System.out.println("Invalid quantity. Please enter a non-negative value.");
                quantities[i] = getValidIntegerInput(sc);
            }

            // Ensure a valid price is entered
            System.out.print("Enter price for " + name[i] + ": ");
            prices[i] = getValidDoubleInput(sc);
            while (prices[i] < 0) {
                System.out.println("Invalid price. Please enter a non-negative value.");
                prices[i] = getValidDoubleInput(sc);
            }
        }
    }

    // View all items in inventory
    public static void viewItems(String[] names, int[] quantities, double[] prices) {
        System.out.println("\nInventory items: ");
        System.out.println("Name\tQuantity\tPrice");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%s\t%d\t\t%.2f\n", names[i], quantities[i], prices[i]);
        }
    }

    // Find the most expensive item
    public static void findMostExpensiveItem(String[] names, double[] prices) {
        double maxPrice = prices[0];
        int maxIndex = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > maxPrice) {
                maxPrice = prices[i];
                maxIndex = i;
            }
        }
        System.out.printf("\nThe most expensive item is '%s' with price %.2f.\n",
                names[maxIndex], maxPrice);
    }

    // Calculate the total value of the inventory
    public static void calculateTotalValue(int[] quantities, double[] prices) {
        double totalValue = 0;
        for (int i = 0; i < quantities.length; i++) {
            totalValue += quantities[i] * prices[i];
        }
        System.out.printf("\nThe total value of the inventory is %.2f.\n", totalValue);
    }
}
