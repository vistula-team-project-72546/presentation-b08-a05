# Deployment preparation

The Dockerfile is an unbuilt deployment starting point; Docker is unavailable in the preparation environment. A public deployment has not been verified.

1. Run `mvn verify` before building the image.
2. Create a persistent PostgreSQL database through the selected provider. Use only fictional public demonstration data.
3. Configure `DB_URL` as a JDBC PostgreSQL URL, `DB_USER`, `DB_PASSWORD`, `SERVER_ADDRESS=0.0.0.0` and the platform's `PORT`. Apply the database provider's supported TLS parameters.
4. Build using `examples/backend` as the context: `docker build -t vistula-sql-task-manager examples/backend`.
5. Deploy the JVM container on a compatible host and verify `/api/health`, `/api/info`, CRUD, stale 409, rollback and persistence across a restart.
6. Confirm the application and API remain accessible without the developer's private session for the required assessment period.

The embedded PostgreSQL launcher is a local development convenience. Do not deploy it as a substitute for properly persisted, managed server storage. Never put the production password in a GitHub file, slide or browser configuration. New hosting accounts, costs or legal terms need the user's own decision.
