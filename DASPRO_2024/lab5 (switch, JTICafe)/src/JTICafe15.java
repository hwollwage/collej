import java.util.Scanner;

public class JTICafe15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String menu;
        char cupSize;
        int amount;
        boolean membership;

        System.out.print("Enter the menu: ");
        menu = sc.nextLine();

        while (true) {
            System.out.print("Enter the cup size (S, M, L): ");
            cupSize = sc.next().charAt(0); // Read the cup size without converting to lowercase
            if (cupSize == 'S' || cupSize == 'M' || cupSize == 'L' || 
                cupSize == 's' || cupSize == 'm' || cupSize == 'l') {
                cupSize = Character.toUpperCase(cupSize); // Convert to uppercase for consistency
                break;
            } else {
                System.out.println("Invalid cup size. Please enter S, M, or L.");
            }
        }

        System.out.print("Enter the amount of items: ");
        amount = sc.nextInt();

        System.out.print("Is the customer our member? (true/false): ");
        membership = sc.nextBoolean();

        double itemPrice = 0;
        switch (menu.toLowerCase()) {
            case "coffee":
                itemPrice = 12000;
                break;
            case "tea":
                itemPrice = 7000;
                break;
            case "chocolate":
                itemPrice = 20000; 
                break; 
            default:
                System.out.println("Invalid menu item.");
                sc.close();
                return; 
        }

        double totalPrice = itemPrice * amount; 

        switch (cupSize) {
            case 'S':
                break;
            case 'M':
            case 'L':
                totalPrice += 0.4 * totalPrice; 
                break; 
        }   

        double discount = membership ? 0.1 : 0;
        double grandTotal = totalPrice - (discount * totalPrice);

        System.out.println("Purchased item: " + amount + " of cup size " + cupSize);
        System.out.println("Grand Total: " + grandTotal);

        sc.close();
    }
}
