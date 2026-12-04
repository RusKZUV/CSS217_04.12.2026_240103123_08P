package task02;

public class BoldDecorator extends TextDecorator {
    public BoldDecorator(TextComponent w) { super(w); }

    @Override public String render() { return "<b>" + wrapped.render() + "</b>"; }
}