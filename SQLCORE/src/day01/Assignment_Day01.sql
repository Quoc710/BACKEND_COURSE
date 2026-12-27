
create database testing_system;
use testing_system;

-- 1. department
create table department (
    department_id int auto_increment primary key,
    department_name varchar(100) not null unique
);

-- 2. position
create table position (
    position_id int auto_increment primary key,
    position_name varchar(100) not null unique
);

-- 3. account
create table account (
    account_id int auto_increment primary key,
    email varchar(255) not null unique,
    username varchar(100) not null unique,
    full_name varchar(100) not null,
    department_id int,
    position_id int,
    create_date datetime default current_timestamp,

    foreign key (department_id) references department(department_id),
    foreign key (position_id) references position(position_id)
);

-- 4. group
create table `groups` (
    groups_id int auto_increment primary key,
    groups_name varchar(100) not null unique,
    creator_id int not null,
    create_date datetime default current_timestamp,

    foreign key (creator_id) references account(account_id)
);

-- 5. groups_account
create table groups_account (
    groups_id int,
    account_id int,
    join_date datetime default current_timestamp,

    primary key (groups_id, account_id),

    foreign key (groups_id) references `groups`(groups_id),
    foreign key (account_id) references account(account_id)
);

-- 6. type_question
create table type_question (
    type_id int auto_increment primary key,
    type_name enum('essay', 'multiple-choice') not null unique
);

-- 7. category_question
create table category_question (
    category_id int auto_increment primary key,
    category_name varchar(20) not null unique
);

-- 8. question
create table question (
    question_id int auto_increment primary key,
    content varchar(100) not null,
    category_id int not null,
    type_id int not null,
    creator_id int not null,
    create_date datetime default current_timestamp,

    foreign key (category_id) references category_question(category_id),
    foreign key (type_id) references type_question(type_id),
    foreign key (creator_id) references account(account_id)
);

-- 9. answer
create table answer (
    answer_id int auto_increment primary key,
    content text not null,
    question_id int not null,
    is_correct boolean default false,

    foreign key (question_id) references question(question_id)
);

-- 10. exam
create table exam (
    exam_id int auto_increment primary key,
    code varchar(50) not null unique,
    title varchar(255) not null,
    category_id int not null,
    duration int not null,
    creator_id int not null,
    create_date datetime default current_timestamp,

    check (duration > 0),
    foreign key (category_id) references category_question(category_id),
    foreign key (creator_id) references account(account_id)
);

-- 11. exam_question
create table exam_question (
    exam_id int,
    question_id int,

    primary key (exam_id, question_id),

    foreign key (exam_id) references exam(exam_id),
    foreign key (question_id) references question(question_id)
);
