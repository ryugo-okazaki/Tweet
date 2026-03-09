DROP DATABASE IF EXISTS tweet_login_db;
CREATE DATABASE tweet_login_db;

\c tweet_login_db;

CREATE TABLE t_user (
  user_id serial PRIMARY KEY,
  mail varchar(100),
  pass varchar(100),
  nickname varchar(100) NOT NULL
);

INSERT INTO t_user (mail, pass,nickname) VALUES
('inu@animal.com','inu','犬'),
('neko@animal.com','neko','猫'),
('usagi@nimal.com','usagi','うさぎ'),
('degu@animal.com','degu','デグー');

CREATE TABLE t_tweet (
  tweet_id serial PRIMARY KEY,
  user_id integer,
  comment varchar(300) NOT NULL,
  update_time timestamp DEFAULT CURRENT_TIMESTAMP
);


INSERT INTO t_tweet (user_id, comment) VALUES
(1, 'おなかすいた'),
(2, 'かまえー'),
(3, '草うまー'),
(4, '回し車まわすぜ');


