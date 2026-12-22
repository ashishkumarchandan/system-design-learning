# 8. HTTP/1.1, HTTP/2, HTTP/3, multiplexing and QUIC

HTTP semantics remain similar across versions, while framing and transport behavior change.

| Version | Transport in typical HTTPS deployments | Concurrency | Loss behavior |
|---|---|---|---|
| HTTP/1.1 | TCP + TLS | Persistent connections; pipelining is possible but responses ordered | TCP ordered bytes; application response ordering |
| HTTP/2 | TCP + TLS | Multiple streams with interleaved binary frames; HPACK | Missing TCP bytes can delay all later frames |
| HTTP/3 | QUIC over UDP, integrated TLS 1.3 | Independent reliable streams; QPACK | Missing stream data blocks that stream's ordered delivery, not all unrelated streams |

```mermaid
flowchart TB
 subgraph H2[HTTP/2]
 A[CSS stream] --> T[TCP byte stream]
 B[Image stream] --> T
 T --> L[Missing TCP bytes delay later frames]
 end
 subgraph H3[HTTP/3]
 X[CSS stream] --> Q[QUIC stream A]
 Y[Image stream] --> R[QUIC stream B]
 Q --> U[UDP datagrams]
 R --> U
 end
```

## Example
A page loads HTML, CSS, JavaScript and images. HTTP/2 labels frames with stream IDs and interleaves them on one connection. If a TCP segment carrying image bytes is lost, later CSS bytes may be buffered but unavailable until retransmission. QUIC identifies stream offsets independently; an image-stream gap need not block a complete CSS stream. A lost packet may carry multiple streams, and streams still share congestion control and bandwidth. HTTP/3 does not remove all possible application-level blocking (including header compression dependencies).

QUIC integrates its transport negotiation with TLS 1.3, supports reliable streams, and uses connection IDs to facilitate path migration (subject to validation and endpoint support). UDP itself does not supply those features.

## Try it
Use [Chrome DevTools](labs/browser-protocol-inspection/README.md) and [Java HttpClient](labs/java-http-client/README.md). Java 21's HttpClient supports HTTP/1.1 and HTTP/2; do not expect it to report HTTP/3.

**Check yourself:** Why does HTTP/2 multiplexing not eliminate TCP head-of-line blocking?
