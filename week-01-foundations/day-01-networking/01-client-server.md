# 1. Client-server fundamentals

## First principles
A program needs data or a capability that another program owns. The requesting program is a **client**; the program offering a service is a **server**. These are roles, not necessarily separate physical machines. A Spring Boot application can be a server for the browser and a client of another API.

```mermaid
sequenceDiagram
 participant C as Browser client
 participant S as Ticket service
 C->>S: GET /tickets/101
 S->>S: Look up ticket
 S-->>C: 200 OK + JSON
```

A browser knows the service's address and protocol. A request specifies an operation; the response carries the result or an error. The client may retry or timeout, but it cannot assume that a missing response means the server never acted.

| Component | Example | Responsibility |
|---|---|---|
| Client | Browser, mobile app | Initiate request and render result |
| Server | Spring Boot | Accept requests, validate and apply rules |
| Protocol | HTTP | Shared rules for communication |
| Data store | H2 or PostgreSQL | Store/retrieve records |

Example: in a food delivery app, the phone asks for a menu; the server fetches current prices, returns JSON and the phone renders dishes.

## Try it
Start the [ticket API](labs/spring-boot-ticket-api/README.md), then run `curl.exe -i http://localhost:8080/tickets/101`. Identify the method, path, status and body.

**Check yourself:** Can a single laptop host both a client and a server? Why?
