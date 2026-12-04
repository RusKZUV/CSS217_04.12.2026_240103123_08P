package task03;

public class CompressionDecorator implements DataSource {
    private final DataSource wrappee;

    public CompressionDecorator(DataSource w) { this.wrappee = w; }

    private String compress(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int run = 1;
            while (i + run < s.length() && s.charAt(i + run) == c) run++;
            sb.append(c).append(run);
            i += run;
        }
        return sb.toString();
    }

    private String decompress(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            int count = Character.getNumericValue(s.charAt(i + 1));
            for (int k = 0; k < count; k++) sb.append(c);
        }
        return sb.toString();
    }

    @Override public void writeData(String payload) { wrappee.writeData(compress(payload)); }
    @Override public String readData() { return decompress(wrappee.readData()); }
}