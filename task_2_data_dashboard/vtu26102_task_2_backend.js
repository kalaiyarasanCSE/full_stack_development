// Task 2: Data Retrieval & Sorting Dashboard | Aim: Backend API with sorting support

const express = require('express');
const mysql = require('mysql2');
const app = express();

const db = mysql.createConnection({ host: 'localhost', user: 'root', password: '', database: 'vtu_lab' });
db.connect(err => { if (err) throw err; });

const ALLOWED_FIELDS = ['name', 'semester', 'branch', 'email', 'usn'];
const ALLOWED_ORDERS = ['ASC', 'DESC'];

app.get('/api/students', (req, res) => {
  let { sort = 'name', order = 'ASC' } = req.query;
  // Whitelist to prevent SQL injection
  if (!ALLOWED_FIELDS.includes(sort)) sort = 'name';
  if (!ALLOWED_ORDERS.includes(order.toUpperCase())) order = 'ASC';
  db.query(`SELECT * FROM students ORDER BY ${sort} ${order}`, (err, rows) => {
    if (err) return res.status(500).json({ error: err.message });
    res.json(rows);
  });
});

app.listen(3001, () => console.log('Dashboard backend on port 3001'));
