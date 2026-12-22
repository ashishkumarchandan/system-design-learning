# Supplemental lab — UDP datagrams and timeouts

Requires JDK 21. Loopback only, no dependencies. Start server first in one terminal:
```sh
java UdpServer.java
```
Then in another:
```sh
java UdpClient.java
```

Expected:
```text
ACK: update 1
Timed out waiting for update 2; moving on
ACK: update 3
```

The server intentionally receives update 2 but does not reply. This simulates a missing response, not actual packet loss. The client application decides to skip the missing acknowledgement; UDP has no automatic retransmission guarantee. DatagramSocket.connect sets a default remote endpoint and filtering, not a TCP-style handshake. Compare with [Day 1 TCP sockets](../../../day-01-networking/labs/java-tcp-sockets/README.md).

Try reducing the timeout or adding a retry with an application message ID. In a real network, congestion control and safe retry limits are also necessary.

## Verification

Author-side Java 21 source-file smoke test passed: update 1 acknowledged, update 2 timed out, update 3 acknowledged; server exited after three datagrams.
