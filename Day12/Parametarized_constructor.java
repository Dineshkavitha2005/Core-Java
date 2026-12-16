public class Parametarized_constructor {
     public static void main(String[] args) {
        Student s= new Student("Null");
        Student s1= new Student("Ragul");
        System.out.println(s.name);
        System.out.println(s1.name);
    }
}
class Student{
    String name;
    Student(String name) {
        System.out.println("The object was created!");
        this.name=name;
    }
}
