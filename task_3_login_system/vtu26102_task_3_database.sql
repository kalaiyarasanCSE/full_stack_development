-- Task 3: Login System with Validation | Aim: Store user credentials securely

USE vtu_lab;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('student','admin') DEFAULT 'student',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Note: passwords should be bcrypt hashed in production
-- Example hash for 'password123'
INSERT INTO users (name, email, password_hash, role) VALUES
('Admin User', 'admin@vtu.ac.in', '$2b$10$examplehashhere', 'admin');
