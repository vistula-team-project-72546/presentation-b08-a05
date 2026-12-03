# Measured video chapters

Synthetic narration prepared with Rana 72546. These timestamps come from the encoded slide/audio sequence.

00:00:00 Java backends with PostgreSQL
00:02:07 A 120-minute workshop
00:03:27 What we will prove
00:04:42 A backend coordinates application rules
00:05:57 Four Java framework choices
00:07:01 Why this example uses Spring Boot
00:08:22 The application has four boundaries
00:09:41 An HTTP request becomes a Java call
00:10:55 Constructor injection makes dependencies explicit
00:12:15 A transaction belongs around a use case
00:13:29 One category can contain many tasks
00:14:43 Identifiers are different from names
00:15:58 A task has explicit constraints
00:17:10 Choose deletion behaviour deliberately
00:18:27 Migrations reproduce the database structure
00:19:43 JOIN reconstructs related information
00:21:02 Combine filters in the database
00:22:19 LEFT JOIN keeps empty categories visible
00:23:29 An index is a tradeoff
00:24:39 EXPLAIN describes a plan
00:25:52 JDBC and JPA expose different abstractions
00:27:20 Bind values instead of building SQL strings
00:28:32 A pool reuses database connections
00:29:46 A successful create returns 201
00:30:52 A version detects stale edits
00:32:02 Atomic means all or nothing
00:33:03 Isolation is a separate consistency question
00:34:18 Errors are part of the API contract
00:35:32 Run the exact checked application
00:36:52 Create, edit and filter a real task
00:38:05 Inspect the actual HTTP verification
00:39:16 Observe a rejected stale update
00:40:23 Observe rollback after partial progress
00:41:30 Inspect statistics and invalid input
00:42:44 Six tests protect important behaviour
00:44:01 Test with the database you actually use
00:45:24 Investigate a failure by layer
00:46:34 Public hosting changes the configuration
00:47:51 Keep secrets outside the repository
00:49:07 A migration is also an operational change
00:50:24 A reproducible repository is part of the result
00:51:33 Pull Requests show review and ownership
00:52:45 Separate the three submission purposes
00:53:57 Defence exercise: add a priority field
00:55:08 Defence exercise: explain a failed batch
00:56:11 Demonstrate the foreign key directly
00:57:26 Demonstrate the empty-category edge case
00:58:35 Read the project before changing it
01:01:18 Read the input model as a contract
01:03:50 A valid shape is not a valid relationship
01:06:19 Walk through the joined row mapper
01:08:49 Optional filters need ordered parameters
01:11:18 Creation returns the database identifier
01:13:47 A category name conflict has a clear outcome
01:16:17 Two editors and one accepted version
01:18:34 A missing row and a stale row differ
01:20:58 History belongs to the accepted operation
01:23:23 Trace the batch move loop
01:25:42 Verify rollback after the transaction ends
01:27:57 Compute statistics with an explicit empty case
01:30:20 An HTTP body may legitimately be empty
01:32:38 Browser state is not database state
01:34:55 Render user text as text
01:37:17 Health should test the dependency it names
01:39:41 Configuration has an environment boundary
01:42:15 Tests need controlled initial conditions
01:44:31 A migration change crosses several layers
01:46:43 A category rename tests normalization
01:49:04 Debug a parameter mismatch methodically
01:51:10 Review a real Pull Request
01:53:30 Separate a recording from an assessment
01:55:51 Use a precise final delivery checklist
01:58:14 What this demonstration establishes
01:59:40 Primary references
