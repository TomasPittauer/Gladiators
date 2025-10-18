public class Gladiator {

    private final String name;
    private int HP;
    private final int DMG;
    private boolean sick; // optional


    public Gladiator(String name, int HP, int DMG, boolean sick) {
        this.name = name;
        this.HP = HP;
        this.DMG = DMG;
        this.sick = sick;
    }
    public boolean takeDamage(int dmg) {
        this.HP -= dmg;
        System.out.println(this.name + " HP: " + this.HP);
        if (this.HP <= 0) {
            return false; // true = je na živu? false = je mrtvej
        }
        else  {
            return true;
        }
    }

    public void zmenaStavu() {
        if (this.sick == true){
            this.sick = false;
        }
        else {
            this.sick = true;
        }
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return HP;
    }

    public int getDMG() {
        return DMG;
    }

    public boolean isSick() {
        return sick;
    }


    public void info() {
        System.out.print("Name is " + name + " and these are my stats: DMG: " + DMG + "| HP: " + HP);
        if (sick) {
            System.out.print(" -- Is sick \n");
        }
        else {
            System.out.print(" -- Not sick \n");
        }
    }

    public void jmena() {
        System.out.println(name);
    }
}
