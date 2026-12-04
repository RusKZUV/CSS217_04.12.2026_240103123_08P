package task02;

public class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(TextComponent w) { super(w); }

    @Override public String render() { return "<i>" + wrapped.render() + "</i>"; }
}