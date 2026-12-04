package task05;

public class SteelArmorDecorator extends EquipmentDecorator {
    public SteelArmorDecorator(Combatant c) { super(c); }

    @Override public int getDefenseRating() { return wrappee.getDefenseRating() + 15; }
}
