# Verification performed on 3 December 2026

`mvn verify`: six tests, zero failures, zero errors, against a real PostgreSQL 17.12 process. The exact Surefire summary is in test-results.txt.

Browser API console: 13 requests passed. It verified categories 200, create 201, read 200, update 200, stale update 409, combined filtering 200, failed batch 404, state after rollback 200, events 200, statistics 200, invalid title 400, delete 204 and missing read 404. Assertions also compare stored state and event history, rather than treating the failure status alone as proof of rollback.

The main GUI connected through the Java REST API to PostgreSQL and displayed seeded tasks, category controls and dynamic statistics. The screenshots in this directory were captured from that live run. Statistics and identity values in screenshots are observations from that dataset, not hardcoded expected production values.

Tests do not prove authentication, load capacity, public hosting, a completed recording, partner contribution or submission. Those claims have not been made.
