# Ticket Management API

Educational read-only REST API demonstrating HTTP → Controller → Service → Repository → embedded H2. It binds to loopback and stores synthetic ticket data only. No authentication, production database or TLS is included.

## Run
Requires JDK 21 and Maven 3.9+. From this directory:
```sh
mvn test
mvn spring-boot:run
```
Then visit http://localhost:8080/tickets/101 or run:
```sh
curl -i http://localhost:8080/tickets/101
curl -i http://localhost:8080/tickets/999
```
On Windows PowerShell, use curl.exe instead of curl. Expected: 200 with {"id":101,"title":"Login issue","status":"OPEN"}; 404 for 999. H2 runs in memory and reinitializes on restart.

## Architecture
```mermaid
flowchart LR
    B[Browser] -->|GET /tickets/101| C[TicketController]
    C --> S[TicketService]
    S --> R[TicketRepository]
    R -->|JdbcTemplate parameterized SQL| D[(Embedded H2)]
    D --> R
    R --> S
    S --> C
    C -->|JSON| B
```
See the included integration tests for both expected statuses. Maven dependencies must be downloadable on your machine; integration tests have not been executed in the authoring environment because Maven is unavailable.
