/// Exception - throw

public class Balance_Exception {
    public static void main(String[] args) {
        int balance=19000;
        int withdraw=20000;
        try {
            if(withdraw>balance){
                throw new InsufficientBalanceException ("Amount should be less the balance : "+ balance);
            }
            else{
                System.out.println("Amount withdrawn");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    } 
}
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}