create database store_db;
use store_db;

create table products(
product_id int,
product_name varchar(20),
category varchar(20),
price double,
stock_quantity int
);

insert into products values(101,"mobile","electonic",50000,20);
select * from products where price > 1000;
update products set stock_quantity=20 where product_id=201;
