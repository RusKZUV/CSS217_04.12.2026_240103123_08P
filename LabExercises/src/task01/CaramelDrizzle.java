package task01;

public class CaramelDrizzle extends CondimentDecorator {
    public CaramelDrizzle(Beverage b) { super(b); }

    @Override public String getDescription() { return beverage.getDescription() + ", Caramel Drizzle"; }
    @Override public double getCost() { return beverage.getCost() + 0.75; }
}