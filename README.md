# agent-modes-test-maven

A test repo for agent-modes (running OpenCode in sandboxes): a slim Spring Boot app (Flyway, JPA, a REST endpoint, a static page, Postgres in Testcontainers), built with Maven, to try its sandbox modes and factory on, so real projects stay clean. [agent-modes-test-gradle](https://github.com/frehen/agent-modes-test-gradle) is the same app built with Gradle.

**It may be reset at any time**: `main` is force-reset to the `baseline` tag, and issues, branches and PRs are deleted. Don't keep work here.

## Use

JDK 25 and Docker (the wrapper fetches Maven).

```sh
./mvnw verify                # compile and test; the tests start Postgres with Testcontainers
./mvnw spring-boot:test-run  # the app with Postgres in a container, on http://localhost:8080
```

Turn on the commit hooks (`.githooks/`: `pre-commit` compiles the code and tests, `commit-msg` enforces Conventional Commits) once per clone:

```sh
git config core.hooksPath .githooks
```

## License

MIT
