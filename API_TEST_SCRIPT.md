# Postman API Test Guide

## Setup

1. Start the app: `mvnw spring-boot:run`
2. App runs on: **http://localhost:8080**
3. Open Postman

## Test Collection

### 1. Create Order

- **Method:** `POST`
- **URL:** `http://localhost:8080/api/orders/createOrder`
- **Headers:**
  - `Content-Type: application/json`
- **Body (raw JSON):**

```json
{
  "customerName": "John Doe",
  "items": "[{\"name\":\"Pizza\",\"quantity\":2,\"price\":25.50}]",
  "totalAmount": 51.0
}
```

### 2. Get All Orders

- **Method:** `GET`
- **URL:** `http://localhost:8080/api/orders/getAllOrders`
- **Headers:** None needed

### 3. Get Order by ID

- **Method:** `GET`
- **URL:** `http://localhost:8080/api/orders/getOrderById/1`
- **Headers:** None needed

### 4. Update Order Status

- **Method:** `PUT`
- **URL:** `http://localhost:8080/api/orders/updateOrderStatus/1?status=PROCESSING`
- **Headers:** None needed

### 5. Health Check

- **Method:** `GET`
- **URL:** `http://localhost:8080/actuator/health`

## Quick Test Steps

1. **Create Order:** Should return status 201 with order details
2. **Get All Orders:** Should show your created order
3. **Get by ID:** Use ID from step 1
4. **Update Status:** Changes order from PENDING to PROCESSING
5. **Wait 5 seconds:** Background processing converts to PROCESSED

## Sample Responses

**Create Order Response:**

```json
{
  "id": 1,
  "customerName": "John Doe",
  "items": "[{\"name\":\"Pizza\",\"quantity\":2,\"price\":25.50}]",
  "totalAmount": 51.0,
  "status": "PENDING",
  "orderTime": "2025-09-21T10:30:00"
}
```