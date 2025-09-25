
CREATE TABLE IF NOT EXISTS product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    image VARCHAR(255)
);

INSERT INTO product (name, price, image) VALUES 
('iPhone 15 Pro', 29990000, 'sp1.jpg'),
('Samsung Galaxy S24 Ultra', 26990000, 'sp2.png'),
('MacBook Pro M3', 45990000, 'sp3.png'),
('Dell XPS 13', 25990000, 'sp4.jpg'),



