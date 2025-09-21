
create table person
(
    id integer not null,
    name varchar(255) not null,
    location varchar(255),
    brith_date timestamp,
    primary key(id)
);


INSERT INTO PERSON(ID,NAME,LOCATION,BRITH_DATE)
VALUES(10001,'Pipo','Bogota',CURRENT_TIMESTAMP());
INSERT INTO PERSON(ID,NAME,LOCATION,BRITH_DATE)
VALUES(10002,'Pipa','New York',CURRENT_TIMESTAMP());
INSERT INTO PERSON(ID,NAME,LOCATION,BRITH_DATE)
VALUES(10003,'Lulo','MIlan',CURRENT_TIMESTAMP());