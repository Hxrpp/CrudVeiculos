CREATE DATABASE IF NOT EXISTS crud_manager;
USE crud_manager;

CREATE TABLE companies (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(50) NOT NULL
);

CREATE TABLE vehicles (
  id INT AUTO_INCREMENT PRIMARY KEY,
  model VARCHAR(100) NOT NULL,
  year INT NOT NULL,
  purchase_date DATE,
  color VARCHAR(20),
  company_id INT,
  FOREIGN KEY (company_id) REFERENCES companies(id)
);

-- Insert sample data for companies to be used in the select field
INSERT INTO companies (name) VALUES ('Toyota'), ('Ford'), ('Chevrolet'), ('Honda');

-- Insert sample user for login
INSERT INTO users (username, password) VALUES ('admin', 'admin');
