# Spring Boot Microservices

Event-driven microservices architecture using Spring Boot, Kafka, and PostgreSQL.

## Services
- **order-service** — creates orders, publishes events to Kafka
- **payment-service** — consumes order events, processes payments with circuit breaker
- **inventory-service** — manages stock with Redis caching

## Stack
- Spring Boot 3.2, Spring Kafka, Spring Data JPA
- Resilience4j circuit breaker
- PostgreSQL, Redis
- Docker Compose

## Running
```bash
docker-compose up --build
```
