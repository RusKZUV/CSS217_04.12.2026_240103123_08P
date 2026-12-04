package task06;

public class RequestMetricsDecorator extends HttpClientDecorator {
    public RequestMetricsDecorator(HttpClient w) { super(w); }

    @Override public HttpResponse execute(HttpRequest request) throws Exception {
        long start = System.nanoTime();
        try {
            return wrappee.execute(request);
        } finally {
            long elapsed = (System.nanoTime() - start) / 1_000_000;
            System.out.println("  [Metrics] " + request.url + " took " + elapsed + " ms");
        }
    }
}