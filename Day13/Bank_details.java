public class Bank_details {
    public static void main(String[] args) {
        Account acc=new Account("Rajan",8763291638275L, 23000.00);
        System.out.println("Username :" +acc.username);
        System.out.println("Account Number: "+ acc.accno);
        System.out.println("Balance: "+ acc.balance);

    }
}
class Account{
    String username;
    long accno;
    double balance;
Account(String username , long accno , double balance) {
    this.accno=accno;
    this.balance=balance;
    this.username=username;
    }
}

