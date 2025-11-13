package com.tutorial;
//Enkapsulasi : Membungkus data agar tidak bisa diakses secara langsung dari luar
class Mahasiswa {
    //Private : hanya bisa diakses oleh class itu sendiri
    private String nama;
    private int umur;
    private String NIM;
    private String jurusan;

    //Karena private, maka harus ada method untuk mengaksesnya (GETTER & SETTER)
    //SETTER
    void setProfile (String nama, int umur, String NIM, String jurusan) {
        this.nama = nama;
        this.umur = umur;
        if (umur <= 0) {
            System.out.println("Umur tidak boleh kurang dari 0");
            return;
        }
        this.NIM = NIM;
        this.jurusan = jurusan;
    }
    
    //GETTER
    String getProfile () {
        return "Nama : " + this.nama + "\nUmur : " + this.umur + "\nNIM : " + this.NIM + "\nJurusan : " + this.jurusan;
    }
    
    
}
public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        //-20 tidak bisa melewati kondisi if
        mhs1.setProfile ("Muhammad", -20, "12345", "Teknik Informatika");
        mhs1.getProfile ();
    }
}
