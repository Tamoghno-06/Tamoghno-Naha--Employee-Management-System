CREATE DATABASE IF NOT EXISTS employee_management;
USE employee_management;

CREATE TABLE IF NOT EXISTS employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'EMPLOYEE') NOT NULL,
    employee_id INT NULL,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE SET NULL
);

INSERT INTO employees (name, email, department, salary) VALUES
('John Doe', 'john@company.com', 'IT', 75000.00),
('Jane Smith', 'jane@company.com', 'HR', 65000.00),
('Bob Wilson', 'bob@company.com', 'Finance', 70000.00);

INSERT INTO users (username, password, role, employee_id) VALUES
('admin', 'admin123', 'ADMIN', NULL),
('john', 'john123', 'EMPLOYEE', 1),
('jane', 'jane123', 'EMPLOYEE', 2);
