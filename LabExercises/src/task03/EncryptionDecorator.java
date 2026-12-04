package task03;

public class EncryptionDecorator implements DataSource {
    private static final char KEY = 'K';
    private final DataSource wrappee;

    public EncryptionDecorator(DataSource w) { this.wrappee = w; }

    private String transform(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) sb.append((char) (c ^ KEY));
        return sb.toString();
    }

    @Override public void writeData(String payload) { wrappee.writeData(transform(payload)); }
    @Override public String readData() { return transform(wrappee.readData()); }
}