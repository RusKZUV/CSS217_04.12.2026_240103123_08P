package task05;

public abstract class EquipmentDecorator implements Combatant {
    protected final Combatant wrappee;

    protected EquipmentDecorator(Combatant c) { this.wrappee = c; }

    @Override public int getAttackPower() { return wrappee.getAttackPower(); }
    @Override public int getDefenseRating() { return wrappee.getDefenseRating(); }
}