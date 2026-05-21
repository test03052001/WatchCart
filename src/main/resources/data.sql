-- Sample seed data (enable with spring.sql.init.mode=always if desired)

INSERT INTO categories (name, description) VALUES
('Luxury', 'Premium luxury timepieces'),
('Sports', 'Durable sports and dive watches'),
('Smart', 'Connected smart watches');

INSERT INTO watches (name, brand, price, description, image_url, stock, is_featured, category_id) VALUES
('Submariner Date', 'Rolex', 9550.00, 'Iconic dive watch with ceramic bezel.', 'https://example.com/rolex-sub.jpg', 5, 1, 1),
('Speedmaster Moonwatch', 'Omega', 6300.00, 'Legendary chronograph worn on the moon.', 'https://example.com/omega-speed.jpg', 8, 1, 1),
('Fenix 7 Sapphire', 'Garmin', 899.99, 'GPS multisport watch with sapphire lens.', 'https://example.com/garmin-fenix.jpg', 20, 1, 3),
('Prospex Turtle', 'Seiko', 495.00, 'Automatic diver with classic turtle case.', 'https://example.com/seiko-turtle.jpg', 15, 0, 2);
