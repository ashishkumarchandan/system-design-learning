package learning.systemdesign.day2;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TicketHttpTest {
    @LocalServerPort int port;

    @Test
    void existingTicketReturns200() throws Exception {
        try (var client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1).build()) {
            var response = get(client, 101);
            assertThat(response.statusCode()).isEqualTo(200);
            assertThat(response.body()).contains("\"id\":101", "\"status\":\"OPEN\"");
            assertThat(response.sslSession()).isEmpty();
        }
    }

    @Test
    void missingTicketReturns404NotTransportError() throws Exception {
        try (var client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1).build()) {
            assertThat(get(client, 999).statusCode()).isEqualTo(404);
        }
    }

    private HttpResponse<String> get(HttpClient client, long id) throws Exception {
        var request = HttpRequest.newBuilder(URI.create(
                "http://127.0.0.1:" + port + "/tickets/" + id)).GET().build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
