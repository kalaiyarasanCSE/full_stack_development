-- Task 4: Order Management using Joins | Aim: Demonstrate SQL JOINs with orders and customers

USE vtu_lab;

CREATE TABLE IF NOT EXISTS customers (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  city VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS products (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  stock INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS orders (
  id INT AUTO_INCREMENT PRIMARY KEY,
  customer_id INT,
  product_id INT,
  quantity INT NOT NULL,
  order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  status ENUM('pending','shipped','delivered','cancelled') DEFAULT 'pending',
  FOREIGN KEY (customer_id) REFERENCES customers(id),
  FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Sample data
INSERT INTO customers (name, email, city) VALUES
('Alice', 'alice@mail.com', 'Bangalore'),
('Bob', 'bob@mail.com', 'Mysore');

INSERT INTO products (name, price, stock) VALUES
('Laptop', 55000.00, 10),
('Mouse', 500.00, 50);

INSERT INTO orders (customer_id, product_id, quantity, status) VALUES
(1, 1, 1, 'shipped'),
(2, 2, 2, 'delivered');

-- INNER JOIN: orders with customer and product details
SELECT o.id, c.name AS customer, p.name AS product, o.quantity, p.price,
       (o.quantity * p.price) AS total, o.status
FROM orders o
INNER JOIN customers c ON o.customer_id = c.id
INNER JOIN products p ON o.product_id = p.id;

-- LEFT JOIN: all customers including those with no orders
SELECT c.name, o.id AS order_id, o.status
FROM customers c
LEFT JOIN orders o ON c.id = o.customer_id;
