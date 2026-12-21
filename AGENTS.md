# AGENTS.md

- The check is `./mvnw verify`; it passes before you say you're done. It needs Docker: the tests start Postgres with Testcontainers.
- Run the app with `./mvnw spring-boot:test-run` (Postgres in a container), on http://localhost:8080: the API is `/api/notes`, the page is `/`.
- Follow `CODING_STANDARDS.md`, including its commit convention.
