# Food Order Backend

Simple Spring Boot application for food order processing with MySQL and in-memory queue.

## Requirements

- Java 17+
- MySQL 8.0+
- Maven 3.6+

## Features

- Create and manage food orders
- Background order processing with queue
- Order status tracking (PENDING → PROCESSING → PROCESSED → COMPLETED)
- REST API with JSON responses
- MySQL database with JPA
- Simple testing with JUnit


## Quick Setup

### 1. Database

Install MySQL and create database:

```sql
CREATE DATABASE food_order_db;
```

### 2. Run Application

```bash

cd foodOrderBackend

spring.datasource.username=your_username
spring.datasource.password=your_password

mvnw.cmd spring-boot:run
```

Application starts at: `http://localhost:8080`

## API Testing

Use Postman or any REST client:

### Create Order

```
POST http://localhost:8080/api/orders
Content-Type: application/json

{
    "customerName": "John Doe",
    "items": [
        {
            "itemName": "Pizza",
            "quantity": 1,
            "price": 12.99
        }
    ]
}
```

### Get All Orders

```
GET http://localhost:8080/api/orders
```

### Get Order by ID

```
GET http://localhost:8080/api/orders/1
```

### Update Order Status

```
PUT http://localhost:8080/api/orders/1/status
Content-Type: application/json

{
    "orderStatus": "PROCESSING"
}
```

### Health Check

```
GET http://localhost:8080/actuator/health
```

## Testing

```bash
mvnw.cmd test
```

## Configuration

Default settings in `application.properties`:

- Server port: `8080`
- Database: `food_order_db`
- Queue processing: 2 background threads
- Auto-create database tables

For detailed testing instructions, see `API_TEST_SCRIPT.md`
