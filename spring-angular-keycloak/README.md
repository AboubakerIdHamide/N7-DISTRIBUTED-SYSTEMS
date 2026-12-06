# Spring, Angular, OAuth2, and Keycloak

Two Spring Boot resource servers and an Angular client demonstrate OIDC login, JWT validation, role mapping, protected API routes, and Angular route guards.

**Stack:** Java 21, Spring Boot 3.2, Spring Security OAuth2 Resource Server, Keycloak 23, Angular 17, Keycloak Angular, H2, OpenFeign.

## Review path

1. Stateless API security, CORS, JWT issuer, and H2 access: [inventory security](inventory-service/src/main/java/net/app/inventoryservice/security/SecurityConfig.java), [order security](order-service/src/main/java/net/app/orderservice/security/SecurityConfig.java).
2. Map Keycloak `realm_access.roles` into Spring authorities: [inventory converter](inventory-service/src/main/java/net/app/inventoryservice/security/JwtAuthConverter.java), [order converter](order-service/src/main/java/net/app/orderservice/security/JwtAuthConverter.java).
3. Check method permissions and forward the caller's token across Feign: [product API](inventory-service/src/main/java/net/app/inventoryservice/web/ProductRestController.java), [Feign interceptor](order-service/src/main/java/net/app/orderservice/interceptors/FeignInterceptor.java).
4. Initialize Keycloak and protect Angular routes: [Keycloak setup](ecom-app-angular/src/app/app.module.ts), [role guard and routes](ecom-app-angular/src/app/guards/auth.guard.ts), [navigation](ecom-app-angular/src/app/app.component.html).

## Keycloak and run

Start a Keycloak 23 server on `http://localhost:8080`. Create realm `bdcc-realm`, realm roles `USER` and `ADMIN`, and the Angular client `ecom-client-ang`. Configure the client as a browser/public client with the Angular origin and callback (`http://localhost:4200/*`). Create users and assign realm roles; `user1` is a USER example, while `user2` has USER and ADMIN in the lesson.

Run each backend in its own terminal:

```sh
cd inventory-service && mvn spring-boot:run
cd order-service && mvn spring-boot:run
```

Inventory listens on `8087`; orders listens on `8088`. Run the Angular client separately:

```sh
cd ecom-app-angular && npm ci && npm start
```

The UI runs on `http://localhost:4200`. `/api/products` requires ADMIN; `/api/products/{id}` requires USER. The Angular routes apply the same roles. Token requests and Keycloak administration are done against the local Keycloak server; external identity providers need their own client credentials.

The lesson also demonstrates refresh tokens, client-credentials tokens, OTP setup, password policy, and login themes in the Keycloak console.
