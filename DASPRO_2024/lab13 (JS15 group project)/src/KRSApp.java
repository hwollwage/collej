import java.util.Scanner;

class MataKuliah {
    String kodeMatkul;
    String namaMatkul;
    int sks;

    public MataKuliah(String kode, String nama, int sks) {
        kodeMatkul = kode;
        namaMatkul = nama;
        this.sks = sks;
    }
}

class KRS {
    String nama;
    String nim;
    MataKuliah[] matkulList = new MataKuliah[10];
    int totalSks = 0;
    int jumlahMatkul = 0;

    public KRS(String namaMahasiswa, String nimMahasiswa) {
        nama = namaMahasiswa;
        nim = nimMahasiswa;
    }

    public void tambahMataKuliah(MataKuliah matkul) {
        if (matkul.sks < 1 || matkul.sks > 3) {
            System.out.println("Jumlah SKS tidak valid. SKS harus antara 1 dan 3.");
            return;
        }

        if (totalSks + matkul.sks > 24) {
            System.out.println("Total SKS tidak boleh melebihi 24.");
            return;
        }

        matkulList[jumlahMatkul] = matkul;
        totalSks += matkul.sks;
        jumlahMatkul++;
        System.out.println("Data mata kuliah berhasil ditambahkan.");
    }

    public void tampilkanKRS() {
        System.out.println("KRS Mahasiswa: " + nama + " (" + nim + ")");
        for (int i = 0; i < jumlahMatkul; i++) {
            System.out.println(matkulList[i].kodeMatkul + " - " + matkulList[i].namaMatkul + " (" + matkulList[i].sks + " SKS)");
        }
        System.out.println("Total SKS yang diambil: " + totalSks);
    }

    public boolean kurangDari20Sks() {
        return totalSks < 20;
    }
}

public class KRSApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        KRS[] krsList = new KRS[10];
        int jumlahMahasiswa = 0;
        boolean running = true;

        while (running) {
            System.out.println("=== Sistem Pemantauan KRS Mahasiswa ===");
            System.out.println("1. Tambah Data KRS");
            System.out.println("2. Tampilkan Daftar KRS Mahasiswa");
            System.out.println("3. Analisis Data KRS");
            System.out.println("4. Keluar");
            System.out.print("Pilih opsi: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Nama Mahasiswa: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan NIM Mahasiswa: ");
                    String nim = scanner.nextLine();

                    KRS krs = new KRS(nama, nim);
                    boolean tambahLagi = true;

                    while (tambahLagi) {
                        System.out.print("Masukkan Kode Mata Kuliah: ");
                        String kodeMatkul = scanner.nextLine();
                        System.out.print("Masukkan Nama Mata Kuliah: ");
                        String namaMatkul = scanner.nextLine();
                        System.out.print("Masukkan Jumlah SKS (1-3): ");
                        int sks = scanner.nextInt();
                        scanner.nextLine();

                        MataKuliah matkul = new MataKuliah(kodeMatkul, namaMatkul, sks);
                        krs.tambahMataKuliah(matkul);

                        System.out.print("Tambah mata kuliah lain? (y/t): ");
                        String pilihanTambah = scanner.nextLine();
                        if (pilihanTambah.equalsIgnoreCase("t")) {
                            tambahLagi = false;
                            System.out.println("Jumlah total SKS yang diambil: " + krs.totalSks);
                        }
                    }

                    krsList[jumlahMahasiswa] = krs;
                    jumlahMahasiswa++;
                    break;

                case 2:
                    System.out.print("Masukkan NIM Mahasiswa untuk menampilkan KRS: ");
                    String nimCari = scanner.nextLine();
                    boolean ditemukan = false;

                    for (int i = 0; i < jumlahMahasiswa; i++) {
                        if (krsList[i].nim.equals(nimCari)) {
                            krsList[i].tampilkanKRS();
                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("NIM tidak ditemukan.");
                    }
                    break;

                case 3:
                    int mahasiswaKurangSks = 0;
                    for (int i = 0; i < jumlahMahasiswa; i++) {
                        if (krsList[i].kurangDari20Sks()) {
                            mahasiswaKurangSks++;
                        }
                    }
                    System.out.println("Jumlah mahasiswa yang mengambil SKS kurang dari 20: " + mahasiswaKurangSks);
                    break;

                case 4:
                    System.out.println("Terima kasih!");
                    running = false;
                    break;

                default:
                    System.out.println("Opsi tidak valid.");
            }
        }

        scanner.close();
    }
}
