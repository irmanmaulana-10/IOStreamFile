package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LatihanMandiriBacaTulis1 {
    public static void main(String[] args) {
        try {
            // Menulis 5 nama hari ke file
            BufferedWriter bw = new BufferedWriter(new FileWriter("hari.txt"));
            bw.write("Senin");
            bw.newLine();
            bw.write("Selasa");
            bw.newLine();
            bw.write("Rabu");
            bw.newLine();
            bw.write("Kamis");
            bw.newLine();
            bw.write("Jumat");
            bw.close();

            // Membaca isi file
            BufferedReader br = new BufferedReader(new FileReader("hari.txt"));
            String baris;

            System.out.println("Isi file hari.txt:");
            while ((baris = br.readLine()) != null) {
                System.out.println(baris);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}