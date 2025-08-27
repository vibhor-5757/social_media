ALTER TABLE post MODIFY id INT NOT NULL AUTO_INCREMENT;

-- Insert Users (only if not already existing by id)
INSERT IGNORE INTO user_details (id, name, birth_date) VALUES (1, 'John Doe', '1990-05-15');
INSERT IGNORE INTO user_details (id, name, birth_date) VALUES (2, 'Jane Smith', '1985-08-20');
INSERT IGNORE INTO user_details (id, name, birth_date) VALUES (3, 'Alice Johnson', '1992-03-10');
INSERT IGNORE INTO user_details (id, name, birth_date) VALUES (4, 'Bob Williams', '1988-12-05');
INSERT IGNORE INTO user_details (id, name, birth_date) VALUES (5, 'Charlie Brown', '1995-07-25');

-- Insert Posts for each user (3 posts each)
-- User 1
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (1, 'First post from John Doe', '2023-01-01', 1);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (2, 'Second post from John Doe', '2023-02-15', 1);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (3, 'Third post from John Doe', '2023-03-20', 1);

-- User 2
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (4, 'First post from Jane Smith', '2023-01-10', 2);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (5, 'Second post from Jane Smith', '2023-02-18', 2);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (6, 'Third post from Jane Smith', '2023-03-25', 2);

-- User 3
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (7, 'First post from Alice Johnson', '2023-01-05', 3);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (8, 'Second post from Alice Johnson', '2023-02-12', 3);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (9, 'Third post from Alice Johnson', '2023-03-30', 3);

-- User 4
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (10, 'First post from Bob Williams', '2023-01-08', 4);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (11, 'Second post from Bob Williams', '2023-02-16', 4);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (12, 'Third post from Bob Williams', '2023-03-28', 4);

-- User 5
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (13, 'First post from Charlie Brown', '2023-01-12', 5);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (14, 'Second post from Charlie Brown', '2023-02-22', 5);
INSERT IGNORE INTO post (id, description, date, user_id) VALUES (15, 'Third post from Charlie Brown', '2023-03-18', 5);
