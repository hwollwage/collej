import java.util.Scanner;

public class LeapYear15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inputYear;

        System.out.print("Masukan Tahun: ");
        inputYear = sc.nextInt();

        if (inputYear % 4 == 0) {
            if (inputYear % 100 == 0) {
                if (inputYear % 400 == 0) {
                    System.out.println("Tahun Kabisat");
                } else {
                    System.out.println("Bukan Tahun Kabisat");
                }
            } else {
                System.out.println("Tahun Kabisat");
            }
        } else {
            System.out.println("Bukan Tahun Kabisat");
        }
        
        sc.close();
    }
}
