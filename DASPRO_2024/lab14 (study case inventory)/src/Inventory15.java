import java.util.Scanner;
//MORE PERFECT, like when the user input a Enter the number of items to input they put it a string or alphabet it should be error right,and Enter quantity for they put it also a alphabet it should be error, and fix it and make it PERFECT AS POSSIBLE

public class Inventory15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] itemNames = null;
        int[] itemQuantity = null;
        double[] itemPrices = null;

        int numItems = 0;

        while (true) {
            System.out.println("\nMenu: ");
            System.out.println("1. Input items");
            System.out.println("2. View all items");
            System.out.println("3. Find the most expensive value");
            System.out.println("4. Calculate total inventory value");
            System.out.println("5. Exit");
            System.out.print("Choose an option : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the number of items to input : ");
                    numItems = sc.nextInt();
                    sc.nextLine();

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
                        System.out.println("Inventory is empty. Please input items first");
                    } else {
                        calculateTotalValue(itemQuantity, itemPrices);
                    }
                    break;

                case 5:
                    System.out.println("Exiting the program");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }

    }

    public static void inputItems(Scanner sc, String[] name, int[] quantities, double[] prices) {
        for (int i = 0; i < name.length; i++) {
            System.out.print("Enter name for item " + (i + 1) + ": ");
            name[i] = sc.nextLine();

            while (true) {
                System.out.print("Enter quantity for " + name[i] + " : ");
                int quantity = sc.nextInt();
                if (quantity >= 0) {
                    quantities[i] = quantity;
                    break;
                } else {
                    System.out.println("Invalid quantity. Please enter a non-negative value");

                }
            }

            while (true) {
                System.out.print("Enter price for " + name[i] + " : ");
                double price = sc.nextDouble();
                if (price >= 0) {
                    prices[i] = price;
                    sc.nextLine();
                    break;
                } else {
                    System.out.println("Invalid price. Please enter a non-negative value");
                }
            }
        }
    }

    public static void viewItems(String[] names, int[] quantities, double[] prices) {
        System.out.println("\nInventory items : ");
        System.out.println("Name\tQuantity\tPrice");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%s\t%d\t\t%.2f\n", names[i], quantities[i], prices[i]);
        }
    }

    public static void findMostExpensiveItem(String[] names, double[] prices) {
        double maxPrice = prices[0];
        int maxIndex = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > maxPrice) {
                maxPrice = prices[i];
                maxIndex = i;
            }
        }
        System.out.printf("\nThe most expensive item is '%s' with price of %.2f.\n",
                names[maxIndex], maxPrice);
    }

    public static void calculateTotalValue(int[] quantities, double[] prices) {
        double totalValue = 0;
        for (int i = 0; i < quantities.length; i++) {
            totalValue += quantities[i] * prices[i];
        }
        System.out.printf("\nThe total value of the value of the inventory is %.2f.\n", totalValue);
    }
}
