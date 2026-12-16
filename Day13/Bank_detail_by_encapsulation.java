public class Bank_detail_by_encapsulation {
    public static void main(String[] args) {
        Account acc=new Account("Rajan",8763291638275L, 23000.00);
        double amount =25000.00;
        acc.Setb(amount);
        System.out.println(acc.Getb());
    }
}
class Account{
    private String username;
    private long accno;
    private double balance;
Account(String username , long accno , double balance) {
    this.accno=accno;
    this.balance=balance;
    this.username=username;
    }

    public void Setb(double b){
    if(b<0){
        System.out.println("Balance is invalid!");
        return;
    }
    else{
        this.balance=b;
    }
}
public double Getb(){
    return balance;
}

} 

