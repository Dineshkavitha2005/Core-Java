import java.util.*;

public class Anagram2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a=sc.next().toLowerCase();
        String b=sc.next().toLowerCase();
        
            char[] cha=a.toCharArray();
            char[] chb=b.toCharArray();
            Arrays.sort(cha);
            Arrays.sort(chb);
            if(Arrays.equals(cha, chb)){
                System.out.println("Anagrams");
            }       
            else{
                System.out.println("Not Anagrams");
            } 
            sc.close();
       } 
       
    }
   
