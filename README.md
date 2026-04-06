# 💰 Finance Management Backend (Spring Boot)

## 📌 Overview

This is a **Spring Boot Backend Application** for managing personal finances.
It supports **user authentication, role-based access, transaction management, filtering, pagination, and reporting**.

---

## 🚀 Features

### 🔐 Authentication & Authorization

* JWT-based authentication
* Role-based access:

  * ADMIN
  * ANALYST
  * VIEWER

---

### 👤 User Management

* Create users
* Assign roles
* Fetch users

---

### 💰 Transaction Management

* Create transaction
* Update transaction
* Delete transaction
* Get all transactions

---

### 🔍 Filtering

* Filter by:

  * Type (INCOME / EXPENSE)
  * Category
  * Date

---

### 📅 Date Range

* Fetch transactions between dates

---

### 📄 Pagination & Sorting

* Pagination support
* Sorting by fields (amount, date, etc.)

---

### ⚠️ Exception Handling

* Global exception handling
* Validation error responses

---

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* MySQL / H2
* Swagger (OpenAPI)

---

## 📦 API Endpoints

### 🔐 Auth

* POST `/auth/login`

### 👤 Users

* POST `/user`
* GET `/user`

### 💰 Transactions

* POST `/transactions`
* GET `/transactions`
* PUT `/transactions/{id}`
* DELETE `/transactions/{id}`

### 🔍 Filters

* GET `/transactions/filter`

### 📅 Date Range

* GET `/transactions/range`

### 📄 Pagination

* GET `/transactions/paged`

---

## 🧪 Testing

Use Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

---

## ▶️ How to Run

```bash
mvn spring-boot:run
```

---

## 👨‍💻 Author

**Thuppudu Dheeraj Kumar**

---

## ⭐ Future Improvements

* Frontend integration
* Export reports (PDF/Excel)
* Advanced analytics dashboard
