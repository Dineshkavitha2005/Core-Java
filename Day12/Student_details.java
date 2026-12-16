
public class Student_details {
    public static void main(String[] args) {
        Student st1=new Student();
        st1.name="Ravi";
        st1.age=21;
        st1.dept="cse";
        st1.regno=25;
        st1.study();
        st1.exam();
        Student st2 = new Student();
        st2.name="Anu";
        st2.age=23;
        st2.dept="EEE";
        st2.regno=34;
        st2.study();
        st2.exam();
       
    }
}
class Student{
        String name;
        int regno;
        int age;
        String dept;

void study(){
    System.out.println(name+ " is studying.");
}
void exam(){
    System.out.println(name+ " is writing exam.");
}
}
