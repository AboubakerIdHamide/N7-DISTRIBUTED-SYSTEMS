# Distributed Systems Projects

Quick revision map for the projects in this folder.

## `ebank` — banking API

**Stack:** Java 17, Spring Boot, Spring Data JPA/REST, H2, GraphQL, OpenAPI.

**Review path:**

1. Domain model and persistence: [BankAccount](ebank/src/main/java/org/sid/bankaccountservice/entities/BankAccount.java), [repositories](ebank/src/main/java/org/sid/bankaccountservice/repositories/BankAccountRepository.java).
2. Service layer and REST: [AccountServiceImpl](ebank/src/main/java/org/sid/bankaccountservice/service/AccountServiceImpl.java), [AccountRestController](ebank/src/main/java/org/sid/bankaccountservice/web/AccountRestController.java).
3. GraphQL schema, resolver, and errors: [schema](ebank/src/main/resources/graphql/schema.graphqls), [controller](ebank/src/main/java/org/sid/bankaccountservice/web/BankAccountGraphQLController.java), [exception handler](ebank/src/main/java/org/sid/bankaccountservice/web/GraphQLExceptionHandler.java).

## `ecom-ms-app` — e-commerce microservices

**Stack:** Java 21, Spring Boot, Spring Cloud, Maven, Eureka, Spring Cloud Gateway, Config Server, OpenFeign, Resilience4j, JPA, H2, Actuator.

**Review path:**

1. Service discovery: [Eureka app](ecom-ms-app/discovery-service/src/main/java/net/app/discoveryservice/DiscoveryServiceApplication.java).
2. Central configuration and refresh: [Config Server](ecom-ms-app/config-service/src/main/java/net/app/configservice/ConfigServiceApplication.java), [config files](ecom-ms-app/config-repo/application.properties), [client refresh demo](ecom-ms-app/customer-service/src/main/java/net/app/customerservice/web/ConfigTestRestController.java).
3. API routing: [Gateway routes](ecom-ms-app/gateway-service/src/main/resources/application.yml), [discovery routes](ecom-ms-app/gateway-service/src/main/java/net/app/gatewayservice/GatewayServiceApplication.java).
4. Service-to-service calls and resilience: [Feign clients](ecom-ms-app/billing-service/src/main/java/net/app/billingservice/feign/CustomerServiceRestClient.java), [fallbacks](ecom-ms-app/billing-service/src/main/java/net/app/billingservice/feign/InventoryServiceRestClient.java).
5. Billing data and API: [entities](ecom-ms-app/billing-service/src/main/java/net/app/billingservice/entities/Bill.java), [REST controller](ecom-ms-app/billing-service/src/main/java/net/app/billingservice/web/BillRestController.java).

**Suggested order:** discovery → config → gateway → service calls → resilience.

## `bank-ms-app` — bank microservices and AI assistant

**Stack:** Java 21, Spring Boot, Spring Cloud, Eureka, Spring Cloud Gateway, OpenFeign, Resilience4j, Spring AI, MCP, Angular, Bootstrap, ngx-markdown, H2.

**Review path:**

1. Service discovery and gateway: [Eureka application](bank-ms-app/discovery-service/src/main/java/net/sdia/discoveryservice/DiscoveryServiceApplication.java), [gateway routes](bank-ms-app/gateway-service/src/main/resources/application.yml).
2. Customer and account APIs: [customer controller](bank-ms-app/customer-service/src/main/java/net/sdia/customerservice/web/CustomerRestController.java), [account controller](bank-ms-app/ebank-service/src/main/java/net/sdia/ebankservice/web/BankAccountRestController.java), [Feign client](bank-ms-app/ebank-service/src/main/java/net/sdia/ebankservice/feign/CustomerRestClient.java).
3. AI assistant and MCP tools: [chat agent](bank-ms-app/ebankbot/src/main/java/net/sdia/app/ebankbot/agents/EbankAIAgent.java), [chat endpoint](bank-ms-app/ebankbot/src/main/java/net/sdia/app/ebankbot/controllers/EbankChatbotController.java), [customer tools](bank-ms-app/customer-service/src/main/java/net/sdia/customerservice/services/CustomerService.java), [account tools](bank-ms-app/ebank-service/src/main/java/net/sdia/ebankservice/services/EBankService.java).
4. Angular UI: [routes and navigation](bank-ms-app/angular-front/src/app/app.routes.ts), [account list](bank-ms-app/angular-front/src/app/accounts/accounts.ts), [chat UI](bank-ms-app/angular-front/src/app/bot-ui/bot-ui.ts), [account model and request status](bank-ms-app/angular-front/src/app/model/account.model.ts).

**Concepts:** service discovery, gateway routing, synchronous service calls, circuit breakers, MCP tool exposure, chat memory, standalone Angular components, routing, HTTP observables, and Markdown responses.

**Run:** follow [bank-ms-app setup](bank-ms-app/README.md) for the backend; then run `cd bank-ms-app/angular-front && npm install && npm start` for the UI at `http://localhost:4200`.

## `event-driven-kafka` — event-driven messaging and stream analytics

**Stack:** Java 21, Spring Boot 3.4.2, Spring Cloud Stream, Apache Kafka, Kafka Streams, Docker Compose, Server-Sent Events.

**Review path:** [PageEvent](event-driven-kafka/src/main/java/net/app/springkafka/events/PageEvent.java) → [Consumer, Supplier, and Function](event-driven-kafka/src/main/java/net/app/springkafka/hanndlers/PageEventHandler.java) → [StreamBridge publishing and analytics query](event-driven-kafka/src/main/java/net/app/springkafka/controllers/PageEventController.java) → [bindings](event-driven-kafka/src/main/resources/application.properties) → [live chart](event-driven-kafka/src/main/resources/static/index.html).

**Concepts:** event-driven messaging, producer/consumer roles, function-based bindings, windowed stream aggregation, interactive queries, and SSE.

**Run:** follow [event-driven-kafka setup](event-driven-kafka/README.md). Source: [teacher's linked project](https://github.com/mohamedYoussfi/event-driven-kafka-spring-cloud-stream).

## `event-sourcing-cqrs` — event sourced account and CQRS read model

**Stack:** Java 21, Spring Boot, Axon Framework, Axon Server, PostgreSQL, Spring Data JPA, Angular 17, Docker Compose.

**Review path:**

1. Commands and domain events: [commands](event-sourcing-cqrs/src/main/java/net/app/command/commands), [events and DTOs](event-sourcing-cqrs/src/main/java/net/app/commons).
2. Aggregate state and command rules: [AccountAggregate](event-sourcing-cqrs/src/main/java/net/app/command/aggregates/AccountAggregate.java).
3. Read model projection and queries: [event handlers](event-sourcing-cqrs/src/main/java/net/app/query/handlers/AccountEventHandler.java), [query API](event-sourcing-cqrs/src/main/java/net/app/query/controllers/AccountQueryController.java).
4. Angular account statement and live events: [frontend](event-sourcing-cqrs/accounts-front/src/app).
5. Run notes and source scope: [project README](event-sourcing-cqrs/README.md).

**Concepts:** commands express intent; events record accepted changes; aggregates rebuild state; event handlers project events into a query database; CQRS separates write and read models; subscription queries stream updates.

## `spring-angular-keycloak` — OAuth2/OIDC security with Keycloak

**Stack:** Java 21, Spring Boot, Spring Security Resource Server, Keycloak, Angular 17, H2, OpenFeign.

**Review path:** [inventory API security and role checks](spring-angular-keycloak/inventory-service/src/main/java/net/app/inventoryservice/security/SecurityConfig.java), [Keycloak role conversion](spring-angular-keycloak/inventory-service/src/main/java/net/app/inventoryservice/security/JwtAuthConverter.java), [caller token forwarding](spring-angular-keycloak/order-service/src/main/java/net/app/orderservice/interceptors/FeignInterceptor.java), [Angular Keycloak setup](spring-angular-keycloak/ecom-app-angular/src/app/app.module.ts), [role guard and routes](spring-angular-keycloak/ecom-app-angular/src/app/guards/auth.guard.ts).

**Concepts:** OIDC login, JWT validation, realm-role authorization, CORS, stateless APIs, token propagation between services, and role-protected Angular routes. See the [project run notes](spring-angular-keycloak/README.md).
