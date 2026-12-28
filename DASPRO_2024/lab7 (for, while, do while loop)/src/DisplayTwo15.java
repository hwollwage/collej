import java.util.Scanner;

public class DisplayTwo15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numInput;

        System.out.print("Input some number: ");
        numInput = sc.nextInt();

        for (int i = 2; i <= numInput; i += 2) {
            System.out.print(i + " "); // gap untuk tiap nomer / equation
        }
        
        System.out.print("%");
        sc.close();  
    }
}
