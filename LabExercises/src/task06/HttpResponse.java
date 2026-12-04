package task06;

public class HttpResponse {
    public final int status;
    public final String body;

    public HttpResponse(int status, String body) { this.status = status; this.body = body; }

    @Override public String toString() { return "Response(" + status + ", " + body + ")"; }
}
