# Student Management System

A console-based Student Management System built using **Core Java, JDBC, and MySQL**. This project allows users to manage student records through a simple menu-driven application.

## 🚀 Features

- Add new student records
- View all students
- Search students by ID
- Update student information
- Delete student records
- Prevent duplicate email addresses
- Store student information in a MySQL database
- Handle database operations using JDBC

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- JDBC (Java Database Connectivity)
- MySQL
- IntelliJ IDEA
- Git and GitHub

## 📋 Student Information

Each student record contains:

- ID
- Name
- Email
- Course
- Age

## 🗄️ Database Setup

Create a database and table in MySQL:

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

## ▶️ How to Run

1. Install Java JDK.
2. Install MySQL Server.
3. Create the database and table using the SQL commands above.
4. Download MySQL Connector/J.
5. Add the MySQL Connector/J JAR to your IntelliJ project dependencies.
6. Configure your MySQL username and password in `DBConnection.java`.
7. Open the project in IntelliJ IDEA.
8. Run `Main.java`.

## 📁 Project Structure

```text
Student-Management-System/
└── src/
    └── com/
        └── studentmanagement/
            ├── Main.java
            ├── connection/
            │   └── DBConnection.java
            ├── dao/
            │   └── StudentDAO.java
            └── model/
                └── Student.java
```

## 📚 Learning Outcomes

- Understanding Java OOP concepts
- Connecting Java applications with MySQL
- Implementing CRUD operations
- Using JDBC PreparedStatement and ResultSet
- Handling SQL exceptions
- Learning Git and GitHub

## 👨‍💻 Author

**Harsh Pathak**

- GitHub: [pathakharsh05](https://github.com/pathakharsh05)
- LinkedIn: [Harsh Pathak](https://www.linkedin.com/in/harshpathak299/)