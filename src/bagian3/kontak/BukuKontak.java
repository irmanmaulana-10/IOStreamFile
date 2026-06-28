package bagian3.kontak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BukuKontak {

    // ArrayList yang menampung objek bertipe Kontak
    private ArrayList<Kontak> daftar = new ArrayList<>();
    private String namaBerkas;

    public BukuKontak(String namaBerkas) {
        this.namaBerkas = namaBerkas;
    }

    // Menambah satu kontak ke koleksi
    public void tambahKontak(Kontak kontak) {
        daftar.add(kontak);
    }

    // Menampilkan seluruh koleksi beserta nomor urut
    public void tampilkanSemua() {
        System.out.println("== Daftar Kontak ==");
        for (int i = 0; i < daftar.size(); i++) {
            Kontak k = daftar.get(i);
            System.out.println((i + 1) + ". " + k.info());
        }
    }

    // Menyimpan seluruh kontak ke berkas, satu kontak per baris
    public void simpanKeBerkas() {
        try (PrintWriter penulis = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Kontak k : daftar) {
                penulis.println(k.keBaris());
            }
            System.out.println("Kontak disimpan ke " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    // Membaca kembali kontak dari berkas ke dalam ArrayList
    // LATIHAN 2: muatDariBerkas diperbarui - memecah baris menjadi 3 bagian (nama;nomor;email)
    public void muatDariBerkas() {
        daftar.clear();
        try (BufferedReader pembaca = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                String[] bagian = baris.split(";");
                if (bagian.length == 3) { // 3 bagian: nama, nomor, email
                    daftar.add(new Kontak(bagian[0], bagian[1], bagian[2]));
                }
            }
            System.out.println("Kontak dimuat dari " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal memuat: " + e.getMessage());
        }
    }

    public int jumlahKontak() {
        return daftar.size();
    }

    // LATIHAN 1: cariKontak(String nama)
    // Menampilkan keterangan kontak bila ditemukan,
    // atau pesan tidak ditemukan bila tidak ada
    public void cariKontak(String nama) {
        for (Kontak k : daftar) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                System.out.println("Kontak ditemukan: " + k.info());
                return; // langsung berhenti setelah ketemu
            }
        }
        // Kalau semua sudah dicek tapi tidak ada yang cocok
        System.out.println("Kontak dengan nama '" + nama + "' tidak ditemukan.");
    }
    // LATIHAN 3: hapusKontak(String nama)
    // Menghapus kontak berdasarkan nama, kemudian memanggil
    // simpanKeBerkas() agar perubahan ikut tersimpan.
    public void hapusKontak(String nama) {
        for (Kontak k : daftar) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                daftar.remove(k);
                System.out.println("Kontak '" + nama + "' berhasil dihapus.");
                simpanKeBerkas(); // otomatis simpan setelah hapus
                return;
            }
        }
        System.out.println("Kontak '" + nama + "' tidak ditemukan.");
    }
}