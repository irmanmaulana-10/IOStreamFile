package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LatihanMandiriBacaTulis3 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("hari.txt"));

            String baris;
            int jumlahBaris = 0;

            while ((baris = br.readLine()) != null) {
                jumlahBaris++;
            }

            br.close();

            System.out.println("Jumlah baris dalam hari.txt = " + jumlahBaris);

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}