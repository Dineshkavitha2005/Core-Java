public class Palindrome_count {
    public static void pali(int num){
        int count=0;
        while(num!=0){
            int temp=num;
            int rev=0;
            while(temp!=0){
                int rem=temp%10;
                rev=rev*10+rem;
                temp=temp/10;
            }
            if(rev==num){
                System.out.println(num);
                System.out.println(count);
                break;
            }
            num=num+rev;
            count++;
        }
    }
    public static void main(String[] args) {
        int num=157;
        System.out.println(num);
        pali(num);
    }
}

