# APCommerce E-Commerce Platform

> **Project Status:** 🚧 Under Development

APCommerce is a modular, microservices-based e-commerce platform built with Java and Spring Boot. It is designed for scalability, maintainability, and flexibility, supporting core commerce features such as product management, order processing, authentication, and centralized configuration.

> **Note:** This project is actively being developed. Features, APIs, and documentation may change frequently.

## Architecture

The platform consists of several independent microservices:

- **Config Server**: Centralized configuration management for all services using Spring Cloud Config.
- **Eureka Server**: Service discovery for dynamic registration and lookup of microservices.
- **Gateway**: API gateway for routing, filtering, and securing requests to backend services.
- **Auth Service**: Handles user authentication, registration, and security.
- **Product Service**: Manages product catalog, details, and inventory.
- **Order Service**: Handles order creation, tracking, and history.

Each service is independently deployable and communicates via REST APIs.

## Key Features

- **Microservices Architecture**: Decoupled services for scalability and maintainability.
- **Centralized Configuration**: Manage service configs from a single source.
- **Service Discovery**: Dynamic registration and lookup using Eureka.
- **API Gateway**: Central entry point with custom filters (e.g., UUID request tracking).
- **Authentication & Security**: Secure endpoints and manage user sessions.
- **Product & Order Management**: Full CRUD operations for products and orders.

## Service Details

### Config Server
- Centralizes configuration for all microservices.
- Uses Spring Cloud Config.

### Eureka Server
- Provides service discovery for all microservices.
- Ensures high availability and dynamic scaling.

### Gateway
- Routes and filters requests to backend services.
- Implements custom filters for logging, authentication, and request tracking.

### Auth Service
- Manages user registration, login, and authentication.
- Secures endpoints using JWT or session-based authentication.

### Product Service
- Handles product catalog, details, and inventory management.
- Supports CRUD operations for products.

### Order Service
- Manages order creation, tracking, and history.
- Supports CRUD operations for orders.

## Getting Started

1. **Clone the repository**
2. **Build all services**:
   ```
   mvn clean install
   ```
3. **Start services in order**:
   - Config Server
   - Eureka Server
   - Gateway
   - Auth Service
   - Product Service
   - Order Service
   
   Example (from each service directory):
   ```
   mvn spring-boot:run
   ```
4. **Access the platform** via the Gateway (default port: 8080).

## Technologies Used

- Java 17+
- Spring Boot
- Spring Cloud (Config, Eureka, Gateway)
- Maven
- REST APIs

## License

MIT
