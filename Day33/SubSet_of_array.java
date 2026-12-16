
import java.util.ArrayList;

public class SubSet_of_array {

    public static void generate(int[]arr,int i,ArrayList<Integer> list){
        if(i==arr.length){
            System.out.println(list);
            return;
        }

        list.add(arr[i]);
        generate(arr, i+1, list);

        list.remove(list.size()-1);
        generate(arr, i+1, list);

    }
    public static void main(String[] args) {

       int[]arr={1,2,3};
       generate(arr, 0, new ArrayList<>());

    }
    
}
