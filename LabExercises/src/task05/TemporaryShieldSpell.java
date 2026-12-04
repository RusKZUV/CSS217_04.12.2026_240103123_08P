package task05;

public class TemporaryShieldSpell extends EquipmentDecorator {
    public TemporaryShieldSpell(Combatant c) { super(c); }

    @Override public int getDefenseRating() { return wrappee.getDefenseRating() + 30; }
}