INSERT INTO category (id, name, description) VALUES
  (1, 'Electronics', 'Gadgets and devices')
ON DUPLICATE KEY UPDATE name = name;

INSERT INTO product (id, name, category_id, brand, description, image_url, price, stock) VALUES
  (1, 'Wireless Headphones', 1, 'SoundMax', 'Over-ear wireless headphones', 'https://picsum.photos/seed/headphones/600/400', 1999.00, 100)
ON DUPLICATE KEY UPDATE name = name;
