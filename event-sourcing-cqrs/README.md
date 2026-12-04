# Event Sourcing and CQRS

Practice for the first 1:32:00 of the lesson. The checkpoint shows the Axon account command side: account creation, activation, crediting, and event sourced aggregate state.

**Stack:** Java 21, Spring Boot, Axon Framework, Axon Server, Maven, Docker Compose.

**Review path:**

1. Commands, DTOs, and domain events: `src/main/java/net/app/command/commands` and `src/main/java/net/app/commons`.
2. State reconstruction and command rules: `src/main/java/net/app/command/aggregates/AccountAggregate.java`.
3. HTTP command gateway and event history: `src/main/java/net/app/command/controllers/AccountCommandController.java`.
4. Axon serialization and local services: `src/main/resources/application.properties`, `compose.yaml`.

The video checkpoint was inspected through the muted player frame. For implementation details not legible in that frame, this practice uses the instructor's related public Axon project as a reference, adapted to the names visible in the lesson and the `net.app` package. The public project has different class names and later debit/query features, which are outside this practice slice.

## Run

Start Axon Server with `docker compose up -d axonserver`, then run `EventSourcingCqrsApplication` from IntelliJ or use `mvn spring-boot:run`. The app listens on port `8787`.

Command endpoints are under `/commands/accounts`: `POST /add`, `POST /activate`, and `POST /credit`. `GET /events/{accountId}` reads the account's event stream. Create an account first, activate it with the returned identifier, then credit it.
