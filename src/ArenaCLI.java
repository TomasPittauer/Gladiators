import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArenaCLI {


    static void main() {

        Arena.setGladiators((Arena.makeGladiatorTest("Adam,5,5")));
        Arena.setGladiators((Arena.makeGladiatorTest("Petr,10,1")));
        Arena.setGladiators((Arena.makeGladiatorTest("Boris,910,91")));


while (true) {


        System.out.println("\n Pro vytvoření postavy zmáčkni 1 \n" +
                " Pro zobrazení bojovníků zmáčkni 2 \n " +
                "Pro odstranění gladiátora zmáčkni 3 \n " +
                "Pro Uzdravení/Ocemocnění gladiátora zmáčkni 4 \n " +
                "pro souboj zmáčkni 5 \n");

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        switch (input) {
            case "1":
                Arena.setGladiators((Arena.makeGladiator(Arena.getInfo())));
                break;

            case "2":
                Arena.writeGladiators();

                break;

            case "3":
                Arena.removeGladiator();
                break;

            case "4":
                Arena.illnessGladiator();
                break;

            case "5":
                System.out.println("vyber index dvou gladiátorů, kteří chceš aby bojovali \n");
                Arena.writeGladiators();
                Arena.fight(Arena.getGladiator(Arena.getIndex()), Arena.getGladiator(Arena.getIndex()));



        }

    }

}}
