# Microservices Demo Project

This repository demonstrates a Spring Boot microservices architecture with service discovery, REST APIs, and database integration.  
It is currently **in progress** and will be expanded with additional services.

---

## 📌 Current Services

- **Eureka Server**  
  Runs on port **8761** and acts as the service registry.

- **Restaurant Service**  
  Runs on port **9091** and provides REST endpoints for managing restaurants.  
  Database used: **PostgreSQL**.

---

## 🚀 Evidence of Progress

### Swagger UI Screenshot

![Swagger UI](images/swagger.png)

### Eureka Dashboard Screenshot

![Eureka Dashboard](images/eureka.png)

### ✅ Swagger UI (Restaurant Service)

The Restaurant Service exposes REST endpoints documented via Swagger/OpenAPI:

- `POST /restaurant/addRestaurant` → Add a new restaurant
- `GET /restaurant/fetchRestaurantById` → Fetch a restaurant by ID
- `GET /restaurant/fetchAllRestaurants` → Fetch all restaurants (supports pagination)

![Swagger UI Screenshot](attachments/f1zxTJMb2xgevZ858L732.png)

---

### ✅ Eureka Dashboard

The Eureka Server shows the Restaurant Service successfully registered and running:

- Application: **RESTAURANT-SERVICE**
- Status: **UP**
- Instance: `pope:restaurant-service:9091`

![Eureka Dashboard Screenshot](attachments/vAJwe5imTKfGTyzFgYVPu.png)

---

## 🛠️ Tech Stack

- **Spring Boot 3.x**
- **Spring Cloud Netflix Eureka**
- **Spring Data JPA**
- **PostgreSQL**
- **Swagger / Springdoc OpenAPI**

---

## 📅 Roadmap

- Add **Order Service** (manages orders)
- Add **Customer Service** (manages customers)
- Integrate **API Gateway** for routing and centralized entry point
- Docker Compose setup for running all services together

---

## ▶️ How to Run

1. Start Eureka Server:
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```
