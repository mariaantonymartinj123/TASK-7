# Employee Database App – Java JDBC

## 📌 Project Overview
This is a simple **Java JDBC Employee Management System** that connects to a MySQL database and performs **CRUD operations**:
- Add Employee  
- View Employees  
- Update Salary  
- Delete Employee  

The project demonstrates the use of:
- Java OOP  
- JDBC API  
- SQL Queries  
- Database connectivity handling  

---

## 🛠 Tools & Technologies  
- Java (JDK 8+)  
- MySQL / MariaDB  
- JDBC Driver  
- VS Code / IntelliJ IDEA  
- Terminal / Command Prompt  

---

## 📂 Database Setup  

Run the following SQL:

```sql
CREATE DATABASE employeesdb;

USE employeesdb;

CREATE TABLE employee (
  id INT PRIMARY KEY,
  name VARCHAR(50),
  role VARCHAR(50),
  salary DOUBLE
);
