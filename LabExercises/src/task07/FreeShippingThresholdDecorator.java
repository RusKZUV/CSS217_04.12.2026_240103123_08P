package task07;

import java.util.List;

public class FreeShippingThresholdDecorator extends CartDecorator {
    private final double threshold;
    private final double shippingFee;

    public FreeShippingThresholdDecorator(CartCalculator w, double threshold, double shippingFee) {
        super(w); this.threshold = threshold; this.shippingFee = shippingFee;
    }

    @Override public double calculateTotal(List<CartItem> items) {
        double subtotal = wrappee.calculateTotal(items);
        System.out.println("  [Shipping] post-discount subtotal = " + subtotal);
        if (subtotal >= threshold) {
            System.out.println("  [Shipping] free shipping applied");
            return subtotal;
        }
        System.out.println("  [Shipping] shipping fee " + shippingFee + " added");
        return subtotal + shippingFee;
    }
}