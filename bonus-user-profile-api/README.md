# Bonus Question: User Profile API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
User management system featuring a custom `ApiResponse` wrapper for all endpoints.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `ProfileApplication.java`.
3. API Base URL: `http://localhost:8080/api/users`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/users` | Get all users |
| GET    | `/api/users/search?country={name}` | Search by Country |
| POST   | `/api/users` | Create user |
| PUT    | `/api/users/{id}/deactivate` | Deactivate user profile |

## Sample Response Wrapper
```json
{
    "success": true,
    "message": "User created successfully",
    "data": {
        "userId": 1,
        "username": "coder123"
    }
}


## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
