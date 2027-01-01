create table employee
(
    id          int auto_increment
        primary key,
    name        varchar(20) not null,
    number      varchar(10) not null,
    position    varchar(20) not null,
    permissions varchar(10) null,
    constraint number
        unique (number)
);


-- auto-generated definition
create table employee_score
(
    id          int auto_increment
        primary key,
    employee_id int                    not null,
    type        enum ('PLUS', 'MINUS') not null,
    reason      varchar(100)           not null,
    score       int                    not null,
    month       varchar(7)             not null,
    constraint fk_emp
        foreign key (employee_id) references employee (id)
            on delete cascade
);

create index idx_emp_score_month
    on employee_score (month);

