import java.util.Scanner;
public class CalcSalary15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String katergori;
        int penghasilan, gajibersih;
        double pajak = 0;
        

        System.out.println("Masukkan Kategori : ");
        katergori = sc.nextLine();
        System.out.println("Masukkan Besarnya Penghasilan : ");
        penghasilan = sc.nextInt();

        if (katergori.equals("pekerja")) {
            if (penghasilan <= 2000000) {
                pajak = 0.15;
            } else if (penghasilan <= 3000000) {
                pajak = 0.15;
            } else 
                pajak = 0.12;
            gajibersih = (int) (penghasilan - (pajak * penghasilan));
            System.out.println("Penghasilan Bersih : " + gajibersih);
        } else if (katergori.equals("pebisnis")) {
            if (penghasilan <= 25000000) {
                pajak = 0.15;
            } else if (penghasilan <= 3500000) {
                pajak = 0.2;
            } else 
                pajak = 0.2;
            gajibersih = (int) (penghasilan - (pajak * penghasilan));
            System.out.println("Penghasil Bersih : " + gajibersih);
        } else 
            System.out.println("Masukkan Kategori");
        sc.close();
    }
}