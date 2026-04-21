-- Task 6: Automated Logging using Triggers & Views | Aim: Auto-log changes using DB triggers

USE vtu_lab;

CREATE TABLE IF NOT EXISTS audit_log (
  id INT AUTO_INCREMENT PRIMARY KEY,
  table_name VARCHAR(50),
  action VARCHAR(10),
  record_id INT,
  changed_by VARCHAR(100),
  changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Trigger: Log every new student insert
DELIMITER $$
CREATE TRIGGER after_student_insert
AFTER INSERT ON students
FOR EACH ROW
BEGIN
  INSERT INTO audit_log (table_name, action, record_id, changed_by)
  VALUES ('students', 'INSERT', NEW.id, NEW.email);
END$$

-- Trigger: Log student updates
CREATE TRIGGER after_student_update
AFTER UPDATE ON students
FOR EACH ROW
BEGIN
  INSERT INTO audit_log (table_name, action, record_id, changed_by)
  VALUES ('students', 'UPDATE', NEW.id, NEW.email);
END$$

-- Trigger: Log student deletes
CREATE TRIGGER after_student_delete
AFTER DELETE ON students
FOR EACH ROW
BEGIN
  INSERT INTO audit_log (table_name, action, record_id, changed_by)
  VALUES ('students', 'DELETE', OLD.id, OLD.email);
END$$
DELIMITER ;

-- View: Active students summary
CREATE OR REPLACE VIEW student_summary AS
SELECT branch, semester, COUNT(*) AS total_students
FROM students
GROUP BY branch, semester
ORDER BY branch, semester;

-- Query the view
SELECT * FROM student_summary;
SELECT * FROM audit_log ORDER BY changed_at DESC;
