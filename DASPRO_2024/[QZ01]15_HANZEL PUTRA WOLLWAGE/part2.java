import java.util.Scanner;

public class part2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("> java PartTwo \nPlease input the temperature in F: ");
        double fahrenheit = scanner.nextDouble();

        double kelvin = (fahrenheit - 32) * 5 / 9 + 273.15;

        System.out.println("------------------------------------");
        System.out.printf("Temperature in Kelvin is: %.2f K%n", kelvin);

        scanner.close();
    }
}
