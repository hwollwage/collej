import java.util.Scanner;

public class EvenOdd15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please input an integer number: ");
        int number = sc.nextInt();

        String result = (number == 0) ? "The number is zero." : (number % 2 == 0) ? "The " + number + " is an even number." : "The " + number + " is an odd number.";

        System.out.println(result);
        sc.close();
    }
}
