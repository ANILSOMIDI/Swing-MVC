create database if not exists finance_db;

use finance_db;

create table if not exists accounts (
	id int auto_increment primary key,
    name varchar(120) not null,
    account_type enum ('Savings', 'Current', 'Business') not null,
    balance decimal(12, 2) not null default 0,
    active tinyint(1) not null default 1
);

create table if not exists transactions (
	id int auto_increment primary key,
    account_id int not null,
    txn_type enum ('Deposit', 'Withdraw', 'Transfer') not null,
    amount decimal(12, 2) not null,
    created_at timestamp default current_timestamp,
    foreign key (account_id) references accounts(id)
);

insert into accounts (name, account_type, balance, active) values
('Jafath', 'Savings', 100000.00, 1),
('Kumar', 'Current', 25000.00, 1),
('Anita', 'Business', 75000.00, 1)
on duplicate key update name = name;

Delimiter //
create procedure sp_list_accounts (
	in p_name varchar(120),
	in p_type varchar(20),
	in p_active tinyint,
	in p_sort_col varchar(20),
	in p_sort_dir varchar(4)
)
begin
	select id, name, account_type as type, balance, active from accounts 
    where (p_name is null or name like concat('%', p_name, '%'))
		and (p_type is null or account_type = p_type)
        and (p_active is null or active = p_active)
	order by
		case when p_sort_col = 'name' then name end,
        case when p_sort_col = 'type' then account_type end,
        case when p_sort_col = 'balance' then balance end,
        case when p_sort_col = 'id' then id end;
end //
Delimiter ;

Delimiter //
create procedure sp_upsert_account (
	in p_id int,
	in p_name varchar(120),
	in p_type varchar(20),
	in p_balance decimal(12, 2),
	in p_active tinyint
)
begin
	if p_id is null then
		insert into accounts (name, account_type, balance, active)
        values (p_name, p_type, p_balance, p_active);
        select last_insert_id() as new_id;
	else
		update accounts
        set name = p_name, account_type = p_type, balance = p_balance, active = p_active
        where id = p_id;
        select p_id as updated_id;
	end if;
end //
Delimiter ;

Delimiter //
create procedure sp_delete_account (in p_id int)
begin 
	delete from accounts where id = p_id;
    select row_count() as affected;
end //
Delimiter ;

Delimiter //
create procedure sp_account_txn_summary (in p_account_id int)
begin
	select a.id, a.name, a.account_type, a.balance,
		coalesce(sum(case when t.txn_type = 'Deposit' then t.amount end), 0) as total_deposit,
        coalesce(sum(case when t.txn_type = 'Withdraw' then t.amount end), 0) as total_withdraw,
        coalesce(sum(case when t.txn_type = 'Transfer' then t.amount end), 0) as total_transfer
	from accounts a
    left join transactions t on t.account_id = a.id
    where a.id = p_account_id
    group by a.id, a.name, a.account_type, a.balance;
end //
Delimiter ;