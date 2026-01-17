# Shopix Notification Service

## Overview
Consumes Kafka events and sends notification emails. It also calls the User
service over gRPC to enrich notification data.

## Tech and Dependencies
- Java 17 (see `pom.xml`)
- Spring Boot, Spring Data JPA
- MySQL (`shopix_db`)
- Kafka consumer (group `notification-service`)
- gRPC client to User service (`localhost:9090`)
- SMTP (Gmail) via Spring Mail

## Configuration
Edit `src/main/resources/application.properties` as needed.

Key settings:
- `server.port=8084`
- `spring.datasource.url=jdbc:mysql://localhost:3306/shopix_db`
- `spring.kafka.bootstrap-servers=localhost:9092`
- `grpc.client.user-service.address=static://localhost:9090`
- `spring.mail.*` for SMTP credentials and settings

Note: Replace the sample mail credentials before running in a shared
environment.

## Run
From this directory:

```bash
./mvnw spring-boot:run
```
