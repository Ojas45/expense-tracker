-- Sample data for testing
INSERT INTO user (name, email, password, google_id) VALUES 
('John Doe', 'john@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKXHG4eDzQnNqBw8xJjZ8KzF2L2K', NULL),
('Jane Smith', 'jane@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKXHG4eDzQnNqBw8xJjZ8KzF2L2K', NULL);

-- Sample expenses for John Doe (user_id = 1)
INSERT INTO expense (title, amount, category, date, user_id) VALUES 
('Grocery Shopping', 1500.00, 'Groceries', '2024-09-15', 1),
('Uber Ride', 250.00, 'Transportation', '2024-09-14', 1),
('Coffee Shop', 180.00, 'Food & Dining', '2024-09-13', 1),
('Movie Tickets', 400.00, 'Entertainment', '2024-09-12', 1),
('Electricity Bill', 1200.00, 'Bills & Utilities', '2024-09-10', 1);

-- Sample expenses for Jane Smith (user_id = 2)
INSERT INTO expense (title, amount, category, date, user_id) VALUES 
('Restaurant Dinner', 800.00, 'Food & Dining', '2024-09-16', 2),
('Gas Station', 2000.00, 'Transportation', '2024-09-15', 2),
('Online Shopping', 3500.00, 'Shopping', '2024-09-14', 2);
