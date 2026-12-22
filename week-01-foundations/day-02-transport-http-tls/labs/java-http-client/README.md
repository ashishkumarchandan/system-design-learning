# Lab 2 — Java HttpClient and SSLSession

Requires JDK 21. No third-party dependencies. Source-file mode works even without a separate javac command.

## Run against the Day 1 API
```sh
java HttpInspector.java http://127.0.0.1:8080/tickets/101 http://127.0.0.1:8080/tickets/999
java HttpInspector.java https://example.com
```

Alternatively use the standalone local fixture in two terminals:
```sh
java LocalFixture.java
```
```sh
java HttpInspector.java http://127.0.0.1:8090/tickets/101 http://127.0.0.1:8090/tickets/999
```

| Case | Expected observation |
|---|---|
| Local existing ticket | 200, HTTP_1_1 for the fixture, no TLS session |
| Local missing ticket | 404, no TLS session; not an IOException |
| Public HTTPS | Negotiated HTTP version, TLS version and AEAD cipher |
| Untrusted local HTTPS | SSL handshake failure until trusted correctly |
| Closed port | Connection failure |

Negotiated values depend on network and endpoint support. HTTP/2 is a preference, not a guarantee. The client uses standard certificate and hostname verification; no trust-all manager is installed.

## Practice
Explain each field. Compare status versus network failure. Use the [TLS lab](../spring-boot-https/README.md) for a local certificate.

## Verification

Author-side Java 21 source-file smoke test passed against LocalFixture: 200 for 101, 404 for 999, HTTP_1_1, and no TLS session. Public HTTPS and Spring Boot were not run in this environment (network and Maven limitations). These results are separate from learner-reported completion.
