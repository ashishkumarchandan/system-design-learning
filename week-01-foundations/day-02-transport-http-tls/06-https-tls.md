# 6. HTTPS and TLS security

## Why encryption alone is insufficient
Suppose a browser sends login information over a network. An observer could read unencrypted data, tamper with messages, or impersonate the destination. TLS addresses three separate needs.

| Property | Question answered | Mechanism (simplified) |
|---|---|---|
| Confidentiality | Can a passive observer read the data? | Encryption |
| Integrity | Was the protected data altered? | Authenticated encryption |
| Authentication | Is this the expected peer? | Certificate validation and proof of key possession |

```mermaid
flowchart LR
 C[Client] ==>|Protected HTTP inside TLS| S[HTTPS endpoint]
 O[Observer] -.->|Sees encrypted records and some metadata| C
 S --> A[Application]
```

HTTPS preserves HTTP semantics but protects the connection to the TLS endpoint. It does not guarantee a trustworthy application, eliminate authorization needs, or hide all metadata: IP addresses and traffic sizes remain observable, and hostname privacy depends on DNS and handshake features.

## TLS termination
TLS may terminate inside Spring Boot or at a reverse proxy/load balancer. The connection from the proxy to the application is a separate hop and needs its own security decision. A browser's valid certificate authenticates the endpoint it connected to, not every backend service.

## Try it
Compare Java's plain HTTP and HTTPS results in the [HttpClient lab](labs/java-http-client/README.md). For local development, the [Spring Boot TLS extension](labs/spring-boot-https/README.md) uses a generated certificate and explicitly scoped trust store, without disabling verification.

**Check yourself:** Why can an encrypted connection still be vulnerable to an active impersonator if the peer is not authenticated?
