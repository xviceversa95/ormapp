CREATE TABLE IF NOT EXISTS users (
    age int,
    name varchar(255),
    surname varchar(255),
    city_of_living varchar(255),
    phone_number bigint,

    PRIMARY KEY (name, age, surname)
);