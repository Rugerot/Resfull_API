# Question 2: Student Management API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
REST API for managing student records, including filtering by major and GPA.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `StudentApplication.java`.
3. API Base URL: `http://localhost:8080/api/students`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/students` | Get all students |
| GET    | `/api/students/{id}` | Get student by ID |
| GET    | `/api/students/major/{major}` | Filter by Major |
| GET    | `/api/students/filter?gpa={gpa}` | Filter by GPA |
| POST   | `/api/students` | Register new student |
| PUT    | `/api/students/{id}` | Update student details |
| DELETE | `/api/students/{id}` | Remove a student |

## Sample Request (POST)
```json
{
    "studentId": 10,
    "firstName": "Alice",
    "lastName": "Wonder",
    "email": "alice@auca.ac.rw",
    "major": "Computer Science",
    "gpa": 3.8
}


## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
