# Billing Software — Role-Based Full-Stack POS & Inventory System

A containerized full-stack billing and inventory management application built with **Java 21, Spring Boot 3.2, Spring Security (JWT), MySQL, AWS S3, Razorpay, and React 19**. Designed for small retail businesses to manage categories, products, staff accounts, customer orders, online payments, and sales analytics through separate **Admin** and **User** workflows.

🔗 **Live Demo:** [spring-boot-billing-system-1.onrender.com](https://spring-boot-billing-system-1.onrender.com)

---

## ✨ Key Features

- **Stateless JWT Role-Based Access Control (RBAC):** Separate `ROLE_ADMIN` and `ROLE_USER` permissions enforced via `SecurityConfig` and `JwtRequestFilter` (`SessionCreationPolicy.STATELESS`).
- **Admin Management:** Create/delete product categories and items with image uploads, register new staff/user accounts, and manage users (`/api/v1.0/admin/**`).
- **Billing & Order Processing:** Browse items by category, place customer orders, retrieve latest orders, and delete orders.
- **Online Payment Integration:** Razorpay order creation and signature verification endpoints (`/api/v1.0/payments/create-order`, `/api/v1.0/payments/verify`).
- **Cloud Media Storage:** Integrated with **AWS S3** (`software.amazon.awssdk:s3`) for product/category image storage *(previously active during initial deployment; AWS S3 uploads are currently inactive following AWS free-tier trial expiration)*.
- **Sales Dashboard:** Live metrics endpoint (`/api/v1.0/dashboard`) for tracking store activity.
- **Dockerized Deployment:** Packaged via Maven Wrapper and `eclipse-temurin:21-jdk` for cloud deployment on Render.

---

## 🛠️ Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot 3.2.5, Spring Web, Spring Data JPA, Spring Security, JWT (`jjwt` 0.11.5), Lombok |
| **Frontend** | React 19, Vite 7, React Router 7, Axios, Bootstrap 5, React Hot Toast |
| **Database** | MySQL (`mysql-connector-j`) |
| **Cloud & Payments** | AWS S3 SDK v2 (`2.30.31` — *used previously before AWS free-tier trial expiration*), Razorpay Java SDK (`1.4.1`) |
| **Deployment** | Docker (`eclipse-temurin:21-jdk`), Maven Wrapper (`mvnw`), Render |

---

## 🔌 REST API Endpoints (`/api/v1.0`)

| Controller | Method | Endpoint | Access |
| :--- | :--- | :--- | :--- |
| **Auth** | `POST` | `/api/v1.0/login` | Public |
| **Auth** | `POST` | `/api/v1.0/encode` | Public |
| **Categories** | `GET` | `/api/v1.0/categories` | `USER`, `ADMIN` |
| **Categories** | `POST` | `/api/v1.0/admin/categories` | `ADMIN` |
| **Categories** | `DELETE` | `/api/v1.0/admin/categories/{categoryId}` | `ADMIN` |
| **Items** | `GET` | `/api/v1.0/items` | `USER`, `ADMIN` |
| **Items** | `POST` | `/api/v1.0/admin/items` | `ADMIN` |
| **Items** | `DELETE` | `/api/v1.0/admin/items/{itemId}` | `ADMIN` |
| **Users** | `POST` | `/api/v1.0/admin/register` | `ADMIN` |
| **Users** | `GET` | `/api/v1.0/admin/users` | `ADMIN` |
| **Users** | `DELETE` | `/api/v1.0/admin/users/{id}` | `ADMIN` |
| **Orders** | `POST` | `/api/v1.0/orders` | `USER`, `ADMIN` |
| **Orders** | `GET` | `/api/v1.0/orders/latest` | `USER`, `ADMIN` |
| **Orders** | `DELETE` | `/api/v1.0/orders/{orderId}` | `USER`, `ADMIN` |
| **Payments** | `POST` | `/api/v1.0/payments/create-order` | `USER`, `ADMIN` |
| **Payments** | `POST` | `/api/v1.0/payments/verify` | `USER`, `ADMIN` |
| **Dashboard** | `GET` | `/api/v1.0/dashboard` | `USER`, `ADMIN` |

---

## ⚙️ Environment Variables

Configure these environment variables before running the backend (`src/main/resources/application.properties`):

```env
DB_URL=jdbc:mysql://localhost:3306/billing_db
DB_USERNAME=your_mysql_user
DB_PASSWORD=your_mysql_password
FRONTEND_URL=http://localhost:5173
AWS_ACCESS_KEY=your_aws_access_key        # Optional / inactive if not using S3
AWS_SECRET_KEY=your_aws_secret_key        # Optional / inactive if not using S3
AWS_REGION=ap-south-1
AWS_BUCKET_NAME=your_s3_bucket
RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_key_secret
```

---

## 🚀 Running Locally

### 1. Backend (Spring Boot)
```bash
./mvnw spring-boot:run
```

### 2. Frontend (React + Vite)
```bash
cd client
npm install
npm run dev
```

### 3. Docker Build & Run
```bash
docker build -t billing-software .
docker run -p 8080:8080 --env-file .env billing-software
```
