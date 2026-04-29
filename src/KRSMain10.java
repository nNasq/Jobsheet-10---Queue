import java.util.Scanner;

public class KRSMain10 {

    public static void tampilkanMenu() {
        System.out.println("\n====== Menu Antrian KRS - DPA ======");
        System.out.println("1.  Daftar ke Antrian KRS");
        System.out.println("2.  Panggil Antrian KRS (2 mahasiswa)");
        System.out.println("3.  Tampilkan Semua Antrian");
        System.out.println("4.  Tampilkan 2 Antrian Terdepan");
        System.out.println("5.  Tampilkan Antrian Paling Akhir");
        System.out.println("6.  Cetak Jumlah Antrian");
        System.out.println("7.  Cetak Jumlah Sudah KRS");
        System.out.println("8.  Cetak Info Belum KRS");
        System.out.println("9.  Cek Antrian Kosong");
        System.out.println("10. Cek Antrian Penuh");
        System.out.println("11. Kosongkan Antrian");
        System.out.println("0.  Keluar");
        System.out.print("Pilih menu: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS10 antrian = new AntrianKRS10();
        int pilihan;

        System.out.println("=== Sistem Antrian Persetujuan KRS ===");
        System.out.println("Kapasitas antrian maks: 10 | Kuota DPA: 30 mahasiswa");

        do {
            tampilkanMenu();
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();
                    MahasiswaKRS10 mhs = new MahasiswaKRS10(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;
                case 2:
                    antrian.panggilAntrian();
                    break;
                case 3:
                    antrian.tampilkanSemua();
                    break;
                case 4:
                    antrian.tampilkan2Terdepan();
                    break;
                case 5:
                    antrian.tampilkanPalingAkhir();
                    break;
                case 6:
                    antrian.cetakJumlahAntrian();
                    break;
                case 7:
                    antrian.cetakSudahKRS();
                    break;
                case 8:
                    antrian.cetakBelumKRS();
                    break;
                case 9:
                    System.out.println("Antrian kosong: " + antrian.isEmpty());
                    break;
                case 10:
                    System.out.println("Antrian penuh: " + antrian.isFull());
                    break;
                case 11:
                    antrian.kosongkanAntrian();
                    break;
                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}