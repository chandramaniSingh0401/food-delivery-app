# Food Order Service

A simple scalable backend for food delivery orders using Java, Spring Boot, MySQL and an in-memory queue (simulating AWS SQS).Includes pagination, validation and error handling.

## Features
- Place order API (customer_name, items, total_amount, order_time)
- List orders with pagination
- Fetch single order & status
- Update order status manually
- Orders persisted in MySQL
- Asynchronous processing via in-memory queue + background consumer (updates status to `PROCESSED`)
- DTOs and service-layer abstraction
- Validation and centralized exception handling

## Requirements
- Java 17+
- Maven
- MySQL

## Setup
1. Clone repo.
2. Create a MySQL database:
   ```sql
   CREATE DATABASE food_orders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
3. Update application.properties with your DB credentials.
4. Run the SQL migration resources/orders.sql

## Testing

1. Place order
POST /api/orders

{
  "customerName": "Asha",
  "items": "[{\"name\":\"Paneer Butter Masala\",\"qty\":1},{\"name\":\"Naan\",\"qty\":2}]",
  "totalAmount": 450.50
}

2. List orders (paginated)
GET /api/orders?page=0&size=10&sort=orderTime,desc

3. Get order by id
GET /api/orders/{id}

4. Update order status
PATCH /api/orders/{id}/status

{ "status": "CANCELLED" }


