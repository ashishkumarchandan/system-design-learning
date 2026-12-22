# 1. Transport layer fundamentals

## First principles
IP can address machines and route packets, but it does not know which process should receive application data. On a server hosting a ticket API and database, both may share an IP address while listening on different ports. The transport layer supports communication between endpoints and defines what guarantees data delivery has.

```mermaid
flowchart LR
 A[Browser application] --> B[Transport: TCP or UDP]
 B --> C[IP: source and destination addresses]
 C --> D[Network]
 D --> E[IP on server]
 E --> F[Transport: destination port]
 F --> G[Ticket API :8080]
```

| Layer | Example | Responsibility |
|---|---|---|
| Application | HTTP | Meaning of request and response |
| Security (when used) | TLS | Authenticated encryption |
| Transport | TCP / UDP | Process communication and delivery semantics |
| Network | IP | Addressing and routing |
| Link | Ethernet / Wi-Fi | Local-hop delivery |

## Ports and endpoints
A TCP connection is identified by protocol and the local/remote IP and port pairs. For example, 127.0.0.1:53120 to 127.0.0.1:8080. The OS usually assigns the ephemeral client port; many clients can use the same server's listening port with distinct connection tuples. IP addresses do not replace ports. TCP and UDP have separate port spaces.

TCP delivers an ordered byte stream; UDP sends individual datagrams without built-in retransmission or ordering. The application chooses how to cope with failures.

## Try it
Run the [HTTP/TCP lab](labs/http-tcp-inspection/README.md) and compare the listener with an established connection. Then read the [UDP lab](labs/java-udp/README.md).

**Check yourself:** If the ticket service and database share an IP, how does the OS know which process should receive incoming data?
