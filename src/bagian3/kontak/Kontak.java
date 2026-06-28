package bagian3.kontak;

public class Kontak {
    private String nama;
    private String nomor;
    private String email; // LATIHAN 2: tambah atribut email

    // Constructor diupdate dengan parameter email
    public Kontak(String nama, String nomor, String email) {
        this.nama = nama;
        this.nomor = nomor;
        this.email = email;
    }

    public String getNama() {
        return nama;
    }

    public String getNomor() {
        return nomor;
    }

    // LATIHAN 2: tambah getter email
    public String getEmail() {
        return email;
    }

    // Update keBaris() jadi 3 bagian: nama;nomor;email
    public String keBaris() {
        return nama + ";" + nomor + ";" + email;
    }

    // Update info() supaya tampilkan email juga
    public String info() {
        return nama + " - " + nomor + " - " + email;
    }
}