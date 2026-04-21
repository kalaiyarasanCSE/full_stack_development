-- Task 5: Transaction-Based Payment Simulation | Aim: Use SQL transactions for payment processing

USE vtu_lab;

CREATE TABLE IF NOT EXISTS accounts (
  id INT AUTO_INCREMENT PRIMARY KEY,
  holder_name VARCHAR(100) NOT NULL,
  balance DECIMAL(12,2) NOT NULL DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS transactions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  from_account INT,
  to_account INT,
  amount DECIMAL(12,2) NOT NULL,
  txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  status ENUM('success','failed') DEFAULT 'success',
  FOREIGN KEY (from_account) REFERENCES accounts(id),
  FOREIGN KEY (to_account) REFERENCES accounts(id)
);

INSERT INTO accounts (holder_name, balance) VALUES ('Alice', 10000.00), ('Bob', 5000.00);

-- Transaction: Transfer ₹2000 from Alice to Bob
DELIMITER $$
CREATE PROCEDURE transfer_funds(IN from_id INT, IN to_id INT, IN amount DECIMAL(12,2))
BEGIN
  DECLARE from_balance DECIMAL(12,2);
  START TRANSACTION;
    SELECT balance INTO from_balance FROM accounts WHERE id = from_id FOR UPDATE;
    IF from_balance >= amount THEN
      UPDATE accounts SET balance = balance - amount WHERE id = from_id;
      UPDATE accounts SET balance = balance + amount WHERE id = to_id;
      INSERT INTO transactions (from_account, to_account, amount, status) VALUES (from_id, to_id, amount, 'success');
      COMMIT;
    ELSE
      INSERT INTO transactions (from_account, to_account, amount, status) VALUES (from_id, to_id, amount, 'failed');
      ROLLBACK;
    END IF;
END$$
DELIMITER ;

CALL transfer_funds(1, 2, 2000.00);
