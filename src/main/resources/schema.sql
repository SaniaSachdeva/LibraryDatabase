-------------------------------------------------------
-- SECURITY TABLES
-------------------------------------------------------

create table users (
    userid LONG NOT NULL PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(64) NOT NULL,
    encryptedpassword VARCHAR(68) NOT NULL,
    enabled BOOLEAN NOT NULL
);

create table roles (
    roleid LONG NOT NULL PRIMARY KEY AUTO_INCREMENT,
    rolename VARCHAR(30) NOT NULL
);

create table user_role (
    id LONG NOT NULL PRIMARY KEY AUTO_INCREMENT,
    userid LONG NOT NULL,
    roleid LONG NOT NULL
);

alter table user_role
    add constraint user_fk foreign key (userid) references users(userid);

alter table user_role
    add constraint role_fk foreign key (roleid) references roles(roleid);

-------------------------------------------------------
-- DOMAIN TABLES
-------------------------------------------------------

create table books (
    id LONG NOT NULL PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(128) NOT NULL,
    author VARCHAR(128) NOT NULL
);

create table reviews (
    id LONG NOT NULL PRIMARY KEY AUTO_INCREMENT,
    bookid LONG NOT NULL,
    text VARCHAR(1024) NOT NULL
);

alter table reviews
    add constraint book_review_fk foreign key (bookid) references books(id);


