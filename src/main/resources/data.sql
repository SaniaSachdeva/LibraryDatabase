-------------------------------------------------------
-- ROLES
-------------------------------------------------------

INSERT INTO roles(rolename) VALUES ('ROLE_ADMIN');
INSERT INTO roles(rolename) VALUES ('ROLE_USER');

INSERT INTO users (email, encryptedpassword, enabled)
VALUES (
    'sania@sheridancollege.ca',
    '$2a$10$vzpUjabrpKi6A6ehsqj6EO7GUlXfasns4T2eQCtiyQZDV15Y5ug7S',
    true
);

INSERT INTO user_role(userid, roleid) VALUES (1, 1);  -- ROLE_ADMIN
INSERT INTO user_role(userid, roleid) VALUES (1, 2);  -- ROLE_USER
-------------------------------------------------------
-- ADMIN ACCOUNT
-- Email: sania@sheridancollege.ca
-- Password: 1234
-------------------------------------------------------
-- USER ACCOUNT
-- Email: friend@sheridancollege.ca
-- Password: 1111
-------------------------------------------------------

INSERT INTO users (email, encryptedpassword, enabled)
VALUES (
    'friend@sheridancollege.ca',
    '$2a$10$ldiIEaS37V3C8YLc3lHi2O6L0pvzwciQNw6txELmo0KL4M19Pcs8O',
    true
);

INSERT INTO user_role(userid, roleid) VALUES (2, 2);  -- ROLE_USER

-------------------------------------------------------
-- SAMPLE BOOKS
-------------------------------------------------------

INSERT INTO books (title, author)
VALUES ('The 7 Habits of Highly Effective People', 'Stephen R. Covey');

INSERT INTO books (title, author)
VALUES ('The Martian', 'Andy Weir');

-------------------------------------------------------
-- SAMPLE REVIEWS
-------------------------------------------------------

INSERT INTO reviews (text, bookid)
VALUES (
 'An older book, but still a very good read for principle-centered leadership.',
 1);

INSERT INTO reviews (text, bookid)
VALUES (
 'A great science fiction book about an astronaut stranded on Mars.',
 2);
