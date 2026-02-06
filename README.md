# Employee Management System – QA 4

## Project Description
This is a mini project developed for Qualitative Assessment 4 (QA-4).
The system allows managing employee records using a JavaFX user interface
and a MySQL database with full CRUD functionality.

---

## Technologies Used
- Java 25
- JavaFX SDK 25.0.2
- MySQL Database
- JDBC Driver 8.0.33
- VS Code

---

## Features
- Add Employee
- View Employees using TableView
- Update Employee details
- Delete Employee
- JavaFX-based GUI
- MySQL database integration using JDBC

---

## Database Details
- Database Name: `employee_db`
- Tables:
  - employee
  - users
  - attendance

SQL script is provided in `database.sql`.

---

## Project Structure
EmployeeManagementSystem/
│
├── src/
│ ├── app/
│ ├── controller/
│ ├── dao/
│ ├── model/
│ ├── util/
│ └── view/
│
├── lib/
│ └── mysql-connector-j-8.0.33.jar
│
├── bin/
├── .vscode/
│ └── launch.json
│
├── database.sql
└── README.md

---

## How to Run the Project

1. Import the project into VS Code
2. Create the database using `database.sql`
3. Update MySQL username and password in `DBConnection.java`
4. Compile the project
5. Run `MainApp.java`

---

## Learning Outcome
- JavaFX UI development
- JDBC connectivity
- CRUD operations
- Database-driven application design

---

## Submitted For
Qualitative Assessment 4 (QA-4)
