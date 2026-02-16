# Question 3: Restaurant Menu API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
API for managing restaurant menu items with categories and availability toggles.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `RestaurantApplication.java`.
3. API Base URL: `http://localhost:8080/api/menu`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/menu` | Get all items |
| GET    | `/api/menu/category/{cat}` | Filter by Category |
| GET    | `/api/menu/available` | Get only available items |
| POST   | `/api/menu` | Add new item |
| PUT    | `/api/menu/{id}/availability` | Toggle availability |
| DELETE | `/api/menu/{id}` | Delete item |

## Sample Request (POST)
```json
{
    "id": 50,
    "name": "Spicy Wings",
    "description": "6pc hot wings",
    "price": 12.00,
    "category": "Appetizer",
    "available": true
}

## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
