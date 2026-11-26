# Phase 1 Verification: Local Build and Run

**Verified by:** Muhammad Hadi, on his own computer (reported results, 2026-11-26).
**Not yet verified:** the same build in GitHub Actions (CI). This is done after the first push.

| Check | Result | How it was checked |
|---|---|---|
| Java version | 17.0.21 | `java -version` |
| Maven | 3.10.2 | `mvn -version` |
| Build and tests | `BUILD SUCCESS` | `mvn verify` |
| Application start | Started successfully on port 8080 | `mvn spring-boot:run` |
| HTTP check | `/api/ping` returned `pong` | Browser, `http://localhost:8080/api/ping` |

## Notes
- The exact number of tests run was not recorded by the student. Phase 1 contains one test (`PingControllerTest`).
- Maven 3.10.2 is newer than the Maven 3.9 that the CI runner and README mention. The build passed with it, so no change is needed.
- Evaluation criterion #1 ("buildable in CI/CD and locally"): **local part satisfied for the Phase 1 skeleton; CI part pending.**
