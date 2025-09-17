# Food Delivery Backend Service

This project is a scalable backend service for processing food delivery orders using Java, Spring Boot, MySQL, and an in-memory queue. It provides REST APIs for placing and fetching orders, along with asynchronous order processing.

## Features

- Place an order with customer details and items.
- Fetch all orders with pagination.
- Update and fetch order status.
- Asynchronous order processing using an in-memory queue.
- Exception handling and validation.

## Technologies Used

- Java
- Spring Boot
- MySQL
- In-memory Queue

## Setup Instructions

1. **Clone the Repository**
   ```
   git clone <repository-url>
   cd food-delivery-backend
   ```

2. **Configure MySQL Database**
   - Create a MySQL database (e.g., `food_delivery`).
   - Update the `src/main/resources/application.properties` file with your database connection details:
     ```
     spring.datasource.url=jdbc:mysql://localhost:3306/food_delivery
     spring.datasource.username=<your-username>
     spring.datasource.password=<your-password>
     spring.jpa.hibernate.ddl-auto=update
     ```

3. **Run the Application**
   - Use Maven to build and run the application:
     ```
     ./mvnw spring-boot:run
     ```

4. **Database Schema**
   - The SQL schema for creating the orders table is located in `src/main/resources/schema.sql`. You can execute this script in your MySQL database to create the necessary table.

## API Endpoints

### Place an Order

- **Endpoint:** `POST /api/orders`
- **Request Body:**
  ```json
  {
    "customer_name": "John Doe",
    "items": ["Pizza", "Burger"],
    "total_amount": 25.50,
    "order_time": "2023-10-01T12:00:00"
  }
  ```
- **Response:**
  ```json
  {
    "id": 1,
    "customer_name": "John Doe",
    "items": ["Pizza", "Burger"],
    "total_amount": 25.50,
    "order_time": "2023-10-01T12:00:00",
    "status": "pending"
  }
  ```

### Fetch All Orders

- **Endpoint:** `GET /api/orders?page=0&size=10`
- **Response:**
  ```json
  {
    "content": [
      {
        "id": 1,
        "customer_name": "John Doe",
        "items": ["Pizza", "Burger"],
        "total_amount": 25.50,
        "order_time": "2023-10-01T12:00:00",
        "status": "pending"
      }
    ],
    "totalPages": 1,
    "totalElements": 1
  }
  ```

### Update Order Status

- **Endpoint:** `PUT /api/orders/{id}/status`
- **Request Body:**
  ```json
  {
    "status": "processed"
  }
  ```
- **Response:**
  ```json
  {
    "id": 1,
    "status": "processed"
  }
  ```

## Running Tests

The project currently does not include any test cases. You can add your tests in the `src/test/java/com/example/fooddelivery` directory.

## Conclusion

This backend service provides a robust solution for managing food delivery orders with asynchronous processing capabilities. Feel free to extend the functionality as needed.