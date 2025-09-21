
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    items JSON NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    order_time DATETIME(6) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

    INDEX idx_customer_name (customer_name),
    INDEX idx_status (status),
    INDEX idx_order_time (order_time)
);

INSERT INTO orders (customer_name, items, total_amount, order_time, status) VALUES
('John Doe', '[{"name":"Pizza","quantity":1,"price":12.99}]', 12.99, NOW(), 'PENDING'),
('Jane Smith', '[{"name":"Burger","quantity":2,"price":8.50}]', 17.00, NOW(), 'PENDING');
