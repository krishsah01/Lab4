create table profiles
(
    id              bigint
        primary key,
    bio             text        not null,
    phone_number    varchar(15) null,
    date_of_birth   date        null,
    loyality_points int unsigned   default 0,
    constraint profiles_Users_id_fk
        foreign key (id) references Users (id)
);

