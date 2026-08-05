CREATE DATABASE e_health;

use e_health;

CREATE TABLE user(
id INTEGER PRIMARY KEY NOT NULL AUTO_INCREMENT,
user_id VARCHAR(35) NOT NULL,
password VARCHAR(256) NOT NULL,
gender VARCHAR(15) NOT NULL,
firstname VARCHAR(35) NOT NULL,
lastname VARCHAR(35) NOT NULL,
email VARCHAR(45) NOT NULL,
birthday VARCHAR(15) NOT NULL,
street VARCHAR(35) NOT NULL,
zip VARCHAR(15) NOT NULL,
city VARCHAR(35) NOT NULL,
number VARCHAR(20) NOT NULL,
insurance_name VARCHAR(20) NOT NULL,
insurance_type VARCHAR(15) NOT NULL,
admin BOOLEAN NOT NULL,
lat double,
lon double);

CREATE TABLE health_problem(
id INTEGER PRIMARY KEY NOT NULL AUTO_INCREMENT,
user_id INTEGER NOT NULL,
diabetes BOOLEAN NOT NULL,
asthma BOOLEAN NOT NULL,
copd BOOLEAN NOT NULL,
thrombosis BOOLEAN NOT NULL,
other VARCHAR(256) NOT NULL,
medicaments VARCHAR(256) NOT NULL,
allergies VARCHAR(256) NOT NULL
);

select * from health_problem;

insert into health_problem(user_id, diabetes, asthma, copd, thrombosis, other, medicaments, allergies)
values(2, 0, false, false, true, 'nothing', 'test, test2, test3, test4', 'test, test2, test3, test4');

CREATE TABLE appointments(
id INTEGER PRIMARY KEY NOT NULL AUTO_INCREMENT,
user_id INTEGER,
doctor_id INTEGER,
date VARCHAR(32),
time VARCHAR(8),
problem VARCHAR(256),
doctor_type VARCHAR(32),
reminder TIMESTAMP
);

CREATE TABLE doctors(
id INTEGER PRIMARY KEY NOT NULL AUTO_INCREMENT,
doctor_type VARCHAR(32),
name VARCHAR(256),
address VARCHAR(128),
city VARCHAR(128),
zip VARCHAR(128),
opening_times VARCHAR(256),
lat double,
lon double
);

DROP TABLE doctors;

INSERT INTO doctors (doctor_type, name, address, opening_times, lat, lon)
VALUES('Allergists', 'Dr. test', 'Teststraße 55, 12345, Teststadt', 'MO - Fr 07:00 - 12:00; Di, Do 13:00 - 18:00', 50.110222748527015, 8.75533483652343);

INSERT INTO doctors (doctor_type, name, address, opening_times, lat, lon)
VALUES('Pediatricians', 'Dr. test', 'Teststraße 55, 12345, Teststadt', 'MO - Fr 07:00 - 12:00; Di, Do 13:00 - 18:00', 50.065151, 8.5296632);

SELECT * FROM doctors;


INSERT INTO user (user_id, password, gender, firstname, lastname, email, birthday, street, zip, city, number, insurance_name, insurance_type, admin, lat, lon)
VALUES('Admin', '123' , 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 'Admin', 1, 0.0, 0.0);

SELECT * FROM user;

