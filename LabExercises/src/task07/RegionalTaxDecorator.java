package task07;

import java.util.List;

public class RegionalTaxDecorator extends CartDecorator {
    private final double taxRate;

    public RegionalTaxDecorator(CartCalculator w, double taxRate) { super(w); this.taxRate = taxRate; }

    @Override public double calculateTotal(List<CartItem> items) {
        return wrappee.calculateTotal(items) * (1 + taxRate);
    }
}
