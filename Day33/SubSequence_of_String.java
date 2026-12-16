public class SubSequence_of_String {

    public static void generate(String str,int i,String temp){
        if(i==str.length()){
            System.out.println(temp);
            return;
        }

        generate(str, i+1, temp+str.charAt(i));
        generate(str, i+1, temp);

    }
    public static void main(String[] args) {
        
        generate("ABC", 0, "");
    }
}
