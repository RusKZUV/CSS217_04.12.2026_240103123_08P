package task07;

public abstract class CartDecorator implements CartCalculator {
    protected final CartCalculator wrappee;

    protected CartDecorator(CartCalculator w) { this.wrappee = w; }
}