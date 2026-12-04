package task06;

public class HttpStackDemo {
    public static void main(String[] args) throws Exception {
        HttpClient client = new RequestMetricsDecorator(
                new RetryBackoffDecorator(
                        new BearerAuthDecorator(
                                new CoreHttpClient(), "secret-token"), 3));

        HttpRequest req = new HttpRequest("https://api.example.com/data");
        HttpResponse resp = client.execute(req);
        System.out.println("Final: " + resp);
        System.out.println("Auth header present: " + req.headers.containsKey("Authorization"));
    }
}