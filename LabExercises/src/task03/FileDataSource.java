package task03;

public class FileDataSource implements DataSource {
    private String data = "";

    @Override public void writeData(String payload) { this.data = payload; }
    @Override public String readData() { return data; }
}