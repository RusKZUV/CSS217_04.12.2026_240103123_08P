package task02;

public abstract class TextDecorator implements TextComponent {
    protected final TextComponent wrapped;

    protected TextDecorator(TextComponent wrapped) { this.wrapped = wrapped; }
}