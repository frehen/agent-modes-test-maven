# Coding standards

## Code

- Java 25, no Lombok, no Kotlin. Records for data carriers (request bodies, values).
- Spring Boot: constructor injection, no field injection in production code. Controllers stay thin and talk to repositories or a service.
- The schema is Flyway's (`src/main/resources/db/migration`): a change is a new `V<n>__<what>.sql`; never edit a migration that is on `main`. Hibernate only validates (`ddl-auto=validate`).
- No new dependencies unless the task needs one.

## Tests

- Repository tests: `@DataJpaTest` against Postgres from Testcontainers (`TestcontainersConfiguration`, `@ServiceConnection`), never an in-memory database.
- Web tests: `@WebMvcTest` with `MockMvcTester` and the repository mocked (`@MockitoBean`).
- Test names say the behaviour (`listsNotes`, not `test1`). AssertJ for assertions.
- The check (see `AGENTS.md`) passes before every push. It needs Docker.

## Commits

[Conventional Commits](https://www.conventionalcommits.org/): `<type>[(scope)][!]: <subject>`.

- Types: `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`.
- The subject is in the imperative, lower case, without a full stop, and the whole first line is at most 72 characters.
- One logical change per commit.

`.githooks/commit-msg` enforces the format, and `.githooks/pre-commit` compiles the code and tests (see the README to turn them on).
