//Player 
class Player{
    String name;
    double health;
    int level;
    //Object member
    Weapon weapon;
    Armor armor;

    Player(String name, double health){
        this.name = name;
        this.health = health;
    }

    void equipWeapon(Weapon weapon){
        this.weapon = weapon;
    }

    void equipArmor(Armor armor){
        this.armor = armor;
    }

    void display(){
        System.out.println("Name : " + this.name);
        System.out.println("Health : " + this.health);
        System.out.println("Level : " + this.level);
        this.weapon.display();
        this.armor.display();
    }
}

//Weapon
class Weapon{
    String name;
    double damage;

    Weapon(String name, double damage){
        this.name = name;
        this.damage = damage;
    }

    void display() {
        System.out.println("Weapon : " + this.name);
        System.out.println("Damage : " + this.damage);
    }
}
//Armor
class Armor{
    String name;
    double defence;

    Armor(String name, double defence){
        this.name = name;
        this.defence = defence;
    }

    void display() {
        System.out.println("Armor : " + this.name);
        System.out.println("Defence : " + this.defence);
    }
}
public class Main {
    public static void main(String[] args) throws Exception {
        
        //Membuat object Player
        Player player1 = new Player("Jack", 100);

        //Membuat object Weapon dan Armor
        Weapon weapon1 = new Weapon("Sword", 10);
        Armor armor1 = new Armor("Helmet", 5);

        //Memasang weapon dan armor
        player1.equipWeapon(weapon1);
        player1.equipArmor(armor1);

        player1.display();
    }
}
