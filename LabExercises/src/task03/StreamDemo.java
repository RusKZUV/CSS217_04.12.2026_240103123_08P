package task03;

public class StreamDemo {
    public static void main(String[] args) {
        String original = "AAABBBCCCCDDEEEEE";

        DataSource stream = new CompressionDecorator(new EncryptionDecorator(new FileDataSource()));
        stream.writeData(original);
        String result = stream.readData();

        System.out.println("Original : " + original);
        System.out.println("Read back: " + result);
        System.out.println("Integrity: " + original.equals(result));

        DataSource reverse = new EncryptionDecorator(new CompressionDecorator(new FileDataSource()));
        reverse.writeData(original);
        System.out.println("Integrity (reverse stack): " + original.equals(reverse.readData()));
    }
}