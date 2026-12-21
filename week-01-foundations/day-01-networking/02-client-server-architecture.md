# 2. Client-server architecture in depth

Client-server systems divide responsibilities. A thin client relies heavily on the server, while a thick client performs more local processing. A modern web SPA can be relatively thick, but server-side authorization remains essential.

```mermaid
flowchart TB
 subgraph Untrusted["Client trust boundary"]
 C[Browser UI and local state]
 end
 C -->|Request with credentials| A[Server validates authorization]
 A --> B[Business logic]
 B --> D[(Data store)]
```

Never trust a client-submitted price, account ID or permission merely because the UI hides a field. Validate it on the server.

## State
| Style | Description | Trade-off |
|---|---|---|
| Stateful | Server stores session context across requests | Session affinity or shared session store may be needed |
| Stateless | Each request supplies enough context for processing | Easier horizontal request routing; persistent business data still exists |

Stateless does not mean database-free. A ticket record persists even when the HTTP API has no per-client server session.

## Communication patterns
```mermaid
sequenceDiagram
 participant C as Client
 participant S as Server
 C->>S: Poll for updates
 S-->>C: No changes
 C->>S: Poll again
 S-->>C: New ticket
 Note over C,S: Alternative: persistent WebSocket
 C->>S: Upgrade handshake
 S-->>C: Connection accepted
 S-->>C: Push ticket update
```

Polling is simple but may waste requests. WebSockets enable bidirectional communication over a persistent connection; reconnect and backpressure need consideration.

**Exercise:** Design an order-tracking screen. Which operations use normal request/response, and when would pushing updates help?
