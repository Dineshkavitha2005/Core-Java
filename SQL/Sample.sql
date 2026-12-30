create database college;
show databases;
use college;
create table student(roll_no int, name varchar(25), age int, mark int);
insert into student values(19,"Raja",21,98);
insert into student values(20,"Roja",20,95);
select * from student;
show tables;
desc student;
select name,age from student;
insert into student values(21,"Raj",20,65),(22,"Rajan",22,78);

