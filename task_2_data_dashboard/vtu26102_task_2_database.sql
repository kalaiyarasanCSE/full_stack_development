-- Task 2: Data Retrieval & Sorting Dashboard | Aim: Query and sort student records

USE vtu_lab;

-- Retrieve all students sorted by name
SELECT * FROM students ORDER BY name ASC;

-- Retrieve students sorted by semester descending
SELECT * FROM students ORDER BY semester DESC;

-- Retrieve students from a specific branch
SELECT * FROM students WHERE branch = 'CSE' ORDER BY name ASC;

-- Count students per branch
SELECT branch, COUNT(*) AS total FROM students GROUP BY branch ORDER BY total DESC;
