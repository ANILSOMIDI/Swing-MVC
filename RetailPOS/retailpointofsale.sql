create database if not exists retailpointofsale;
use retailpointofsale;

create table if not exists users (
	id int auto_increment primary key,
    username varchar(50) unique not null,
    password varchar(100) not null,
    role enum('admin','cashier') not null default 'cashier'
);

insert into users (username, password, role) values
('admin', 'admin123', 'admin'),
('cashier', 'cash123', 'cashier')
on duplicate key update username = username;

create table if not exists products (
	id int auto_increment primary key,
    name varchar(100) not null,
    sku varchar(50) unique not null,
    price decimal(10, 2) not null,
    stock int not null,
    category varchar(50),
    image_path varchar(255)
);

insert into products (name, sku, price, stock, category, image_path) values
('Notebook', 'NBK-001', '50.00', '100', 'Stationery', 'D:/images/notebook.jpg'),
('Pen', 'PEN-010', '10.00', '300', 'Stationery', 'D:/images/pen.jpg'),
('Marker', 'MRK-220', '35.00', '80', 'Stationery', 'D:/images/marker.jpg')
on duplicate key update sku = sku;

create table if not exists sales (
	id int auto_increment primary key,
    ts timestamp not null default current_timestamp,
    subtotal decimal(10, 0) not null,
    discount_pct decimal(5, 2) not null,
    discount_amount decimal(10, 2) not null,
    tax_pct decimal(5, 2) not null,
    tax_amt decimal(10, 2) not null,
    total decimal(10, 2) not null
);

create table if not exists sale_items (
	id int auto_increment primary key,
    sale_id int not null,
    product_id int not null,
    qty int not null,
    price decimal(10, 2) not null,
    foreign key(sale_id) references sales(id) on delete cascade,
    foreign key(product_id) references products(id)
);

select * from products;

select * from sale_items;

select * from sales;