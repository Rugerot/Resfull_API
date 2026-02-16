# Question 1: Library Management API

## Student Details
* **Name:** NKUBIRI RUGERO Tresor
* **ID:** 26858

## Description
A Spring Boot REST API for managing library books. Allows users to view, add, update, and delete books.

## How to Run
1. Open project in IntelliJ IDEA or VSCode.
2. Run `LibraryManagementApplication.java`.
3. API Base URL: `http://localhost:8080/api/books`

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/books` | Get all books |
| GET    | `/api/books/{id}` | Get book by ID |
| POST   | `/api/books` | Add a new book |
| PUT    | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

## Sample Request (POST)
```json
{
    "id": 1,
    "title": "Learning Java",
    "author": "John Doe",
    "isbn": "123-456789",
    "publicationYear": 2023
}


## Testing Evidence

### 1. Application Running
![Server Running](screenshots/1_server_running.png)

### 2. GET Request (Success)
![GET Request](screenshots/2_get_all_data.png)

### 3. POST Request (Success)
![POST Request](screenshots/3_create_new.png)
