# 3. Architectural tiers

A **layer** groups logical responsibilities in code. A **tier** separates runtime/deployment boundaries. A controller, service and repository may all run in the same JVM.

```mermaid
flowchart LR
 subgraph Presentation
 B[Browser]
 end
 subgraph Application
 C[Controller] --> S[Service] --> R[Repository]
 end
 subgraph Data
 D[(Database server)]
 end
 B --> C
 R --> D
```

| Architecture | Example | Trade-off |
|---|---|---|
| One tier | Desktop app with local storage | Simple deployment; limited shared access |
| Two tier | Desktop client talking directly to DB | Fewer hops; database exposure and tight coupling |
| Three tier | Browser, API server, DB server | Independent scaling and trust boundaries; extra network hops |
| N tier | Add gateway, cache, services or queue | Targeted responsibilities; more operational complexity |

In Spring Boot, a controller handles HTTP, a service expresses business rules, a repository handles persistence. In the sample lab H2 is embedded in the JVM, so these are layers, not three separately deployed tiers. Replace H2 with a separate database server to demonstrate three physical tiers.

A single instance can become a single point of failure. Adding tiers does not automatically improve availability; redundancy, failover and monitoring must be designed.

**Exercise:** If a database query takes 700 ms, why might adding more API servers not fix latency?
