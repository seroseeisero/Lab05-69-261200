public class Demon extends Character {
    public Demon(String name) {
        super(name, 120, 30, 5);
    }

    @Override
    public int attack(Character target) {
        if (target == null || !isAlive() || !target.isAlive()) return 0;
        return (int) (getAtk() * 1.2);
    }
}