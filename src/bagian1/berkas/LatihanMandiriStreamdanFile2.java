package bagian1.berkas;

import java.io.File;

public class LatihanMandiriStreamdanFile2 {
    public static void main(String[] args) {
        File folder = new File("arsip");

        if (folder.mkdir()) {
            System.out.println("Folder berhasil dibuat.");
        } else {
            System.out.println("Folder gagal dibuat atau sudah ada.");
        }
    }
}