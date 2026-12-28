import java.util.Scanner;
public class TheTriangle15x {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numInput;

        System.out.print("Input Some Number : ");
        numInput = sc.nextInt();

        for (int i = numInput; i >= 1; i--) {
            for (int k = 1; k<= i; k++) {
                System.out.print("* ");
            }
            
            System.out.println();
        }
        sc.close();
    }
}