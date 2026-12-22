# 3. TCP reliability, ordering, flow and congestion control

## Reliability and ordering
TCP numbers bytes, acknowledges received sequence ranges, and retransmits missing data. It exposes an ordered byte stream: one write is not guaranteed to correspond to one read. Applications must define message framing (e.g. newline, length prefix or HTTP).

```mermaid
sequenceDiagram
 participant A as Sender
 participant B as Receiver
 A->>B: Bytes 100-199
 B-->>A: ACK 200
 A--xB: Bytes 200-299 lost
 A->>B: Bytes 300-399
 B-->>A: ACK 200 (gap remains)
 A->>B: Retransmit bytes 200-299
 B-->>A: ACK 400
```

The receiver may buffer out-of-order bytes. A cumulative ACK cannot advance past a missing byte; selective acknowledgement can identify other ranges already received. Loss can be inferred from ACK patterns or retransmission timers. A persistent failure surfaces an error instead of guaranteed delivery forever.

## Two independent controls
| | Flow control | Congestion control |
|---|---|---|
| Protects | Receiver buffer | Network capacity |
| Primary window | rwnd, advertised by receiver | cwnd, managed by sender |
| Signals | Available receive-window space | Loss, ACK timing, ECN (if supported) |
| Example | Application reads slowly | Shared link overloaded |

Effective allowed outstanding data is constrained by min(rwnd, cwnd); new sends also account for bytes already in flight.

### Worked example
rwnd = 16 KiB and cwnd = 8 KiB: at most 8 KiB can be outstanding. If 6 KiB is already in flight, only around 2 KiB of further data can be sent before more acknowledgements arrive. A zero receive window pauses regular payload sends; persist probes help discover when the receiver opens the window.

## Congestion growth
Classic TCP Reno starts with slow start (roughly exponential growth per RTT under ideal ACK behavior), then congestion avoidance grows more cautiously. Congestion signals reduce the sending allowance. Modern algorithms differ; do not assume every TCP connection uses Reno.

## Java and application boundaries
Socket.getInputStream() reads available bytes. BufferedReader.readLine() in the [Day 1 TCP lab](../day-01-networking/labs/java-tcp-sockets/README.md) implements newline framing, not TCP message boundaries. A TCP ACK confirms transport reception, not database commit.

**Check yourself:** Why might a fast sender need to slow down even if the network is empty?
