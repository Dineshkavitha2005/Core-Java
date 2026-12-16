public class Single_inheritance {
    public static void main(String[] args) {
        car a = new car();
        a.model();
        a.name();
    }
    
}
class city{
    void name(){
        System.out.println("America");
    }
}
class car extends city{
    void model(){
        System.out.println("1995");
    }
}
