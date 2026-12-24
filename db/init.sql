-- Run in MySQL Workbench as root. FIRST replace CHANGE_ME with your own password.
CREATE DATABASE IF NOT EXISTS lab12;
CREATE USER IF NOT EXISTS 'lab12user'@'localhost' IDENTIFIED BY 'CHANGE_ME';
GRANT SELECT, INSERT, UPDATE, DELETE ON lab12.* TO 'lab12user'@'localhost';
USE lab12;

CREATE TABLE IF NOT EXISTS customers (
  id VARCHAR(20) PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) NOT NULL);
CREATE TABLE IF NOT EXISTS products (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, price DOUBLE NOT NULL, stock INT NOT NULL);
CREATE TABLE IF NOT EXISTS orders (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, customer_id VARCHAR(20) NOT NULL,
  product_name VARCHAR(100) NOT NULL, quantity INT NOT NULL, price DOUBLE NOT NULL,
  FOREIGN KEY (customer_id) REFERENCES customers(id));

INSERT IGNORE INTO customers VALUES
 ('101','Abebe Kebede','abebe@example.com'),
 ('102','Sara Tesfaye','sara@example.com'),
 ('103','Dawit Bekele','dawit@example.com');
INSERT IGNORE INTO products VALUES
 (1,'Samsung 29',1299.99,15),(2,'MacBook Pro 14',1999.00,10),(3,'Logitech Mouse',99.99,40);
INSERT IGNORE INTO orders VALUES
 (1,'101','MacBook Pro 14',1,1999.00),
 (2,'101','Logitech Mouse',2,99.99),
 (3,'102','Samsung 29',1,1299.99),
 (4,'103','Samsung 29',2,1299.99);
