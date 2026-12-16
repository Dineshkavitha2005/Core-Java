public class Copy_constructor {
      public static void main(String[] args) {
        Student s1= new Student("Ravi");
        Student s2= new Student(s1);
        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}
class Student{
    String name;
    Student(String name) {
        System.out.println("The object was created!");
        this.name=name;
    }
    Student(Student obj) {
        this.name = obj.name;
    }
}