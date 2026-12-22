import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;

public class LocalFixture {
    public static void main(String[] args) throws Exception {
        int port = args.length == 0 ? 8090 : Integer.parseInt(args[0]);
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/tickets/", exchange -> {
            try (exchange) {
                boolean found = exchange.getRequestURI().getPath().equals("/tickets/101");
                byte[] bytes = (found ? "{\"id\":101,\"status\":\"OPEN\"}"
                        : "{\"error\":\"not found\"}").getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(found ? 200 : 404, bytes.length);
                exchange.getResponseBody().write(bytes);
            }
        });
        server.start();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> server.stop(0)));
        System.out.println("Local fixture on 127.0.0.1:" + port);
        new CountDownLatch(1).await();
    }
}
