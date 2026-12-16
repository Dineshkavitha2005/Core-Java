public class Constructor_overloading {
      public static void main(String[] args) {
        Student s1= new Student("Ravi");
        Student s2= new Student("Sam",22);
        System.out.println(s1.name);
        System.out.println(s2.name);
        System.out.println(s2.age);
    }
}
class Student{
    String name;
    int age;
    Student(String name) {
        System.out.println("The object was created!");
        this.name=name;
    }
    Student(String name, int age) {
        this.name =name;
        this.age = age;
    }
}
    
