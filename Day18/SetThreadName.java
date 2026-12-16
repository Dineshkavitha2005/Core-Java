public class SetThreadName {
    public static void main(String[] args) {
        Whatsapp w=new Whatsapp();
        Insta i=new Insta();
        w.setName("Whatsapp Thread");
        i.setName("Insta Thread");
        w.start();
        i.start();
        System.out.println("Thank you!");
        
    }
}
class Whatsapp extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Update status"+" by "+ Thread.currentThread().getName());
        }
    }
}
class Insta extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Update story");
        }
    }
}
