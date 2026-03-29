# 🛒 Inventory Management System (Microservices)

## 📌 About the Project

This project is a **microservices-based inventory management system** built for a grocery / essentials delivery application.

The main idea is to:

* manage products
* track inventory in real time
* connect multiple services using microservice architecture

Instead of building everything in one application, the system is divided into multiple services so that it is easy to scale and maintain.

---

## 🧱 Services Used

* **Eureka Server** → for service registration
* **API Gateway** → single entry point
* **Product Service** → manages product details
* **Inventory Service** → manages stock

---

## 🔄 How the System Works

### Simple Flow

```
User → API Gateway → Product Service → Inventory Service → Database
```

---

### When placing an order

```
1. User sends request to API Gateway
2. Gateway forwards request to Product Service
3. Product Service checks stock using Inventory Service
4. Inventory Service verifies quantity
5. If available → stock is reduced
6. Response is sent back to user
```

---

## 🌐 API Gateway Flow

```
Client Request
     ↓
API Gateway (8080)
     ↓
Checks path (/products or /inventory)
     ↓
Uses Eureka to find service
     ↓
Routes request to correct service
```

---

## 🧭 Eureka Server Flow

```
Service starts
     ↓
Registers with Eureka
     ↓
Eureka keeps service list
     ↓
Other services use service name instead of localhost
```

---

## 🔗 Service Communication

* Product Service communicates with Inventory Service using **Feign Client**
* No hardcoded URLs are used
* Communication happens using service names via Eureka

---

## ⚙️ Technologies Used

* Spring Boot
* Spring Cloud
* Eureka Server
* API Gateway
* OpenFeign
* MySQL
* Maven

---

## 🚀 How to Run

1. Start Eureka Server (port 8761)
2. Start Inventory Service (port 8082)
3. Start Product Service (port 8081)
4. Start API Gateway (port 8080)

---

## 🔥 Sample APIs

Get products:

```
http://localhost:8080/products
```

Check stock:

```
http://localhost:8080/inventory/check?productId=1&qty=2
```

Place order:

```
http://localhost:8080/products/order?productId=1&qty=2
```

---

## 💡 Why Microservices?

* easy to scale
* services are independent
* better structure
* easier debugging

---

## 🔮 Future Improvements

* Add authentication (JWT)
* Add Kafka for real-time updates
* Add Docker support

---

## 👨‍💻 Developed By

Saran S
