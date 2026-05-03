#  Student Attendance Management System (Spring Boot)

## Overview

This is a simple backend project built using **Spring Boot** to manage student attendance.
It allows faculty to mark attendance and students to view their attendance records.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

---

## Project Structure

```
controller → service → repository → entity
```

---

## Entities

### Student

* id
* name
* email
* department

### Faculty

* id
* name
* email
* department

### Attendance

* id
* date
* status (PRESENT / ABSENT)
* student_id (FK)
* faculty_id (FK)

---

## 🔗 API Endpoints

### Get all students

GET /student

### Get all faculty

GET /faculty

### Mark attendance (Faculty only)

POST /faculty/attendance?studentId={id}&facultyId={id}

Body:

```json
{
  "date": "2026-05-03",
  "status": "PRESENT"
}
```

### View student attendance

GET /student/{id}/attendance

---

## Database Configuration

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## How to Run

1. Clone the repository
2. Create database in MySQL:

   ```sql
   CREATE DATABASE attendance_db;
   ```
3. Run the Spring Boot application
4. Use Postman / Browser to test APIs

---

## Features

* Faculty can mark attendance
* Students can view attendance
* Clean layered architecture (Controller → Service → Repository)
* Uses JPA for database operations

---

## Future Enhancements

* JWT Authentication
* Frontend (React / Angular)
* Attendance percentage calculation
* Role-based access control

---

## Learning Outcome

* Built REST APIs using Spring Boot
* Understood layered architecture
* Integrated MySQL with JPA
* Practiced real-world backend design

---
