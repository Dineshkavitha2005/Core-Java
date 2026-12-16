public class Sleep_function {
    public static void main(String[] args) {
        Whatsapp w=new Whatsapp();
        Insta i=new Insta();
        w.start();
        i.start();
        System.out.println("Thank you...");
    }
}
class Whatsapp extends Thread{
    public void run(){
        for(int i=0;i<=10;i++){
            System.out.println("Hello");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
}
class Insta extends Thread{
    public void run(){
        for(int i=0;i<=10;i++){
            System.out.println("Hai");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
}