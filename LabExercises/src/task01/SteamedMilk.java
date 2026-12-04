package task01;

public class SteamedMilk extends CondimentDecorator {
    public SteamedMilk(Beverage b) { super(b); }

    @Override public String getDescription() { return beverage.getDescription() + ", Steamed Milk"; }
    @Override public double getCost() { return beverage.getCost() + 0.50; }
}