# Java Backends and Database Basics

English narration and PowerPoint notes — Rana Betül Karahan, 72546. Assigned partner: Eyüp Ensar Demirel, 74062. Prepared with AI assistance; synthetic English narration.

## 1. Java backends and database basics

Welcome. This presentation introduces Java backend frameworks and the database ideas that support a small web application. We will use a task manager as a familiar example. A user writes a task, chooses a category and later marks the task complete. Following those simple actions will help us understand what a browser does, what the Java backend does and what PostgreSQL stores. The presentation combines an introduction to Java backend frameworks with basic relational database concepts. It does not attempt to cover advanced concurrency or database administration. The material was prepared with Rana Betül Karahan, student seven two five four six, using AI assistance. The assigned partner is Eyüp Ensar Demirel, student seven four zero six two. His identifier records the assigned pair and does not claim that he created or narrated this material. The English narration uses a synthetic voice. We will explain each technical term with a small example.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 2. The route through the presentation

We will build the explanation in four stages. First, we will identify the main parts of a web application. The same task manager will appear throughout, so there is no need to learn a different business example for every concept. Second, we will explain what a Java framework provides and introduce the controller, service and repository layers. Third, we will look at the messages sent between the browser and the server. These messages use HTTP, and their bodies can contain JSON. Finally, we will look at the database. We will describe a table, a primary key and a foreign key, then read a few short SQL queries. You do not need to memorize a large application to follow this introduction. Try to answer a smaller question at each stage: which part is responsible for this action, and what information passes to the next part? The closing questions will revisit those same ideas.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 3. One familiar example: a task manager

Imagine a small task manager for university work. We create a task called Study Java and place it in the University category. At first it is incomplete. After studying, we mark it complete. We also expect it to remain available after refreshing the page. These are ordinary user actions, but they involve several technical responsibilities. The form collects our input. The backend checks the request and coordinates the change. The database stores the record. When we open the list again, the application reads the stored task and displays it. The task manager can also allow editing and deleting. Together, creating, reading, updating and deleting are often called CRUD. CRUD describes the basic operations on stored information. It does not tell us which programming language or database we must use. In this presentation, the example uses Java on the server and PostgreSQL for storage, while the browser displays an HTML interface.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 4. The browser, backend and database

The browser is the part the user directly interacts with. It displays headings, buttons and forms using HTML, CSS and JavaScript. The backend is a program running on a server. It receives requests from the browser and decides how to handle them. PostgreSQL is the database system that stores the task and category records. These responsibilities are different even when all three parts run on one computer during development. For example, changing a button colour is a browser concern. Checking that a task has a valid category is an application and database concern. Saving a row is a database operation. The browser does not need the database password when it communicates through a Java backend. It sends a request to the backend instead. A useful way to remember the division is to connect each part with a verb: the browser displays, the backend coordinates and the database stores. Real applications add more details, but this division gives us a clear starting point.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 5. A request asks the server to do something

A request is a message from a client to a server. The browser acts as the client when it asks our application for the task list. The request includes a method, a path and possibly a body. The method describes the kind of operation, while the path identifies the resource. The server handles the request and sends back a response with a status code and, when appropriate, a body. The browser can then display the returned tasks. This happens in a sequence. The user clicks, JavaScript sends the request, the server performs its work and a response comes back. A click alone does not prove that the database changed. The application must handle the response and any failure. A simple example is GET followed by the path slash api slash tasks. It asks for the task collection. Later, we will compare that read request with a request that creates a new task.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 6. What a backend framework provides

A backend framework provides common mechanisms that many server applications need. Routing connects a request path and method to the Java code that should handle it. Validation helps check incoming values. JSON support converts between a Java representation and a message body. Dependency injection helps construct application objects and supply their dependencies. Using a framework means we do not write every one of these mechanisms from the beginning. We still have to define the application rules. For example, the framework cannot decide the meaning of a completed university task for us. We must choose the fields, the endpoints and the valid operations. Think of a framework as an organized way to assemble an application with useful shared facilities. It gives structure and tools, while the developer supplies the application behaviour. This distinction also explains why learning a framework does not remove the need to understand HTTP or the database. Those concepts remain part of the system we are building.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 7. A library and a framework

A library usually provides functions or classes that our application calls when it needs them. A framework also takes responsibility for parts of the application's overall flow. For example, Spring's web framework receives an HTTP request and calls a matching controller method that we wrote. Our method participates in the framework's request-handling process. This difference is often described as inversion of control. We do not need to memorize that phrase before understanding the example. Ask who decides when our method runs. With a normal utility library, our own code chooses when to call the utility. With an HTTP controller, the framework calls our handler when a matching request arrives. The boundary is not always absolute because frameworks contain libraries and applications use both. The useful idea is that a framework provides an application structure and manages some lifecycle decisions. Our code fits into that structure and defines the behaviour for our own domain, such as tasks and categories.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 8. Four Java backend framework choices

Java offers several ways to build a backend. Spring Boot helps assemble applications using the Spring ecosystem and common conventions. Quarkus provides an extension-based approach with substantial processing during the build. Micronaut generates important dependency-injection information during compilation. Javalin offers a smaller HTTP routing API that allows the developer to assemble more of the application explicitly. These descriptions introduce their programming approaches. They are not a performance ranking. We have not run four equivalent applications under controlled conditions, so we should not invent claims about which one is fastest. A team normally considers its existing knowledge, the available integrations and the needs of the project. For a beginner, it is useful to learn one framework well enough to explain a complete request. Our examples use Spring Boot because its web, validation and database support fit the small task manager. Understanding the common ideas will also help when reading an application that uses a different framework.

Sources:
- https://quarkus.io/guides/rest-json/
- https://docs.micronaut.io/5.2.x/core/
- https://javalin.io/documentation
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 9. Spring Boot organizes our example

Spring Boot is a convenient way to build and run a Spring application. A starter groups dependencies for a common purpose, such as a web application or JDBC database access. Auto-configuration uses the available dependencies and configuration to set up common components. This reduces repetitive setup for a small project. It does not mean that every decision disappears. We still define the endpoint paths, the input fields and the database operations. In the example repository, a main application class starts the program. Other classes hold the controller, service and repository responsibilities. Configuration supplies the connection details and server port. When explaining Spring Boot, avoid saying that it is the database or that it replaces Java. It is an application framework and configuration approach within the Java ecosystem. A simple answer is that Spring Boot helps us assemble and run the backend, while our own classes define what the task manager actually does.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 10. Three layers inside the Java application

Inside the Java backend, we use three roles to make the code easier to follow. The controller handles the HTTP boundary. It receives request values and returns a response. The service coordinates an application operation, such as creating a task with a valid category. The repository executes the database query or update. These layers are classes in one Java application, not three separate machines. Their separation helps us locate a responsibility. If the route is wrong, we look at the controller. If an application rule is wrong, we inspect the service. If the SQL returns the wrong rows, we inspect the repository. This is a useful organization rather than a rule that every project must implement identically. A very small application may combine some responsibilities, but our example keeps them visible for learning. During revision, practise tracing one operation through the layers rather than memorizing their names without seeing how they work together.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 11. The controller receives the HTTP request

A controller is the Java component that connects HTTP requests with application operations. For example, a GET route for the task collection can call a Java method that returns tasks. Spring's controller support handles the request mapping and response conversion. The RestController annotation marks a component intended to return response data. A mapping annotation describes the path and method. The method itself can call another application component rather than containing every rule and SQL statement. The short code on this slide illustrates the role of a handler. It is a teaching fragment, not a complete class copied into the runnable project. Read it as follows: when a client asks for the example greeting path with GET, the framework runs this method and returns its value. In the task manager, the returned data is normally structured task information rather than a greeting. The central idea remains the same: a route selects the Java operation that handles the request.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 12. The service describes an application operation

The service describes what an application operation means. Creating a task is more than accepting any text from a browser. The application needs a title, a completion value and a category that exists. A service can coordinate the checks and call the repository to save the task. This keeps the controller focused on HTTP and the repository focused on storage. A useful comparison is a request to move a task to another category. The controller receives the new category identifier. The service determines whether that category is valid for the operation. The repository performs the update. We do not need an advanced transaction example to understand this division. The basic question is which component knows the application rule. A service is a good place for behaviour that belongs to a use case and may require several steps. It should not directly decide how a button looks in the browser or contain unrelated page styling.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 13. The repository reads and writes records

The repository is the part of our Java code that communicates with the database. It may read a task by identifier, insert a new task or list all tasks in a category. With JDBC-based access, the repository contains SQL and maps result rows into Java values. The controller does not need to know the exact SELECT statement to ask for a task list. Keeping database details in one place makes them easier to find and change. For example, if the task list must also display the category name, the repository can join the two tables and return that name with the task. This does not mean that the repository decides every application rule. The service still coordinates the use case, while PostgreSQL enforces constraints on stored records. During study, connect the word repository with data access. Then identify one real query in the example source and explain what information it returns.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 14. Dependency injection supplies required objects

Dependency injection means an object receives another object that it needs, instead of constructing all dependencies internally. Our service requires a repository. A constructor parameter makes that requirement visible. Spring creates the managed components and supplies the repository when it creates the service. This avoids repeating database-component construction inside each business method. Read the example as a simple relationship: TaskService cannot do its work without a TaskRepository, so it declares that dependency. The framework connects the two objects. Dependency injection is not the same as sending an HTTP request. It happens inside the application as components are constructed and connected. It is also not a database relationship. A Java object dependency and a foreign key both connect things, but they operate at different levels. The important beginner answer is that dependency injection supplies an object's required collaborators. Constructor injection makes those requirements clear in the Java class definition.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 15. HTTP methods describe the operation

An HTTP method communicates the intended type of operation. In our task manager, GET reads a task or the task collection. POST creates a new task. PUT updates the editable task representation according to the application's contract. DELETE removes a task. The endpoint path identifies what the operation concerns. A collection path ends in tasks, while an individual task path also includes its identifier. The method and path work together. GET on the task collection and POST on the task collection use the same path for different operations. We should not choose a method merely because it seems convenient to type in a browser address bar. The API contract tells clients which method, path and body to send. Also remember that the method alone does not provide authorization. A real private application needs rules about which user may perform the operation. Our classroom example uses fictional data and does not claim a complete authentication system.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 16. JSON carries structured values

JSON is a text format for structured data. An object contains named fields, such as title and completed. A string appears inside quotation marks. A number and a Boolean are different value types. In the example, Study Java is a string and false is a Boolean. The category identifier is a number. The difference matters when a backend validates input. A string containing the word false is not the same JSON value as the Boolean false. A list of tasks can appear as an array, written inside square brackets. JSON describes the representation of the data. HTTP carries that representation between the client and server. Java is the language used to implement our backend, so these names answer different questions. During revision, point at each field in the example and say its type aloud. That small exercise is a useful way to check whether the message makes sense before discussing a larger application.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 17. The status code describes the outcome

A response status code helps the client understand the outcome. A successful read commonly returns 200. Our creation endpoint returns 201 when it creates a task. An invalid request, such as a missing required title, can return 400. A request for a task that does not exist can return 404. These codes describe different situations. The browser should not treat every response as a successful save simply because a network connection worked. It must inspect the result. A useful error body can explain the problem without exposing a password or internal stack trace. For example, Task not found is a clear explanation of a missing resource. A success response may include the stored task and its generated identifier. During a basic explanation, choose one successful request and one expected failure. Explain why the two statuses differ. There is no need to memorize every HTTP status code to understand this small contract.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 18. Validation checks the input

Validation checks whether incoming information follows the application's rules. A task title containing only spaces should not create a useful task, so the input model rejects blank titles. A length limit prevents unexpectedly large values. A category identifier should be a valid positive number and must refer to a category that exists. Notice that these are related but different checks. A positive number does not prove that a matching row exists. The backend can check the category and return a clear explanation. The database also protects the relationship with a foreign key, which we will discuss shortly. Browser validation helps the user correct a form quickly, but the server must still validate requests because a client can send HTTP directly. In the task-manager example, the same essential rules should remain true whether the request comes from our page or a separate testing tool. Validation helps keep the stored information meaningful.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 19. A relational database stores tables

A relational database stores information in tables. A tasks table contains task records. Each row represents one task, and each column represents a field such as title or completed. The schema defines the columns, their types and the rules that apply. PostgreSQL is the database management system that stores and queries these tables. It is not the same thing as our Java program. The program sends database operations through its data-access layer. In the small example, two task rows have different identifiers and titles. Their completion values can also differ. A table is similar to a structured spreadsheet in appearance, but a database also provides query processing, constraints and transaction support. The comparison helps us visualize rows and columns without treating the two tools as identical. Start by naming the record and its fields. Then choose a structure that represents the relationships we actually need.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 20. Primary keys identify individual records

A primary key uniquely identifies a row in a table. Our tasks use an automatically generated numeric identifier. Two tasks may both be called Study Java, so the title alone would not reliably identify the row we want to edit. The identifier allows the application to refer to the correct task. When an endpoint path includes a task number, the backend can use that value in a query. An automatically generated identifier may contain gaps. A failed operation or a previous demonstration can advance the sequence, so we should not assume that the next identifier is always the previous visible number plus one. We should use the identifier returned by the database or API. A primary key also has a database constraint enforcing uniqueness and the required identity. The beginner distinction to remember is simple: a title describes the task, while the primary key identifies its stored record.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 21. Foreign keys connect related tables

A foreign key connects a value in one table to an identified record in another table. We store category records separately and give each category its own primary key. A task stores a category identifier that refers to that key. One University category can therefore be connected to many tasks. In this model, each task has one category. The foreign key helps protect the relationship. A task cannot store a category reference to a record that does not exist. This protection happens in the database even if a future client contains a bug. Keeping the category name in its own table also avoids repeating it in every task row. If a valid rename feature changes that category name, the task references can stay the same because they use the identifier. A foreign key is a relationship between stored records, which differs from dependency injection between Java objects.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 22. Why category validation matters

Consider a task creation request with a category identifier that does not exist. A normal browser form may never offer that value because its dropdown lists real categories. A separate client, however, can send any number. The backend should check the request and explain that the category is invalid. The database's foreign key supplies an additional protection at the storage boundary. These checks serve different purposes. The application can return a clear message, while the constraint protects stored relationships across all database clients. This does not mean we must perform a complicated attack to test the rule. A controlled test can send a fictional missing identifier to our own demonstration application. The expected rejection shows that the relationship rule works. Always use a separate classroom environment and temporary fictional records for such examples. The key lesson is that the interface alone cannot guarantee valid stored information.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 23. SQL reads the records we need

SQL is the language we use to describe database queries and changes. The example SELECT asks for each task's identifier and title. FROM identifies the tasks table. WHERE limits the result to incomplete tasks by checking that completed is false. Read the query in that order. We request particular columns, name the table and state a condition. A SELECT reads data and does not by itself mark a task complete. An UPDATE would change stored values, while INSERT creates a row and DELETE removes one. For this introduction, understanding the SELECT is enough to follow the task list. If we remove the condition, completed tasks can appear too. If we select an additional column, that value appears in the query result. During study, change one part of the query on paper and predict how the result changes. This is more useful than memorizing SQL keywords without connecting them to rows.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 24. JOIN combines related information

A JOIN allows a query to combine related information from tables. Tasks store a category identifier, while categories store the readable category name. The join condition matches the category primary key with the task's category reference. The result can therefore show each task title together with its category name. The query does not create a new permanent combined table just because it returns those values together. It produces a result for the application to read. The aliases t and c are short names for tasks and categories within the query. They help make the selected fields and matching condition clear. If several tasks belong to University, several returned rows can contain the same category name. That is expected because the result describes tasks. To explain a JOIN, identify the two tables and the fields connecting them before reading the rest of the SQL. The relationship gives the query its meaning.

Sources:
- https://www.postgresql.org/docs/17/ddl-constraints.html
- https://www.postgresql.org/docs/17/tutorial-join.html

## 25. Java can access data through JDBC or JPA

Java applications have several ways to access a relational database. JDBC provides a standard API for database connections and SQL operations. Spring's JdbcTemplate reduces repetitive JDBC work while letting us write the SQL clearly. JPA describes an object-relational persistence approach using entities. An implementation manages entity persistence and translates operations into database work. These approaches offer different abstractions. JPA does not remove the database, and JDBC does not mean the developer must manually write every detail of connection cleanup in every method. Our example uses JdbcTemplate so the SQL remains visible and easy to discuss. For a beginner, the useful distinction is that JDBC-oriented code makes database operations explicit, while JPA often expresses common operations through mapped entities. Neither choice removes the need to understand the stored structure or the intended transaction. We can explain the task manager without claiming that one approach is always the best for every application.

Sources:
- https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html

## 26. Follow one task creation request

We can now connect the concepts through one complete operation. The user writes Study Java in the browser form and chooses University. JavaScript sends a POST request to the task collection with a JSON body. The controller receives the input and calls the service. The service checks the application requirements, including the category. The repository inserts the task into PostgreSQL and obtains the generated identifier. The application returns a creation response containing the stored representation. The browser can then refresh its task list. Each step has a role that we have already discussed. HTTP carries the request, JSON represents the values, Java implements the backend behaviour and PostgreSQL stores the record. If the title is blank, validation stops the successful creation path. If creation succeeds, the returned identifier identifies the new task. Practise explaining this sequence in your own words because it brings together the most important parts of the presentation.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 27. Stored data survives a page refresh

A task displayed in the browser may come from a JavaScript variable, but that variable alone does not provide durable storage. When a page refreshes, the application can request the task list again from the backend. The backend reads the database and returns the saved records. This explains why stored tasks can reappear after a refresh. It also helps us describe what a persistence demonstration proves. A browser refresh checks a different boundary from restarting the Java application. A properly persisted database should also retain records across the application's process lifetime, but that requires the database's storage to remain available. A temporary test database may intentionally disappear after a test run. Our classroom example separates disposable tests from the demonstration database. The basic idea to remember is that the database stores the records independently of the current browser page. A form field, an API response and a stored row are related representations at different stages of the operation.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 28. Testing checks an expected behaviour

A test compares an expected behaviour with an observed result. For our basic example, create a temporary fictional task, remember its returned identifier and read it again. The title and category should match what we saved. We can also send an invalid request, such as a blank title, and confirm that the API rejects it with a suitable status. Finally, delete only the temporary test record. This is a controlled way to check the application without disturbing unrelated data. A screenshot from the example application can show what was observed, while runnable requests allow someone to reproduce the check. A few passing checks do not prove that an application has no bugs. They provide evidence for specific scenarios. In this foundation presentation, we focus on the simple create-and-read behaviour and validation. Advanced concurrency and deployment tests belong to a larger scope that we are deliberately leaving out of this short explanation.

Sources:
- https://www.rfc-editor.org/rfc/rfc9110.html
- HTTP examples are illustrative, rather than a new recorded application run.

## 29. Common mistakes to avoid

Several beginner mistakes come from mixing concepts that belong to different layers. Java is the programming language for our backend, JSON is a data representation and SQL describes database operations. They can all appear in one request path without being interchangeable. Another mistake is relying only on browser validation. A direct HTTP client can send requests without using our form, so the backend and database still need appropriate checks. A third mistake is placing the database password in browser JavaScript. In this architecture, the backend holds the server-side connection configuration and the browser calls the API. Finally, explain only the behaviour that the implementation actually provides. A task manager with fictional classroom data and no authentication should not be described as a complete private-user production service. Honest limits make the explanation clearer. When you cannot explain a term in the presentation, return to its small example before trying to memorize a longer sentence.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 30. Check your understanding

Let us answer four short questions using the same task-manager example. First, the controller handles the HTTP boundary and selects the application operation for a request. It can call the service rather than contain all SQL itself. Second, the task identifier distinguishes one stored task from another, even when titles are the same. Third, the foreign key protects a task's category reference by requiring a matching category record. Fourth, the browser sends a GET request to the task collection, and the backend reads the database and returns the task data. Try answering each question without reading the full script. A simple accurate explanation is enough for the basic concept. If an answer is unclear, trace Study Java through the browser, controller, service and repository again. These questions are practice prompts, not a prediction of the teacher's exact assessment. The aim is to build enough understanding to explain the material honestly in your own words.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html

## 31. Key ideas and primary references

The presentation has followed one small application from a browser action to a stored record. A Java framework provides common mechanisms for handling requests and connecting components. The controller, service and repository give us a useful way to organize responsibilities inside the backend. HTTP describes the request and response exchange, while JSON represents structured values in message bodies. PostgreSQL stores rows in related tables. Primary keys identify records, foreign keys protect references and SQL retrieves the information the application needs. The main technical references are the official Spring, PostgreSQL, Quarkus, Micronaut and Javalin documentation listed in the speaker notes and accompanying source list. This basic presentation intentionally keeps the examples small. Before using it for an assessment, run through the short understanding questions and explain the task-creation sequence without copying the narration. The material is a study aid and a presentation resource. It does not itself guarantee a grade or replace your own understanding.

Sources:
- https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller.html
- https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html