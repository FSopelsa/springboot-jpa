INSERT INTO users (email, full_name, create_date)
VALUES ('anna.andersson@example.com', 'Anna Andersson', CURRENT_TIMESTAMP);

INSERT INTO users (email, full_name, create_date)
VALUES ('erik.johansson@example.com', 'Erik Johansson', CURRENT_TIMESTAMP);

INSERT INTO users (email, full_name, create_date)
VALUES ('sara.nilsson@example.com', 'Sara Nilsson', CURRENT_TIMESTAMP);

INSERT INTO user_profiles (nickname, phone_number, bio, address, user_id)
SELECT 'anna-a', '070-123 45 67', 'Lär sig Spring Boot och JPA.', 'Stockholm', id
FROM users
WHERE email = 'anna.andersson@example.com';

INSERT INTO user_profiles (nickname, phone_number, bio, address, user_id)
SELECT 'erik-j', '070-234 56 78', 'Bygger Java-applikationer.', 'Göteborg', id
FROM users
WHERE email = 'erik.johansson@example.com';

INSERT INTO user_profiles (nickname, phone_number, bio, address, user_id)
SELECT 'sara-n', '070-345 67 89', 'Utforskar databaser och Hibernate.', 'Malmö', id
FROM users
WHERE email = 'sara.nilsson@example.com';
