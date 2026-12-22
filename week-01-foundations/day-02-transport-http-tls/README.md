# Day 2 — TCP, UDP, HTTP and TLS

**Goal:** Trace a request from the transport handshake to application response; explain the security and performance trade-offs in a Java/Spring Boot backend.

**Prerequisite:** [Day 1 networking foundations](../day-01-networking/README.md).

## Lessons
1. [Transport layer fundamentals](01-transport-layer.md)
2. [TCP and three-way handshake](02-tcp-handshake.md)
3. [TCP reliability, ordering, flow and congestion control](03-tcp-reliability.md)
4. [UDP and transport trade-offs](04-udp.md)
5. [HTTP requests, responses and statelessness](05-http.md)
6. [HTTPS and TLS security](06-https-tls.md)
7. [TLS handshake, keys and certificates](07-tls-handshake.md)
8. [HTTP/1.1, HTTP/2, HTTP/3 and QUIC](08-http-versions.md)

## Practical work
- [HTTP and TCP inspection against the Day 1 API](labs/http-tcp-inspection/README.md)
- [Java HTTP and HTTPS client](labs/java-http-client/README.md)
- [Java UDP datagram exercise](labs/java-udp/README.md) (supplemental)
- [Spring Boot HTTP/HTTPS lab with local certificates and tests](labs/spring-boot-https/README.md) (optional TLS server extension)
- [Browser protocol inspection](labs/browser-protocol-inspection/README.md)
- [Diagram index](diagrams/README.md)
- [Mastery assessment](assessment.md)
- [Reading resources](resources.md)

```mermaid
sequenceDiagram
 participant B as Browser
 participant T as TCP server
 participant S as TLS endpoint
 participant A as Spring Boot
 B->>T: SYN
 T-->>B: SYN-ACK
 B->>T: ACK
 B->>S: ClientHello
 S-->>B: Server handshake and authentication
 B->>S: Finished
 B->>A: Encrypted HTTP request via TLS endpoint
 A-->>B: Encrypted HTTP response via TLS endpoint
```

**Status:** All eight lessons covered; five core practical activities completed (learner-reported); mastery assessment passed. Examples here are reconstructed educational reference code, not a submission or captured learner runtime logs. See individual labs for author-side verification.
