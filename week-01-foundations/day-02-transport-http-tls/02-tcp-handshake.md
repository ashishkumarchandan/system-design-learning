# 2. TCP and the three-way handshake

## First principles
A reliable two-way byte stream requires both endpoints to agree where their sequence numbers begin. One message tells the server the client's initial sequence number (ISN); another informs the client of the server's ISN; the final acknowledgement confirms the server's sequence space was received.

```mermaid
sequenceDiagram
 participant C as Client (ephemeral port)
 participant S as Server port 8080
 C->>S: SYN seq=100
 S-->>C: SYN-ACK seq=500 ack=101
 C->>S: ACK seq=101 ack=501
 C->>S: Data seq=101
```

| Step | Client state | Server state |
|---|---|---|
| Before connect | CLOSED | LISTEN |
| SYN sent | SYN-SENT | SYN-RECEIVED after arrival |
| SYN-ACK received | ESTABLISHED after sending ACK | SYN-RECEIVED until ACK arrives |
| Final ACK received | ESTABLISHED | ESTABLISHED |

SYN consumes one sequence number; a plain ACK with no payload consumes none. The acknowledgement number is the next expected byte sequence number. Sequence numbers wrap modulo 2^32. These values are illustrative, not actual initial sequence numbers from a capture.

## Why not two messages?
After SYN-ACK, the client knows its SYN arrived, but the server has not yet learned whether the client received its SYN. The last ACK supplies that confirmation. TCP still cannot promise successful application work: establishing a connection is different from completing a payment or database write.

## Java connection
A Socket.connect() call asks the OS to establish a TCP connection. The Java application does not manually send the handshake. Connection timeouts and refusals happen before an ordinary HTTP response.

Try the [Day 1 Java socket lab](../day-01-networking/labs/java-tcp-sockets/README.md) or the [Day 2 inspection lab](labs/http-tcp-inspection/README.md).

**Check yourself:** If the client ISN is 700 and server ISN is 9000, what ACK numbers should be sent?
