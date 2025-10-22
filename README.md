# Student Management System (Java Swing)

Ye ek simple Desktop Application hai jo Java Swing aur MySQL ka use karke Student Management System implement karta hai. Isme basic CRUD operations (Create, Read, Update, Delete) available hain.

---

## Features

- Student Registration
- Login System
- Add student records (Roll No, Name, Marks in Physics, Chemistry, Maths)
- Search student records by Roll No
- Update student details
- Delete student records
- Tabbed interface for easy navigation

---

## Technologies Used

- Java SE (Swing for GUI)
- MySQL (Database)
- JDBC (Java Database Connectivity)

---

## Setup Instructions

1. **MySQL Database Setup**

   - Create a database named `pooja`.
   - Create the required tables (`regis`, `insdemo`) with appropriate columns.
   
   Example SQL for `regis` table:
   ```sql
   CREATE TABLE regis (
     uname VARCHAR(50) PRIMARY KEY,
     upass VARCHAR(50)
   );
