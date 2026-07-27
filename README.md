# 🛒 E-Commerce Microservices Backend

<h3 align="center">Production-Ready E-Commerce Backend using Spring Boot Microservices</h3>

<p align="center">
A scalable backend application built using Spring Boot Microservices with API Gateway, Service Discovery, Centralized Configuration, Docker, PostgreSQL, MongoDB, Prometheus, and Grafana for monitoring.
</p>

---

## 📜 Table of Contents

- [📌 Project Overview](#-project-overview)
- [✨ Features](#-features)
- [🏗️ System Architecture](#-system-architecture)
- [🧩 Microservices](#-microservices)
- [🔗 API Gateway](#-api-gateway)
- [⚙️ Configuration](#-configuration)
- [🐳 Docker Deployment](#-docker-deployment)
- [📊 Monitoring](#-monitoring)
- [🗄️ Databases](#-databases)
- [🛠️ Technologies Used](#-technologies-used)
- [🚀 Getting Started](#-getting-started)
- [📸 Screenshots](#-screenshots)

---

# 📌 Project Overview

This project is a **production-oriented E-Commerce Backend** developed using **Spring Boot Microservices Architecture**.

Instead of building a single monolithic application, the project is divided into independent services that communicate through REST APIs.

The architecture includes:

- API Gateway
- Eureka Service Discovery
- Spring Cloud Config Server
- Product Service
- User Service
- Order Service
- Dockerized deployment
- Prometheus Metrics
- Grafana Dashboards

The system demonstrates how modern backend applications are built for scalability, maintainability, and fault isolation.

---

# ✨ Features

- ✅ Microservices Architecture
- ✅ API Gateway Routing
- ✅ Eureka Service Discovery
- ✅ Centralized Configuration Server
- ✅ Docker & Docker Compose Deployment
- ✅ Product Management
- ✅ User Management
- ✅ Order Management
- ✅ PostgreSQL Integration
- ✅ MongoDB Integration
- ✅ Spring Data JPA
- ✅ RESTful APIs
- ✅ Actuator Metrics
- ✅ Prometheus Monitoring
- ✅ Grafana Dashboards
- ✅ Production-ready layered architecture

---

# 🏗️ System Architecture

> Replace the image below with your architecture diagram.

<p align="center">
<img src="images/architecture.png" width="100%">
</p>

```
                           +----------------+
                           |     Client     |
                           +-------+--------+
                                   |
                                   |
                          API Requests
                                   |
                                   v
                         +------------------+
                         |    API Gateway   |
                         +--------+---------+
                                  |
          ----------------------------------------------
          |                     |                      |
          |                     |                      |
          v                     v                      v
 +----------------+     +----------------+     +----------------+
 | Product Service|     | User Service   |     | Order Service  |
 +--------+-------+     +--------+-------+     +--------+-------+
          |                      |                      |
          |                      |                      |
          v                      v                      v
   PostgreSQL Database      MongoDB Database     PostgreSQL Database

                    ^
                    |
             Eureka Discovery Server
                    |
             Config Server

                    |
           Prometheus Monitoring
                    |
               Grafana Dashboard
```

---

# 🧩 Microservices

## 📦 Product Service

Responsible for product management.

### Features

- Add Product
- Update Product
- Delete Product
- Get Product
- Product Inventory

Database:

- PostgreSQL

---

## 👤 User Service

Responsible for managing users.

### Features

- Register User
- Get User Details
- Update User
- Delete User

Database:

- MongoDB

---

## 📦 Order Service

Responsible for order processing.

### Features

- Place Order
- View Orders
- Order Validation
- Order History

Database:

- PostgreSQL

---

## ⚙️ Config Server

Provides centralized configuration for all microservices.

Benefits:

- Externalized configuration
- Easy environment management
- Single source of configuration

---

## 🔍 Eureka Discovery Server

Handles service registration and discovery.

Benefits:

- Automatic registration
- Dynamic service lookup
- Load balancing support

---

# 🔗 API Gateway

All client requests pass through the API Gateway.

Responsibilities:

- Request Routing
- Load Balancing
- Central Entry Point
- Security Integration (future enhancement)
- Rate Limiting (future enhancement)

---

# ⚙️ Configuration

Example `application.properties`

```properties
spring.application.name=product-service

server.port=8081

spring.datasource.url=jdbc:postgresql://localhost:5432/productdb
spring.datasource.username=postgres
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update

management.endpoints.web.exposure.include=*
management.endpoint.prometheus.enabled=true
```

---

# 🐳 Docker Deployment

The project is fully containerized using Docker.

Services deployed using Docker Compose:

- Config Server
- Eureka Server
- API Gateway
- Product Service
- User Service
- Order Service
- PostgreSQL
- MongoDB
- Prometheus
- Grafana

Run the project:

```bash
docker-compose up --build
```

Stop the project:

```bash
docker-compose down
```

---

# 📊 Monitoring

The project includes production-grade monitoring using:

## Spring Boot Actuator

Provides health checks and application metrics.

Example:

```
/actuator/health
```

```
/actuator/prometheus
```

---

## Prometheus

Collects metrics from all microservices.

Metrics include:

- JVM Memory
- Heap Usage
- CPU Usage
- HTTP Requests
- Response Time
- Application Uptime

---

## Grafana

Visualizes metrics collected by Prometheus.

Example Dashboards:

- JVM Memory
- CPU Usage
- Request Count
- Response Time
- Service Uptime
- HTTP Status Codes

---

# 🗄️ Databases

| Service | Database |
|----------|----------|
| Product Service | PostgreSQL |
| User Service | MongoDB |
| Order Service | PostgreSQL |

---

# 🛠️ Technologies Used

## Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Cloud

## Microservices

- API Gateway
- Eureka Discovery
- Config Server

## Databases

- PostgreSQL
- MongoDB

## Monitoring

- Spring Boot Actuator
- Prometheus
- Grafana

## DevOps

- Docker
- Docker Compose

## Build Tool

- Maven

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/your-username/ecom-microservices.git
```

---

## Build Project

```bash
mvn clean install
```

---

## Run Docker

```bash
docker-compose up --build
```

---

## Start Services

1. Config Server
2. Eureka Server
3. API Gateway
4. Product Service
5. User Service
6. Order Service

---

# 📸 Screenshots

Add screenshots here.

```
images/
│
├── architecture.png
├── eureka-dashboard.png
├── grafana-dashboard.png
├── prometheus.png
├── product-api.png
└── order-api.png
```

---

# 📈 Future Improvements

- JWT Authentication
- Spring Security
- OAuth2 Integration
- Distributed Tracing (Zipkin)
- RabbitMQ/Kafka Event Messaging
- Kubernetes Deployment
- CI/CD Pipeline
- Redis Caching
- Elasticsearch

---

# 👨‍💻 Author

**Thulasiram P**

Backend Developer | Java | Spring Boot | Microservices | Docker | PostgreSQL | MongoDB | Prometheus | Grafana

---

## ⭐ If you found this project useful, consider giving it a Star!
