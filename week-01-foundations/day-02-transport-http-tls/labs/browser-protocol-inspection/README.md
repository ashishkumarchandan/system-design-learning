# Lab 3 — Observe HTTP versions in Chrome

1. Open Chrome DevTools (F12), select Network, and reload a public HTTPS page or the local ticket API.
2. Right-click the request table header and enable Protocol.
3. Inspect the Protocol, Status and Remote Address columns. Compare multiple resources of the same origin.
4. Open a request's Headers tab to inspect method, path, response headers and status.

| Value in protocol column | Interpretation |
|---|---|
| http/1.1 | HTTP/1.1 |
| h2 | HTTP/2 |
| h3 | HTTP/3 over QUIC |

Negotiation can vary by server, connection reuse, browser configuration, proxy and network. HTTP/3 is not guaranteed on every navigation. A protocol label is not a packet trace or a measurement of speed. Inspect certificate details through the browser's security interface if available; never bypass an unexpected certificate warning.

**Completion:** Learner-confirmed. No browser screenshot or negotiated output is invented.
