
import java.util.LinkedList;
import java.util.Scanner;

public class Count_occoyr_in_list {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the name: ");
        String target=sc.next();
        LinkedList<String> list= new LinkedList<>();
        list.add("Jeeva");
        list.add("Ravi");
        list.add("Mohan");
        list.add("Abi");
        list.add("Abi");
        int count=0;
        for(int i=0;i<list.size();i++){
            if(list.get(i).equals(target)){
                count++;
            }
        }
        System.out.println("Count: "+ count);
sc.close();
    }
    
}
