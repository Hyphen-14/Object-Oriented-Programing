package com.tutorial;

class Mahasiswa {
    //Data member
    String nama;
    String NIM;
    int umur;

    Mahasiswa (String nama, String NIM, int umur) {
        this.nama = nama; //this. mengacu pada data member
        this.NIM = NIM; //this.NIM sama saja seperti mhs1.NIM
        this.umur = umur;
        Main.test(); //Memanggil method static test dari class main
    }

    // Jika method ingin ditempel dengan object, maka jangan static

    //Method tanpa return dan tanpa parameter
    void show () {
        System.out.println("Ini adalah method show");
        System.out.println("Nama : " + this.nama);
        System.out.println("NIM : " + this.NIM);
        System.out.println("Umur : " + this.umur);
    }

    //Method tanpa return dengan parameter
    void setNama (String nama) {
        this.nama = nama;
    }
    

    //Method dengan return tanpa parameter
    String getNama () {
        return this.nama;
    }
    String getNIM () {
        return this.NIM;
    }
    int getUmur () {
        return this.umur;
    }

    //Method dengan return dengan parameter
    String sayHi (String message) {
        return message + " " + this.nama;
    }
}
public class Main {
    public static void main(String[] args) {
        //Membuat object dari class Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Eko", "123456", 20);
        Mahasiswa mhs2 = new Mahasiswa("Budi", "654321", 21);

        //Method tanpa return dan tanpa parameter
        System.out.println("Method tanpa return dan tanpa parameter");
        mhs1.show(); //Memanggil method show dari object mhs1
        mhs2.show(); //Memanggil method show dari object mhs2

        //Method tanpa return dengan parameter
        System.out.println("\nMethod tanpa return dengan parameter");
        mhs1.setNama("Jamal"); //Memanggil method setNama dari object mhs1
        mhs1.show(); //Memanggil method show dari object mhs1 untuk melihat perubahan nama

        //Method dengan return tanpa parameter
        System.out.println("\nMethod dengan return tanpa parameter");
        System.out.println("Nama mhs1 setelah diubah : " + mhs1.getNama()); //Memanggil method getNama dari object mhs1
        System.out.println("NIM mhs1 : " + mhs1.getNIM()); //Memanggil method getNIM dari object mhs1
        System.out.println("Umur mhs1 : " + mhs1.getUmur()); //Memanggil method getUmur dari object mhs1

        //Method dengan return dengan parameter
        System.out.println("\nMethod dengan return dan parameter");
        System.out.println(mhs1.sayHi("Assalamualaikum, Perkenalkan nama saya")); //Memanggil method sayHi dari object mhs1
        test(); 
    }

    //Method Static (Saat di panggil bisa ditempelkan pada classnya)
    public static void test () {
        System.out.println("Ini adalah Test method");
    }
}