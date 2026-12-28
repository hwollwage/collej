import java.util.Scanner;

public class DoWhileLeaveEntitlement15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int leaveEntitlement, numLeave;
        String confirmation;

        System.out.print("Input the number of leave entitlement: ");
        leaveEntitlement = input.nextInt();

        do {
            System.out.print("Do you want to take a leave (y/n). Stop (t): ");
            confirmation = input.next();

            if (confirmation.equalsIgnoreCase("t")) {
                System.out.println("Program Stop The Loop");
                break;
            }

            if (confirmation.equalsIgnoreCase("y")) {
                System.out.print("How many day(s)? ");
                numLeave = input.nextInt();

                while (numLeave > leaveEntitlement) {
                    System.out.println("You don't have enough leave entitlement : ");
                    numLeave = input.nextInt();
                }

                leaveEntitlement -= numLeave;
                System.out.println("Remaining leave entitlement: " + leaveEntitlement);
            }

        } while (leaveEntitlement > 0);
        input.close();
    }
}
