-- Users
INSERT INTO users(name, email) VALUES ('Alice', 'alice@example.com');
INSERT INTO users(name, email) VALUES ('Bob',   'bob@example.com');
INSERT INTO users(name, email) VALUES ('Cara',  'cara@example.com');

-- Categories
INSERT INTO category(name) VALUES ('Groceries');
INSERT INTO category(name) VALUES ('Transport');
INSERT INTO category(name) VALUES ('Dining');

-- Transactions (user_id, category_id assume the order above)
-- Alice
INSERT INTO transactions(user_id, category_id, amount, currency, occurred_at, note)
VALUES (1, 1, 54.90, 'EUR', DATE '2025-01-12', 'Supermarket');
INSERT INTO transactions(user_id, category_id, amount, currency, occurred_at, note)
VALUES (1, 3, 24.00, 'EUR', DATE '2025-02-03', 'Lunch out');

-- Bob
INSERT INTO transactions(user_id, category_id, amount, currency, occurred_at, note)
VALUES (2, 2, 15.50, 'EUR', DATE '2025-02-10', 'Metro');
INSERT INTO transactions(user_id, category_id, amount, currency, occurred_at, note)
VALUES (2, 1, 89.10, 'EUR', DATE '2025-03-02', 'Groceries big');

-- Cara
INSERT INTO transactions(user_id, category_id, amount, currency, occurred_at, note)
VALUES (3, 3, 42.00, 'EUR', DATE '2025-03-15', 'Dinner');
