package com.tutorial;
import java.util.Scanner;

// abstract class Character
abstract class Character {
    private String name;    // <-- JADIKAN PRIVATE
    private double health;  // <-- JADIKAN PRIVATE

    public Character(String name, double health) {
        this.name = name;
        this.health = health;
    }

    // BUAT GETTER (Pintu untuk melihat data)
    public String getName() {
        return this.name;
    }

    public double getHealth() {
        return this.health;
    }

    // UBAH INI: tidak perlu parameter
    abstract void display();
}

interface specialSkill {
    void useSpecialSkill(Character target);
}

class Warrior extends Character implements specialSkill {
    private int attackPower;
    public Warrior(String name, double health, int attackPower) {
        super(name, health);
        this.attackPower = attackPower;
    }
    
    @Override
    public void attack(Character target) {
        target.health -= this.attackPower;
    }
    @Override
    public void useSpecialSkill(Character target) {
        target.health -= this.attackPower * 2;
    }
    @Override
    public void display() {
        System.out.println("The mighty Warrior " + getName() + "!\n");
        System.out.println("Attack Power : " + this.attackPower + "\n");
        System.out.println("Health : " + getHealth());
        System.out.println("Special Skill : Double Attack");
    }
}

class Mage extends Character implements specialSkill {
    private int magicPower;
    public Mage(String name, double health, int magicPower) {
        super(name, health);
        this.magicPower = magicPower;
    }
    @Override
    public void attack(Character target) {
        target.health -= this.magicPower;
    }
    @Override
    public void useSpecialSkill(Character target){
        target.health -= this.magicPower * 2;
    }

    @Override
    public void display() {
        System.out.println("The wise Mage " + getName() + "!\n");
        System.out.println("Magic Power : " + this.magicPower + "\n");
        System.out.println("Health : " + getHealth());
        System.out.println("Special Skill : Fireball");
    }
}


public class Main {
    public static void main(String[] args) throws Exception {
        Scanner inputUser = new Scanner(System.in);
        System.out.println("---- Battle Frenzy ----\n");
        Character playerList[] = new Character[2];
        
        int choice;
        int i = 0;
        do {
            System.out.print("Enter your name : ");
            String name = inputUser.nextLine();
            System.out.println("Choose your character : \n1. Warrior\n2. Mage");
            System.out.print("Your choice : ");
            choice = inputUser.nextInt();
            inputUser.nextLine();
            if (choice == 1) {
                Warrior newPlayer = new Warrior (name, 100, 10);
                newPlayer.display();
                playerList[i] = newPlayer;
                i++;
            } else if (choice == 2) {
                Mage newPlayer = new Mage (name, 70, 15);
                newPlayer.display();
                playerList[i] = newPlayer;
                i++;
            }
        } while (choice < 1 || choice > 2 || i < 2);
    };
}
