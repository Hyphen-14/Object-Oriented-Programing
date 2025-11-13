package com.tutorial;

// Class tanpa constructor
class Polos {
    String dataString;
    int dataInt;
}

// Class dengan constructor
class Mahasiswa {
    String nama;
    String NIM;
    int umur;

    // Constructor dipanggil saat object pertama kali dibuat

    // Mahasiswa() {
    //     System.out.println("Object Mahasiswa dibuat");
    // }

    // Constructor dengan parameter
    Mahasiswa(String inputNama, String inputNIM, int inputUmur) {
        nama = inputNama;
        NIM = inputNIM;
        umur = inputUmur;

        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + NIM);
        System.out.println("Umur : " + umur + "\n");
    }
}
public class Main {
    public static void main(String[] args) {
        // Tanpa constructor
        Polos objPolos = new Polos();
        System.out.println("dataString : " + objPolos.dataString);
        System.out.println("dataInt : " + objPolos.dataInt);

        // Dengan constructor dan parameter
        Mahasiswa objMahasiswa = new Mahasiswa("Budi", "123456", 20);
        Mahasiswa objMahasiswa2 = new Mahasiswa("Ani", "654321", 22);
        Mahasiswa objMahasiswa3 = new Mahasiswa("Tono", "112233", 19);
    }
}
