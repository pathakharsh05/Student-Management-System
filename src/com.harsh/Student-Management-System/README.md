# Student Management System

A console-based Student Management System developed using Core Java, JDBC, and MySQL.

## About the Project

This project allows users to manage student records through a menu-driven console application. It demonstrates Java OOP concepts and database connectivity using JDBC.

## Technologies Used

- Java
- Core Java and OOP
- JDBC
- MySQL
- IntelliJ IDEA
- Git and GitHub

## Features

1. Add a new student
2. View all students
3. Search student by ID
4. Update student details
5. Delete student
6. Prevent duplicate email addresses
7. Menu-driven console interface

## Student Information

Each student record contains:

- ID
- Name
- Email
- Course
- Age

## Database Setup

Create the database and table in MySQL Workbench:

```sql
CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    course VARCHAR(100),
    age INT
);
```

## How to Run

1. Install Java JDK.
2. Install MySQL Server and MySQL Workbench.
3. Create the database and table using the SQL above.
4. Download MySQL Connector/J and add its JAR file to your IntelliJ project dependencies.
5. Configure your MySQL username and password in `DBConnection.java`.
6. Open the project in IntelliJ IDEA.
7. Run `Main.java`.

## Project Structure

```text
src/
└── com.studentmanagement/
    ├── Main.java
    ├── model/
    │   └── Student.java
    ├── connection/
    │   └── DBConnection.java
    └── dao/
        └── StudentDAO.java
```

## Learning Outcomes

- Understanding Java OOP concepts
- Working with JDBC
- Connecting Java applications to MySQL
- Implementing CRUD operations
- Using PreparedStatement and ResultSet
- Handling SQL exceptions
- Using Git and GitHub

## Author

**Harsh Pathak**

GitHub: https://github.com/pathakharsh05