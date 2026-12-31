use college;
create table stud(id int, name varchar(25), dept varchar(25), age int, mark int);
insert into stud values(1,"Ram","CSE",19,97),(2,"Raj","IT",20,89),(3,"Raja","ECE",21,93),(4,"Rajan","BME",22,75),(5,"Roja","AIDS",19,99);
create table dept(dept varchar(25), hod varchar(25),block varchar(25));
insert into dept values("CSE","Stark","A"),("IT","Kannan","B"),("ECE","Parker","C"),("BME","Manoj","D"),("AIML","Gowri","E");
select * from stud;
select * from dept;
select s.id,s.name,s.dept,d.hod,d.block from stud s inner join dept d on s.dept=d.dept;
select s.id,s.name,s.dept,d.hod,d.block from stud s left join dept d on s.dept=d.dept;
select s.id,s.name,s.dept,d.hod,d.block from stud s right join dept d on s.dept=d.dept;
select s.id,s.name,s.dept,d.hod,d.block from stud s left join dept d on s.dept=d.dept union select s.id,s.name,s.dept,d.hod,d.block from stud s right join dept d on s.dept=d.dept;
select * from stud where mark=(select max(mark) from stud);
select * from stud where mark>(select avg(mark) from stud);
select * from stud where mark=(select min(mark) from stud where dept='CSE');
select * from stud where mark>(select avg(mark) from stud where dept='CSE');
select * from stud where dept=(select dept from stud where name ='Ram');
select * from stud where mark<(select max(mark) from stud where dept='ECE');
select * from stud where age>(select avg(age) from stud where dept='IT');

select name from stud where mark>(select min(mark) from stud where dept='CSE');


select * from stud where age>(select min(age) from stud where dept='ECE');