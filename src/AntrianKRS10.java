public class AntrianKRS10 {
    MahasiswaKRS10[] data;
    int front;
    int rear;
    int size;
    int max;
    int sudahKRS;
    int maxPerDPA;

    public AntrianKRS10() {
        this.max = 10;
        this.maxPerDPA = 30;
        this.data = new MahasiswaKRS10[max];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
        this.sudahKRS = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void kosongkanAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian sudah kosong.");
        } else {
            front = 0;
            rear = -1;
            size = 0;
            System.out.println("Antrian berhasil dikosongkan.");
        }
    }

    public void tambahAntrian(MahasiswaKRS10 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh (maks " + max + "), tidak dapat menambah mahasiswa.");
            return;
        }
        if (sudahKRS >= maxPerDPA) {
            System.out.println("DPA telah mencapai batas maksimal (" + maxPerDPA + " mahasiswa). Tidak bisa menambah.");
            return;
        }
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.nama + " berhasil masuk ke antrian KRS. (Posisi: " + size + ")");
    }

    public void panggilAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong, tidak ada mahasiswa yang dipanggil.");
            return;
        }
        System.out.println("=== Memanggil Antrian KRS ===");
        int dipanggil = 0;
        while (!isEmpty() && dipanggil < 2) {
            MahasiswaKRS10 mhs = data[front];
            front = (front + 1) % max;
            size--;
            sudahKRS++;
            dipanggil++;
            System.out.print("  [" + sudahKRS + "] Dipanggil: ");
            mhs.tampilkanData();
        }
        if (dipanggil == 1) {
            System.out.println("  (Hanya 1 mahasiswa tersisa dalam antrian)");
        }
    }

    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Daftar Antrian KRS:");
        System.out.println("NO | NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    public void tampilkan2Terdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("2 Mahasiswa Terdepan dalam Antrian:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        int tampil = Math.min(2, size);
        for (int i = 0; i < tampil; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
    }

    public void tampilkanPalingAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Mahasiswa paling akhir dalam antrian:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        data[rear].tampilkanData();
    }

    public void cetakJumlahAntrian() {
        System.out.println("Jumlah mahasiswa dalam antrian saat ini: " + size);
    }

    public void cetakSudahKRS() {
        System.out.println("Jumlah mahasiswa yang sudah KRS: " + sudahKRS + " / " + maxPerDPA);
    }

    public void cetakBelumKRS() {
        int totalTerdaftar = sudahKRS + size;
        int belumKRS = totalTerdaftar - sudahKRS;
        System.out.println("Total mahasiswa terdaftar  : " + totalTerdaftar);
        System.out.println("Sudah proses KRS           : " + sudahKRS);
        System.out.println("Belum proses KRS (antrian) : " + belumKRS);
        System.out.println("Sisa kuota DPA             : " + (maxPerDPA - sudahKRS));
    }
}