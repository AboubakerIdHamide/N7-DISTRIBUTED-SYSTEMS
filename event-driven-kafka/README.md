# Event-driven Kafka

Spring Cloud Stream and Kafka practice from the [video](https://www.youtube.com/watch?v=8uY7JE_X_Fw), using the [teacher's linked source](https://github.com/mohamedYoussfi/event-driven-kafka-spring-cloud-stream). Java packages use `net.app` for this workspace.

## Review path

1. Event shape: [PageEvent](src/main/java/net/app/springkafka/events/PageEvent.java).
2. Consumer, periodic supplier, and Kafka Streams function: [PageEventHandler](src/main/java/net/app/springkafka/hanndlers/PageEventHandler.java).
3. Manual publishing and windowed analytics query: [PageEventController](src/main/java/net/app/springkafka/controllers/PageEventController.java).
4. Function bindings and destinations: [application.properties](src/main/resources/application.properties).
5. Live analytics page: [index.html](src/main/resources/static/index.html).

**Concepts:** event-driven messaging, Kafka topics, `StreamBridge`, `Consumer`/`Supplier`/`Function` bindings, Kafka Streams windowed counts, interactive queries, and server-sent events.

## Run

Start Kafka with `docker compose up -d`, then run the Spring app with `./mvnw spring-boot:run`. The video source's Docker and console commands are in [commands.txt](commands.txt). The analytics page is served by Spring Boot; the API endpoints are `/publish?name=P1&topic=T1` and `/analytics`.
