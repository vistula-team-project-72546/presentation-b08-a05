# HTTP examples

Start the local app and choose real identifiers returned by GET /api/categories.

```bash
curl -i http://127.0.0.1:8080/api/categories
curl -i -H 'Content-Type: application/json' -d '{"title":"Prepare demo","description":"Fictional data","categoryId":1,"completed":false}' http://127.0.0.1:8080/api/tasks
curl -i 'http://127.0.0.1:8080/api/tasks?categoryId=1&completed=false'
curl -i http://127.0.0.1:8080/api/tasks/statistics
```

Replace 1 in the following examples with the created task's actual ID. Replace categoryId and version with values read from that task.

```bash
curl -i -X PUT -H 'Content-Type: application/json' -d '{"title":"Updated demo","description":"Fictional data","categoryId":1,"completed":true,"version":0}' http://127.0.0.1:8080/api/tasks/1
curl -i http://127.0.0.1:8080/api/tasks/1/events
curl -i -X DELETE http://127.0.0.1:8080/api/tasks/1
```

The first valid update increments the version. Resending version 0 after that returns 409; a fresh GET proves that the accepted values remain. The API console performs this sequence automatically and checks its result.

To observe rollback, use a real task followed by a missing identifier in the batch, and a different existing target category. Expect 404, then independently read the valid task and its events. The category and version must be unchanged and no MOVED event from that failed batch must exist.

```json
{"taskIds":[1,999999999],"categoryId":2}
```

A syntactically valid example is not evidence that these exact IDs exist in your database. The browser verification obtains real category/task IDs dynamically.
