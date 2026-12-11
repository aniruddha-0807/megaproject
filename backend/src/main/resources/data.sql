-- Insert roles
INSERT INTO roles (name) VALUES ('ADMIN'), ('EMPLOYEE'), ('CUSTOMER');

-- Insert sample users (passwords are BCrypt encoded for 'admin123', 'emp123', 'cust123')
INSERT INTO users (username, password, email) VALUES
('admin', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'admin@example.com'),
('emp', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'emp@example.com'),
('cust', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'cust@example.com');

-- Assign roles to users
INSERT INTO user_roles (user_id, role_id) VALUES
(1, 1), (2, 2), (3, 3);

-- Insert sample customers
INSERT INTO customers (name, phone, email, address, user_id) VALUES
('Admin User', '9999999999', 'admin@example.com', 'Admin City', 1),
('Employee User', '8888888888', 'emp@example.com', 'Employee City', 2),
('Customer User', '7777777777', 'cust@example.com', 'Customer City', 3);

-- Insert sample bikes
INSERT INTO bikes (model_name, brand, engine_capacity, price, on_road_price, color_options, stock_quantity) VALUES
('Royal Enfield Classic 350', 'Royal Enfield', 350, 185000.00, 210000.00, 'Black,Red,Chrome', 5),
('Honda CB350', 'Honda', 350, 190000.00, 215000.00, 'Black,Blue,Red', 4),
('Jawa Perak', 'Jawa', 334, 205000.00, 230000.00, 'Black,Maroon', 3),
('Yamaha FZ-X', 'Yamaha', 150, 135000.00, 155000.00, 'Black,Blue,Grey', 6),
('TVS Apache RTR 160', 'TVS', 160, 125000.00, 145000.00, 'Red,Black,White', 7);
