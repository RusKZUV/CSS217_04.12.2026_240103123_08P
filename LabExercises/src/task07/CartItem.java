package task07;

public class CartItem {
    public final String name;
    public final double price;
    public final int qty;

    public CartItem(String n, double p, int q) { name = n; price = p; qty = q; }

    public double subtotal() { return price * qty; }
}