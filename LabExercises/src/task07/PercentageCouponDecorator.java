package task07;

import java.util.List;

public class PercentageCouponDecorator extends CartDecorator {
    private final double percent;

    public PercentageCouponDecorator(CartCalculator w, double percent) { super(w); this.percent = percent; }

    @Override public double calculateTotal(List<CartItem> items) {
        return wrappee.calculateTotal(items) * (1 - percent / 100.0);
    }
}