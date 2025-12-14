-- Role Table
create table role_tbl
(
    role_id   integer      not null,
    role_name varchar(255) not null unique,
    primary key (role_id)
)

-- User Table
create table user_tbl
(
    user_id         integer not null,
    first_name      varchar(255),
    last_name       varchar(255),
    dob             date,
    mobile_number   varchar(10) unique,
    email_id        varchar(255) unique,
    passcode        varchar(255),
    updated_user_id integer,
    created_ts      timestamp(6),
    last_updated_ts timestamp(6),
    primary key (user_id)
)

-- User Role Map Table
create table user_role_map
(
    role_id integer not null,
    user_id integer not null,
    primary key (role_id, user_id)
)

alter table if exists user_role_map
    add constraint FK6ek8895a89lv6g9iq4sxbiwum
    foreign key (role_id)
    references role_tbl

alter table if exists user_role_map
    add constraint FKh1ovfxeepm4chvq5mnh3oayoq
    foreign key (user_id)
    references user_tbl