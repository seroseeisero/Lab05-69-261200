public class Shield extends Accessory {
    public Shield() {
        super("Shield");
    }

    @Override
    public void onEquip(Character c) {
        System.out.println(c.getName() + " ใส่โล่");
    }

    @Override
    public int defBonus() { return 8; }
}