# 🛒 Shopsy (Spring Boot + MySQL)

A **backend-only E-commerce application** built with **Spring Boot and Java**, providing secure RESTful APIs for managing users, products, carts, and orders.  
The application uses **MySQL** for data storage and follows **clean architecture** for maintainability and scalability.

---

## 🚀 Features

- **User Management**
  - Registration and login
  - Role-Based Access Control (ADMIN, USER)
  - Profile management
- **Product Management**
  - Create, read, update, and delete products
  - Product categories and inventory tracking
- **Cart Management**
  - Add/remove items to/from cart
  - View cart items per user
- **Order Management**
  - Place and manage orders (planned)
- **Security**
  - JWT (on going)
  - Role-based endpoint security
- **RESTful API Design**
  - Structured endpoints for frontend or third-party integration
- **Database Integration**
  - MySQL with Workbench schema design

---

## 🛠️ Tech Stack

- **Java**  
- **Spring Boot**  
- **Spring Web**  
- **Spring Security**  
- **Spring Data JPA**  
- **MySQL**  
- **Maven**

---

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.example.ecommerce
│   │       ├── controller       # REST APIs (User, Product, Cart, CartItem, Order)
│   │       ├── service          # Business logic
│   │       ├── repository       # JPA repositories for database access
│   │       ├── model            # Entity classes
│   │       ├── security         # Spring Security config (Auth + RBAC)
│   │       └── ECommerceApplication.java
│   └── resources
│       ├── application.properties.example  # Template config
│       └── application.yml
└── test
    └── java
```
