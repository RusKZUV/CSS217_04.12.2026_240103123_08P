package task01;

public class CoffeeShop {
    public static void main(String[] args) {
        Beverage order1 = new HouseBlend();
        order1 = new SteamedMilk(order1);
        order1 = new CaramelDrizzle(order1);
        System.out.println(order1.getDescription() + " = $" + order1.getCost());

        Beverage order2 = new DarkRoast();
        order2 = new WhippedCream(new SteamedMilk(new CaramelDrizzle(order2)));
        System.out.println(order2.getDescription() + " = $" + order2.getCost());

        System.out.println("Expected order1: 2.50 + 0.50 + 0.75 = 3.75");
        System.out.println("Expected order2: 3.00 + 0.75 + 0.50 + 0.60 = 4.85");
    }
}