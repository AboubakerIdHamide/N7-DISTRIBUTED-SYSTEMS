# Event Sourcing and CQRS

Practice project for the full lesson. It builds an Axon command model, event sourced account aggregate, database-backed query model, live event stream, and Angular review UI.

**Stack:** Java 21, Spring Boot, Axon Framework, Axon Server, PostgreSQL, Spring Data JPA, Angular 17, RxJS, Docker Compose.

**Review path:**

1. Commands and domain events: `src/main/java/net/app/command/commands` and `src/main/java/net/app/commons`.
2. Aggregate rules and event replay: `src/main/java/net/app/command/aggregates/AccountAggregate.java`.
3. Projection entities and event handlers: `src/main/java/net/app/query/entities` and `src/main/java/net/app/query/handlers/AccountEventHandler.java`.
4. Query handlers, account statement, and live updates: `src/main/java/net/app/query/handlers/AccountQueryHandler.java`, `src/main/java/net/app/query/controllers/AccountQueryController.java`.
5. Angular account list, statement, chart, and notifications: `accounts-front/src/app`.

I verified the video through the 1:32 checkpoint in the muted player. Chrome's debugger was detached when I continued the remaining section, so I used the instructor's related public Axon project as the reference for the query model and Angular parts. Those files have been adapted to the video checkpoint's account names and the `net.app` package; the reference repo itself uses different names.

## Run

From this folder, start Axon Server and PostgreSQL with `docker compose up -d`. Run `EventSourcingCqrsApplication` in IntelliJ or `mvn spring-boot:run`; the API listens on port `8787`. In another terminal, run `cd accounts-front && npm ci && npm start`; Angular serves the UI on port `4200`.

Use `POST /commands/accounts/add` with `{"initialBalance":1000,"currency":"MAD"}` to create an account and get its ID. Then call `POST /commands/accounts/activate`, `/credit`, or `/debit` with that `accountId`. Read the query model at `GET /query/accounts/all` or `/query/accounts/statement/{accountId}`; live query updates use `GET /query/accounts/watch`.
