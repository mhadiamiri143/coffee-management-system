# Coffee Management System

A Java web application for running a coffee shop (products, stock, orders, customers,
staff, sales reports), used as the subject of a **Software Dependability** analysis
(course project, Option #2: dependability analysis of our own Java web project).

> **Status: Phase 1 complete (project skeleton), verified locally.** Only a minimal Spring Boot application exists so far.
> See [Phase 1 verification](docs/verification/phase1-local-build.md).
> Nothing else in this README is implemented yet. Results are added only after they have
> actually been produced.

## Repository layout

| Path | Content |
|---|---|
| `src/` | New Spring Boot (Java 17) application |
| `legacy/` | Original Axis/SOAP/JSP project, kept as backup and for history analysis |
| `docs/` | All documentation and the report, in Markdown |
| `.github/workflows/` | CI/CD pipeline |

## Requirements
- JDK 17
- Maven 3.9+

## Build and test
```bash
mvn verify          # compile, run tests
mvn spring-boot:run # start the app, then open http://localhost:8080/api/ping
```
Expected: the test passes and the browser shows `pong`.

## Documentation
- [Assessment of the original project](docs/00-legacy-assessment.md)
- [Tool applicability matrix](docs/01-tool-applicability.md)
- [Architecture](docs/02-architecture.md)
- [Phase 1 local build verification](docs/verification/phase1-local-build.md)

## AI assistance
Development is assisted by Claude (Anthropic). Commits created with its help carry a
`Co-Authored-By` trailer. The student is responsible for understanding and defending all work.
