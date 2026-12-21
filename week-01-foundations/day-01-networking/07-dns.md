# 7. DNS

Humans use names; network packets need addresses. DNS is a distributed hierarchical naming system, not one global database server.

```mermaid
sequenceDiagram
 participant B as Browser / OS
 participant R as Recursive resolver
 participant Root as Root server
 participant T as TLD server
 participant A as Authoritative server
 B->>R: Resolve api.example.com
 R->>Root: Where is .com?
 Root-->>R: .com referral
 R->>T: Where is example.com?
 T-->>R: Authoritative referral
 R->>A: Address for api.example.com?
 A-->>R: Answer + TTL
 R-->>B: Address
 Note over B,R: Cached answers may skip some or all lookups
```

A recursive resolver typically performs iterative queries and caches results. Root servers refer resolvers toward top-level domains (TLDs); TLD servers refer toward authoritative servers. Authoritative servers publish DNS zone data.

| Record | Purpose |
|---|---|
| A | IPv4 address |
| AAAA | IPv6 address |
| CNAME | Alias to another DNS name |
| MX | Mail exchangers |
| TXT | Text metadata, e.g. validation |
| NS | Authoritative nameservers |
| PTR | Reverse lookup |

TTL is a cache lifetime measured in seconds. If an A record changes, cached previous answers may persist until expiry; TTL does not guarantee all clients switch simultaneously. DNS can return multiple addresses or geographic responses. Anycast lets multiple network sites announce the same service IP; routing selects a path, not necessarily the geographically closest site.

## Practical
```powershell
nslookup example.com
Resolve-DnsName example.com -Type A
Resolve-DnsName example.com -Type AAAA
Resolve-DnsName example.com -Type NS
ipconfig /displaydns
```

DNS does not open the TCP connection or choose the normal HTTP path. The URL scheme determines the default port (unless explicit); an HTTP path is handled by the application. DNS caching may precede or avoid network lookup.

**Exercise:** A record changes from one server IP to another while a resolver still has 200 seconds of TTL left. What can happen?
