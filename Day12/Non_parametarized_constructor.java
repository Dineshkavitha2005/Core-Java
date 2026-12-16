public class Non_parametarized_constructor {
    public static void main(String[] args) {
        Students s= new Students();
    }
    
}
class Students{
    String name;
    Students() {
        System.out.println("The object was created!");
    }
    
}