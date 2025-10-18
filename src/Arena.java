import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

public class Arena {

    private static final List<Gladiator> list = new ArrayList<Gladiator>();

    public static int getIndex() {
        Scanner scanner = new Scanner(System.in);
        int index;
        while (true) {
            System.out.println("Vyber index gladiátora");
            try {
                index = Integer.parseInt(scanner.nextLine());
                if (index >= 0 && index < list.size()) {
                    return index;
                } else {
                    System.out.println("Index mimo rozsah!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Zadej platné číslo.");
            }
        }
    }

    public static String getInfo(){
        System.out.println("Napiš jméno, HP a DMG tímto způsobem (Petr,15,5)");
        Scanner stats = new Scanner(System.in);
        String info = stats.nextLine();
        return info;
    }

    public static void fight(Gladiator gladiator, Gladiator gladiator2) {

        if (gladiator == gladiator2) {
            System.out.println("Gladiátor nemůže zápasit sám se sebou!");
            return;
        }

        boolean fight = true;
        boolean g1 = false;
        boolean g2 = false;

        String g1_text = "";
        String g2_text = "";

        while (fight) {
            if(gladiator.takeDamage(gladiator2.getDMG()) == false){
                g2 = true;
                fight = false;
            }
            if(gladiator2.takeDamage(gladiator.getDMG()) == false){
                g1 = true;
                fight = false;
            }
        }
        if(g1 && g2){
            g1_text = "remízoval";
            g2_text = "remízoval";
        }
        if(g1 && !g2){
            System.out.println(gladiator.getName() + " vyhrál");
            g1_text = "vyhrál";
            g2_text = "prohrál";
        }
        if(!g1 && g2){
            System.out.println(gladiator2.getName() + " vyhrál");
            g1_text = "prohrál";
            g2_text = "vyhrál";
        }
        Arena.write(gladiator.getName() +" "+ g1_text + " s " + gladiator.getHP() + " životy | " +
                gladiator2.getName() +" "+ g2_text + " s " + gladiator2.getHP() + " životy \n" );
    }

    public static void write(String information) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/fights",true))) {
            writer.write(information);
        } catch (IOException e) {
            System.err.println("Chyba pri zapisu do souboru: " + e.getMessage());
        }
    }

    public static Gladiator makeGladiator(String info) {

        String[] parts = info.split(",");

        String jmeno = parts[0];
        int hp = Integer.parseInt(parts[1]);
        int dmg = Integer.parseInt(parts[2]);

        GladiatorBuilder gladiator = new GladiatorBuilder(jmeno, hp, dmg);

        System.out.println("je nemocnej? ano/ne");
        Scanner nemoc = new Scanner(System.in);
        String stav = nemoc.nextLine();

        if(stav.toLowerCase().equals("ano")) {
         gladiator.sick(true);
        }
        return gladiator.build();

    }

    public static void removeGladiator() {
        System.out.println("Vyber index gladiátora, kterého se chceš zbavit");
        Arena.writeGladiators();
        list.remove(Arena.getIndex());
    }

    public static void illnessGladiator() {
        System.out.println("Vyber index gladiátora, kterého chceš uzdravit, nebo onemocnit");
        Arena.writeGladiators();
        list.get(Arena.getIndex()).zmenaStavu();
    }

    public static Gladiator makeGladiatorTest(String info) {

        String[] parts = info.split(",");

        String jmeno = parts[0];
        int hp = Integer.parseInt(parts[1]);
        int dmg = Integer.parseInt(parts[2]);

        GladiatorBuilder gladiator = new GladiatorBuilder(jmeno, hp, dmg);
        return gladiator.build();

    }


    public static List<Gladiator> getGladiators() {
        return Collections.unmodifiableList(list);
    }
    public static void writeGladiators() {
        int i = 0;
        for (Gladiator g : list) {
            System.out.print("Index: " + i + " - ");
            g.info();
            i++;
        }

    }

    public static Gladiator getGladiator(int index) {
        return list.get(index);
    }

    public static void setGladiators(Gladiator gladiators) {
        list.add(gladiators);
    }
}
