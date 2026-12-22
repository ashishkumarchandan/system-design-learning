# 5. HTTP requests, responses and statelessness

HTTP defines the meaning of application messages. Transport can deliver bytes, but HTTP defines methods, targets, headers, status codes and bodies.

```http
GET /tickets/101 HTTP/1.1
Host: localhost:8080
Accept: application/json
```

```http
HTTP/1.1 200 OK
Content-Type: application/json
Content-Length: 26

{"id":101,"status":"OPEN"}
```

The text format is HTTP/1.1; HTTP/2 and HTTP/3 represent equivalent semantics using frames.

| Method | Typical intent | Safe | Idempotent by semantics |
|---|---|---|---|
| GET | Retrieve | Yes | Yes |
| HEAD | Retrieve headers | Yes | Yes |
| POST | Submit / create | No | Not generally |
| PUT | Replace resource state | No | Yes |
| PATCH | Partial modification | No | Not guaranteed |
| DELETE | Remove resource | No | Yes |

Idempotence concerns intended server effects, not necessarily identical response status or body. For example, retrying DELETE can yield 404 on the second request.

| Status family | Example |
|---|---|
| 2xx success | 200 OK, 201 Created |
| 3xx redirection | 304 Not Modified |
| 4xx client-side problem | 400 Bad Request, 404 Not Found |
| 5xx server-side failure | 500 Internal Server Error, 503 Service Unavailable |

## Statelessness and login
Each request must carry the relevant request information. An authenticated request can include a session cookie or bearer token. A shared Redis session store lets multiple application servers resolve a session ID; a signed token can carry verifiable claims. Validate token expiry and appropriate audience/issuer as well as signature. HTTP statelessness is not a prohibition on storing application state.

```mermaid
flowchart LR
 B[Browser with session cookie] --> L[Load balancer]
 L --> S1[Server 1]
 L --> S2[Server 2]
 S1 --> R[(Shared session store)]
 S2 --> R
```

## Retry ambiguity
A connection can break after a payment commits but before its response arrives. TCP cannot tell the client whether the application committed. Use a client-generated idempotency key scoped to the operation/user, a unique constraint and body consistency check; replay the saved result rather than charging again. A local transaction cannot roll back external provider side effects: use downstream idempotency and reconciliation for unknown outcomes.

**Try it:** Run the [HTTP inspection lab](labs/http-tcp-inspection/README.md). Compare a valid ticket, nonexistent ticket, and stopped server.
