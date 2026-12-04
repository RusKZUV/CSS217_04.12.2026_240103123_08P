package task07;

import java.util.List;

public class FlatVoucherDecorator extends CartDecorator {
    private final double amount;

    public FlatVoucherDecorator(CartCalculator w, double amount) { super(w); this.amount = amount; }

    @Override public double calculateTotal(List<CartItem> items) {
        return Math.max(0, wrappee.calculateTotal(items) - amount);
    }
}