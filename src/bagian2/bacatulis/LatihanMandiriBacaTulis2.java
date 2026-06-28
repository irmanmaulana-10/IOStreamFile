package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LatihanMandiriBacaTulis2 {
    public static void main(String[] args) {
        try {
            // Menambahkan data ke file
            BufferedWriter bw = new BufferedWriter(new FileWriter("hari.txt", true));
            bw.newLine();
            bw.write("Sabtu");
            bw.newLine();
            bw.write("Minggu");
            bw.close();

            // Membaca seluruh isi file
            BufferedReader br = new BufferedReader(new FileReader("hari.txt"));
            String baris;

            System.out.println("Isi file setelah ditambahkan:");
            while ((baris = br.readLine()) != null) {
                System.out.println(baris);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}