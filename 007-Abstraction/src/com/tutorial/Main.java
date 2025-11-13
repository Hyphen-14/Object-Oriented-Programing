package com.tutorial;
//Abstract : Membuat class sebagai template
abstract class Person{
    private String name;
    private int age;

    public Person (String name, int age){
        this.name = name;
        this.age = age;
    }

    //Abstract Method : Memaksa semua child class untuk menimpa method ini
    public abstract void display();    
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}

//Interface : Membuat abstract murni (tidak memiliki attribute dan constructor)
//Siapapun yang mengimplementasikan interface tersebut, harus menimpa methodnya login & logout
interface loginable{
    void login(String username);
    void logout();
}


class Mahasiswa extends Person implements loginable{
    private String NIM;
    private String jurusan;

    public Mahasiswa (String name, int age, String NIM, String jurusan) {
        super(name, age);
        this.NIM = NIM;
        this.jurusan = jurusan;
    }
    @Override
    public void display() {
        System.out.println("Status : Mahasiswa");
        System.out.println("NIM : " + this.NIM);
        System.out.println("Jurusan : " + this.jurusan + "\n");
    }

    public String getNIM() {
        return NIM;
    }

    @Override
    public void login (String username) {
        if (username.equals(this.NIM)) {
            System.out.println("Login Berhasil");
        } else {
            System.out.println("Login Gagal");
        }
    }

    @Override
    public void logout() {
        System.out.println("Logout Berhasil");
    }
}

class Dosen extends Person implements loginable{
    private String NIP;
    private String jurusan;
    public Dosen (String name, int age, String NIP, String jurusan) {
        super(name, age);
        this.NIP = NIP;
        this.jurusan = jurusan;
    }
    @Override
    public void display() {
        System.out.println("Status : Dosen");
        System.out.println("NIP : " + this.NIP);
        System.out.println("Jurusan : " + this.jurusan + "\n");
    }
    public String getNIP() {
        return NIP;
    }

    @Override
    public void login (String username) {
        if (username.equals(this.NIP)) {
            System.out.println("Login Berhasil");
        } else {
            System.out.println("Login Gagal");
        }
    }

    @Override
    public void logout() {
        System.out.println("Logout Berhasil");
    }
}



public class Main {
    public static void main(String[] args) throws Exception {

        //Membuat object Mahasiswa
        Mahasiswa mahasiswa1 = new Mahasiswa("John Doe", 20, "123456", "Teknik Informatika");
        mahasiswa1.display();

        //Membuat object Dosen
        Dosen dosen1 = new Dosen("John Doe", 20, "123456", "Teknik Informatika");
        dosen1.display();

        System.out.println("--- UJI COBA LOGIN ---");

        //Uji coba login
        mahasiswa1.login("123456");
        dosen1.login("123456");

    }
}
