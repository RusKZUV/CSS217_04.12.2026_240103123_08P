package task05;

public class RpqDemo {
    public static void main(String[] args) {
        Combatant warrior = new BaseWarrior();
        System.out.println("Base: ATK=" + warrior.getAttackPower() + " DEF=" + warrior.getDefenseRating());

        Combatant geared = new FlamingSwordDecorator(new SteelArmorDecorator(warrior));
        System.out.println("Geared: ATK=" + geared.getAttackPower() + " DEF=" + geared.getDefenseRating());

        Combatant buffed = new TemporaryShieldSpell(geared);
        System.out.println("Buffed: ATK=" + buffed.getAttackPower() + " DEF=" + buffed.getDefenseRating());

        System.out.println("After buff expires: ATK=" + geared.getAttackPower() + " DEF=" + geared.getDefenseRating());
    }
}