public class GladiatorBuilder {

    private final String name;
    private final int HP;
    private final int DMG;


    private boolean sick = false; // if true gladiator takes double damage

    public GladiatorBuilder(String name, int HP, int DMG) {
        this.name = name;
        this.HP = HP;
        this.DMG = DMG;
    }

    public GladiatorBuilder sick(boolean val){this.sick = val; return this;}

    public Gladiator build(){
        return new Gladiator(name, HP, DMG, sick);
    }

}
