// ABSTRACTION
public class Payment_amount {
    public static void main(String[] args) {
        Payment p1=new Creditcard(1000);
        p1.pay();
        Payment p2=new Debitcard(20000);
        p2.pay();
    }
}
abstract class Payment{
    int amount;
    abstract void pay();
Payment(int amount){
    this.amount=amount;
    System.out.println("Payment: "+amount);
}
}
class Creditcard extends Payment{
 Creditcard(int amount) {
        super(amount);
    }
    void pay(){
        System.out.println(amount +" was paid using credit card");
    }
}
class Debitcard extends Payment{
    Debitcard(int amount){
        super(amount);
    }
    void pay(){
        System.out.println(amount+" was paid using debit card");
    }
}