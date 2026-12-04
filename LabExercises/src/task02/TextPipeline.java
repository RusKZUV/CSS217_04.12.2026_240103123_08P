package task02;

public class TextPipeline {
    public static void main(String[] args) {
        TextComponent base = new PlainText("hello world");
        System.out.println(base.render());

        System.out.println(new BoldDecorator(new ItalicDecorator(base)).render());
        System.out.println(new UpperCaseDecorator(new BoldDecorator(base)).render());
        System.out.println(new BoldDecorator(new UpperCaseDecorator(base)).render());
        System.out.println(new ItalicDecorator(new UpperCaseDecorator(new BoldDecorator(base))).render());
    }
}