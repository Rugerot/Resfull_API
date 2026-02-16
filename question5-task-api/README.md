# Question 5: Task Management API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
A To-Do list API with priority levels and completion status.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `TaskApplication.java`.
3. API Base URL: `http://localhost:8080/api/tasks`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/tasks` | Get all tasks |
| GET    | `/api/tasks/priority/{level}` | Filter by Priority (LOW/MED/HIGH) |
| POST   | `/api/tasks` | Create task |
| PATCH  | `/api/tasks/{id}/complete` | Mark task as done |
| DELETE | `/api/tasks/{id}` | Delete task |

## Sample Request (POST)
```json
{
    "taskId": 1,
    "title": "Complete Assignment",
    "description": "Finish Spring Boot Project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2024-12-31"
}

## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
