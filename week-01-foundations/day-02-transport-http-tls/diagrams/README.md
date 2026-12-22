# Diagram index

GitHub-rendered Mermaid diagrams live in the lessons; each models a different layer.

| Diagram | Lesson |
|---|---|
| IP and transport delivery | [Transport layer](../01-transport-layer.md) |
| Three-way handshake and sequence numbers | [TCP handshake](../02-tcp-handshake.md) |
| Missing byte range and retransmission | [TCP reliability](../03-tcp-reliability.md) |
| Datagram update loss | [UDP](../04-udp.md) |
| Session store behind load balancer | [HTTP](../05-http.md) |
| TLS endpoint and network observer | [HTTPS](../06-https-tls.md) |
| Full TLS 1.3 handshake | [TLS handshake](../07-tls-handshake.md) |
| TCP vs QUIC stream delivery | [HTTP versions](../08-http-versions.md) |
| Overall request sequence | [Day 2 overview](../README.md) |

Conceptual diagrams, not packet capture evidence. Actual requests can reuse connections, resume TLS sessions, or be served from caches.
