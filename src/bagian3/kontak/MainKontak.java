package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {

        // Setup awal: buat buku dan isi kontak
        BukuKontak buku = new BukuKontak("kontak.txt");
        buku.tambahKontak(new Kontak("Andi",  "08111111", "andi@email.com"));
        buku.tambahKontak(new Kontak("Budi",  "08222222", "budi@email.com"));
        buku.tambahKontak(new Kontak("Citra", "08333333", "citra@email.com"));

        buku.tampilkanSemua();
        buku.simpanKeBerkas();

        System.out.println();

        // Muat dari berkas ke objek baru
        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
        System.out.println("Jumlah kontak: " + bukuLain.jumlahKontak());

        //LATIHAN 1: cariKontak
        System.out.println("\n--- Uji cariKontak ---");
        bukuLain.cariKontak("Budi");   // harus ditemukan
        bukuLain.cariKontak("Dina");   // tidak ditemukan

        //LATIHAN 3: hapusKontak
        System.out.println("\n--- Uji hapusKontak ---");
        bukuLain.hapusKontak("Andi");  // hapus, lalu otomatis simpan
        bukuLain.tampilkanSemua();     // Andi sudah tidak ada
    }
}