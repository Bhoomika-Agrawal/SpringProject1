-- Creates the students table if it doesn't already exist.
-- Spring will run this automatically because spring.sql.init.mode=always.

CREATE TABLE IF NOT EXISTS students (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100),
  email VARCHAR(100),
  course VARCHAR(100)
);

