CREATE TABLE product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL
);

-- INSERT INTO product (name, price) VALUES ("car", 5415);
-- INSERT INTO product (name, price) VALUES ("banana", 14);
-- INSERT INTO product (name, price) VALUES ("ball", 40);