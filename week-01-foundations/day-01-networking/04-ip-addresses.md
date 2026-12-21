# 4. IP addresses

An IP address is a logical network-layer address used to deliver packets. It is not a port and does not identify a specific application.

| | IPv4 | IPv6 |
|---|---|---|
| Bits | 32 | 128 |
| Example | 192.168.1.5 | 2001:db8::5 |
| Representation | Dotted decimal | Hexadecimal groups |
| Address count | 2^32 | 2^128 |

IPv4 private ranges: 10.0.0.0/8, 172.16.0.0/12, 192.168.0.0/16. They are not globally routed on the public internet. A public address may be globally routable, but firewalls and routing still determine reachability. IPv6 uses other address categories, including unique local and link-local addresses. Examples here use documentation addresses for public-side illustrations.

## IP vs MAC
MAC addresses identify interfaces on a local link; routers forward IP packets across networks. On Ethernet, a router rewrites the link-layer headers for the next hop. ARP maps IPv4 addresses to local-link hardware addresses; IPv6 uses Neighbor Discovery.

```mermaid
flowchart LR
 A["Laptop: 192.168.1.5"] -->|Local Ethernet or Wi-Fi frame| R[Default gateway]
 R -->|New link-layer frames, routed IP packet| W[Internet routers]
 W --> S[Server]
```

## DHCP
Dynamic Host Configuration Protocol can lease an IPv4 address, subnet mask, gateway and DNS settings. Discover, Offer, Request, Acknowledge is a common initial lease exchange. Static addressing is configured manually; DHCP reservations are another option.

```mermaid
sequenceDiagram
 participant C as New client
 participant D as DHCP server
 C->>D: Discover
 D-->>C: Offer
 C->>D: Request
 D-->>C: Acknowledge lease
```

Loopback addresses include 127.0.0.1 and ::1; packets stay on the host.

**Windows:** run `ipconfig /all`, identify the IP, mask, default gateway, DNS server and DHCP status. Do not publish unredacted personal network output.
