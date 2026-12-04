package task07;

import java.util.List;

public class CartDemo {
    public static void main(String[] args) {
        List<CartItem> cart = List.of(
                new CartItem("Laptop", 1200, 1),
                new CartItem("Mouse", 25, 2)
        );

        CartCalculator calc =
                new FreeShippingThresholdDecorator(
                        new RegionalTaxDecorator(
                                new FlatVoucherDecorator(
                                        new PercentageCouponDecorator(
                                                new BaseCartCalculator(), 10), 50),
                                8),
                        500, 20);

        System.out.printf("Final total: %.2f%n", calc.calculateTotal(cart));
    }
}