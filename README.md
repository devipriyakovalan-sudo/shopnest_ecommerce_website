# 🛍️ ShopNest — Full Stack E-Commerce Application

A complete e-commerce clone built with **React.js** (Frontend) + **Java Spring Boot** (Backend) + **MySQL** (Database).

---

## 🗂️ Project Structure

```
shopnest/
├── shopnest-frontend.html     ← React.js Single Page App
└── shopnest-backend/          ← Spring Boot REST API
    ├── pom.xml
    └── src/main/java/com/shopnest/
        ├── ShopNestApplication.java
        ├── model/
        │   ├── Product.java
        │   ├── User.java
        │   ├── Order.java
        │   └── OrderItem.java
        ├── repository/
        │   ├── ProductRepository.java
        │   ├── UserRepository.java
        │   └── OrderRepository.java
        ├── controller/
        │   ├── ProductController.java
        │   ├── AuthController.java
        │   └── OrderController.java
        ├── config/
        │   ├── SecurityConfig.java
        │   └── JwtUtil.java
        └── dto/
            ├── AuthRequest.java
            ├── AuthResponse.java
            ├── RegisterRequest.java
            └── OrderRequest.java
```

---

## ⚙️ Tech Stack

| Layer      | Technology                          |
|------------|-------------------------------------|
| Frontend   | React.js, HTML5, CSS3, JavaScript   |
| Backend    | Java 17, Spring Boot 3.2            |
| Database   | MySQL 8.0                           |
| ORM        | Spring Data JPA + Hibernate         |
| Security   | Spring Security + JWT               |
| Build Tool | Maven                               |

---

## 🚀 How to Run

### Step 1 — Frontend
Just open `shopnest-frontend.html` in your browser. No installation needed!

### Step 2 — Backend Setup

#### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

#### Database Setup
```sql
CREATE DATABASE shopnest_db;
CREATE USER 'shopnest'@'localhost' IDENTIFIED BY 'yourpassword';
GRANT ALL ON shopnest_db.* TO 'shopnest'@'localhost';
```

#### Configure application.properties
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shopnest_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

#### Run
```bash
cd shopnest-backend
mvn clean install
mvn spring-boot:run
```
Backend runs at: `http://localhost:8080`

---

## 📡 REST API Endpoints

### 🔐 Auth
| Method | URL                    | Description        |
|--------|------------------------|--------------------|
| POST   | /api/auth/register     | Register new user  |
| POST   | /api/auth/login        | Login & get token  |

### 📦 Products
| Method | URL                            | Description            |
|--------|--------------------------------|------------------------|
| GET    | /api/products                  | Get all products       |
| GET    | /api/products/{id}             | Get product by ID      |
| GET    | /api/products/category/{cat}   | Filter by category     |
| GET    | /api/products/search?q=laptop  | Search products        |
| GET    | /api/products/sale             | Get sale products      |
| GET    | /api/products/new-arrivals     | Get new arrivals       |
| GET    | /api/products/top-rated        | Get top rated          |
| POST   | /api/products                  | Create product (Admin) |
| PUT    | /api/products/{id}             | Update product (Admin) |
| DELETE | /api/products/{id}             | Delete product (Admin) |

### 🛒 Orders
| Method | URL                          | Description          |
|--------|------------------------------|----------------------|
| POST   | /api/orders                  | Place new order      |
| GET    | /api/orders/user/{userId}    | Get user's orders    |
| GET    | /api/orders/{id}             | Get order by ID      |
| PUT    | /api/orders/{id}/status      | Update order status  |

---

## 📬 Sample API Requests (Postman)

### Register
```json
POST http://localhost:8080/api/auth/register
{
  "name": "Devipriya Kovalan",
  "email": "devi@example.com",
  "password": "password123",
  "phone": "9876543210"
}
```

### Login
```json
POST http://localhost:8080/api/auth/login
{
  "email": "devi@example.com",
  "password": "password123"
}
```

### Add Product
```json
POST http://localhost:8080/api/products
{
  "name": "Wireless Headphones",
  "category": "Electronics",
  "description": "Premium noise-cancelling headphones",
  "price": 2999.00,
  "oldPrice": 5999.00,
  "stock": 50,
  "rating": 4.8,
  "reviews": 1240,
  "badge": "SALE",
  "isNew": false
}
```

### Place Order
```json
POST http://localhost:8080/api/orders
{
  "userId": 1,
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ],
  "shippingAddress": "9/45 Boopathy Nagar, Arcot, Ranipet - 632503",
  "paymentMethod": "UPI"
}
```

---

## ✨ Features

### Frontend
- ✅ Responsive React SPA with beautiful UI
- ✅ Product listing with category filter
- ✅ Search functionality
- ✅ Add to cart with quantity control
- ✅ Wishlist toggle
- ✅ Slide-out cart drawer
- ✅ Toast notifications
- ✅ Promo banner
- ✅ Multi-page navigation (Home, Shop, About)

### Backend
- ✅ RESTful API with Spring Boot
- ✅ MySQL database with JPA/Hibernate
- ✅ JWT Authentication
- ✅ Spring Security
- ✅ Order management system
- ✅ Soft delete for products
- ✅ CORS configuration
- ✅ Input validation

---

## 👩‍💻 Built By

**Devipriya Kovalan** — B.E. Computer Science, 2026 Batch  
Full Stack Developer | React.js · Java · Spring Boot · MySQL

---
