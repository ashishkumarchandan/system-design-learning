# 4. UDP and TCP vs UDP trade-offs

UDP wraps application bytes in a datagram containing source/destination ports, length and checksum. It does not establish a connection handshake or retransmit missing datagrams. An application receives datagrams individually (a too-small receive buffer may truncate a datagram).

```mermaid
sequenceDiagram
 participant C as Game client
 participant S as Game server
 C->>S: Position update 1
 C--xS: Position update 2 lost
 C->>S: Position update 3
 Note over S: Newer position may supersede old update
```

| Property | TCP | UDP |
|---|---|---|
| Delivery interface | Ordered byte stream | Individual datagrams |
| Connection establishment | Yes | No network handshake in UDP itself |
| Loss recovery | Built in | Application-defined |
| Ordering | Built in | Not guaranteed |
| Flow and congestion control | Built in | Application/protocol responsibility |

## Choose according to requirements
- A file download needs completeness and integrity: use TCP or a reliable protocol such as QUIC; splitting data into chunks does not itself ensure reliability.
- Game positions and voice/media can prioritize freshness over retransmitting old data. Critical game events may still require reliable delivery.
- DNS often uses UDP for queries, retries as needed, and also supports TCP. DNS over HTTPS is a different transport stack.

UDP is not inherently always faster; workloads, congestion handling and loss patterns matter. DTLS adds security to datagrams but not general reliable delivery. QUIC builds reliable streams and congestion control on top of UDP.

## Try it
Run the [Java UDP exercise](labs/java-udp/README.md), intentionally skip replying to one message, and compare the timeout with TCP's built-in recovery.

**Check yourself:** Why would retransmitting a stale movement update hurt perceived gameplay latency?
