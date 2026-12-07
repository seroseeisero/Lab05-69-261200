public abstract class Character {
    private static final int MAX_ACCESSORIES = 3;

    protected String name;
    protected int hp, atk, def;
    protected Accessory[] accessories = new Accessory[MAX_ACCESSORIES];
    protected int count = 0;   // จำนวนของที่ใส่อยู่จริง

    public Character(String name, int hp, int atk, int def) {
        this.name = name;
        this.hp = Math.max(hp, 0);
        this.atk = Math.max(atk, 0);
        this.def = Math.max(def, 0);
    }

    public void equip(Accessory a) {
        if (a == null) return;
        for (int i = 0; i < count; i++) {
            if (accessories[i] == a) return;       // ของซ้ำ
        }
        if (count >= MAX_ACCESSORIES) {
            System.out.println(name + " ใส่ของเต็มแล้ว");
            return;
        }
        accessories[count] = a;
        count++;
        a.onEquip(this);
    }

    public int getAtk() {
        int total = atk;
        for (int i = 0; i < count; i++) total += accessories[i].atkBonus();
        return total;
    }

    public int getDef() {
        int total = def;
        for (int i = 0; i < count; i++) total += accessories[i].defBonus();
        return total;
    }

    public void takeDamage(int dmg) {
        int real = Math.max(dmg - getDef(), 0);   // ดาเมจไม่ติดลบ
        hp = Math.max(hp - real, 0);              // hp ไม่ต่ำกว่า 0
    }

    public boolean isAlive() { return hp > 0; }

    public String getName() { return name; }
    public int getHp() { return hp; }

    public void showInfo() {
        System.out.println("=== " + name + " ===");
        System.out.println("Type: " + getClass().getSimpleName());
        System.out.println("HP  : " + hp);
        System.out.println("ATK : " + getAtk());
        System.out.println("DEF : " + getDef());

        if (count == 0) {
            System.out.println("Accessories: (ไม่มี)");
        } else {
            System.out.print("Accessories: ");
            for (int i = 0; i < count; i++) {
                System.out.print(accessories[i].getName());
                if (i < count - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }

    public void doAttack(Character target) {
        int dmg = attack(target);
        target.takeDamage(dmg);
        System.out.println(name + " ตี " + target.getName() + " ดาเมจ " + dmg);

        if (!target.isAlive()) {
            System.out.println(target.getName() + " ตายแล้ว!");
        }
    }

    public abstract int attack(Character target);
}