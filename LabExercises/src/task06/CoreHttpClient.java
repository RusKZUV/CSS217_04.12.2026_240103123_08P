package task06;

public class CoreHttpClient implements HttpClient {
    private int callCount = 0;

    @Override public HttpResponse execute(HttpRequest request) {
        callCount++;
        if (callCount <= 2) {
            System.out.println("  [Core] Simulated 503 for " + request.url + " (attempt " + callCount + ")");
            return new HttpResponse(503, "Service Unavailable");
        }
        System.out.println("  [Core] 200 OK for " + request.url);
        return new HttpResponse(200, "OK");
    }
}