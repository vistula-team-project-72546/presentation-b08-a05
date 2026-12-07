# Java Backends and Database Basics — 40-Minute Presentation

**Selected topic: B08 — Java Backend Frameworks (basic track).** PostgreSQL, SQL and Java persistence fundamentals from A05 support the task-manager example. This is a basic theoretical presentation; the archived advanced material is supplementary.

## Team

- **Rana Betül Karahan (72546)** — GitHub: [vistula-team-project-72546](https://github.com/vistula-team-project-72546)
- **Eyüp Ensar Demirel (74062)** — GitHub: [EyupEnsarDemirel74062](https://github.com/EyupEnsarDemirel74062)

## Selected presentation version

The selected version contains **31 slides** and measures **40:11.853**, approximately **40 minutes 12 seconds**. The editable PowerPoint contains the complete English narration in native speaker notes. The recording uses AI-generated English narration, as disclosed on the opening slide and in the narration.

## Presentation links

- Student repository: https://github.com/vistula-team-project-72546/presentation-b08-a05
- Shared YouTube recording: https://youtu.be/XQOb65Zfcd8
- Editable PowerPoint: https://github.com/vistula-team-project-72546/presentation-b08-a05/blob/main/basic/presentation.pptx

## Learning objectives

After watching, the viewer should be able to:

- Trace a request from the browser through a Java backend to PostgreSQL.
- Describe Spring Boot, Quarkus, Micronaut and Javalin at an introductory level and explain their different programming approaches.
- Explain routing, dependency injection, controller/service/repository responsibilities, HTTP methods, JSON and validation.
- Identify primary and foreign keys, explain a one-to-many relationship, and read simple SELECT and JOIN queries.
- Distinguish JDBC-oriented data access from JPA and explain a small task-creation workflow.

## Contents and timestamps

| Time | Section |
|---|---|
| 00:00 | Introduction, route and task-manager example |
| 03:51 | Browser, backend, database and requests |
| 06:17 | Framework concepts and four Java framework choices |
| 10:27 | Spring Boot, application layers and routing |
| 16:55 | Dependency injection, HTTP, JSON, status codes and validation |
| 23:29 | Tables, primary keys, foreign keys and relationships |
| 28:17 | SELECT, JOIN and JDBC/JPA |
| 32:13 | Task-creation walkthrough, persistence and testing |
| 36:07 | Common mistakes, understanding questions and references |

See [all 31 chapter positions](basic/VIDEO_CHAPTERS.md) for the detailed outline.

## English materials and references

- [Full English narration and slide references](basic/Speaker_Notes_English.md)
- [Editable slide content](basic/slides.json)
- [Primary technical references](basic/SOURCES.md)
- [Measured video metadata](basic/VIDEO_VERIFICATION.json)
- [Spring MVC controllers](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html)
- [Spring dependency injection](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html)
- [PostgreSQL constraints](https://www.postgresql.org/docs/17/ddl-constraints.html)
- [PostgreSQL joins](https://www.postgresql.org/docs/17/tutorial-join.html)

## Scope

The presentation covers Java backend framework concepts, routing, JSON, dependency injection and a simple REST handler, with an introductory comparison of Spring Boot, Quarkus, Micronaut and Javalin. The task-manager example connects these concepts to PostgreSQL tables, related records and simple queries. Small code fragments are illustrative. No framework performance ranking is claimed.

## AI assistance and actual contributions

| Work area | Contributor |
|---|---|
| Presentation coordination and AI-assisted material preparation | Rana Betül Karahan (72546) |
| PowerPoint, full English speaker notes and synthetic narration alignment | Rana Betül Karahan (72546), with AI assistance |
| GitHub publication, repository organisation and submission-link documentation | Rana Betül Karahan (72546) |
| Shared recording upload and YouTube publication | Eyüp Ensar Demirel (74062) |

Both students should understand the full presentation and prepare independently for individual questions.

## Optional Java/PostgreSQL example

The source under examples/ is supplementary to the basic recording. It includes a Spring Boot REST API, browser interface, schema, seed data and automated tests. The selected recording explains illustrative code and does not claim a public deployment.

Prerequisites: **JDK 21**, **Maven 3** and network access to Maven dependencies. The pom.xml pins Spring Boot 3.5.16, embedded-postgres 2.2.0 and PostgreSQL test binaries 17.12.0. Embedded PostgreSQL must run as an ordinary non-root OS user on a supported platform.

From the repository root:

```bash
cd examples/backend
mvn clean verify
mvn -Dexec.mainClass=pl.vistula.tasks.DemoLauncher -Dexec.classpathScope=test test-compile exec:java
```

Open http://127.0.0.1:8080/ for the interface and http://127.0.0.1:8080/api-checks.html for the HTTP checks. DemoLauncher stores its demonstration database in .demo-postgres and retains it across restarts. Flyway applies the submitted migration and inserts fictional categories and a sample task. The isolated test database is separate.

For an existing PostgreSQL database, set DB_URL to its JDBC URL, DB_USER and DB_PASSWORD to your local credentials, and optionally PORT and SERVER_ADDRESS. Then run `mvn spring-boot:run`. The .env.example file documents variable names; export variables in the process environment or configure them in your IDE. Spring Boot does not load that file automatically. Do not manually apply schema.sql in addition to the Flyway migration on the same database.

- [Database schema and sample data](examples/database/schema.sql)
- [Additional SQL examples](examples/database/queries.sql)
- [HTTP requests and expected responses](doc/API_EXAMPLES.md)
- [Recorded test evidence and screenshots](doc/VERIFICATION.md)
- [Deployment preparation and limitations](doc/DEPLOYMENT.md)

## Submission checklist

**Deadline: 9 December 2026, 23:59 Warsaw time.** Each student must submit their own repository URL, the shared YouTube URL and the editable PowerPoint URL individually in the designated Platon assignment. All three links must be present in their own README.

- Rana's shared materials, presentation links and contribution record are published here.
- Eyüp must publish a complete copy under his own course GitHub account, retaining the contribution history, and update the student repository and PowerPoint URLs to point to his own copy.
- Eyüp's complete repository copy and both individual Platon submissions remain to be confirmed.
- Both students' IDs must remain visible on the title slide, in the recording and in each README.

## Archived advanced version

- [Previous 74-slide PowerPoint](presentation.pptx)
- [Previous presentation source and notes](presentation/)

Use the links under **Presentation links** for the selected 40-minute version. The basic recording corresponds to the 40-minute presentation track; the advanced track requires at least 120 minutes and its additional practical evidence.
