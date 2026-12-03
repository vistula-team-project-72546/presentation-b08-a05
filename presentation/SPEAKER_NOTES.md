# Full narration

Synthetic narration prepared with Rana 72546. Assigned partner ID 74062 is identification, not an authorship claim.

## 1. Java backends with PostgreSQL

This presentation was prepared with AI assistance for Rana Betül Karahan, student 72546. The assigned pair also includes Eyüp Ensar Demirel, student 74062; no implementation or speaking contribution by him is claimed in this recording. The narration is synthetic and does not imitate either student. Welcome. This presentation combines B08, Java Backend Frameworks, with A05, PostgreSQL, SQL and Persistence in Java. Our running example is a task manager. We will follow a request from a browser through a Spring controller and service into PostgreSQL, then back as JSON. We will also deliberately send invalid requests and stale updates. A useful application must behave correctly when something goes wrong, not only when the happy path works. The repository contains the exact application, migration, SQL queries and tests used in the demonstration. The presentation names our assigned team; the contribution record must separately identify who actually implemented and reviewed each change. The planned workshop is 120 minutes, including the live demonstrations and exercises described in the notes. That plan does not itself prove a recording has reached the required duration.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 2. A 120-minute workshop

Here is the route through the workshop. We begin with the purpose of a Java backend framework and compare four framework families without pretending that one is universally fastest. We then design categories, tasks and task events as related tables. After that, we inspect parameterized SQL, transactions and optimistic concurrency. Finally, we run the application, verify the API, discuss deployment and practise explaining a change independently. The agenda allocates time for actual work at the keyboard: typing SQL, reading real responses and explaining why a failure is expected. When recording, include those demonstrations and explanations in the video. Do not replace missing material with long silent pauses, and verify the completed recording duration rather than reporting the planned duration as an achieved result.

Sources:
- https://vistula.devlabs.pl/grading/?doc=student-assessment-requirements | https://vistula.devlabs.pl/grading/?doc=presentation-repository-guide
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 3. What we will prove

These four claims guide the demonstration. First, every task has a valid category, enforced by a foreign key rather than only by a dropdown. Second, an update includes the version that the client read. If another client already changed that version, the server rejects the stale request. Third, moving several tasks is one transaction. If a later task does not exist, earlier moves in that batch must be rolled back. Fourth, the task list and statistics are calculated from PostgreSQL data. A number typed into a slide is not evidence that an API works. For each claim we will identify the relevant code, the database rule and a test or observable response. This also gives us a practical checklist for a demonstration or individual defence.

Sources:
- https://vistula.devlabs.pl/grading/?doc=student-assessment-requirements | https://vistula.devlabs.pl/grading/?doc=presentation-repository-guide
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 4. A backend coordinates application rules

The browser controls presentation and interaction. The backend provides a stable HTTP contract and coordinates application rules. PostgreSQL stores the data and enforces relational constraints. The backend is more than a place to hide a database password. It decides which operation is allowed, what counts as a valid request, where a transaction begins and how a failure should be represented. Our sample has no user authentication, so it is a classroom demonstration using fictional data. It should not be described as a production service for private tasks. A framework supplies common mechanisms such as request routing and dependency injection, but the developer still has to choose the rules. Framework defaults cannot decide whether deleting a category should delete its tasks or reject the operation.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 5. Four Java framework choices

Spring Boot assembles a Spring application with conventions, starters and auto-configuration. Quarkus moves substantial work into its build process and supports a broad extension ecosystem. Micronaut generates dependency-injection information at compilation instead of relying on the same runtime model as traditional reflective containers. Javalin offers a comparatively small routing API and leaves more assembly decisions to the developer. These are differences in programming model and ecosystem, not a benchmark result. We have not measured startup time or memory for four equivalent applications, so we should not rank them by invented numbers. For this demonstration, Spring Boot makes transaction management, validation, JDBC integration and integration testing straightforward within one familiar project structure. The alternatives remain reasonable choices when their tradeoffs fit the application and team.

Sources:
- https://quarkus.io/guides/rest-json/ | https://docs.micronaut.io/5.2.x/core/ | https://javalin.io/documentation

## 6. Why this example uses Spring Boot

Our choice is about the teaching objective. We want SQL and transaction boundaries to remain visible. JdbcTemplate removes repetitive connection and result handling while leaving the SQL in the repository class. Flyway applies the schema as a versioned migration, which means another developer can build the same database structure from the repository. Spring Boot serves the static browser interface and the REST API from the same origin. This avoids an unnecessary cross-origin configuration problem during the local demonstration. The integration tests use an actual PostgreSQL process, not an in-memory substitute that might accept different SQL. None of these choices makes the application automatically secure or scalable. They give us a small, reproducible system in which the important behaviour is easy to inspect and explain.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 7. The application has four boundaries

Read the architecture from left to right. The browser sends JSON over HTTP. The controller binds that request to an input model and maps the operation to an endpoint. The service coordinates rules and transactions. The repository executes parameterized SQL through JdbcTemplate. PostgreSQL applies constraints and returns rows. The arrows describe dependencies and calls; they are not four separate deployed services. All Java components run in one process. Keeping them separate in code makes their responsibilities clearer and helps us test failure behaviour. During the demonstration, open TaskController, TaskService and TaskRepository together. Follow the create operation across those three files and identify exactly where validation, event insertion and response construction occur.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 8. An HTTP request becomes a Java call

An HTTP method communicates the intended kind of operation. The path identifies a resource or collection. Query parameters narrow a collection, while the JSON body carries structured input for creation and updates. Spring maps a matching route to a controller method, binds input values and serializes the result as JSON. Our update contract uses PUT for the complete editable task fields, including the current version. This is an application contract: a client must send the fields that the server requires. JSON is not a replacement for HTTP. It is the format of a request or response body. Likewise, a successful TCP connection does not mean the operation succeeded. We must inspect the HTTP status code and response together.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 9. Constructor injection makes dependencies explicit

Dependency injection means a component receives its dependencies instead of constructing all of them internally. TaskService declares a constructor parameter of type TaskRepository. Spring creates the repository and supplies it to the service. This makes the dependency visible in the class signature. It also avoids scattering database setup across business methods. Constructor injection does not remove coupling entirely: the service still depends on the repository contract. The useful question is whether that dependency is clear and appropriate. In this example, the service does not know how to open a JDBC connection, and the repository does not decide which HTTP status should represent a stale update. Read the constructor in the actual source and explain what would fail at application startup if its required component could not be created.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 10. A transaction belongs around a use case

A create request performs more than one database statement. It inserts the task, adds a CREATED event and reads the resulting task. Treating every statement as an independent operation could leave a task without its expected history event if the second insert failed. The service marks the use case as transactional so the statements share one transaction. In the normal Spring proxy model, the call must reach the transactional method through the managed component. Calling one annotated method directly from another method on the same instance is a common source of confusion because it can bypass the proxy. Our controller calls the public service method. During the code walkthrough, identify that external call path instead of assuming that adding an annotation anywhere guarantees the intended behaviour.

Sources:
- https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 11. One category can contain many tasks

We store category names once, in categories, and reference the category identifier from each task. This is a one-to-many relationship: one category may have many tasks, while every task belongs to one category in this model. Task events form a second one-to-many relationship. An event refers to one existing task and records an action and timestamp. The foreign keys protect those references when data is changed through any client, not only through our browser. The model deliberately does not support a task in several categories. That would require a junction table and a different API contract. Explain the business meaning of the cardinality before drawing a relationship. A database diagram is useful only when its rules match what the application is supposed to allow.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 12. Identifiers are different from names

A primary key uniquely identifies a row. A category name is useful to humans, but it may change. Using an automatically generated numeric identifier lets a category be renamed without replacing references in every task. A UNIQUE constraint on the category name prevents two exactly equal stored names. It does not automatically implement every possible business interpretation of equality: case sensitivity, whitespace and locale may need a deliberate policy. Our input validation rejects blank names, and the database also checks nonblank text. The identifier and the uniqueness rule solve different problems. An identity sequence may contain gaps after failed transactions, so a missing number does not prove that a row was deleted or that data is corrupt.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 13. A task has explicit constraints

The task schema records the rules that must remain true even if a future client contains a bug. The title must be present and nonblank. The category identifier must refer to an existing category. Completion is a Boolean with a default of false. The version is a nonnegative integer used by our update contract. A database default is applied when an insert omits that value; it is not a substitute for validating an explicitly supplied value. The Java input model also checks length and required values so a client can receive a useful error before a constraint violation reaches PostgreSQL. Repeating essential rules at the API boundary and in the database serves different purposes: understandable feedback and durable data integrity.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 14. Choose deletion behaviour deliberately

Our category foreign key uses the database's normal restrictive behaviour, so a referenced category cannot be removed while tasks still point to it. The application does not currently expose category deletion. Task events use ON DELETE CASCADE: deleting a task removes its dependent events. This is convenient for a demonstration and prevents orphan rows, but it has a consequence. The event table must not be marketed as an immutable compliance audit log. Its records do not survive task deletion. If a real system needed a permanent audit trail, we would define retention, access controls and an event representation that survives deletion of the business record. A cascade is neither automatically good nor bad; it is a concrete policy that must match the use case.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 15. Migrations reproduce the database structure

A versioned migration turns database setup into a reproducible part of the application. On startup, Flyway checks its history table and applies migrations that have not yet been applied. Our first migration creates the related tables, indexes and small demonstration dataset. Once a migration has been applied to a shared database, changing its contents can cause checksum problems and make environments disagree. Add a new migration for a schema evolution instead. Do not initialize the same application database through several unrelated mechanisms and hope the order works. In this project, Flyway is the application initialization path. The separate schema.sql copy is documentation of the migration, not a second automatic Spring initialization script.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 16. JOIN reconstructs related information

A normalized schema avoids repeating the category name in every task row. A joined query reconstructs the useful application view by matching tasks.category_id to categories.id. The browser receives a task with its category information instead of making a separate request for every label. Because category_id is required and protected by a foreign key, an inner join is appropriate for this list. If the relationship were optional, we would reconsider the join and the JSON contract. Read the join condition carefully: omitting it or joining the wrong columns may produce duplicate or unrelated rows. During the SQL exercise, add a second task in one category and confirm that the result contains two task rows with the same category name.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 17. Combine filters in the database

Our endpoint accepts an optional category identifier and an optional completion value. When both are supplied, both conditions must be true. This lets a client request incomplete university tasks directly. Filtering in SQL avoids returning every record and relying on the browser to hide unwanted ones. It also gives every client the same semantics. A query parameter is untrusted input. Validate its type and bind the resulting value to the SQL statement. Do not concatenate it into a SQL expression. In the demonstration, create a completed and an incomplete task, request categoryId together with completed=false, and explain why only the expected row remains. Then remove one parameter and compare the broader result.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 18. LEFT JOIN keeps empty categories visible

For category statistics, categories with zero tasks should still appear. We therefore start from categories and use a left join to tasks. COUNT of the task identifier counts actual matching tasks. COUNT star would count the placeholder joined row for an empty category and incorrectly report one. PostgreSQL FILTER lets us count completed tasks within the aggregate. The service sums category totals and handles the zero-total case before calculating a percentage. That prevents division by zero and avoids displaying an undefined value. Test an empty database or an unused category as well as a busy one. Statistics often look correct with a normal dataset while hiding an error in the empty case.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 19. An index is a tradeoff

An index provides another way to locate matching rows. We add an index on tasks.category_id because category filtering and joins are important access patterns. That does not guarantee that every query will use it. PostgreSQL compares available plans using estimates. For a very small demonstration table, reading the whole table can be cheaper than using an index. An index also occupies space and has to be maintained during writes. More indexes are not automatically better. Explain the query pattern before proposing an index, then inspect an execution plan with realistic data. Avoid claiming a speed improvement based only on the existence of an index or on one tiny local run.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 20. EXPLAIN describes a plan

EXPLAIN shows the plan PostgreSQL expects to use. It helps us see scan types, join strategies and row estimates. EXPLAIN ANALYZE executes the statement and reports observed behaviour, so it must be used carefully with statements that modify data. The cost numbers are planner units, not elapsed milliseconds. A plan for our seed dataset is useful for learning the output, but it is not a production benchmark. During the exercise, compare a category filter before and after adding many temporary tasks in a transaction. Discuss why row estimates and selectivity affect the plan. Roll back the temporary data afterwards. A fair performance conclusion requires controlled conditions and a dataset that represents the intended workload.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/using-explain.html

## 21. JDBC and JPA expose different abstractions

JDBC is the standard Java database connectivity API. JdbcTemplate builds on JDBC and reduces repetitive resource handling. We still write SQL and map result rows explicitly. JPA describes an object-relational persistence model; implementations such as Hibernate manage entity state and translate many operations into SQL. JPA can simplify common entity operations, but developers still need to understand generated queries, relationship loading and transaction boundaries. It does not make database performance or consistency irrelevant. Our choice of JdbcTemplate keeps joins and version conditions directly visible for this workshop. A different project may benefit from JPA. The important comparison is the application's needs and the team's ability to reason about the resulting database operations.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 22. Bind values instead of building SQL strings

Prepared parameter binding separates the SQL statement from the values supplied by the user. A title containing an apostrophe should be stored as text rather than accidentally changing SQL syntax. JdbcTemplate methods accept the statement and its parameter values separately. This does not make every query design safe: dynamic column names and sort expressions still need explicit allowlists because they are SQL structure rather than ordinary bound values. Our repository controls the available query fragments and binds values for filters and updates. During the source walkthrough, locate the question-mark placeholders and identify their corresponding arguments. Then create a task with a quoted title and confirm that it is returned unchanged.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 23. A pool reuses database connections

Opening a database connection has a cost. A connection pool keeps a bounded set available for reuse. Our configuration sets the maximum pool size to five, which is an explicit classroom configuration rather than a universal tuning recommendation. Increasing the pool size can increase load on the database; it does not automatically increase useful throughput. A transaction that performs slow external work while holding a connection can reduce capacity for other requests. Keep transaction scopes focused on the required database operation. When diagnosing an unavailable application, distinguish an HTTP server that is running from a datasource that can actually execute a query. Our health endpoint checks the database rather than returning a hardcoded healthy string.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 24. A successful create returns 201

The create controller accepts a validated input object. The service verifies that the category exists, inserts the task and records a CREATED event. It then reads the stored task and returns it. The controller responds with 201 Created and a Location header identifying the new resource. A successful response should be sent only after the transactional call returns successfully. Validation is not a substitute for the foreign key because data may change between a check and a write. The database remains the final authority on relationship integrity. During the live demonstration, inspect both the status and the returned identifier, then issue a GET for that identifier and compare the values.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 25. A version detects stale edits

Imagine two browser windows read version zero of the same task. The first update matches the identifier and version zero, changes the title and increments the version to one. The second window still sends version zero. Its conditional UPDATE affects no row, so the service returns 409 Conflict instead of overwriting the first change. The client must refresh and decide how to reconcile the edits. This is optimistic concurrency: it assumes conflicts are uncommon and detects them when writing. It does not mean PostgreSQL has no locks internally. Our version column is an application mechanism implemented explicitly in SQL, not an automatic claim that all multi-step business rules are now protected.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 26. Atomic means all or nothing

The batch move endpoint is designed to expose a partial-failure scenario. The service first updates a valid task and writes a MOVED event. It then tries to load a deliberately nonexistent task. That raises an unchecked exception and the transaction is rolled back. After the failed request, the valid task must retain its old category and version, and its history must not contain a MOVED event from the failed batch. The response alone does not prove rollback. We verify the stored state with a separate request after the transaction has ended. Without the shared transaction, the first update could remain committed while the overall operation reported failure.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 27. Isolation is a separate consistency question

Atomicity answers whether one transaction is applied entirely. Isolation answers how concurrent transactions can interact. PostgreSQL normally uses Read Committed unless a different level is configured. Each statement observes a snapshot of committed data for that statement, so successive statements in one transaction may see newer commits from other transactions. Our conditional version update protects a specific lost-update case. It does not prove that every aggregate or cross-row rule is safe under concurrency. If a use case requires a consistent multi-query snapshot or a cross-row invariant, we must choose an appropriate approach, such as a different isolation level, explicit locking or a database constraint, and test the relevant conflict and retry behaviour.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 28. Errors are part of the API contract

An API is easier to use when failures are intentional and consistent. We return 400 for malformed or invalid input, 404 for a task that does not exist, and 409 for a stale update or conflicting uniqueness constraint. A generic unexpected failure remains a server error. Do not report every failure as 200 with an error sentence inside the body, because clients and monitoring tools then lose the meaning of the HTTP status. Conversely, do not expose SQL statements, credentials or internal stack traces in public responses. Inspect ApiErrors in the source to see how validation and database exceptions are mapped. Then compare a blank title request with a missing-task request and explain why the statuses differ.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html
- https://www.postgresql.org/docs/17/transaction-iso.html
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 29. Run the exact checked application

Switch to the terminal and open examples/backend. Show the Java version and Maven version, then run the documented test command. After it passes, run the DemoLauncher command from the README. This launcher uses the test dependency to start a real local PostgreSQL process with a persistent .demo-postgres directory. It is a convenient development path, not a managed public database. Wait for the Spring startup message, open the main page and confirm the database connection message. Explain that the JVM serves both the static page and API. If the port is occupied, stop the owned process or choose another documented port. Do not claim that a preview URL is the final public deployment. Record the actual commands and visible application state in the video.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 30. Create, edit and filter a real task

Use the browser to create a fictional task in University. Read the returned or displayed identifier rather than assuming it is one. Edit the title, mark it complete, and show that a completion filter changes the visible list. Add an incomplete task in another category and combine both filters. Explain which request the browser sends and why the server returns only matching rows. Refresh the browser to demonstrate that task data is not merely stored in a JavaScript array. Then stop and restart the local application using the same database directory and verify the data remains. A page refresh alone proves server storage, while a restart gives stronger evidence about persistence across application lifetimes. Remove only the temporary records created for this demonstration.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 31. Inspect the actual HTTP verification

Open api-checks.html and click Run verification. The page performs real HTTP requests against the running application and prints their responses. It is not a static screenshot of expected data. Walk through the create, read and update results before discussing the failure cases. The check uses actual category identifiers returned by the API and captures the created task identifier for later requests. This avoids assuming that an identity sequence starts at a particular number. At the end it deletes its temporary task and confirms that a subsequent lookup returns 404. Explain why a useful verification tool must also clean up its own test data and must not silently delete unrelated records.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 32. Observe a rejected stale update

Pause at the stale-update result in the verification console. Identify the version read before the valid update and the incremented version returned after it. The stale request deliberately resends the old version. The expected response is 409 Conflict. Now read the task again and confirm that the newer title and version remain. Explain the conditional UPDATE in TaskRepository and connect the row count of zero to the service exception. A manual two-tab exercise is useful here: read the same task in two clients and repeat the sequence. Do not simply announce that optimistic locking works because a version column exists; the rejected write and preserved state are the evidence.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 33. Observe rollback after partial progress

Use the batch move result in the console. The request contains the temporary task identifier followed by a deliberately missing identifier. The valid task is processed first, so this is not just validation rejecting the whole request before any write begins. The later lookup fails. Re-read the valid task and compare its category and version to the values before the batch. Then inspect its events. CREATED and UPDATED should exist from the earlier successful operations, while a MOVED event from this failed batch should not. This checks rollback of both the business change and its associated history insert. Explain where the transaction starts and why the thrown exception causes the transaction to end without committing.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 34. Inspect statistics and invalid input

Continue through the statistics, invalid-input and deletion results. Confirm that completed plus incomplete equals total and that the percentage uses the current dataset. Do not present the numbers in this screenshot as permanent expected values, because the database is intentionally editable. Send a blank title and explain the 400 response. Delete the temporary verification task and observe 204 No Content. A response with no body is expected for this delete contract. A later GET returns 404 because the resource is gone. These checks cover several distinct behaviours: aggregation, validation, successful deletion and missing-resource handling. Read each response in context rather than treating every non-200 status as a test failure.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 35. Six tests protect important behaviour

The automated suite contains six integration tests. They exercise the assembled Spring application against a real PostgreSQL instance and use HTTP-level request handling through MockMvc. The tests cover CRUD and history, stale updates, batch rollback, combined filters and statistics, invalid input and empty statistics with public application information. These are behavioural checks, not tests that merely repeat method names. The report in doc/test-results.txt records the run performed for this package. Six passing tests do not mean the application has no bugs. They give evidence for the scenarios we specified. Authentication, large datasets and deployment infrastructure require additional work before any production claim would be justified.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 36. Test with the database you actually use

An in-memory substitute can be useful, but it may accept different SQL, implement types differently or handle constraints differently. Our repository uses PostgreSQL-specific aggregate syntax, so the integration suite starts PostgreSQL itself through an embedded-process library. Embedded here describes how the test starts and manages the process, not a different SQL engine. The binary version is pinned to 17.12 through the dependency configuration. This improves reproducibility, although operating-system support and download availability still matter. The test database is disposable and separate from the demonstration database. Never point a destructive integration suite at a personal or production database. Show the test setup and explain which process is started and how the application receives its connection URL.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 37. Investigate a failure by layer

Diagnosis is faster when we distinguish layers. If there is no HTTP response, first check whether the intended process is listening at the correct address and port. If HTTP responds with a server error, inspect the application log and datasource connection rather than changing the browser randomly. If the status is successful but the wrong rows are returned, inspect the query conditions and actual stored data. A 409 may be the correct outcome for a stale edit and should lead the client to refresh and reconcile. Avoid logging secrets while investigating. Reproduce one small failing request, state what you expected and compare it with the observed result. Then make a change that addresses that evidence and rerun the relevant test.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 38. Public hosting changes the configuration

A static hosting service can publish HTML and JavaScript but cannot run this Spring JVM process by itself. Public deployment therefore needs a JVM-capable application host and a persistent PostgreSQL service. The application should listen on the platform-provided port and an externally reachable bind address, while database credentials remain server-side environment variables. Use the host's supported TLS configuration for the database connection and HTTPS for the public application. The local embedded launcher is for development; public deployment should run the packaged application against the configured persistent database. At the time this package was prepared, local verification was complete and public deployment was still pending. Do not replace that status with a fabricated live URL.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 39. Keep secrets outside the repository

The repository contains an example environment file with variable names, not real passwords. A database password, privileged service key or private token must not be committed to a public repository or embedded in a browser bundle. The sample application intentionally uses fictional data and has no authentication. Before using it for private tasks, we would need authentication, authorization, appropriate deployment security and operational controls. Restricting the pool size or hiding a button does not provide authorization. The current health and information endpoints also need an appropriate exposure policy in a real deployment. State these limits directly. A smaller application with honest boundaries is more useful than one described as production-ready without evidence.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 40. A migration is also an operational change

Schema evolution affects existing data as well as source code. Adding a required column to a populated table may require a default, a backfill and a staged application change. A migration that succeeds on an empty test database can still fail against older real data. We should therefore test representative existing states and understand the rollback or recovery plan. Flyway records migration history; it does not make every SQL change automatically reversible. For this workshop, propose adding a task priority and discuss the order: define accepted values, migrate existing tasks, update the API and GUI, then add tests. Explain how an older application version would behave while the database and application are being updated.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 41. A reproducible repository is part of the result

A working laptop demonstration is not enough if another person cannot reproduce it. The repository needs the application source, migration, example configuration and exact commands. It also needs realistic request examples, test evidence and a clear statement of what remains incomplete. Screenshots help readers recognize the expected interface, but they do not replace runnable code or a required live deployment. Record the tested Java, Spring Boot and PostgreSQL versions. Include both student identifiers in the presentation materials while keeping the contribution record truthful. If a partner has not yet implemented or reviewed a change, label that action as pending instead of attributing generated work to them.

Sources:
- https://vistula.devlabs.pl/grading/?doc=student-assessment-requirements | https://vistula.devlabs.pl/grading/?doc=presentation-repository-guide
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 42. Pull Requests show review and ownership

The course asks for visible collaboration through Pull Requests. A useful PR has a concrete change, an explanation of its behaviour and relevant verification. The partner should read the diff, ask meaningful questions if necessary and merge after checking the result. Creating two accounts or changing an author name is not evidence of genuine partner work. For the advanced lab assignments, the task-manager statistics page and Java statistics endpoint must have the required reciprocal contribution history in the new repositories. Earlier basic-assignment PRs are not substitutes. At preparation time, those advanced reciprocal PRs remained outstanding. This slide is a workflow guide, not a claim that the missing collaboration has already happened.

Sources:
- https://vistula.devlabs.pl/grading/?doc=student-assessment-requirements | https://vistula.devlabs.pl/grading/?doc=presentation-repository-guide
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 43. Separate the three submission purposes

The advanced task-manager lab, Java REST extension, presentation and semester project have different submission requirements. For the advanced task manager, the assignment asks for the working application URL. For the Java REST extension, it asks for the new public GitHub repository link. The presentation requires each student's own complete presentation repository plus the shared video and editable PowerPoint links. The semester project uses its own shared repository and course requirements. Do not upload one old task-manager link everywhere and assume it covers every item. The checklist included in this package separates the deadlines and required evidence so we can verify each submission against the correct assignment.

Sources:
- https://vistula.devlabs.pl/grading/?doc=student-assessment-requirements | https://vistula.devlabs.pl/grading/?doc=presentation-repository-guide
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 44. Defence exercise: add a priority field

Now practise without an AI assistant. Add a priority field with a small documented set of accepted values. Start by explaining the schema change and how existing tasks will receive a valid value. Add a new migration instead of editing V1. Update the Java input and output models, repository statements and row mapping. Extend the browser form and ensure editing preserves the current version. Finally, add a test showing that a valid priority is saved and an invalid value is rejected. The purpose is to demonstrate that you understand the path from the interface to the database. If you cannot complete the change yet, identify the exact unfamiliar file or concept and practise that part before the individual assessment.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 45. Defence exercise: explain a failed batch

Without reading the narration, explain the failed batch move in your own words. Start from the request body and identify the controller method. Find the transactional service method and describe the loop order. Point to the successful update and event insertion for the valid task. Then identify the exception raised when the next task does not exist. Explain why both earlier writes are rolled back and why a later independent read is required to verify the result. Finally, discuss what could go wrong if the transaction annotation were removed or applied in a way that was never intercepted. This exercise tests reasoning about behaviour, not memorization of one annotation name.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 46. Demonstrate the foreign key directly

Open a SQL client against a separate disposable copy of the demonstration database. Begin a transaction and attempt to insert a task whose category identifier does not exist. PostgreSQL rejects the statement because of the foreign key. Explain that this failure happens even though we bypassed the browser and Java validation entirely. Roll back the failed transaction before continuing, because an error leaves a PostgreSQL transaction in an aborted state until it is rolled back. Then insert a task using a category identifier returned by a SELECT, verify the joined result and roll back again so the demonstration leaves no temporary data behind. Never perform this exercise against an unrelated shared database.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 47. Demonstrate the empty-category edge case

Create a uniquely named temporary category through the API. Read the statistics response and locate that category. It must appear with zero total and zero completed tasks. Explain why the LEFT JOIN preserves it even though there is no matching task. Now show the aggregate query and compare COUNT(t.id) with COUNT star conceptually: the joined placeholder row exists, but its task identifier is null. Do not change the live implementation to an incorrect count merely to make a demonstration fail. If using a disposable SQL transaction, run both query variants there and roll back the temporary data. This exercise demonstrates an edge case that a normal populated category would not reveal.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 48. Read the project before changing it

Let us work through the project as if we had just cloned it on a second computer. First open pom.xml. Identify the Java version, Spring Boot parent and the web, JDBC, validation, migration and PostgreSQL dependencies. Separate runtime dependencies from test dependencies. The embedded PostgreSQL library supports the local launcher and tests; the packaged production application normally connects to an externally configured database. Next open application.properties and identify the port, bind address, datasource variables and Flyway setting. Explain the difference between a default value and a secret supplied by the deployment environment. Now open Application.java. Its job is to start the Spring application, not to contain task business rules. Find TaskController, TaskService and TaskRepository and follow a single GET request. The controller receives an HTTP operation, the repository runs the joined query and the row mapper creates a task representation. Notice that this read does not need the same multi-write transaction as task creation. Finally, locate the static index page and its JavaScript. Those files call the backend rather than connecting directly to PostgreSQL. This reading order is a practical defence technique. It gives you a map before you edit unfamiliar code. If a question concerns a foreign key, go to the migration. If it concerns an HTTP status, follow the controller and exception handler. If it concerns which rows are returned, inspect the repository statement and its parameter values. Resist the temptation to change several layers before you can describe the existing path.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 49. Read the input model as a contract

Open Models.java and focus on TaskInput. The title must be nonblank and has a maximum length. Description may be absent, but its supplied length is limited. CategoryId must be present and positive. Completed is a Boolean object with a required-value constraint, so a missing field is distinguishable from false during validation. Version may be absent when creating a task, but an update requires it and rejects negative values. That last requirement is enforced in the service because creation and update currently use the same input record. Now compare TaskInput with Task. The output includes an identifier and category name, which are not arbitrary client-controlled creation fields. It also exposes the stored version so the client can participate in concurrency checking. This separation prevents a request body from being treated as an unrestricted database row. Consider three examples. A title containing only spaces fails the nonblank rule. A category identifier of zero fails the positive rule. A positive category identifier that does not exist passes the type and sign checks but fails the service relationship check. These are different validation stages. An HTTP client should receive a useful failure, while the database foreign key remains the final integrity rule. If we later split creation and update into separate records, we could express their distinct requirements more directly. That would be a design improvement, but it should preserve the current observable behaviour and have tests proving that valid creation still works and versionless updates still fail.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 50. A valid shape is not a valid relationship

Suppose the browser sends a task with categoryId equal to a very large positive number. JSON parsing succeeds and the positive-number constraint succeeds. Neither operation proves that a category with that identifier exists. The service checks the category and returns an invalid-request response if it cannot be found. This gives a clear application-level explanation. Why keep the foreign key as well? Because a database can have several clients, and state may change between a check and a write. Application validation is a useful first boundary, not the only authority. Consider a future administration tool that deletes categories. If it races with a task insert, the database must still prevent an orphaned reference. In our current schema, the referenced category cannot simply be removed while tasks point to it. Now contrast this with a misspelled category name supplied as free text on every task. That design permits inconsistent labels and makes renaming more expensive. A separate category table plus a required foreign key captures the intended rule more precisely. During your own explanation, use actual identifiers returned by the API rather than assuming one and two are permanent. Identity sequences can advance during failed operations or repeated demonstrations. The essential property is that the stored task references a category that exists, not that a particular category happens to have a small number. This distinction helps when debugging a test that works on a clean database but fails after another demonstration has created records.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 51. Walk through the joined row mapper

The repository's shared SELECT joins task rows to categories. The category name is selected with a category_name alias. The row mapper reads that alias and constructs a Task record containing categoryName. This is a small but important contract between SQL and Java. If we rename the alias without updating the mapper, the query may execute successfully while result mapping fails. If we remove the join, the mapper can no longer obtain the related label. Follow every selected column through the map method: identifier, title, description, completion, category identifier, category name and version. Check that the Java types match the schema and the JSON representation. The task identifier and version are long values, completion is Boolean state, and description is normalized to an empty string on insertion when it is absent. A mapper does not validate every business invariant; it translates an expected database row into the application representation. Schema constraints and service rules establish the valid state that it reads. Now imagine adding a priority column. A complete change needs more than placing a new input in the HTML form. The migration must create and populate the column, the input and output models must represent it, the INSERT and UPDATE statements must write it, and the SELECT and mapper must read it. A useful integration test creates a task with the new value and reads it through the API. That catches missing mapping work which a successful compilation alone would not reveal.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 52. Optional filters need ordered parameters

The list method starts with the shared SELECT and a harmless initial condition. It appends a category condition only when category is not null, and a completion condition only when completion is not null. Each time it appends a question-mark placeholder, it appends the corresponding value to the argument list. The order matters: a category identifier must bind to the category placeholder, and the Boolean must bind to the completion placeholder. A reversed argument list can produce a type error or incorrect behaviour. Also notice why the completion check uses null rather than a truth test. False is a meaningful requested filter: it asks for incomplete tasks. Treating false as absent would silently return both completed and incomplete tasks. Consider the four possible requests: no filters, category only, completion only, and both together. The integration suite should cover the combined case because testing each filter separately does not prove they compose correctly. The SQL fragments are controlled by the developer, while user values are bound separately. This pattern would need additional care if the client could choose a sort column. A column name is SQL structure and should be selected from an explicit allowlist, not accepted as arbitrary input. Finally, our list is not paginated. That is a documented limitation rather than an invisible claim that returning all rows is appropriate at any scale. A future pagination change would need a stable ordering and a defined request and response contract.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 53. Creation returns the database identifier

The insert method does not invent the next task identifier in Java. PostgreSQL generates it through the identity column, and INSERT RETURNING gives the new identifier back to the application. The service then records the CREATED event using that actual identifier. It finally reads the task through the normal joined query so the response includes the related category name and stored version. This is safer than calculating maximum identifier plus one, which can fail when concurrent requests create tasks. It is also clearer than assuming a sequence starts at one during a demonstration. The title is stripped of leading and trailing whitespace, and an absent description is normalized to an empty string. That is an explicit normalization rule in this sample. It does not mean all internal whitespace is removed or that titles become case-insensitive. Now think about the transaction boundary. If the event insert fails after the task insert, the service should not commit an incomplete create operation. The transaction covers both statements and the final read. An HTTP response indicating creation is produced only after that service call finishes successfully. During a defence, identify which component constructs the Location header and which component obtains the identifier. These are separate responsibilities. The database creates the identifier, the repository returns it, the service coordinates the use case, and the controller describes the created HTTP resource. A correct end-to-end explanation connects those responsibilities without putting all of them into one method.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 54. A category name conflict has a clear outcome

Category creation is a simpler write than task creation because it inserts one row and returns the generated identifier and name. The request model rejects a blank or excessively long name. The repository strips surrounding whitespace before insertion. The database UNIQUE constraint rejects an exactly equal stored category name. If two requests try to create the same name at nearly the same time, a prior application lookup would not be enough to guarantee uniqueness. The constraint resolves the conflict at the database boundary, and the exception handler maps the integrity violation to an intentional HTTP response. This is another reason to keep essential rules in the schema. Now consider what the rule does not promise. University and university may still be different values under the current chosen representation. Normalizing case or using a case-insensitive uniqueness rule would be a separate business decision. We should not quietly claim that the current application implements it. Likewise, trimming a name does not implement every possible Unicode normalization policy. In a small classroom application, the existing rule is adequate when it is described honestly. A stronger product requirement should lead to a deliberate schema and API change, followed by tests for the intended equality cases. During a live demonstration, create a uniquely named temporary category so you do not accidentally confuse a prior test run with a broken endpoint. If you demonstrate a duplicate, explain that the conflict is the expected successful protection of a rule.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 55. Two editors and one accepted version

Let us reason through optimistic concurrency using concrete values. Two clients read the same task at version zero. Client A changes the title to Review SQL and submits version zero. The UPDATE condition matches both the identifier and zero, so PostgreSQL changes the row and increments the version to one. Client B still has the old snapshot. It submits a different title with version zero. That condition no longer matches the stored row, so the repository reports that zero rows were updated. The service translates that result into a conflict and does not add an UPDATED event for a write that was not accepted. The client should fetch the current representation and present enough information for the user to reconcile the edit. Blindly changing the submitted version to one and retrying the old body would defeat the purpose by overwriting the newer state without a decision. A version column is not an edit timestamp. It is a token that changes when this application accepts an update. A timestamp could also be used in a carefully designed concurrency contract, but clock precision and comparison rules require care. Our integer version makes the condition easy to see in SQL and easy to assert in a test. It protects this resource-level lost-update scenario. It does not automatically make a separate calculation involving many tasks serializable, which is why we discuss transaction isolation as a distinct concept.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 56. A missing row and a stale row differ

Our update service begins by finding the task. If it does not exist at that point, the API reports a missing resource. It then verifies the category and requires a version before executing the conditional update. A row count of zero becomes a conflict. In a quiet classroom demonstration, this produces an intuitive distinction between missing resources and stale edits. Under concurrency, another transaction could delete or change the task after the initial read. We should therefore understand the zero-row result as a failed conditional write, not proof that the row still exists with a different version at the exact moment the response is sent. The database operation remains safe against overwriting a newer version because the condition is checked atomically by the update statement. This example shows why precise error semantics matter. A useful API can choose to return a conflict for a failed precondition even when concurrent deletion is possible, as long as that contract is understood. We should not promise a stronger instantaneous view of the database than we actually provide. If a future product requires a more specific distinction, we can design and test it deliberately. During a defence, explain both the normal user story and the concurrency limit. That is more convincing than saying that an initial SELECT somehow locks the row forever. In this application it does not request an explicit row lock merely by reading the task.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 57. History belongs to the accepted operation

Task events record successful application actions on a task that still exists. The create method writes CREATED, the update method writes UPDATED, and a successful batch move writes MOVED. These event inserts share the transaction with the corresponding task changes. That prevents a failed operation from leaving a misleading history entry behind. Conversely, if recording the event fails, the business change should not commit independently when the use case expects both together. The history endpoint first verifies that the task exists, then returns its events ordered by their identifiers. The timestamp is stored as a time-zone-aware PostgreSQL value and mapped to an offset-aware Java representation. This is useful for showing when actions occurred, but it is not a complete audit architecture. The event action is a short string, the application has no authenticated actor, and deleting the task cascades to its event rows. A real permanent audit requirement would need additional design decisions about actors, retained identifiers, access and tamper resistance. Do not equate any table named events with a compliance log. In the rollback demonstration, the absence of a MOVED event has a narrower meaning: the failed batch did not leave that transactional event in this database. The automated test verifies it alongside the unchanged task state. This paired assertion helps detect an implementation that rolls back one kind of record but accidentally writes another through a separate transaction or connection.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 58. Trace the batch move loop

Read the move method line by line. It validates that the destination category exists, creates a list for successful results, and loops over the supplied task identifiers. For each identifier it reads the task, constructs an update input that preserves the title, description and completion, and changes the category. It includes the task's current version in the conditional UPDATE. If that update does not affect one row, the service reports a concurrent change. After a successful update it inserts a MOVED event and reads the new representation into the result list. Only when every item succeeds does the method return normally. Because the method is transactional, a later failure rolls back the earlier writes. The in-memory result list may temporarily contain representations of changes that are later rolled back, but it is not returned as a successful response after an exception. The important authority is the committed database state. The request model limits the number of supplied identifiers to one hundred, which bounds this particular batch input. It does not prove that the endpoint has been load tested or that every larger workload should use the same approach. Also consider duplicate identifiers in one batch: the current implementation can process the same task more than once. Rejecting duplicates or defining idempotent semantics would be an additional contract decision. A defence answer should distinguish the behaviour implemented today from improvements we could make later.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 59. Verify rollback after the transaction ends

A test for rollback should establish a known initial state, perform the failing operation, and inspect state through a separate read after the transaction has ended. Our browser verification creates a temporary task, performs a valid update and remembers the category and version. It then sends a batch containing that valid task followed by a deliberately missing identifier, with a different destination category. The expected response is missing-resource failure. The following GET must still return the original category, accepted title and version. The history must retain the successful CREATED and UPDATED actions and contain no MOVED action from the failed batch. These assertions are stronger than merely checking for a 404 response. A broken implementation could return 404 after already committing the first move. It could also leave a stray event even if the task state was later restored. Both would violate the intended use case. The automated integration test uses the same behavioural reasoning. In the video, connect each assertion to a particular risk: partial business update, lost version state or misleading history. This makes the test readable as evidence rather than a collection of unexplained constants. Finally, clean up only the temporary task created by the verification. Repeated demonstrations should not erase the seeded task or another student's fictional data just to produce a convenient count.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 60. Compute statistics with an explicit empty case

The statistics service reads one aggregate row per category. It sums the total task counts and completed counts, then subtracts completed from total to obtain incomplete. The percentage is one hundred times completed divided by total, except that a zero total returns zero directly. That explicit branch prevents a division-by-zero or undefined output. The browser may format the resulting number to one decimal place, but formatting is not the same as the calculation. Suppose there are three tasks, one complete. The unrounded proportion is approximately one third; the display should not imply more precision than needed. Now suppose a category has no tasks. It should still be returned with zero counts because the aggregate query begins from categories and uses a left join. The service's totals therefore describe the task population represented by those category aggregates. Because every task has a valid required category, there are no orphaned tasks outside that relationship in the intended schema. A useful test checks internal identities such as completed plus incomplete equals total, while also checking the specific filtered dataset. Do not hardcode a screenshot's count as a permanent expectation for a shared editable demonstration database. The integration tests create controlled data, whereas a live run should compare the response with the actual current records. This distinction keeps a correct dynamic application from being labelled broken merely because someone created an additional task.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 61. An HTTP body may legitimately be empty

The API verification helper reads the response body as text and parses JSON only if content exists. This matters because a successful delete returns 204 with no representation. Calling response.json unconditionally on an empty body would produce a client-side parsing failure even though the server correctly performed the deletion. The verification displays the empty-body outcome explicitly rather than inventing an empty object. It then performs a GET for the deleted identifier and expects 404. That second request confirms that the resource is no longer returned by the API. In our schema, deleting a task also removes its events through the foreign key cascade. That is a real deletion policy, so demonstrations must use temporary fictional records. Now compare a transport error with an HTTP failure. Fetch can produce a response object for an HTTP 404; the client still needs to inspect the status. A network failure may reject the request before any HTTP response is available. The GUI should communicate these situations sensibly. The current verification helper is intentionally small, but its status expectations prevent a non-200 result from being mistaken for an unexplained crash. Read the expected status at each call site: creation, successful update, intentional conflict, intentional missing resource and deletion all have different correct outcomes.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 62. Browser state is not database state

A browser form contains a temporary snapshot of a task. Typing into an input does not save it to PostgreSQL. The save operation sends a request, waits for a successful response and refreshes the relevant displayed data. This distinction becomes especially important when an update fails. The interface should not announce that the task was saved while the database still contains the old values. Our API returns the stored representation after successful creation and update, including the version that the next edit should use. Refreshing the browser proves that the visible task can be fetched again from the server rather than merely surviving in a JavaScript variable. Restarting the application using the same database gives a separate check that data survives the Java process lifetime. Restarting a container without persistent database storage would be yet another operational question. These checks are related but not interchangeable. In a defence, say exactly which boundary your demonstration crossed. The local launcher keeps a database directory for the demonstration; the automated tests use their own disposable database. Do not point to a successful test run as evidence that the public hosting volume is configured correctly. That public deployment must be verified in its own environment. The same discipline applies to screenshots: a real image shows what was observed at capture time, while a later request is needed to establish the current state.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 63. Render user text as text

A task title is user-controlled data. If a browser inserts it into the page as raw HTML, a malicious or simply unusual title can change the document structure or execute unwanted markup behaviour. The frontend creates elements and sets textContent for displayed values. That causes a title containing angle brackets to appear as ordinary text rather than being interpreted as an HTML fragment. This is a specific rendering protection; it is not a complete security architecture. The application still needs appropriate server validation, authorization before handling private data, and careful handling of any future feature that intentionally displays rich content. The API verification page follows the same principle when it displays JSON responses: the response text is placed into a preformatted text element, not executed. Consider the difference between SQL parameter binding and safe DOM rendering. They address different interpreters at different boundaries. Binding a value in SQL does not make it safe to later concatenate into HTML. Using textContent in the browser does not replace a database constraint. Trace the data through both boundaries to explain why each mechanism exists. In a classroom demonstration, create a harmless title containing brackets and quotes and confirm it is displayed literally. Use fictional data and avoid turning a verification exercise into an attempt to attack an unrelated public service.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 64. Health should test the dependency it names

A web server can accept connections while its database is unavailable. A hardcoded healthy string would prove only that one Java method ran, not that the application can perform its useful work. Our health endpoint invokes a repository category query before returning an UP result naming PostgreSQL. This is a small dependency check suitable for the demonstration. It is not a full monitoring system. It does not measure every operation, migration state, storage capacity or response-time objective, and it should not expose credentials or detailed exception traces publicly. If the datasource is misconfigured, the endpoint fails rather than falsely reporting a working database. When deploying on a platform, distinguish a process liveness check from a readiness check that includes dependencies. The precise configuration depends on the platform and operational goals, so our repository does not pretend that one endpoint solves every hosting requirement. During troubleshooting, read the application log and inspect the configured JDBC URL, username and database reachability without printing the password. A local connection success does not prove that a remote hosting environment has the same network or TLS configuration. Verify the actual deployed application independently. Finally, avoid making the database health check unnecessarily expensive; a classroom category query is simple, but a production check should be designed with its frequency and impact in mind.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 65. Configuration has an environment boundary

The application configuration reads database connection values from environment variables, with a local default URL and username for convenience. The password default is empty, so a real protected database requires an explicit supplied credential. The example environment file documents names without containing a real password. It is important to understand that a file named .env is not automatically loaded by this Spring application merely because it exists. Export variables in the shell or configure the hosting platform's environment settings. The packaged Java application receives those values server-side. The static browser application never needs the PostgreSQL password because it calls the Java REST API. This differs from the earlier Supabase browser assignment, where a public publishable key is intentionally used with database policies. The two configurations should not be confused. A public key designed for a browser and a private database password have different purposes and exposure rules. In the container preparation, SERVER_ADDRESS allows the service to listen on an address reachable by the hosting platform, and PORT controls the HTTP listener. Database persistence is supplied by the database service rather than by a random temporary application filesystem. Before publication, inspect the actual files being uploaded and exclude local database directories, build outputs, logs and private environment files. A clean repository should reproduce the application without copying the developer's credentials or private runtime state.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 66. Tests need controlled initial conditions

A good integration test makes its initial state understandable. It creates or resets the records needed for that scenario, invokes the application and checks observable behaviour. It should not depend on the identifier produced by a previous test or on a task a developer happened to leave in a shared database. The PostgreSQL process used by the suite is separate from the persistent local demonstration directory. The test class exercises several scenarios rather than merely calling methods to increase a test count. For stale updates, the important assertions are a rejected old version and preserved accepted data. For rollback, the important assertions are unchanged task state and no event from the failed operation. For statistics, an empty case protects the percentage calculation and category counts. For validation, malformed JSON and invalid relationships test distinct boundaries. A report showing six tests with zero failures tells us those six scenarios passed in that run. It does not prove the absence of every bug or the readiness of a public deployment. The useful habit is to pair every claim with its evidence and its limit. If a future code change affects SQL mapping, run the relevant integration tests. If the change only adjusts a static heading, repeating unrelated database tests may add little value. Choose verification that can actually detect the risk introduced by the change.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 67. A migration change crosses several layers

Imagine the assessment asks us to add a priority field with values low, normal and high. Begin by explaining the business rule. Is priority required? What value should existing tasks receive? Which values are valid? Create a new migration that adds a representation with an appropriate default or backfill and a constraint. Do not edit the already applied first migration on a shared database. Then update the Java input and output records. Extend INSERT, UPDATE, SELECT and the row mapper consistently. The browser form needs a control for the new value, and editing must preserve both priority and the current version token. Add an integration test that creates and reads a valid priority and rejects an invalid one. Also consider a pre-existing task created before the migration. It should receive the defined value and remain readable after startup. Finally, explain the compatibility limit: an older application build may not understand the new field or may overwrite values if its update contract is incomplete. A real deployment may need staged changes. For the individual defence, the teacher may ask for only a small portion of this change, but understanding the entire path helps you avoid a superficial edit that compiles while silently failing to save the value. Work in a branch and use the diff to review every affected layer before merging.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 68. A category rename tests normalization

Our current API creates and lists categories but does not expose a rename endpoint. We can still use a rename as a design exercise. If the business rule allows changing a category name, the category identifier remains stable and tasks continue to reference it. A joined task read then displays the new name without rewriting every task row. This is one practical benefit of storing the relationship by identifier instead of repeating the label in each task. A real rename endpoint would need input validation and the same category-name uniqueness policy as creation. It should define what happens when the category does not exist and when the requested name conflicts with another category. The browser would need to refresh category controls and any displayed task labels after success. Existing cached views may temporarily show the old label until they are refreshed; that is a client-state question rather than evidence of broken foreign keys. A test could create two categories, assign tasks, rename one and confirm that the task identifiers and category identifiers remain unchanged while the returned label changes. It should also verify the conflict outcome for a duplicate name. Do not claim that this endpoint already exists in the sample. In an assessment, clearly distinguish explaining a possible extension from demonstrating implemented behaviour. That distinction keeps the repository documentation and the recorded API contract trustworthy.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 69. Debug a parameter mismatch methodically

Suppose a combined-filter request returns a server error while each filter works separately. Start with the exact request URL, including both query parameters, and a small dataset with known categories and completion states. Read the controller parameter types, then follow them into the repository list method. Count the SQL placeholders in the order they are appended and compare that order with the argument list. A value bound to the wrong placeholder may cause a type mismatch or an incorrect result. Do not begin by rewriting the entire application or changing unrelated database constraints. Form a specific explanation that fits the evidence. After fixing the ordering, add a combined-filter test that would have failed before the change. Verify both the expected included task and a task that must be excluded. If the error persists, inspect result mapping and the actual generated query structure, while avoiding logging secrets. A failure can also come from stale schema or a migration that never ran, so compare the expected columns with the actual database when the evidence points there. The goal is a short chain from symptom to cause to verified repair. During an oral assessment, narrating that chain demonstrates practical understanding more effectively than trying random changes until the page appears to work.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 70. Review a real Pull Request

A Pull Request should make a specific change reviewable. For a statistics feature, begin by reading the proposed query and checking its behaviour for empty categories and a zero task total. Confirm that the displayed contributor identifier belongs to the actual implementer. Then inspect how the frontend requests fresh data and whether the refresh control updates all relevant values. For a Java statistics endpoint, verify that the count is calculated from application data rather than returned as a constant. Run the relevant tests or demonstration requests. Review the README and source configuration for accidental secrets or inaccurate claims. A reviewer does not need to invent objections, but should be able to explain what was checked. The history should show the real partner's contribution and the actual merge, followed by the reciprocal contribution in the partner's repository when the assignment requires it. Changing an author label on code prepared by someone else does not create that collaboration. Our current work is prepared at Rana's request with AI assistance, and the partner's missing contributions remain pending. The teacher described an exceptional solo-simulation arrangement for students genuinely unable to find a suitable partner, with explicit disclosure. That is not permission to pretend that an existing named partner implemented work they did not perform. If a team arrangement changes, document it honestly and apply the relevant course instructions.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 71. Separate a recording from an assessment

This recording is prepared with AI assistance and synthetic narration. It does not imitate Rana's or Eyüp's own voice, and it does not establish that either student can independently explain every line of the application. The supplied course instructions allow AI during development and preparation, while the individual oral or practical assessment requires independent understanding and work without AI assistance. That distinction matters. The useful next step after watching is to close the script, run the application yourself and explain one request from input to database and back. Then make a small change such as adding a filter, correcting a mapping error or extending validation. Use the practice questions to identify the concepts you cannot yet explain. The source code, tests, migration and notes are study materials and reproducibility evidence; they are not a substitute for your own skill during the assessment. Likewise, a video uploaded to YouTube is not automatically a completed Platon submission. Each student must submit the required links in the correct entry, and each required public resource must actually open. Before submission, compare the video narration, editable PowerPoint notes and repository version so they describe the same implementation. Keep the contribution record accurate, including any parts that remain pending. This approach gives the teacher a concrete result to review while avoiding claims that the available evidence cannot support.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 72. Use a precise final delivery checklist

Before submitting, perform a reader's check of the actual published materials. Open the public repository and locate the source code, migration, test instructions, example configuration and screenshots. Download the editable PowerPoint file and confirm that its speaker notes contain the narration. Open the shared video and measure its completed duration rather than using a rehearsal plan as proof. Verify that a teacher can access the video under the chosen visibility setting and that an upload has finished processing. If the advanced assessment requires a public application, open the real deployed GUI and API and confirm the database-backed behaviour, including persistence across the relevant restart boundary. A local preview is not that deployment. Each student needs the required complete presentation repository and an individual Platon submission containing the specified links. For the two advanced laboratory assignments, use their separate submission entries and their own required link types. A presentation repository does not replace a Java REST assignment repository or a task-manager application URL. Finally, keep a record of what was actually submitted and the platform's visible confirmation. Do not describe a draft upload or a prepared link as a completed submission. If a partner contribution or hosting step is still missing, state that clearly and finish it through the proper process. A checklist is useful because these are different requirements, not because checking boxes guarantees a particular grade.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/
- examples/backend/src/test/java/pl/vistula/tasks/ApiTest.java

## 73. What this demonstration establishes

We have connected a browser, a Java backend and PostgreSQL in a reproducible application. The database protects required relationships, parameterized SQL keeps input values separate from SQL syntax, a service transaction protects a multi-step use case, and an explicit version condition detects stale writes. We verified these behaviours through integration tests and real HTTP requests. We also identified the limits: there is no authentication, the sample is not a scalability benchmark, task events are not immutable audit records, and public deployment and actual partner contributions must be completed and documented separately. For assessment, the important next step is being able to explain and modify this application independently. A generated project that you cannot reason about does not establish practical understanding.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt

## 74. Primary references

The technical explanations are based on the official documentation listed in SOURCES.md and the actual source code in this package. Spring references cover controllers, dependency injection, JDBC and declarative transactions. PostgreSQL references cover constraints, joins, aggregates, indexes, execution plans and isolation. Framework comparisons use each project's own documentation and make no unmeasured performance ranking. The embedded PostgreSQL library documentation explains how the test process is started. Course requirements come from the teacher's assessment, topic and repository pages. When preparing the final video, cite the relevant source in the slide notes and keep the recorded commands and responses consistent with the exact repository version that is published.

Sources:
- examples/backend/src/main/java/pl/vistula/tasks/ | doc/test-results.txt