<div align="center">

# 🛒 E-Commerce Microservices Backend

### Production-Ready E-Commerce Backend using Spring Boot Microservices

A scalable backend application built using **Spring Boot Microservices** with API Gateway, Service Discovery, Centralized Configuration, Docker, PostgreSQL, MongoDB, and Prometheus/Grafana monitoring.

<br>

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=for-the-badge&logo=mongodb&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

---

## 📜 Table of Contents

- [📌 Project Overview](#-project-overview)
- [🧰 Tech Stack](#-tech-stack)
- [🏗️ System Architecture](#️-system-architecture)
- [📂 Project Structure](#-project-structure)
- [✨ Features](#-features)
- [🧩 Microservices Overview](#-microservices-overview)
- [🔗 API Gateway](#-api-gateway)
- [🔄 Request Flow](#-request-flow)
- [⚙️ Configuration](#️-configuration)
- [🐳 Docker Architecture & Deployment](#-docker-architecture--deployment)
- [📊 Monitoring](#-monitoring)
- [🗄️ Databases](#️-databases)
- [🚀 Getting Started](#-getting-started)
- [📘 API Documentation](#-api-documentation)
- [📸 Screenshots](#-screenshots)
- [📈 Future Enhancements](#-future-enhancements)
- [👨‍💻 Author](#-author)

---

## 📌 Project Overview

This project is a **production-oriented E-Commerce Backend** developed using **Spring Boot Microservices Architecture**.

Instead of building a single monolithic application, the project is divided into independent services that communicate through REST APIs. The architecture includes:

- API Gateway
- Eureka Service Discovery
- Spring Cloud Config Server
- Product Service
- User Service
- Order Service
- Dockerized deployment
- Prometheus Metrics
- Grafana Dashboards

The system demonstrates how modern backend applications are built for **scalability**, **maintainability**, and **fault isolation**.

---

## 🧰 Tech Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,maven,postgres,mongodb,docker,git,github,idea,prometheus,grafana" />
</p>

| Category | Technologies |
|---|---|
| **Backend** | Java 21, Spring Boot, Spring Web, Spring Data JPA, Spring Cloud |
| **Microservices** | API Gateway, Eureka Discovery, Config Server |
| **Databases** | PostgreSQL, MongoDB |
| **Monitoring** | Spring Boot Actuator, Prometheus, Grafana |
| **DevOps** | Docker, Docker Compose |
| **Build Tool** | Maven |
| **IDE** | IntelliJ IDEA |

---

## 🏗️ System Architecture

<summary>📄 View original ASCII architecture diagram</summary>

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

</details>

---

## 📂 Project Structure

```
ecom-microservices/
├── api-gateway/                  # Single entry point, request routing
│   ├── src/
│   └── pom.xml
├── config-server/                 # Centralized externalized configuration
│   ├── src/
│   └── pom.xml
├── eureka-server/                 # Service registration & discovery
│   ├── src/
│   └── pom.xml
├── product-service/               # Product management (PostgreSQL)
│   ├── src/
│   └── pom.xml
├── user-service/                  # User management (MongoDB)
│   ├── src/
│   └── pom.xml
├── order-service/                 # Order processing (PostgreSQL)
│   ├── src/
│   └── pom.xml
├── docker-compose.yml              # Multi-container orchestration
├── images/                         # Architecture & dashboard screenshots
│   ├── architecture.png
│   ├── eureka-dashboard.png
│   ├── grafana-dashboard.png
│   ├── prometheus.png
│   ├── product-api.png
│   └── order-api.png
└── README.md
```

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

### 🧩 Architecture
- Microservices Architecture
- API Gateway Routing
- Eureka Service Discovery
- Centralized Configuration Server
- Production-ready layered architecture

</td>
<td width="50%" valign="top">

### 📦 Domain Capabilities
- Product Management
- User Management
- Order Management
- RESTful APIs

</td>
</tr>
<tr>
<td width="50%" valign="top">

### 🗄️ Data & Persistence
- PostgreSQL Integration
- MongoDB Integration
- Spring Data JPA

</td>
<td width="50%" valign="top">

### 📊 Monitoring & Deployment
- Actuator Metrics
- Prometheus Monitoring
- Grafana Dashboards
- Docker & Docker Compose Deployment

</td>
</tr>
</table>

---

## 🧩 Microservices Overview

| Service | Description | Database |
|---|---|---|
| **API Gateway** | Single entry point for all client requests. Handles request routing, load balancing, and will support security/rate limiting as future enhancements | — |
| **Config Server** | Provides centralized, externalized configuration for all microservices — enabling easy environment management from a single source | — |
| **Eureka Server** | Handles service registration and discovery, enabling automatic registration, dynamic service lookup, and load balancing support | — |
| **Product Service** | Manages products — add, update, delete, get product, and product inventory | PostgreSQL |
| **User Service** | Manages users — register, get user details, update, and delete | MongoDB |
| **Order Service** | Handles order processing — place order, view orders, order validation, and order history | PostgreSQL |

### 📦 Product Service
**Features:** Add Product · Update Product · Delete Product · Get Product · Product Inventory
**Database:** PostgreSQL

### 👤 User Service
**Features:** Register User · Get User Details · Update User · Delete User
**Database:** MongoDB

### 📦 Order Service
**Features:** Place Order · View Orders · Order Validation · Order History
**Database:** PostgreSQL

### ⚙️ Config Server
Provides centralized configuration for all microservices.
**Benefits:** Externalized configuration · Easy environment management · Single source of configuration

### 🔍 Eureka Discovery Server
Handles service registration and discovery.
**Benefits:** Automatic registration · Dynamic service lookup · Load balancing support

---

## 🔗 API Gateway

All client requests pass through the API Gateway.

**Responsibilities:**
- Request Routing
- Load Balancing
- Central Entry Point
- Security Integration *(future enhancement)*
- Rate Limiting *(future enhancement)*

---

## 🔄 Request Flow

```
Client
  ↓
API Gateway
  ↓
Microservices
  ↓
Database
```

1. The **Client** sends a request to the system.
2. The **API Gateway** receives the request and routes it to the correct microservice.
3. The target **microservice** (Product / User / Order) processes the business logic.
4. The microservice reads from or writes to its dedicated **database**.

---

## ⚙️ Configuration

Example `application.properties`:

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

## 🐳 Docker Architecture & Deployment

The project is fully containerized using **Docker**. All services communicate over a shared Docker network — each service registers itself with **Eureka**, pulls its configuration from the **Config Server**, and is reachable through the **API Gateway**.

**Services deployed via Docker Compose:**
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

**Run the project:**
```bash
docker-compose up --build
```

**Stop the project:**
```bash
docker-compose down
```

---

## 📊 Monitoring

The project includes production-grade monitoring using:

### Spring Boot Actuator
Provides health checks and application metrics.

```
/actuator/health
/actuator/prometheus
```

### Prometheus
Collects metrics from all microservices, including:
- JVM Memory
- Heap Usage
- CPU Usage
- HTTP Requests
- Response Time
- Application Uptime

<p align="center">
  <b>Prometheus Dashboard</b><br>
  <img src="images/prometheus.png" width="100%">
</p>

### Grafana
Visualizes metrics collected by Prometheus. Example dashboards:
- JVM Memory
- CPU Usage
- Request Count
- Response Time
- Service Uptime
- HTTP Status Codes

<p align="center">
  <b>Grafana Dashboard</b><br>
  <img src="images/grafana-dashboard.png" width="100%">
</p>

---

## 🗄️ Databases

| Service | Database |
|---|---|
| Product Service | PostgreSQL |
| User Service | MongoDB |
| Order Service | PostgreSQL |

---

## 🚀 Getting Started

### Step 1 — Clone the repository
```bash
git clone https://github.com/your-username/ecom-microservices.git
cd ecom-microservices
```

### Step 2 — Build the project
```bash
mvn clean install
```

### Step 3 — Run with Docker
```bash
docker-compose up --build
```

### Step 4 — Or start services individually
1. Config Server
2. Eureka Server
3. API Gateway
4. Product Service
5. User Service
6. Order Service

### Step 5 — Verify
- Eureka Dashboard → `http://localhost:8761`
- API Gateway → `http://localhost:8080`
- Prometheus → `http://localhost:9090`
- Grafana → `http://localhost:3000`

---

## 📘 API Documentation

Each microservice exposes RESTful APIs for its domain, accessible through the API Gateway.

| Method | Endpoint (via Gateway) | Description |
|---|---|---|
| `POST` | `/api/products` | Add a product |
| `PUT` | `/api/products/{id}` | Update a product |
| `DELETE` | `/api/products/{id}` | Delete a product |
| `GET` | `/api/products/{id}` | Get a product |
| `GET` | `/api/products` | Get product inventory |
| `POST` | `/api/users/register` | Register a new user |
| `GET` | `/api/users/{id}` | Get user details |
| `PUT` | `/api/users/{id}` | Update user |
| `DELETE` | `/api/users/{id}` | Delete user |
| `POST` | `/api/orders` | Place an order |
| `GET` | `/api/orders` | View orders |
| `GET` | `/api/orders/{id}` | View order history / details |

> 📌 *Add Swagger/OpenAPI links per service once integrated (e.g., `/swagger-ui.html`).*

---

## 📸 Screenshots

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

## 📈 Future Enhancements

| Enhancement | Description |
|---|---|
| 🔐 **JWT Authentication** | Token-based authentication for secured endpoints |
| 🛡️ **Spring Security** | Role-based access control across services |
| 🔑 **OAuth2 Integration** | Third-party and standardized authorization flows |
| 🧵 **Distributed Tracing (Zipkin)** | End-to-end request tracing across microservices |
| 📨 **RabbitMQ / Kafka Event Messaging** | Asynchronous, event-driven communication between services |
| ☸️ **Kubernetes Deployment** | Container orchestration beyond Docker Compose |
| 🔄 **CI/CD Pipeline** | Automated build, test, and deployment |
| ⚡ **Redis Caching** | Faster access to frequently requested data |
| 🔍 **Elasticsearch** | Fast, scalable search across product/order data |

---

## 👨‍💻 Author

**Thulasiram P**
Backend Developer | Java | Spring Boot | Microservices | Docker | PostgreSQL | MongoDB | Prometheus | Grafana

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/<your-username>)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/<your-linkedin>)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:<your-email>)

---

**Made with ☕ and Spring Boot**

</div>
