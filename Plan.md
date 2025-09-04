# Microservice Skeleton Implementation Plan

## Step 1: Create Root Project Structure
Create a multi-module Maven project with the following structure:
- **config-server** (Configuration management)
- **eureka-server** (Service discovery)
- **gateway** (API Gateway with filters)
- **auth-service** (Authentication service)
- **product-service** (Product APIs)
- **order-service** (Order APIs)

## Step 2: Product Service APIs (2-3 endpoints)
- `GET /products` - Get all products
- `GET /products/{id}` - Get product by ID
- `POST /products` - Create new product

## Step 3: Order Service APIs (2-3 endpoints)
- `GET /orders` - Get all orders
- `GET /orders/{id}` - Get order by ID
- `POST /orders` - Create new order (with Feign client to Product Service)

## Step 4: Key Features Implementation
- **Feign Client** for synchronous communication between Order and Product services
- **Gateway filters** for UUID header injection
- **Eureka integration** for service discovery
- **Basic authentication** setup
- **Swagger Contract-First** (API-First Development)
- **Code generation** from OpenAPI specifications
- **In-memory data storage** using HashMap/Collections

## Step 5: Configuration Setup
- Bootstrap configurations for each service
- Eureka client configurations
- Gateway routing rules
- Feign client configurations

## Implementation Deliverables
1. **Root pom.xml** with all modules
2. **Each microservice** with basic structure
3. **Essential configurations** for Spring Boot, Eureka, Gateway
4. **Sample APIs** with in-memory data storage
5. **Feign client** setup for inter-service communication
6. **Basic authentication** and gateway filters

## Project Structure
```
ap-commerce/
├── pom.xml (parent)
├── config-server/
├── eureka-server/
├── gateway/
├── auth-service/
├── product-service/
└── order-service/
```


## Technology Stack
- Spring Boot 3.5.x
- Spring Cloud 2024.0.x (Kilburn)
- Netflix Eureka
- Spring Cloud Gateway
- OpenFeign
- OpenAPI 3 Specifications (Contract-First)
- Swagger Codegen/OpenAPI Generator
- SpringDoc OpenAPI 3
- Maven
- Java 17+
