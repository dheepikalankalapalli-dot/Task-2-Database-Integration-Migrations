CREATE DATABASE employeedb;

USE employeedb;

CREATE TABLE employees(
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(100),
 email VARCHAR(100),
 department VARCHAR(100)
);

INSERT INTO employees(name,email,department)
VALUES
('John Doe','john@example.com','IT'),
('Alice','alice@example.com','HR'),
('Bob','bob@example.com','Finance');
