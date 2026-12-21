# Day 1 — Networking foundations

**Goal:** Explain how a browser reaches a Spring Boot application and how that application accesses data. HLD foundations, with Java implementation practice.

## Lessons
1. [client server](01-client-server.md)
2. [client server architecture](02-client-server-architecture.md)
3. [architectural tiers](03-architectural-tiers.md)
4. [ip addresses](04-ip-addresses.md)
5. [networking and routing](05-networking-and-routing.md)
6. [ports and sockets](06-ports-and-sockets.md)
7. [dns](07-dns.md)
8. [practical implementation](08-practical-implementation.md)

## Practical work
- [Java TCP socket server and client](labs/java-tcp-sockets/README.md)
- [Spring Boot ticket API](labs/spring-boot-ticket-api/README.md)
- [Architecture diagrams](diagrams/README.md)
- [Mastery assessment](assessment.md)
- [Reading resources](resources.md)

```mermaid
flowchart LR
 B[Browser] -->|DNS lookup if needed| D[DNS resolver]
 D -->|IP answer| B
 B -->|HTTP or HTTPS| S[Spring Boot server]
 S --> R[Repository]
 R --> DB[(Database)]
 DB --> R
 R --> S
 S -->|HTTP response| B
```


**Status:** All eight topics covered; practical completed according to learner; mastery still pending.
