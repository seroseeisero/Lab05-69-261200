public class Sword extends Accessory {
    public Sword() {
        super("Sword");
    }

    @Override
    public void onEquip(Character c) {
        System.out.println(c.getName() + " ใส่ดาบ");
    }

    @Override
    public int atkBonus() { return 10; }
}