Create database sports_db;
use sports_db;

create table athletes (
	id int auto_increment primary key,
    name varchar(100),
    sport varchar(100),
    age int,
    score double
);