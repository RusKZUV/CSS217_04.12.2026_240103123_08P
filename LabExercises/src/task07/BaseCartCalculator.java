package task07;

import java.util.List;

public class BaseCartCalculator implements CartCalculator {
    @Override public double calculateTotal(List<CartItem> items) {
        return items.stream().mapToDouble(CartItem::subtotal).sum();
    }
}