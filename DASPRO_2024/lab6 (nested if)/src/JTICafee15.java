import java.util.Scanner;

public class JTICafee15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String member, isQRIS;
        int pilihan_menu;
        double total_bayar = 0, diskon = 0, harga = 0;

        System.out.println("=========================");
        System.out.println("===== MENU KAFE JTI =====");
        System.out.println("=========================");
        System.out.println("1. Ricebowl");
        System.out.println("2. Ice Tea");
        System.out.println("3. Paket Buding (Ricebowl + Ice Tea)");
        System.out.println("======================================");
        System.out.print("Masukkan Angka Dari Pilihan Menu: ");
        
        pilihan_menu = sc.nextInt();
        sc.nextLine();

        System.out.print("Apakah punya member (y/n)? = ");
        member = sc.nextLine();
        
        System.out.println("======================================");

        if (member.equalsIgnoreCase("y")) {
            diskon = 0.10;
            System.out.println("Besar Diskon = 10%");
        }

        if (pilihan_menu == 1) {
            harga = 14000;
            System.out.println("Harga Ricebowl = " + harga);
        } else if (pilihan_menu == 2) {
            harga = 3000;
            System.out.println("Harga Ice Tea = " + harga);
        } else if (pilihan_menu == 3) {
            harga = 15000;
            System.out.println("Harga Bundling = " + harga);
        } else {
            System.out.println("Masukkan pilihan menu dengan benar");
            sc.close();
            return;
        }

        total_bayar = harga - (harga * diskon);
        System.out.println("Total Bayar = " + total_bayar);
        System.out.println("======================================");

        System.out.print("Apakah Anda Membayar Dengan QRIS?  = ");
        isQRIS = sc.nextLine();

        if (isQRIS.equalsIgnoreCase("y")) {
            total_bayar -= 1000;
            System.out.println("Diskon Menggunakan QRIS = 1000 ");
        }

        System.out.println("Total Bayar Seluruhnya " + total_bayar);
        System.out.println("======================================");
        sc.close();
    }
}
