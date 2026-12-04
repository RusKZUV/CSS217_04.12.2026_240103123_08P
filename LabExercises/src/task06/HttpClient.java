package task06;

public interface HttpClient {
    HttpResponse execute(HttpRequest request) throws Exception;
}