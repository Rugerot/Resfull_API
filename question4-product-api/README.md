# Question 4: E-Commerce Product API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
Product catalog API with pagination, search, and stock management.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `ProductApplication.java`.
3. API Base URL: `http://localhost:8080/api/products`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/products?page=1&limit=10` | Get products (Paginated) |
| GET    | `/api/products/search?keyword={k}` | Search products |
| GET    | `/api/products/in-stock` | Get in-stock products |
| POST   | `/api/products` | Add product |
| PATCH  | `/api/products/{id}/stock?quantity=5` | Update stock |

## Sample Request (POST)
```json
{
    "productId": 100,
    "name": "Gaming Mouse",
    "description": "RGB Wireless",
    "price": 50.00,
    "category": "Electronics",
    "stockQuantity": 20,
    "brand": "Logitech"
}


## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
