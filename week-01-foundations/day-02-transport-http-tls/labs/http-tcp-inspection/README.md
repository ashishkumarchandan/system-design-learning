# Lab 1 — Inspect HTTP over TCP

Reuse the actual [Day 1 Spring Boot ticket API](../../../day-01-networking/labs/spring-boot-ticket-api/README.md) to connect new theory to working code. Requires JDK 21, Maven and two terminals.

## Run the API
From the Day 1 API folder:
```sh
mvn test
mvn spring-boot:run
```

In a second terminal (Windows PowerShell):
```powershell
curl.exe -v http://127.0.0.1:8080/tickets/101
curl.exe -v http://127.0.0.1:8080/tickets/999
netstat -ano | findstr :8080
```
On Linux/macOS, substitute curl and use ss -ltn (Linux) or lsof -iTCP:8080 -sTCP:LISTEN (macOS). A persistent connection is not required to observe a listener.

| Test | Expected | Layer |
|---|---|---|
| Ticket 101 | HTTP 200 and JSON | Application |
| Ticket 999 | HTTP 404 | Application |
| netstat | LISTENING, local address, owning PID | Transport/OS |
| Stop Spring Boot, retry | Connection error if no replacement listener | Transport |

Curl verbose output shows connection setup and HTTP headers, not raw SYN/SYN-ACK/ACK packets. If inspecting an actual capture on your own loopback interface, filter for tcp.port == 8080; endpoint, timing and sequence numbers can vary. No packet capture is required.

## Explain the evidence
Why does the 404 still indicate functioning TCP? Why does no HTTP status appear on refusal? Why might netstat show TIME_WAIT after closing a connection?

**Completion:** Core HTTP and TCP inspections learner-confirmed. Expected outputs are not captured logs. The existing Day 1 Maven tests can be run on your machine.
