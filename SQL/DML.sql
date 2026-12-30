create database clg;
use clg;
create table stud(id int,name varchar(50),reg_no int,age int);
insert into stud values(1,"Harish",99,21),(2,"Suresh",84,22);
select * from stud;
update stud set age=20 where id=2;
select * from stud;
delete from stud where id=2;
select * from stud;

