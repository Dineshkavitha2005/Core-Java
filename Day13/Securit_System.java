public class Securit_System {
    public static void main(String[] args) {
        UserAccount value=new UserAccount("Karthick", "karthi123", "karthick@gmail.com", 0);
        System.out.println(value.getusername());
        System.out.println(value.getemail());
        value.login("kerthi1234");
        value.login("kerthi1234");
        value.login("kerthi1234");
        value.resetpassword("karthi123", "karthick123");
        value.login("karthick123");
        value.login("kerthi123");
        value.login("karthick123");
    }
}
class UserAccount{
    private String username;
    private String password;
    private String email;
    private int loginattempts;
UserAccount(String username, String password, String email, int loginattempts) {
    this.email=email;
    this.username=username;
    this.password=password;
    this.loginattempts=0;
    }
    public String getusername(){
        return username;
    }
    public String getemail(){
        return email; 
    }
    public void login(String password){
        if(loginattempts>=3){
            System.out.println("Login Attempt Failed!");
            return;
        }
        else{
            if(this.password .equals(password)){
                System.out.println("Login Successful.");
                return;
            }
        else{
            loginattempts++;
            System.out.println("Invalid password!!!");
            if(loginattempts==3){
                System.out.println("Account Locked.");
                return;
            }
        }
    }
    }
    public void resetpassword(String oldpass, String newpass){
        if(this.password.equals(oldpass)){
            this.password=newpass;
            loginattempts=0;
            System.out.println("Password reset successfully.");
            return;
        }
        else{
            System.out.println("Invalid password!");
        }
    }
}