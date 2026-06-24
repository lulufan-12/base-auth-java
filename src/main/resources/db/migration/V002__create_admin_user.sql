insert into en_user (name, username, password, email) values (
  'System Admin', 'admin', '$2a$10$JVISxHHVppwUA0ZiIjFjeOX3cbKXaTNZbynVsMQLBQ5NLV8gODuW2', 'admin@yopmail.com'
);

insert into en_role (name) values ('System Admin');

insert into en_authority (name) values ('USER');

insert into re_user_role values (
    (select user_id from en_user where username = 'admin'),
    (select role_id from en_role where name = 'System Admin')
);

insert into re_role_authority values (
    (select role_id from en_role where name = 'System Admin'),
    (select authority_id from en_authority where name = 'USER')
);
