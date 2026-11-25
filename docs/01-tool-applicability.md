# Tool Applicability Matrix

Source: tool list extracted by the student from the course PDFs, plus the professor's
10 evaluation criteria. **Status: draft.** The individual lab PDFs have not yet been
cross-checked by the AI assistant; each row marked "check lab PDF" must be confirmed
against the lab instructions before it is finalised.

Legend: **Core** = explicitly in the evaluation criteria. **Planned** = in the course
and cheap/relevant to our project. **Optional** = only if the professor expects it.
**N/A** = not applicable, with the reason.

| Topic | Tool | Status | How it applies to this project | Needs from the student |
|---|---|---|---|---|
| Containers | Docker | **Core** (#3) | Multi-stage Dockerfile for the Spring Boot app | DockerHub account to publish |
| Containers | Docker Compose | Planned | Runs app + MySQL together with one command | none |
| Containers | Podman | Optional | Same image can be run with Podman; a short demo only | confirm with professor |
| Orchestration | Docker Swarm / Kubernetes | Optional | Criterion #3 says "suitable for orchestration". A minimal manifest may be enough | **ask professor** how far to go |
| CI/CD | GitHub Workflows | **Core** (#1, #8) | `.github/workflows/ci.yml` | GitHub repository |
| Testing | JUnit 5 | **Core** (#4) | Unit and integration tests | none |
| Testing | Mockito | Planned | Isolate the service layer from the database in unit tests | none |
| Testing | JaCoCo | **Core** (#5) | Coverage report in Maven and CI | none |
| Testing | Codecov | Planned | Upload JaCoCo report; badge in README | Codecov account/token (check lab PDF) |
| Testing | PiTest | **Core** (#6) | Mutation testing of the service layer | none |
| Performance | JMH | **Core** (#7) | Micro-benchmarks of demanding logic (pricing, stock allocation, report aggregation) | none |
| Performance | JU2JMH | Planned (check lab PDF) | Generate JMH benchmarks from existing JUnit tests | none |
| Performance | AMBER | Planned (check lab PDF) | Detect performance changes between versions in CI | none |
| Formal methods | JML | **Core** (#2) | Specifications on core methods (stock, price, order total) | none |
| Formal methods | OpenJML | **Core** (#2) | Static verification and runtime assertion checking of those methods | OpenJML download (blocked in AI workspace) |
| Security | GitGuardian | **Core** (#9) | Secret scanning of the repo/CI | GitGuardian account and API key |
| Security | Snyk | **Core** (#9) | Dependency vulnerability scan | Snyk account and token |
| Security | SonarQube Cloud | **Core** (#9) | Code quality and security analysis | SonarQube Cloud account, project, token |
| Vulnerability technique | Code review | Planned | Pull-request reviews with a written checklist; recorded in `docs/` | teammates (when they join) |
| Vulnerability technique | Static analysis | Core | SonarQube + OpenJML | see above |
| Vulnerability technique | Dynamic analysis | Core (#10) | OWASP ZAP against the running container | Docker or local run |
| Vulnerability technique | Fuzzing | Planned (check lab PDF) | Fuzz input-handling code (parsers/validators); fuzzer to match the lab | none |
| Vulnerability technique | Security testing | Planned | Automated tests for login, roles, injection and input validation | none |
| Vulnerability technique | Vulnerability scanning | Core (#10) | Snyk + ZAP, results written up in `docs/` | see above |
| Change history | Git log analysis | Planned (slides: "related change history") | Authors, churn and hotspots of the legacy repo and of the new repo | none |

## Open questions for the professor

1. How far should orchestration go (Docker Compose only, or also Kubernetes/Swarm)?
2. Is a Podman demonstration expected?
3. Which fuzzer was shown in the lab?
4. Are Codecov, JU2JMH and AMBER expected as separate graded tools?
