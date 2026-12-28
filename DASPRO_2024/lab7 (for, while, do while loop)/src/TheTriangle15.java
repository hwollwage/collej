import java.util.Scanner;

public class TheTriangle15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numInput;

        System.out.print("Input some number: ");
        numInput = sc.nextInt();

        String s = "";
        for (int i = 0; i < numInput; i++) {
            s += " *";
            System.out.println(s);
        }
        sc.close();
    }
}
