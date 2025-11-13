package com.tutorial;

// Class : Template/Blueprint
// Object : Instance of a class/Entity Aslinya (Dibuat dari class)

// Membuat Class sebagai template
class Mahasiswa {
    String nama;
    String NIM;
    int umur;
    String jurusan;
}
public class Main {
    public static void main(String[] args) {
        // Instance Object dari class Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.nama = "Yasin";
        mhs1.NIM = "2802495051";
        mhs1.umur = 19;
        mhs1.jurusan = "Computer Science";

        // Menampilkan hasil
        System.out.println("Nama : " + mhs1.nama);
        System.out.println("NIM : " + mhs1.NIM);
        System.out.println("Umur : " + mhs1.umur);
        System.out.println("Jurusan : " + mhs1.jurusan);
    }
}
