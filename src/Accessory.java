public abstract class Accessory {
    protected String name;

    public Accessory(String name) {
        this.name = name;
    }

    public abstract void onEquip(Character c);

    public int atkBonus() { return 0; }
    public int defBonus() { return 0; }

    public String getName() { return name; }
}