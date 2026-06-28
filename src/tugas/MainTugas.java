
package tugas;

public class MainTugas {

    public static void main(String[] args) {

        // Array kategori
        String[] kategori = {
            "Elektronik",
            "Makanan",
            "Minuman"
        };

        System.out.println("=== Daftar Kategori ===");

        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        Gudang gudang = new Gudang("barang.txt");

        // Menambah minimal 5 barang
        gudang.tambahBarang(new Barang("Laptop", 8000000, 2));
        gudang.tambahBarang(new Barang("Mouse", 150000, 10));
        gudang.tambahBarang(new Barang("Keyboard", 300000, 5));
        gudang.tambahBarang(new Barang("Printer", 2500000, 3));
        gudang.tambahBarang(new Barang("Flashdisk", 100000, 20));

        System.out.println("=== Data Sebelum Disimpan ===");
        gudang.tampilkanSemua();

        System.out.println();

        // Simpan ke file
        gudang.simpanKeBerkas();

        System.out.println();

        // Membuat objek gudang baru
        Gudang gudangBaru = new Gudang("barang.txt");

        gudangBaru.muatDariBerkas();

        System.out.println();

        System.out.println("=== Data Setelah Dimuat ===");
        gudangBaru.tampilkanSemua();

        System.out.println();

        System.out.println("Total Nilai Persediaan = Rp" + gudangBaru.totalNilai());
    }
}