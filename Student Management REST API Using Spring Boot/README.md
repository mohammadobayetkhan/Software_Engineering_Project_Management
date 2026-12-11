<div align="center">

# 🎓 Student Management REST API

</div>

---

## 📑 Table of Contents

1. [📖 About the Project](#-about-the-project)
2. [✨ Features](#-features)
3. [🧰 Tech Stack](#-tech-stack)
4. [🗂️ Project Structure](#️-project-structure)
5. [🔌 API Endpoints](#-api-endpoints)
6. [📦 Request and Response Examples](#-request-and-response-examples)
7. [🚀 How to Run](#-how-to-run)
8. [🧪 Testing with Postman](#-testing-with-postman)
9. [📸 Postman Screenshots](#-postman-screenshots)
10. [⭐ Bonus Features](#-bonus-features)
11. [🏗️ Design Notes](#️-design-notes)
12. [🛠️ Everything Used to Build This](#️-everything-used-to-build-this)

---

## 📖 About the Project

This project is a **RESTful web application** that manages student information. It supports the four basic **CRUD** operations (**C**reate, **R**ead, **U**pdate, **D**elete) through HTTP endpoints. Student data is kept **in memory** using a `HashMap`, so no database is needed.

---

## ✨ Features

- ➕ **Add** a student
- 📋 **View all** students
- 🔍 **View one** student by ID
- ✏️ **Update** a student
- 🗑️ **Delete** a student
- ✅ Input **validation** and clear JSON **error messages**
- 🚦 Correct **HTTP status codes** (200, 201, 400, 404, 409)

---

## 🧰 Tech Stack

| Technology | Purpose |
|---|---|
| ☕ **Java 17+** | Programming language |
| 🍃 **Spring Boot 3.5** | Application framework |
| 🌐 **Spring Web** | REST controllers and embedded Tomcat server |
| ✅ **Spring Validation** | Bean Validation for request data |
| 📦 **Maven** | Build and dependency management |
| 📮 **Postman** | API testing |
| 🗃️ **HashMap** | In-memory data storage |

---

## 🗂️ Project Structure

```
student-management-api/
├── 📄 pom.xml                          ← Maven configuration
├── 📄 README.md
├── 📁 docs/
│   ├── Assignment_Report.docx          ← 2–3 page report
│   └── screenshots/                    ← Postman screenshots go here
├── 📁 postman/
│   └── StudentManagementAPI.postman_collection.json
└── 📁 src/main/
    ├── 📁 resources/
    │   └── application.properties      ← server settings
    └── 📁 java/com/campus/studentapi/
        ├── StudentManagementApplication.java   ← main class
        ├── 📁 model/
        │   └── Student.java                    ← data model + validation
        ├── 📁 controller/
        │   └── StudentController.java          ← REST endpoints
        ├── 📁 service/
        │   └── StudentService.java             ← CRUD logic (HashMap)
        └── 📁 exception/
            ├── StudentNotFoundException.java
            ├── DuplicateStudentException.java
            └── GlobalExceptionHandler.java     ← JSON error responses
```

**How the layers work together**

```
 Postman ──HTTP──▶ StudentController ──▶ StudentService ──▶ HashMap
                        │                      │
                        └── GlobalExceptionHandler ◀── errors (404 / 409 / 400)
```

---

## 🔌 API Endpoints

| Method | Endpoint | Description | Success | Errors |
|:-:|---|---|:-:|:-:|
| `POST` | `/api/students` | Add a student | `201 Created` | `400`, `409` |
| `GET` | `/api/students` | Get all students | `200 OK` | n/a |
| `GET` | `/api/students/{id}` | Get student by ID | `200 OK` | `404` |
| `PUT` | `/api/students/{id}` | Update student | `200 OK` | `400`, `404` |
| `DELETE` | `/api/students/{id}` | Delete student | `200 OK` | `404` |

**Student fields**

| Field | Type | Rule |
|---|---|---|
| `id` | Integer | Required, positive, unique |
| `name` | String | Required, not blank |
| `email` | String | Required, valid email format |
| `department` | String | Required, not blank |
| `semester` | String | Required, not blank (for example `"5th"`) |

---

## 📦 Request and Response Examples

### ➕ Add Student: `POST /api/students`

**Request body**
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

**Response** `201 Created`
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

### ✏️ Update Student: `PUT /api/students/101`

The `id` in the URL decides which student is updated.

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim.ahmed@gmail.com",
  "department": "CSE",
  "semester": "6th"
}
```

### 🗑️ Delete Student: `DELETE /api/students/101`

**Response** `200 OK`
```json
{
  "message": "Student deleted successfully",
  "id": 101
}
```

### ❌ Error: student not found `GET /api/students/999`

**Response** `404 Not Found`
```json
{
  "timestamp": "2026-12-12T10:30:00.123",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 999"
}
```

### ❌ Error: invalid data `POST /api/students`

**Response** `400 Bad Request`
```json
{
  "timestamp": "2026-12-12T10:31:00.456",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": {
    "name": "name is required",
    "email": "email must be a valid email address"
  }
}
```

---

## 🚀 How to Run

### ✅ Prerequisites

- ☕ **JDK 17 or newer** (`java -version`)
- 📦 **Maven** (or use the Maven bundled with IntelliJ IDEA)

### ▶️ Option 1: IntelliJ IDEA (easiest)

1. **File → Open** and select the project folder (the one containing `pom.xml`).
2. Wait for Maven to download dependencies.
3. Open `StudentManagementApplication.java`.
4. Click the green ▶ next to `main` and choose **Run**.

### ▶️ Option 2: Command line

```bash
mvn spring-boot:run
```

Or build a jar and run it:

```bash
mvn clean package
java -jar target/student-management-api-1.0.0.jar
```

When it starts, you should see a line like this in the console:

```
Tomcat started on port 8080 (http)
```

The API is now available at **http://localhost:8080**.

> 💡 If port 8080 is busy, change `server.port` in `src/main/resources/application.properties`.

---

## 🧪 Testing with Postman

**Option A: import the ready-made collection**

1. Open Postman and click **Import**.
2. Choose `postman/StudentManagementAPI.postman_collection.json`.
3. Run the requests in order: **1 → 2 → 3 → 4 → 5**.

**Option B: create requests by hand**

| # | Method | URL | Body |
|:-:|:-:|---|---|
| 1 | POST | `http://localhost:8080/api/students` | Body → raw → JSON (see example above) |
| 2 | GET | `http://localhost:8080/api/students` | none |
| 3 | GET | `http://localhost:8080/api/students/101` | none |
| 4 | PUT | `http://localhost:8080/api/students/101` | Body → raw → JSON |
| 5 | DELETE | `http://localhost:8080/api/students/101` | none |

> ⚠️ Student data is stored in memory. If you restart the app, the list becomes empty again. Run request **1** first.

---

## 📸 Postman Screenshots

Take one screenshot for each operation, save it in `docs/screenshots/` with the names below, and they will appear here automatically.

### 1️⃣ Add Student (POST)
![Add Student](docs/screenshots/01-add-student.png)

### 2️⃣ Get All Students (GET)
![Get All Students](docs/screenshots/02-get-all-students.png)

### 3️⃣ Get Student by ID (GET)
![Get Student by ID](docs/screenshots/03-get-student-by-id.png)

### 4️⃣ Update Student (PUT)
![Update Student](docs/screenshots/04-update-student.png)

### 5️⃣ Delete Student (DELETE)
![Delete Student](docs/screenshots/05-delete-student.png)

---

## ⭐ Bonus Features

| Bonus | Implemented as |
|---|---|
| Proper HTTP status codes | `201` on create, `200` on read/update/delete, `404` when missing, `409` for duplicate ID, `400` for bad input |
| Basic validation | `@NotNull`, `@Positive`, `@NotBlank`, `@Email` on the `Student` model with `@Valid` in the controller |
| `ResponseEntity` | Every controller method returns `ResponseEntity` to control status and body |

---

## 🏗️ Design Notes

- 🧱 **Layered design:** controller handles HTTP, service handles logic and storage, model holds data.
- 🗃️ **LinkedHashMap** keeps students in the order they were added.
- 🔒 Service methods are `synchronized`, so simultaneous requests do not corrupt the map.
- 🛡️ `GlobalExceptionHandler` turns exceptions into clean JSON errors instead of long stack traces.
- 🔁 `PUT` uses the `id` from the URL and updates name, email, department and semester.

---

## 🛠️ Everything Used to Build This

A complete list of the tools, libraries, annotations, classes and concepts used in this project.

### 🧰 1. Tools and Software

| Tool | Used for |
|---|---|
| ☕ **JDK 17+** | Compiling and running the Java code |
| 📦 **Apache Maven** | Building the project and downloading dependencies |
| 💻 **IntelliJ IDEA** | Writing code and running the application |
| 📮 **Postman** | Sending HTTP requests and testing all five endpoints |
| 🐙 **Git and GitHub** | Version control and submitting the project |

### 📦 2. Maven Dependencies (`pom.xml`)

| Dependency | What it gives the project |
|---|---|
| `spring-boot-starter-parent` (3.5.0) | Manages compatible versions of all Spring libraries |
| `spring-boot-starter-web` | Spring MVC, REST support, embedded Tomcat server, Jackson for JSON |
| `spring-boot-starter-validation` | Bean Validation (Hibernate Validator, `jakarta.validation`) |
| `spring-boot-maven-plugin` | Runs the app with `mvn spring-boot:run` and builds an executable jar |

### 🏷️ 3. Spring Annotations

| Annotation | Where | Purpose |
|---|---|---|
| `@SpringBootApplication` | Main class | Turns on auto-configuration and component scanning |
| `@RestController` | Controller | Marks a class that handles web requests and returns JSON |
| `@RequestMapping("/api/students")` | Controller | Sets the base URL for all endpoints |
| `@PostMapping` | Controller method | Handles HTTP POST (add student) |
| `@GetMapping` | Controller method | Handles HTTP GET (view students) |
| `@PutMapping` | Controller method | Handles HTTP PUT (update student) |
| `@DeleteMapping` | Controller method | Handles HTTP DELETE (delete student) |
| `@PathVariable` | Method parameter | Reads `{id}` from the URL |
| `@RequestBody` | Method parameter | Converts the JSON request body into a `Student` object |
| `@Valid` | Method parameter | Runs the validation rules on the request body |
| `@Service` | Service class | Marks the business-logic class as a Spring bean |
| `@RestControllerAdvice` | Exception handler class | Handles exceptions for all controllers in one place |
| `@ExceptionHandler` | Handler method | Chooses which exception a method handles |

### ✅ 4. Validation Annotations (`Student` model)

| Annotation | Rule applied |
|---|---|
| `@NotNull` | `id` must be present |
| `@Positive` | `id` must be greater than zero |
| `@NotBlank` | `name`, `email`, `department`, `semester` must not be empty |
| `@Email` | `email` must look like a valid email address |

### 🧱 5. Main Classes and Types Used

| Class / Type | Where it is used |
|---|---|
| `ResponseEntity` | Controller returns, to set status code and body |
| `HttpStatus` | `CREATED`, `NOT_FOUND`, `CONFLICT`, `BAD_REQUEST` |
| `LinkedHashMap` | Stores students in the service, keeping insertion order |
| `ArrayList` | Returns the list of all students |
| `RuntimeException` | Base for the custom exceptions |
| `MethodArgumentNotValidException` | Thrown when `@Valid` fails, handled to return 400 |
| `HttpMessageNotReadableException` | Thrown for malformed JSON, handled to return 400 |
| `MethodArgumentTypeMismatchException` | Thrown when the URL `id` is not a number, handled to return 400 |
| `LocalDateTime` | Timestamp in error responses |

### 📄 6. Files Created and Their Purpose

| File | Purpose |
|---|---|
| `pom.xml` | Maven configuration and dependencies |
| `application.properties` | Application name and server port |
| `StudentManagementApplication.java` | Entry point that starts Spring Boot |
| `Student.java` | Data model with validation rules |
| `StudentController.java` | The five REST endpoints |
| `StudentService.java` | CRUD logic on the in-memory HashMap |
| `StudentNotFoundException.java` | Thrown when an ID does not exist (404) |
| `DuplicateStudentException.java` | Thrown when an ID already exists (409) |
| `GlobalExceptionHandler.java` | Converts exceptions into JSON error responses |
| `StudentManagementAPI.postman_collection.json` | Ready-to-import Postman requests |
| `Assignment_Report.docx` | The 2–3 page report |
| `README.md` | This documentation |
| `.gitignore` | Keeps build output and IDE files out of Git |

### 💡 7. Concepts Applied

| Concept | How it appears in the project |
|---|---|
| **REST architecture** | Resources (`/api/students`) are accessed with standard HTTP methods |
| **CRUD operations** | Create (POST), Read (GET), Update (PUT), Delete (DELETE) |
| **HTTP status codes** | 200, 201, 400, 404, 409 |
| **JSON serialization** | Jackson converts `Student` objects to and from JSON automatically |
| **Dependency Injection** | `StudentService` is injected into `StudentController` through the constructor |
| **Layered architecture** | Controller, Service and Model layers with separate responsibilities |
| **Centralized exception handling** | One `@RestControllerAdvice` class handles all errors |
| **Input validation** | Bean Validation annotations on the model |
| **In-memory storage** | `LinkedHashMap` instead of a database |
| **Thread safety** | `synchronized` service methods protect the shared map |
| **Embedded server** | Tomcat runs inside the application, no separate server needed |

### 🪜 8. Steps Followed to Build It

1. ⚙️ Created a **Maven** project and added Spring Web and Validation in `pom.xml`.
2. 🚀 Added the **main class** with `@SpringBootApplication`.
3. 🎓 Created the **`Student` model** with five fields, getters, setters and validation annotations.
4. 🧠 Wrote **`StudentService`** with add, get all, get by ID, update and delete using a map.
5. 🌐 Wrote **`StudentController`** with the five endpoints and `ResponseEntity`.
6. 🚨 Added **custom exceptions** and a **`GlobalExceptionHandler`** for clean error responses.
7. ▶️ Ran the application with Maven on port **8080**.
8. 🧪 Tested every endpoint in **Postman** and took screenshots.
9. 📝 Wrote the **report** and this **README**.
10. 📤 Pushed the project to **GitHub** and submitted the repo link.

---

<div align="center">

### 👤 Author

**Md Obayet Khan** · Student ID: `IT24003`

*Built for the Spring Boot REST API assignment* 🍃

---

### A simple CRUD web service built with **Spring Boot**

*Add, view, update and delete students through REST endpoints.* ✨

![Java](https://img.shields.io/badge/Java-17%2B-lightgrey)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-lightgrey)
![Maven](https://img.shields.io/badge/Build-Maven-lightgrey)
![REST](https://img.shields.io/badge/API-REST-lightgrey)
![Postman](https://img.shields.io/badge/Tested%20with-Postman-lightgrey)

</div>
