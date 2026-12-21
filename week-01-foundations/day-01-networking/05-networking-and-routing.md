# 5. Networking and routing

A subnet prefix groups addresses. IPv4 still has 32 bits; /24 fixes the first 24 bits and leaves eight host bits. Multiple distinct addresses in the same subnet do not conflict. Conflict occurs when two interfaces use the same IP on the same network.

| Prefix | Mask | Total addresses | Conventional usable host addresses |
|---|---|---:|---:|
| /24 | 255.255.255.0 | 256 | 254 |
| /26 | 255.255.255.192 | 64 | 62 |
| /28 | 255.255.255.240 | 16 | 14 |

Formula: total = 2^(32-prefix). Subtract network and broadcast only for ordinary IPv4 broadcast subnets; /31 point-to-point and /32 host routes are exceptions. For 192.168.1.70/26, the network is 192.168.1.64, broadcast .127, conventional hosts .65–.126.

```mermaid
flowchart TB
 A["192.168.1.0/24"] --> B[".0/26: 0–63"]
 A --> C[".64/26: 64–127"]
 A --> D[".128/26: 128–191"]
 A --> E[".192/26: 192–255"]
```

## Routing
Routing tables select the most specific matching destination prefix (longest prefix match). If no specific route matches, a default route may apply.

| Destination | Next hop |
|---|---|
| 192.168.1.0/24 | Direct link |
| 10.0.0.0/8 | VPN |
| 0.0.0.0/0 | 192.168.1.1 |

A packet to 10.23.0.5 follows the VPN route; one to 203.0.113.20 uses the default gateway.

## NAT and port translation
A home router can use network address and port translation (NAPT/PAT) to share an external IPv4 address. Illustrative outbound TCP connections to the same destination:

| Private source | Translated source | Destination |
|---|---|---|
| 192.168.1.5:5000 | 203.0.113.10:40001 | 198.51.100.20:443 |
| 192.168.1.6:5000 | 203.0.113.10:40002 | 198.51.100.20:443 |

```mermaid
flowchart LR
 A["Laptop .5:5000"] --> N["NAT mapping table"]
 B["Phone .6:5000"] --> N
 N -->|"203.0.113.10:40001"| S["Remote :443"]
 N -->|"203.0.113.10:40002"| S
```

Return packets are mapped back to the correct internal endpoint. IP and port are separate fields. NAT is not inherently a firewall, nor does it replace authentication.

## VPC
A virtual private cloud is a logically isolated network in a cloud provider. Subnets, routes and security rules shape reachability. Typical public subnets route toward an internet gateway; private workloads may use a NAT gateway for outbound-only internet access (platform-dependent).

```mermaid
flowchart TB
 I[Internet] --> G[Internet gateway]
 subgraph VPC
 G --> L[Public load balancer]
 L --> A[Private app subnet]
 A --> D[Private DB subnet]
 A --> N[NAT gateway]
 N --> G
 end
```

**Practice:** Use `route print` and `tracert example.com` on Windows. A traceroute timeout can reflect filtering, not necessarily a broken path.
