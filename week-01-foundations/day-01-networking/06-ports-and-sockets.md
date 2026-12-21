# 6. Ports and sockets

A port is a 16-bit transport-layer number (0–65535). It helps the operating system deliver TCP or UDP traffic to the right application endpoint. It is not part of an IP address. Port 0 is reserved; binding to port 0 in Java requests an OS-selected available port.

| Port | Typical service |
|---|---|
| 22 | SSH |
| 53 | DNS (UDP and TCP) |
| 80 | HTTP |
| 443 | HTTPS (also QUIC over UDP) |
| 3306 | MySQL |
| 5432 | PostgreSQL |
| 8080 | Common development HTTP port |

A client usually uses an ephemeral source port; the server listens on a known destination port. TCP connections can be distinguished by protocol and source/destination IP and port (five-tuple).

```mermaid
flowchart LR
 C1["Client A: 51001"] --> L["Server listener :8080"]
 C2["Client B: 51002"] --> L
 L --> A["Accepted connection A"]
 L --> B["Accepted connection B"]
```

## What is a socket?
A socket is an operating-system-managed communication endpoint exposed through a programming interface. Java's Socket is an object wrapping access to a TCP endpoint; ServerSocket listens and accept returns a connected Socket. The OS kernel manages buffers, TCP state and packet delivery; Java reads/writes via streams. A listening socket is not the same as an accepted connection.

```java
try (var server = new java.net.ServerSocket(9090);
     var client = server.accept()) {
    System.out.println(client.getRemoteSocketAddress());
}
```

See the [loopback TCP lab](labs/java-tcp-sockets/README.md) for a complete client/server exchange.

**Windows:** `netstat -ano | findstr :8080`, or PowerShell `Get-NetTCPConnection -LocalPort 8080`. A port open locally does not imply it is reachable externally.
