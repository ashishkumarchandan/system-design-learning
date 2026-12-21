# Day 1 mastery assessment

Status: not assessed. Attempt without notes. A practical assignment is learner-reported complete; this rubric is not a score yet.

## Concept questions (40 points, 5 each)
1. Explain client and server roles; can one process be both?
2. Compare thin/thick clients and stateful/stateless HTTP servers.
3. Distinguish a code layer from a deployment tier. Where is H2 in the lab?
4. Explain IP vs MAC vs port. What does DHCP provide?
5. Derive the network, usable range and broadcast for 192.168.1.70/26.
6. Explain NAT when two clients choose source port 5000 and connect to the same server.
7. Explain listening vs accepted sockets. Who manages them?
8. Describe cold DNS resolution and how TTL changes behavior.

## Applied assessment (40 points)
- **20:** Draw/describe a cold browser-to-database HTTPS request and return path, explaining DNS, routing, TCP, TLS, HTTP, application layers and SQL.
- **10:** Diagnose DNS success with TCP failure; list two plausible root causes and checks.
- **10:** Explain why localhost works on your laptop but not from another device, including bind address and firewall.

## Practical evidence (20 points)
- **10:** Run TCP lab, identify client and server endpoints, describe response.
- **10:** Run ticket API, demonstrate 200 for 101 and 404 for missing ticket; explain query and layers.

Suggested pass rule: 80/100 and no serious misconception about IP/ports, socket management or browser-to-database flow. Revisit weak topics before Day 2. Score only from actual answers/evidence.
