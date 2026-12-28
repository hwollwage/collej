import java.util.Scanner;

public class SIAKAD15 {
    public static void main(String[] args) {

        String nama;
        String nim;
        String kelas;
        int nomerAbsen;
        double nilaiKuis;
        double nilaiTugas;
        double nilaiUjian;
        double nilaiAkhir;
        String nilaiAkhirHuruf;
        String kualifikasi;

        Scanner scanner = new Scanner(System.in);

            System.out.print("Masukkan Nama : ");
            nama = scanner.nextLine();

            System.out.print("Masukkan NIM : ");
            nim = scanner.nextLine();

            System.out.print("Masukkan Kelas : ");
            kelas = scanner.nextLine();

            System.out.print("Masukkan Nomor Absen : ");
            nomerAbsen = scanner.nextInt();

            System.out.print("Masukkan Nilai Kuis : ");
            nilaiKuis = scanner.nextDouble();

            System.out.print("Masukkan Nilai Tugas : ");
            nilaiTugas = scanner.nextDouble();

            System.out.print("Masukkan Nilai Ujian : ");
            nilaiUjian = scanner.nextDouble();
            scanner.nextLine();

            nilaiAkhir = (nilaiKuis + nilaiTugas + nilaiUjian) / 3;
            
            scanner.close();

            if (nilaiAkhir >= 80) {
                nilaiAkhirHuruf = "A";
                kualifikasi = "Sangat Baik";
            } else if (nilaiAkhir >= 73) {
                nilaiAkhirHuruf = "B+";
                kualifikasi = "Lebih dari Baik";
            } else if (nilaiAkhir >= 65) {
                nilaiAkhirHuruf = "B";
                kualifikasi = "Baik";
            } else if (nilaiAkhir >= 60) {
                nilaiAkhirHuruf = "C+";
                kualifikasi = "Lebih dari Cukup";
            } else if (nilaiAkhir >= 50) {
                nilaiAkhirHuruf = "C";
                kualifikasi = "Cukup";
            } else if (nilaiAkhir >= 39) {
                nilaiAkhirHuruf = "D";
                kualifikasi = "Kurang";
            } else {
                nilaiAkhirHuruf = "E";
                kualifikasi = "Gagal";
            }
            System.out.printf("Mahasiswa dengan nama %s, (NIM %s), kelas %s, nomor absen %d.%n", nama, nim, kelas, nomerAbsen);
            System.out.printf("Nilai akhir : %.12f%n", nilaiAkhir);
            System.out.printf("Nilai akhir huruf : %s %n", nilaiAkhirHuruf, kualifikasi);
            System.out.printf("Kualifikasi : %s %n", kualifikasi);
        }
    }
