public class GetThreadName {
    public static void main(String[] args) {
        Whatsapp w=new Whatsapp();
        Insta i=new Insta();
        w.start();
        i.start();
        try {
            i.join();
            w.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println("Thank you!"+" by "+Thread.currentThread().getName());
        
    }
}
class Whatsapp extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Update status"+" by "+Thread.currentThread().getName());
        }
    }
}
class Insta extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Update story"+" by "+Thread.currentThread().getName());
        }
    }
}
