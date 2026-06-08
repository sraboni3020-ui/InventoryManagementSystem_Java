CREATE DATABASE inventory_db;

USE inventory_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);

INSERT INTO users (username, password)
VALUES ('admin', '1234');

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL
);


-- Step 7: Run korar command

-- VS Code terminal open koro. Project folder e thako:

-- cd InventoryManagementSystem

-- Compile koro:

-- Windows hole:
-- javac -cp "lib/mysql-connector-j-9.7.0.jar;src" src/*.java

-- Run koro:

-- java -cp "lib/mysql-connector-j-9.7.0.jar;src" LoginFrame
