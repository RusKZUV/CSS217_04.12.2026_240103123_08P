package task01;

public class WhippedCream extends CondimentDecorator {
    public WhippedCream(Beverage b) { super(b); }

    @Override public String getDescription() { return beverage.getDescription() + ", Whipped Cream"; }
    @Override public double getCost() { return beverage.getCost() + 0.60; }
}