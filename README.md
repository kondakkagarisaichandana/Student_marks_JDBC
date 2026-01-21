# Student Marks Entry System (JDBC Mini Project)

## Overview

A simple **console-based Student Marks Entry System** in Java using **JDBC**.
This project demonstrates basic **CRUD operations** (Create, Read, Update, Delete) on a **MySQL database** using Eclipse IDE.

---

## Features

* Add new students (name and marks)
* View all students
* Update marks for a student
* Delete a student
* Menu-driven console interface

---

## Database Setup

1. **Create Database:**

```sql
CREATE DATABASE jdbc_db;
```

2. **Create Table:**

```sql
CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    marks INT
);
```

> Make sure the database exists before running the project in Eclipse.

---

## Project Structure (Eclipse)

```
JdbcMiniProject/
 ├── DBConnection.java       # Handles database connection
 └── src/
     └── miniproject/
         ├── MainApp.java    # Menu-driven console app
         └── StudentDAO.java # CRUD operations
```

---

## How to Run in Eclipse

1. **Add MySQL Connector/J** to the project:

   * Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
   * Right-click project → Build Path → Add External JARs → Select the connector JAR

2. **Update `DBConnection.java`** with your MySQL credentials:

```java
return DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/jdbc_db",
    "root",
    "your_password"
);
```

3. **Run the Project:**

   * Right-click `MainApp.java` → Run As → Java Application
   * Follow the menu in the console to perform CRUD operations

---

## CRUD Operations Overview

| Operation | Method            | SQL Command                             |
| --------- | ----------------- | --------------------------------------- |
| Create    | `insertStudent()` | `INSERT INTO student(name, marks)`      |
| Read      | `viewStudents()`  | `SELECT * FROM student`                 |
| Update    | `updateMarks()`   | `UPDATE student SET marks=? WHERE id=?` |
| Delete    | `deleteStudent()` | `DELETE FROM student WHERE id=?`        |

---

## Sample Output

```
--- STUDENT MANAGEMENT ---
1. Add Student
2. View Students
3. Update Marks
4. Delete Student
5. Exit
Enter choice: 1
Enter name: Ammu
Enter marks: 95
Student added successfully

Enter choice: 2
ID  NAME   MARKS
1   Ammu   95
```

---

## Notes

* `DBConnection.java` manages all database connections.
* `PreparedStatement` is used for safe and dynamic SQL execution.
* Ensure your MySQL server is running before starting the project.

---
