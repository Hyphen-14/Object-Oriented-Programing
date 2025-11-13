package com.tutorial;

//Polymorphism : Menggunakan class yang sama, namun memiliki fungsi yang berbeda (Banyak bentuk)
class Person {
    private String name;
    private int age;

    public Person (String name, int age){
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("---- Person Info ----");
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
    }
}

class Mahasiswa extends Person {
    private String NIM;
    private String jurusan;

    public Mahasiswa (String name, int age, String NIM, String jurusan) {
        super(name, age);
        this.NIM = NIM;
        this.jurusan = jurusan;
    }

    //Override : Menggunakan method yang sama dengan parent, Namun memiliki fungsi tambahan sesuai kebutuhan setiap class
    @Override
    public void display() {
        super.display();
        System.out.println("Status : Mahasiswa");
        System.out.println("NIM : " + this.NIM);
        System.out.println("Jurusan : " + this.jurusan);
    }
}

class Dosen extends Person {
    private String NIP;
    private String jurusan;

    public Dosen (String name, int age, String NIP, String jurusan) {
        super(name, age);
        this.NIP = NIP;
        this.jurusan = jurusan;
    }

    @Override
    public void display() {
        super.display(); //Memanggil method parent
        System.out.println("Status : Dosen");
        System.out.println("NIP : " + this.NIP);
        System.out.println("Jurusan : " + this.jurusan);
    }
}
public class Main {
    public static void main(String[] args) throws Exception {
        Mahasiswa mhs1 = new Mahasiswa("John Doe", 20, "569845", "Bisnis");
        Mahasiswa mhs2 = new Mahasiswa("Mary Doe", 21, "654781", "Teknik Informatika");
        Mahasiswa mhs3 = new Mahasiswa("Mark Doe", 22, "645982", "Akuntansi");
        Dosen dsn1 = new Dosen("Jane Doe", 30, "452689", "Teknik Informatika");
        Dosen dsn2 = new Dosen("Jack Doe", 31, "649853", "Akuntansi");
        Dosen dsn3 = new Dosen("Jill Doe", 32, "123646", "Bisnis");

        //Satu array  bisa menampung banyak object yang berbeda, jika parentnya sama
        Person[] daftarPengguna = new Person[] {mhs1, mhs2, mhs3, dsn1, dsn2, dsn3};
        for (Person p : daftarPengguna) {
            p.display();
            System.out.println();
        }
    }
}
