create database bank;

create table User(
id bigint auto_increment primary key,
email varchar(40),
password varchar(99),
role enum('ADMIN', 'USER')
);

create table UserInformation(
id bigint primary key,
user_name varchar(15),
full_name varchar(70),
address varchar(99),
contact_number varchar(11),
balance double,
foreign key (id) references user(id)
);

create table UserTransaction(
id bigint auto_increment primary key,
user_id bigint,
current_balance double,
amount double,
new_balance double,
transaction_time DATETIME,
transaction_type varchar(10),
remarks varchar(99),
foreign key (user_id) references UserInformation(id)
);

INSERT INTO USER (email, password, role) VALUES ('admin@gmail.com', '$2a$10$OdbNZVM4AI2VLvqukgaYHOpARV3FSY/uT4akYzEIAi7VfqjiJkK.u', 'ADMIN');
-- password = 987654321

select * from user;
select * from userinformation;
select * from UserTransaction
order by transaction_time DESC;






