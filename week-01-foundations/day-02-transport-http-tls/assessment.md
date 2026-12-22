# Day 2 mastery assessment

Status: completed and passed. No personal scores or private submitted answers are published. Retake without notes.

## Round 1 — Conceptual understanding (40 points)
1. (10) Client SYN seq=100; server SYN-ACK seq=500. Fill both ACK numbers and explain the third message.
2. (10) Compare a slow receiver with a congested network: signals, rwnd and cwnd.
3. (10) Choose TCP or UDP for real-time game positions and a file download. Explain lost data and recovery.
4. (10) Explain certificates, Diffie–Hellman, and why symmetric cryptography protects application data.

## Round 2 — Applied scenarios (40 points)
5. (10) Login on Spring Boot instance A, next request to B. Explain stateless HTTP, shared sessions, signed tokens and memory-only sessions.
6. (10) Payment commits but response is lost. Why does TCP not protect against duplicate charges? Design a safe retry using idempotency, concurrent deduplication, provider interaction and crash recovery.
7. (10) HTTP/2 multiplexes page resources. Explain transport head-of-line blocking and QUIC stream independence.
8. (10) Browser rejects a self-signed certificate. Distinguish encryption from authentication and establish safe local trust.

## Round 3 — Practical understanding (20 points)
9. (10) Explain TCP setup, HTTP 200 vs 404, netstat LISTENING, and the stopped-service failure.
10. (10) Interpret Java HttpClient output: 200, HTTP_2, TLSv1.3, TLS_AES_128_GCM_SHA256. Identify transport and behavior if trust validation fails.

## Self-review checklist
- ACK numbers are next expected byte numbers; SYN consumes one.
- rwnd protects the receiver and cwnd regulates congestion.
- UDP itself is unreliable; QUIC provides reliable streams, TLS provides security.
- Local transactions don't atomically roll back external gateway actions; an unknown result requires reconciliation.
- HTTP/3 streams still share network capacity.
- Certificate validation is separate from encrypted data transfer.

Suggested pass threshold: 80/100 and no major misconception about transport, TLS or HTTP. Practical completion is learner-reported; any retake should be evaluated from actual answers.
