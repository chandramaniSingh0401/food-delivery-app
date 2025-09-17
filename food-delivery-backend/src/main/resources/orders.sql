CREATE TABLE IF NOT EXISTS orders (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  customer_name VARCHAR(200) NOT NULL,
  items TEXT NOT NULL,
  total_amount DECIMAL(13,2) NOT NULL,
  order_time DATETIME(6) NOT NULL,
  status VARCHAR(50) NOT NULL,
  processed_time DATETIME(6),
  INDEX idx_order_time (order_time),
  INDEX idx_status (status)
) ENGINE=InnoDB;