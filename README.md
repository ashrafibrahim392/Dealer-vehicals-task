# Dealer & Vehicle Management API

## 📌 Overview
This project provides a **multi-tenant REST API** for managing Dealers and their Vehicles.

Key features:
- Strict **tenant isolation**
- Filtering, pagination, and sorting
- Admin-level reporting

---
## Note :
This is a very simple application to prove the ability to develop and organize applications.  
It needs some improvements to be production-ready.

---

## 🛠 Tools and Technologies
1. Java 17
2. Spring Boot 3.5.12
3. PostgreSQL

---

## 🚀 How to Run the Application

### ✅ Prerequisites
Make sure you have installed:
- Docker
- Docker Compose

---

### ▶️ 1. Clone the Repository


### ▶️ 2. Create `.env` File

```env
POSTGRES_DB=vehicle_db
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
```

---

### ▶️ 3. Build and Run with Docker Compose

```bash
docker compose up --build
```

---

### ▶️ 4. Run in Background (Optional)

```bash
docker compose up -d --build
```

---

### ▶️ 5. Verify Application

- API Base URL:
  http://localhost:8080

- Example request:

```bash
curl -H "X-Tenant-Id: test-tenant" http://localhost:8080/dealers
```

---

### ▶️ 6. Stop the Application

```bash
docker compose down
```

---

## ⚠️ Important Notes

- All requests must include:
  X-Tenant-Id

- Database is accessible on:
  localhost:5466

- Internal service connection uses:
  vehicle-db:5432

---

## 🌐 API Endpoints

### Dealer APIs

| Method | Endpoint | Description |
|--------|---------|------------|
| POST | `/dealers` | Create dealer (tenant-scoped) |
| GET | `/dealers/{id}` | Get dealer by ID |
| GET | `/dealers` | List dealers (supports filtering, pagination, sorting) |
| PATCH | `/dealers/{id}` | Update dealer |
| DELETE | `/dealers/{id}` | Delete dealer |

---

### Vehicle APIs

| Method | Endpoint | Description |
|--------|---------|------------|
| POST | `/vehicles` | Create vehicle |
| GET | `/vehicles/{id}` | Get vehicle by ID |
| GET | `/vehicles` | List vehicles with filters |
| PATCH | `/vehicles/{id}` | Update vehicle |
| DELETE | `/vehicles/{id}` | Delete vehicle |

---

### Admin APIs

#### GET `/admin/dealers/countBySubscription`

Returns dealer counts grouped by subscription type:

```json
{
  "BASIC": 12,
  "PREMIUM": 8
}
```
