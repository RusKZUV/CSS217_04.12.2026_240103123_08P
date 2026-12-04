package task06;

public class BearerAuthDecorator extends HttpClientDecorator {
    private final String token;

    public BearerAuthDecorator(HttpClient w, String token) { super(w); this.token = token; }

    @Override public HttpResponse execute(HttpRequest request) throws Exception {
        request.headers.put("Authorization", "Bearer " + token);
        return wrappee.execute(request);
    }
}
