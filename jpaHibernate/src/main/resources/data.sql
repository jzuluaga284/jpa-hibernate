insert into course(id,name, created_date, last_updated, is_deleted) values(10001,'JPA in 50 steps', CURRENT_DATE(), CURRENT_DATE(),false);
insert into course(id,name, created_date, last_updated, is_deleted) values(10002,'Spring in 50 steps', CURRENT_DATE(), CURRENT_DATE(),false);
insert into course(id,name, created_date, last_updated, is_deleted) values(10003,'Spring boot in 100 steps', CURRENT_DATE(), CURRENT_DATE(),false);

insert into passport(id, number) values (40001,'Z123456');
insert into passport(id, number) values (40002,'Z123457');
insert into passport(id, number) values (40003,'Z123890');

insert into student(id, name, passport_id) values (20001,'Tailor',40001);
insert into student(id, name, passport_id) values (20002,'Adam',40002);
insert into student(id, name, passport_id) values (20003,'Jane',40003);

insert into review(id, rating,description,course_id) values (50001,5,'Great Course',10001);
insert into review(id, rating,description,course_id) values (50002,4,'Wonderful Course',10001);
insert into review(id, rating,description,course_id) values (50003,4,'Awesome Course',10003);

insert into student_course(student_id,course_id)values(20001,10001);
insert into student_course(student_id,course_id)values(20002,10001);
insert into student_course(student_id,course_id)values(20003,10001);
insert into student_course(student_id,course_id)values(20001,10003);