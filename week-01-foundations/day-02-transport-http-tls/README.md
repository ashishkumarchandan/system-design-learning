# Day 2 — TCP, UDP, HTTP and TLS

**Goal:** Explain how transport, application protocols and encryption cooperate in a Java/Spring Boot application.

**Status:** All eight theory concepts covered; five practical tasks completed (learner-reported); mastery assessment completed and passed.

## Study notes

| Concept | Key takeaway |
|---|---|
| Transport layer | TCP and UDP use ports to deliver data between applications. |
| TCP handshake | SYN, SYN-ACK, ACK synchronize initial sequence numbers. SYN consumes one sequence number. |
| TCP reliability | Sequence numbers, acknowledgements, retransmission and ordered delivery provide a byte stream. The receiver window protects the receiver; the congestion window regulates network load. |
| UDP | Datagram boundaries are preserved; delivery, ordering and retransmission are not guaranteed by UDP itself. Choose based on application needs. |
| HTTP | Requests and responses carry methods, headers, status codes and optional bodies. Stateless HTTP can support authenticated sessions using cookies or tokens. |
| HTTPS | TLS provides confidentiality, integrity and peer authentication. |
| TLS handshake | Certificates and signatures authenticate peers; ephemeral Diffie–Hellman can establish shared secrets; derived symmetric traffic keys secure application data. |
| HTTP versions | HTTP/1.1 supports persistent connections; HTTP/2 multiplexes frames on TCP; HTTP/3 uses QUIC over UDP with independent reliable streams and TLS 1.3. |

## Protocol stack

```mermaid
flowchart TD
 A[HTTP/2] --> B[TLS]
 B --> C[TCP]
 C --> D[IP]
 E[HTTP/3] --> F[QUIC with TLS 1.3]
 F --> G[UDP]
 G --> H[IP]
```

## Practical assignment

The following five activities were confirmed completed by the learner. These are reference commands and observations to reproduce, not captured runtime logs.

1. Inspect HTTP 200 and 404 responses from the Spring Boot ticket API with `curl.exe -v http://localhost:8080/tickets/101` and a nonexistent ticket ID (adjust URL to the app's mappings).
2. Inspect the local TCP listener in Windows with `netstat -ano | findstr :8080`. Compare a listening application with a stopped one.
3. Use Java's `HttpClient` for local HTTP and public HTTPS requests; inspect status and HTTP version.
4. Inspect the negotiated TLS protocol and cipher suite using the response's SSL session.
5. Inspect Chrome DevTools Network → Protocol to identify HTTP/1.1, HTTP/2 or HTTP/3 on real requests.

### Java HTTPS inspection example

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class InspectHttps {
    public static void main(String[] args) throws Exception {
        var client = HttpClient.newHttpClient();
        var request = HttpRequest.newBuilder(URI.create("https://example.com"))
                .GET().build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.statusCode());
        System.out.println(response.version());
        response.sslSession().ifPresent(session -> {
            System.out.println(session.getProtocol());
            System.out.println(session.getCipherSuite());
        });
    }
}
```

Negotiated values depend on the client, server and network. The example preserves normal certificate verification. It is educational reference code, not a verified learner submission.

## Engineering takeaways

- TCP ACKs acknowledge the next expected sequence number; TCP reliability does not establish whether a business operation committed.
- A retry after an ambiguous payment timeout needs application-level idempotency. External side effects require gateway idempotency and reconciliation; a local transaction cannot roll them back.
- TLS security does not add UDP retransmission. QUIC provides reliable streams while using UDP.
- HTTP/3 removes TCP-style cross-stream head-of-line blocking; congestion and bandwidth can still be shared.
- Trust and identity verification matter independently of encryption; a self-signed certificate needs an independently established trust path.

## Reading resources

- [TCP vs UDP](https://algomaster.io/learn/system-design/tcp-vs-udp)
- [HTTP/HTTPS](https://algomaster.io/learn/system-design/http-https)
- [Awesome System Design Resources](https://github.com/ashishps1/awesome-system-design-resources) — Networking Fundamentals.
- [Day 1 — Networking foundations](../day-01-networking/README.md)
