import java.util.Scanner;

public class PowerRecursive15 {
    static int calculatePower(int base, int pow, int currentPow) {
        if (currentPow == pow) {
            System.out.print(base + "x1"); 
            return base;
        } else {
            System.out.print(base + "x");
            return base * calculatePower(base, pow, currentPow + 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input base number : ");
        int base = input.nextInt();
        System.out.print("Input power number : ");
        int power = input.nextInt();

        System.out.print("Result of " + base + " power " + power + " = ");
        int result = calculatePower(base, power, 1);
        System.out.println(" = " + result);
    }
}
