package task06;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    public String url;
    public Map<String, String> headers = new HashMap<>();

    public HttpRequest(String url) { this.url = url; }

    @Override public String toString() { return "Request(" + url + ", headers=" + headers + ")"; }
}