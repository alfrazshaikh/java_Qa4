-- ===============================
-- Employee Management System
-- QA-4 Database Script
-- ===============================

-- Create database
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

-- ===============================
-- Employee Table
-- ===============================
CREATE TABLE IF NOT EXISTS employee (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);

-- ===============================
-- Users Table (Optional / Future Use)
-- ===============================
CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(50)
);

-- ===============================
-- Attendance Table (Optional / Extension)
-- ===============================
CREATE TABLE IF NOT EXISTS attendance (
    att_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    att_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);

-- ===============================
-- Sample Data (Optional)
-- ===============================
INSERT INTO employee (name, department, salary)
VALUES
('Rahul Sharma', 'IT', 50000),
('Ananya Patel', 'HR', 42000),
('Amit Verma', 'Finance', 55000);
