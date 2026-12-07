public class Main {
    public static void main(String[] args) {
        Character hero  = new Human("Hero");
        Character devil = new Demon("Devil");

        // ก่อนใส่ของ
        hero.showInfo();
        devil.showInfo();

        // ใส่ของ
        hero.equip(new Sword());
        hero.equip(new Shield());

        // หลังใส่ของ
        hero.showInfo();

        // ต่อสู้จนมีคนตาย
        System.out.println("--- เริ่มต่อสู้ ---");

            hero.doAttack(devil);

            devil.doAttack(hero);


        // สรุปผล
        System.out.println("--- จบการต่อสู้ ---");
        hero.showInfo();
        devil.showInfo();

    }
}