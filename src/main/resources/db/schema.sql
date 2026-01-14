-- enable extensions
create extension if not exists "uuid-ossp";
create extension if not exists "pg_trgm";

-- department table
create table if not exists department (
    id bigserial primary key,
    name varchar(100) not null,
    code varchar(20) unique not null,
    metadata jsonb default '{}',
    created_ts timestamp with time zone default current_timestamp,
    last_modified_ts timestamp with time zone default current_timestamp
);

-- employee table
create table if not exists employee (
    id bigserial primary key,
    uuid uuid default uuid_generate_v4() unique,
    first_name varchar(50) not null,
    last_name varchar(50) not null,
    email varchar(100) unique not null,
    salary numeric(12, 2),
    hire_date date,
    department_id bigint references department(id) on delete set null,
    status varchar(20) default 'ACTIVE' check (status in ('ACTIVE', 'INACTIVE', 'TERMINATED', 'ON_LEAVE')),
    tags text[] default '{}',
    profile jsonb default '{}',
    created_ts timestamp with time zone default current_timestamp,
    last_modified_ts timestamp with time zone default current_timestamp
);

-- employee skill table
create table if not exists employee_skill (
    id bigserial primary key,
    employee_id bigint not null references employee(id) on delete cascade,
    skill_name varchar(100) not null,
    proficiency_level smallint check (proficiency_level between 1 and 5),
    certified boolean default false,
    certified_date date,
    unique(employee_id, skill_name)
);

-- audit log table
create table if not exists audit_log (
    id bigserial primary key,
    table_name varchar(50) not null,
    record_id bigint not null,
    action varchar(10) not null check (action in ('INSERT', 'UPDATE', 'DELETE')),
    old_data jsonb,
    new_data jsonb,
    changed_by varchar(100),
    changed_ts timestamp with time zone default current_timestamp
);

-- function to update last_modified_ts timestamp
create or replace function update_last_modified_ts_column()
returns trigger as $$
begin
    new.last_modified_ts = current_timestamp;
    return new;
end;
$$ language 'plpgsql';

-- trigger for last_modified_ts
drop trigger if exists update_department_last_modified_ts on department;
create trigger update_department_last_modified_ts
    before update on department
    for each row
    execute function update_last_modified_ts_column();

drop trigger if exists update_employee_last_modified_ts on employee;
create trigger update_employee_last_modified_ts
    before update on employee
    for each row
    execute function update_last_modified_ts_column();