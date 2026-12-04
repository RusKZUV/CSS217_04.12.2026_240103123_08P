package task06;

public abstract class HttpClientDecorator implements HttpClient {
    protected final HttpClient wrappee;

    protected HttpClientDecorator(HttpClient w) { this.wrappee = w; }
}
