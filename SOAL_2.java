package Minggu_1;

// Mahasiswa    
class Mahasiswa {
    String nama;
    int nilai;
    
    public Mahasiswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }
    
    void info() {
        System.out.println(nama + " - Nilai: " + nilai);
    }
}

// Eksekusi Main
public class SOAL_2 {
    
    // Method parameter objek
    static void naikNilai(Mahasiswa mhs, int tambahan) {
        mhs.nilai += tambahan;
        System.out.println("Nilai " + mhs.nama + " naik menjadi: " + mhs.nilai);
    }
    
    // Method parameter array of objek
    static void tampilkanSemua(Mahasiswa[] daftarMhs) {
        System.out.println("\nDaftar Mahasiswa:");
        for (Mahasiswa mhs : daftarMhs) {
            mhs.info();
        }
    }
    
public static void main(String[] args) {
        // Membuat array of objek
        Mahasiswa[] mahasiswa = {
            new Mahasiswa("Budi", 75),
            new Mahasiswa("Siti", 85),
            new Mahasiswa("Ahmad", 90)
        };
        
        // Menampilkan semua mahasiswa
        tampilkanSemua(mahasiswa);
        
        // Passing objek sebagai parameter
        naikNilai(mahasiswa[0], 10); // Nilai Budi
        naikNilai(mahasiswa[1], 5);  // Nilai Siti
        
        // Menampilkan lagi setelah perubahan
        tampilkanSemua(mahasiswa);
    }

}
