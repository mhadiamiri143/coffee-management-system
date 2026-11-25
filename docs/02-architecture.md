# Architecture (planned)

Layered Spring Boot monolith, Java 17, MySQL.

```
Browser (Thymeleaf pages, CSS, Chart.js)
   |  HTTP request
Controller   - receives the request, validates input
   |
Service      - business rules (stock check, totals, transactions)
   |           JML specifications, JMH benchmarks, most unit tests
Repository   - the only code that talks to the database (Spring Data JPA)
   |
MySQL        - schema managed by Flyway migrations
```

| Layer | Package | Responsibility |
|---|---|---|
| Web | `com.coffeeshop.web` | Controllers, request/response handling |
| Service | `com.coffeeshop.service` | Business logic (added in Phase 3) |
| Repository | `com.coffeeshop.repository` | Database access (added in Phase 3) |
| Domain | `com.coffeeshop.domain` | Entities such as Product, Order (added in Phase 3) |

Currently implemented: `CoffeeManagementApplication` and `PingController` only.

Why layers? Each layer has one job, so it can be tested alone, and the business rules
(the part we formally specify and mutate-test) are free of HTTP and SQL details.
