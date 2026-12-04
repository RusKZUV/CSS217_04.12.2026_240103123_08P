package task06;

public class RetryBackoffDecorator extends HttpClientDecorator {
    private final int maxRetries;

    public RetryBackoffDecorator(HttpClient w, int maxRetries) { super(w); this.maxRetries = maxRetries; }

    @Override public HttpResponse execute(HttpRequest request) throws Exception {
        int attempt = 0;
        while (true) {
            try {
                HttpResponse resp = wrappee.execute(request);
                if (resp.status < 500) return resp;
                if (attempt >= maxRetries) return resp;
            } catch (Exception e) {
                if (attempt >= maxRetries) throw e;
            }
            attempt++;
            long delay = (long) Math.pow(2, attempt) * 100;
            System.out.println("  [Retry] backoff " + delay + "ms (retry #" + attempt + ")");
            Thread.sleep(delay);
        }
    }
}