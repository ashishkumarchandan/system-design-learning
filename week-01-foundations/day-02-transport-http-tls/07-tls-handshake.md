# 7. TLS handshake, symmetric and asymmetric cryptography, certificates

## First principles
Public-key cryptography solves key agreement and authentication problems, while symmetric encryption efficiently protects bulk data. Modern TLS 1.3 typically uses ephemeral (EC) Diffie-Hellman for key agreement, certificate signatures for server authentication, and AEAD ciphers for traffic protection.

```mermaid
sequenceDiagram
 participant C as Client
 participant S as Server
 C->>S: ClientHello: versions, key share, ALPN
 S-->>C: ServerHello: selected parameters and key share
 Note over C,S: Derive handshake traffic keys
 S-->>C: EncryptedExtensions, Certificate, CertificateVerify, Finished
 C->>C: Verify trust chain, hostname, signature and Finished
 C->>S: Finished
 Note over C,S: Derive application traffic keys
 C->>S: Encrypted HTTP request
 S-->>C: Encrypted HTTP response
```

This is a simplified full TLS 1.3 handshake, not a resumption or 0-RTT trace. The exact message sequence varies with negotiated features.

## Diffie–Hellman intuition
Take toy public values p=23 and g=5. Alice chooses a=6 and sends 5^6 mod 23 = 8. Bob chooses b=15 and sends 5^15 mod 23 = 19. Alice computes 19^6 mod 23 = 2; Bob computes 8^15 mod 23 = 2. Both reach the same secret without sending it. Real TLS uses secure groups, ephemeral key shares and a key derivation schedule; those toy numbers are insecure and only demonstrate the math.

## Certificates and trust
A certificate associates a public key with identity information, including domain names in SANs. A client verifies the chain to a trusted anchor, validity, hostname and proof of private-key possession. A self-signed local certificate can be trusted intentionally; one from an unknown source should fail verification. A keystore holds the local private key and certificate; a truststore contains trusted public certificate material.

| TLS 1.3 example | Meaning |
|---|---|
| TLS_AES_128_GCM_SHA256 | AES-128-GCM authenticated encryption; SHA-256 for HKDF and transcript hashing |
| ECDHE | Ephemeral key agreement; forward secrecy in typical full handshakes |
| ALPN | Negotiates application protocol such as h2 |

TLS derives distinct directional traffic keys. Do not assume the key exchange encrypts a shared secret with the certificate's public key; that describes older RSA key exchange, not modern ephemeral TLS 1.3.

**Try it:** Generate a local SAN certificate and compare a default Java client (untrusted) against one with an explicitly configured truststore in the [TLS lab](labs/spring-boot-https/README.md).
