# Java Backend Frameworks with PostgreSQL

B08 Java Backend Frameworks + A05 PostgreSQL, SQL and Persistence in Java.

Assigned pair: Rana Betül Karahan (72546), Eyüp Ensar Demirel (74062).

## Status on 3 December 2026

The Spring Boot/PostgreSQL demonstration is implemented and locally verified. Six integration tests and 13 real browser HTTP checks passed. The presentation includes full narration and a 120-minute rehearsal plan, including live work. A 2:01:02 slide-and-narration video has been encoded and verified. YouTube upload, public Java deployment, the partner’s presentation repository and Platon submission remain pending. Partner implementation and reciprocal PRs must be completed by the actual partner; team identifiers do not claim those contributions happened.

This is the presentation example and a potential starting point for the separate semester project. It is not the previously submitted basic assignment and does not replace the two advanced laboratory repositories.

## Published presentation files

Repository: https://github.com/vistula-team-project-72546/presentation-b08-a05

Editable PowerPoint: [presentation.pptx](presentation.pptx), 74 slides with full speaker notes. The 2:01:02 video has been encoded with disclosed synthetic narration and real verification screenshots. Its YouTube link will be added only after successful upload. This recording is prepared with Rana 72546 using disclosed synthetic narration; no partner implementation or narration is claimed.

## Reproduce the demonstration

Prerequisites: a full Java 21 JDK, Maven 3.9.x, and Internet access for the first dependency download. Tested with Java 21.0.13, Maven 3.9.11, Spring Boot 3.5.16 and PostgreSQL 17.12. The test binary launcher needs a supported OS/architecture and cannot run PostgreSQL as root. The test library downloads native PostgreSQL binaries through Maven.

```bash
cd examples/backend
mvn verify
mvn test-compile exec:java -Dexec.mainClass=pl.vistula.tasks.DemoLauncher -Dexec.classpathScope=test
```

Open http://127.0.0.1:8080/ and http://127.0.0.1:8080/api-checks.html. The launcher starts a real PostgreSQL server and keeps demonstration data in `.demo-postgres` under the current directory. Stop it with Ctrl+C. Start again from the same directory to reuse that database. The automated test database is separate and disposable.

The API console creates a temporary verification task, performs success and failure requests, then deletes that task. It does not erase existing tasks.

## Use an existing PostgreSQL server

Create a separate empty demonstration database. Supply credentials only through environment variables. `.env.example` documents the variables; Spring does not automatically load a `.env` file. Export them in your shell or configure the hosting platform.

```bash
cd examples/backend
export DB_URL='jdbc:postgresql://localhost:5432/vistula_tasks'
export DB_USER='your_database_user'
export DB_PASSWORD='your_database_password'
mvn package
java -jar target/tasks-postgresql-1.0.0.jar
```

Flyway applies `V1__task_categories.sql` automatically. Do not separately execute `examples/database/schema.sql` against the same initialized database. That file is a reference copy. Use the managed database provider's documented TLS settings when connecting remotely.

## Architecture

Static browser GUI → Spring MVC controller → transactional service → JdbcTemplate repository → PostgreSQL.

`categories` has one-to-many `tasks`; each task has one-to-many `task_events`. Required titles, unique category names, foreign keys and nonnegative versions are enforced in the schema. `tasks.category_id` is indexed. Events are deleted with their task and are not an immutable audit log.

Task updates match both ID and version. A stale write returns 409. Task creation and event insertion share a transaction. The batch move use case rolls back all earlier moves and events when a later item fails.

## Files

- `examples/backend`: runnable Java application and tests
- `examples/database`: migration reference and query exercises
- `doc`: actual browser screenshots, test report and verification details
- `presentation`: editable slide content, complete speaker script, run of show and practice questions
- `CHECKLIST_TR.md`: assignment deadlines, owners and outstanding delivery steps
- `SOURCES.md`: primary technical and course sources
- `CONTRIBUTIONS.md`: truthful ownership and partner handoff

## API

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/info` | Application name, version and assigned student IDs |
| GET | `/api/health` | Check a real database query |
| GET, POST | `/api/categories` | List or create categories |
| GET | `/api/tasks?categoryId=1&completed=false` | Optional combined filters |
| GET | `/api/tasks/{id}` | Find a task |
| POST | `/api/tasks` | Create, 201 and Location |
| PUT | `/api/tasks/{id}` | Update full editable fields using the current version |
| DELETE | `/api/tasks/{id}` | Delete, 204 |
| GET | `/api/tasks/statistics` | Dynamic totals and category statistics |
| GET | `/api/tasks/{id}/events` | Existing task's action history |
| POST | `/api/tasks/move` | Atomically move a batch to another category |

Use identifiers returned by the API, rather than assuming a category or task has ID 1. See `doc/API_EXAMPLES.md`.

## Limits

No authentication or authorization is implemented. Use fictional demonstration data only. There is no pagination, load benchmark, immutable auditing or production availability claim. Local preview is not public hosting. Docker deployment configuration is provided as a starting point and has not been built in this environment, which has no Docker engine.

## Presentation submission

Each student needs their own complete public presentation repository. Both copies must include the same video URL and editable PPTX URL in the README. Those links are intentionally not invented here: add them after actual publication and verify that they open without your private session. The shared recording must be measured and meet the advanced 120-minute requirement. Each student submits their own repository, shared video and editable PowerPoint links individually in Platon.
