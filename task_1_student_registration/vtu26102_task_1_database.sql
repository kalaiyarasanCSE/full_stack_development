-- Task 1: Student Registration & Data Storage | Aim: Create and populate student table

CREATE DATABASE IF NOT EXISTS vtu_lab;
USE vtu_lab;

CREATE TABLE IF NOT EXISTS students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  usn VARCHAR(20) UNIQUE NOT NULL,
  branch VARCHAR(50) NOT NULL,
  semester INT CHECK (semester BETWEEN 1 AND 8),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sample inserts
INSERT INTO students (name, email, usn, branch, semester) VALUES
('Alice Kumar', 'alice@example.com', '1VT22CS001', 'CSE', 4),
('Bob Sharma', 'bob@example.com', '1VT22CS002', 'ISE', 4);
