// Task 1: Student Registration & Data Storage | Aim: Node.js/Express backend to store student data

const express = require('express');
const mysql = require('mysql2');
const app = express();
app.use(express.json());

const db = mysql.createConnection({
  host: 'localhost', user: 'root', password: '', database: 'vtu_lab'
});

db.connect(err => {
  if (err) throw err;
  console.log('MySQL connected');
});

// POST: Register student
app.post('/api/students', (req, res) => {
  const { name, email, usn, branch, semester } = req.body;
  const sql = 'INSERT INTO students (name, email, usn, branch, semester) VALUES (?, ?, ?, ?, ?)';
  db.query(sql, [name, email, usn, branch, semester], (err, result) => {
    if (err) return res.status(500).json({ error: err.message });
    res.status(201).json({ message: 'Student registered', id: result.insertId });
  });
});

// GET: All students
app.get('/api/students', (req, res) => {
  db.query('SELECT * FROM students', (err, rows) => {
    if (err) return res.status(500).json({ error: err.message });
    res.json(rows);
  });
});

app.listen(3000, () => console.log('Server running on port 3000'));
