public class Human extends Character {
    public Human(String name) {
        super(name, 100, 120, 10);
    }

    @Override
    public int attack(Character target) {
        if (target == null || !isAlive() || !target.isAlive()) return 0;
        return getAtk();
    }
}