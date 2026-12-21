# 8. Practical implementation — browser to database

Consider https://api.example.com/tickets/101. This represents a hypothetical HTTPS deployment; the local lab uses HTTP on localhost:8080 and embedded H2.

```mermaid
sequenceDiagram
 participant B as Browser
 participant D as DNS resolver
 participant N as Network / NAT
 participant S as Server socket
 participant C as Controller
 participant L as Service
 participant R as Repository
 participant DB as Database
 B->>D: Resolve hostname if cache miss
 D-->>B: Server address
 B->>N: TCP connection to destination 443
 N->>S: Forward packets
 B->>S: TLS handshake
 B->>S: HTTP GET /tickets/101 over TLS
 S->>C: Dispatch request
 C->>L: getTicket(101)
 L->>R: findById(101)
 R->>DB: Parameterized SELECT
 DB-->>R: Ticket row
 R-->>L: Ticket
 L-->>C: Ticket
 C-->>B: 200 OK + JSON
```

This is a typical new HTTPS connection using TCP; cached DNS, connection reuse, HTTP/3 and proxies can change the sequence. The database does not need public internet exposure. The browser may receive 404 if the record is absent.

## Windows troubleshooting toolkit
| Command | What it tests |
|---|---|
| ipconfig /all | Interface and DHCP configuration |
| route print | Local routing table |
| nslookup example.com | DNS response |
| tracert example.com | Observed IP path |
| Test-NetConnection localhost -Port 8080 | TCP reachability |
| netstat -ano | Local connections and listeners |
| curl.exe -i http://localhost:8080/tickets/101 | HTTP status and body |

## Labs
1. [Java TCP socket lab](labs/java-tcp-sockets/README.md): send a line and observe endpoints.
2. [Ticket API](labs/spring-boot-ticket-api/README.md): GET seeded ticket 101, GET missing ticket 999, observe status, stop server and diagnose failure.

Record commands and sanitized outputs, draw the complete lifecycle from memory and take the [assessment](assessment.md).
