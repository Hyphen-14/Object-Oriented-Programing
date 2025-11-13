package com.tutorial;
//Inheritance : Mewariskan atau memperoleh sifat dari kelas lain (Supaya tidak perlu membuat kelas baru lagi)
//Biasanya digunakan untuk membuat template class yang serupa atau mirip

//Parent Class (Super Class)
class Person {
    private String name;
    private int age;
    
    //1. Dengan menggunakan GETTER & SETTER
    void setName(String name) {
        this.name = name;
    }
    void setAge(int age) {
        if (age <= 0) {
            System.out.println("Umur tidak boleh kurang dari 0");
        } else {
            this.age = age;
        }
    }
    String getName() {
        return this.name;
    }
    int getAge() {
        return this.age;
    }

    //2. Dengan menggunakan constructor
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
        // Agar bisa display attribute dari child class. Akan lanjut ke Polymorphism
    }
}

//Child Class (Sub Class)
class Student extends Person {
    private String NIM;
    private String major;
    
    //1. Cara manual dengan GETTER & SETTER
    void setNIM(String NIM) {
        this.NIM = NIM;
    }
    void setMajor(String major) {
        this.major = major;
    }

    //2. Menggunakan Constructor agar lebih mudah
    public Student(String name, int age, String NIM, String major) {
        // 1. "super()" HARUS jadi baris PERTAMA
        // 2. Kita "teruskan" data nama & umur ke constructor parent
        super(name, age);
        // 'super(nama, umur)' memanggil 'public Person(String nama, int umur)'

        // 3. Setelah parent selesai, baru kita urus atribut kita sendiri
        this.NIM = NIM;
        this.major = major;
    }
}
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("---INHERITANCE---");
        Student stdn1 = new Student("Fatina", 20, "A11.2020.12345", "Teknik Informatika");
        stdn1.display();
    }
}
