package task05;

public class FlamingSwordDecorator extends EquipmentDecorator {
    public FlamingSwordDecorator(Combatant c) { super(c); }

    @Override public int getAttackPower() { return wrappee.getAttackPower() + 20; }
}