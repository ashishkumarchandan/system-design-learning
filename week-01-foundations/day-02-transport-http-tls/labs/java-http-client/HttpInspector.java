import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.io.IOException;

public class HttpInspector {
    public static void main(String[] args) throws InterruptedException {
        if (args.length == 0) {
            System.err.println("Usage: java HttpInspector.java URL [URL ...]");
            System.exit(2);
        }
        try (var client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .version(HttpClient.Version.HTTP_2)
                .build()) {
            boolean failed = false;
            for (String url : args) {
                try {
                    inspect(client, URI.create(url));
                } catch (IOException | IllegalArgumentException e) {
                    failed = true;
                    System.err.println(url + ": " + e.getClass().getSimpleName()
                            + ": " + e.getMessage());
                }
            }
            if (failed) System.exit(1);
        }
    }

    static void inspect(HttpClient client, URI uri)
            throws IOException, InterruptedException {
        var request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofSeconds(10))
                .header("Accept", "application/json, text/html")
                .GET()
                .build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("URL: " + response.uri());
        System.out.println("Status: " + response.statusCode());
        System.out.println("HTTP: " + response.version());
        System.out.println("Content-Type: " +
                response.headers().firstValue("Content-Type").orElse("(absent)"));
        response.sslSession().ifPresentOrElse(session -> {
            System.out.println("TLS: " + session.getProtocol());
            System.out.println("Cipher: " + session.getCipherSuite());
        }, () -> System.out.println("TLS: none"));
        String body = response.body();
        System.out.println("Body preview: " + body.substring(0, Math.min(body.length(), 240)));
        System.out.println();
    }
}
