import java.util.Scanner;

public class FinalExam15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] bookTitles = { "Harry Potter", "Lord of The Ring", "The Alchemist", "Sherlock Holmes" };
        String[] bookIsbns = { "978-3-16-148410-0", "978-1-843-56710-2", "978-0-06-231500-7", "978-1-566-19310-3" };
        String[] bookAvailability = { "Available", "Borrowed", "Available", "Available" };
        boolean[] borrowedBooks = new boolean[bookTitles.length];

        displayWelcomeMessage();

        while (true) {
            displayMainMenu();

            System.out.print("Enter your choice (1-5): ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    displayBooks(bookTitles, bookIsbns, bookAvailability);
                    break;
                case 2:
                    borrowBook(sc, bookTitles, bookIsbns, bookAvailability, borrowedBooks);
                    break;
                case 3:
                    returnBook(sc, bookTitles, bookIsbns, bookAvailability, borrowedBooks);
                    break;
                case 4:
                    String[][] updatedBooks = addBook(sc, bookTitles, bookIsbns, bookAvailability);
                    bookTitles = updatedBooks[0];
                    bookIsbns = updatedBooks[1];
                    bookAvailability = updatedBooks[2];
                    borrowedBooks = new boolean[bookTitles.length];
                    break;
                case 5:
                    System.out.println("Thankyou for using Library15!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void displayWelcomeMessage() {
        System.out.println("\n==== Welcome To Library15 =====");
    }

    public static void displayMainMenu() {
        System.out.println("\n----- Main Menu -----");
        System.out.println("1. Display Available Books");
        System.out.println("2. Borrow a Book");
        System.out.println("3. Return a Book");
        System.out.println("4. Add a New Book");
        System.out.println("5. Exit");
    }

    public static void displayBooks(String[] bookTitles, String[] bookIsbns, String[] bookAvailability) {
        System.out.println("\nList of Books:");
        System.out.println("Index\tTitle\t\t\tISBN\t\t\tAvailability");
        System.out.println("-------------------------------------------------------------------------------");
        for (int i = 0; i < bookTitles.length; i++) {
            System.out.printf("%-5d %-25s %-25s %-15s\n", (i + 1), bookTitles[i], bookIsbns[i], bookAvailability[i]);
        }
    }

    public static void borrowBook(Scanner sc, String[] bookTitles, String[] bookIsbns, String[] bookAvailability, boolean[] borrowedBooks) {
        while (true) {
            displayBooks(bookTitles, bookIsbns, bookAvailability);

            System.out.print("\nEnter the index of the book to borrow: ");
            int bookIndex = sc.nextInt() - 1;

            if (bookIndex >= 0 && bookIndex < bookTitles.length) {
                if (bookAvailability[bookIndex].equals("Available")) {
                    bookAvailability[bookIndex] = "Borrowed";
                    borrowedBooks[bookIndex] = true;
                    System.out.println("You have successfully borrowed '" + bookTitles[bookIndex] + "'.");
                    break;
                } else {
                    System.out.println("Sorry, the book is already borrowed. Please select another book.");
                }
            } else {
                System.out.println("Invalid book index. Please select a valid book.");
            }
        }
        displayBooks(bookTitles, bookIsbns, bookAvailability);
    }

    public static void returnBook(Scanner sc, String[] bookTitles, String[] bookIsbns, String[] bookAvailability,
            boolean[] borrowedBooks) {
        while (true) {
            displayBooks(bookTitles, bookIsbns, bookAvailability);

            System.out.print("\nEnter the index of the book to return: ");
            int bookIndex = sc.nextInt() - 1;

            if (bookIndex >= 0 && bookIndex < bookTitles.length) {
                if (borrowedBooks[bookIndex]) {
                    bookAvailability[bookIndex] = "Available";
                    borrowedBooks[bookIndex] = false;
                    System.out.println("You have successfully returned '" + bookTitles[bookIndex] + "'.");
                    break;
                } else {
                    System.out.println(
                            "You have not borrowed this book. Please select the correct borrowed book to return.");
                }
            } else {
                System.out.println("Invalid book index. Please try again.");
            }
        }
        displayBooks(bookTitles, bookIsbns, bookAvailability);
    }

    public static String[][] addBook(Scanner sc, String[] bookTitles, String[] bookIsbns, String[] bookAvailability) {
        System.out.print("\nEnter the title of the new book: ");
        String newTitle = sc.nextLine();
    
        System.out.print("Enter the ISBN of the new book: ");
        String newIsbn = sc.nextLine();
        
        String newAvailability = "Available";
    
        String[] newBookTitles = new String[bookTitles.length + 1];
        String[] newBookIsbns = new String[bookIsbns.length + 1];
        String[] newBookAvailability = new String[bookAvailability.length + 1];
        boolean[] newBorrowedBooks = new boolean[bookTitles.length + 1];
    
        for (int i = 0; i < bookTitles.length; i++) {
            newBookTitles[i] = bookTitles[i];
            newBookIsbns[i] = bookIsbns[i];
            newBookAvailability[i] = bookAvailability[i];
            newBorrowedBooks[i] = false;
        }

        newBookTitles[bookTitles.length] = newTitle;
        newBookIsbns[bookIsbns.length] = newIsbn;
        newBookAvailability[bookAvailability.length] = newAvailability;
        newBorrowedBooks[bookTitles.length] = false;
    
        return new String[][] { newBookTitles, newBookIsbns, newBookAvailability };
    }
    
}
