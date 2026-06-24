create table en_user (
    user_id bigint primary key auto_increment,
    name varchar(50) not null,
    username varchar(16) not null unique,
    password varchar(60) not null,
    email varchar(100) not null unique
);

create table en_role (
    role_id bigint primary key auto_increment,
    name varchar(50) not null unique
);

create table en_authority (
    authority_id bigint primary key auto_increment,
    name varchar(50) not null unique
);

create table re_user_role (
    user_id bigint not null,
    role_id bigint not null,
    primary key (user_id, role_id),
    foreign key (user_id) references en_user(user_id),
    foreign key (role_id) references en_role(role_id)
);

create table re_role_authority (
    role_id bigint not null,
    authority_id bigint not null,
    primary key (role_id, authority_id),
    foreign key (role_id) references en_role(role_id),
    foreign key (authority_id) references en_authority(authority_id)
);
