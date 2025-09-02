// Class Mahasiswa
class Mahasiswa {
    void membaca() {
        System.out.println("Mahasiswa sedang membaca buku di perpustakaan.");
    }

    void nyontek() {
        System.out.println("Mahasiswa ketahuan nyontek saat ujian.");
    }

    void modifikasi() {
        System.out.println("Mahasiswa sedang memodifikasi tugas coding.");
    }
}

// Class Nilai
class Nilai {
    String nim;
    String nama;
    double absen, tugas, uts, uas, nilaiAkhir;

    // Method untuk mengisi nilai
    void Nilai(String nim, String nama, double absen, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;

        // Hitung nilai akhir
        this.nilaiAkhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);
    }

    // Method untuk mencetak nilai
    void CetakNilai() {
        System.out.printf("NIM\t\t: %s\n", nim);
        System.out.printf("Nama\t\t: %s\n", nama);
        System.out.printf("Nilai Absen [10%%]\t: %07.0f\n", absen);
        System.out.printf("Nilai Tugas [20%%]\t: %07.0f\n", tugas);
        System.out.printf("Nilai UTS [30%%]\t: %07.0f\n", uts);
        System.out.printf("Nilai UAS [40%%]\t: %07.0f\n", uas);
        System.out.printf("Nilai Akhir\t: %07.0f\n", nilaiAkhir);
    }
}

// Class MahasiswaBeraksi (utama)
public class MahasiswaBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Demo Mahasiswa ===");
        Mahasiswa mhs = new Mahasiswa();

        mhs.membaca();
        mhs.nyontek();
        mhs.modifikasi();

        System.out.println();
        System.out.println("=== Demo Nilai ===");

        // Jalankan demo nilai juga di sini
        Nilai nilai = new Nilai();
        nilai.Nilai("2410631170156", "Fharel", 90, 85, 80, 88);
        nilai.CetakNilai();
    }
}
