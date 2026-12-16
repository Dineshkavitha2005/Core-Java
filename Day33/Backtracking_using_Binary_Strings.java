public class Backtracking_using_Binary_Strings {
    
    public static void generate(int n,String temp){
        if(temp.length()==n){
            System.out.println(temp);
            return;
        }

        generate(n, temp+"0");
        generate(n, temp+"1");

    }
    public static void main(String[] args) {
        int n=3;
        generate(n,"");
    }
}
