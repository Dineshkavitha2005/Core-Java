public class Overloading {
    public static void main(String[] args) {
        Addition ad=new Addition();
        ad.add(2, 4, 5);
        ad.add(4, 6);
        Strings str = new Strings();
        str.add("hai", "hello");
        str.add(2, 7, 9);

    }
    
}
class Addition{
    void  add(int a, int b){
        System.out.println(a+b);
    }
    void add(int a,int b, int c){
        System.out.println(a+b+c);
    }
}
class Strings{
    void add(String a, String b){
        System.out.println(a+b);
    }
    void add(int a, int b, int c){
        System.out.println(a+b+c);
    }
}
