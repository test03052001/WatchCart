-- WatchCart MySQL schema (optional manual setup)
-- Spring JPA can also create tables automatically with ddl-auto: update

CREATE DATABASE IF NOT EXISTS watchcart
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE watchcart;

CREATE TABLE IF NOT EXISTS categories (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS watches (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    brand       VARCHAR(100) NOT NULL,
    price       DECIMAL(12, 2) NOT NULL,
    description VARCHAR(2000),
    image_url   VARCHAR(500),
    stock       INT NOT NULL DEFAULT 0,
    is_featured TINYINT(1) NOT NULL DEFAULT 0,
    category_id BIGINT,
    CONSTRAINT fk_watch_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE IF NOT EXISTS orders (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name  VARCHAR(150) NOT NULL,
    customer_email VARCHAR(200) NOT NULL,
    address        VARCHAR(500),
    total_amount   DECIMAL(12, 2) NOT NULL,
    status         VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at     DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS order_items (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id   BIGINT NOT NULL,
    watch_id   BIGINT NOT NULL,
    quantity   INT NOT NULL,
    unit_price DECIMAL(12, 2) NOT NULL,
    CONSTRAINT fk_item_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_watch FOREIGN KEY (watch_id) REFERENCES watches(id)
);
