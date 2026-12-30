create database school;
use school;
create table stud(name varchar(50),mob_no int,age int);
insert into stud values("Harish",99,21),("Suresh",84,22);
alter table stud modify name varchar(100);
alter table stud add mark int;
rename table stud to student;
truncate table student;
drop table student;
