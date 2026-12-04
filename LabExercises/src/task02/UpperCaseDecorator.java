package task02;

public class UpperCaseDecorator extends TextDecorator {
    public UpperCaseDecorator(TextComponent w) { super(w); }

    @Override public String render() { return wrapped.render().toUpperCase(); }
}