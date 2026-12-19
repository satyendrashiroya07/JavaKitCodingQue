public class ReverseString {

    public static void main(String[] args){

        String str = "satyendra";
        StringBuilder bf = new StringBuilder();

        for(int i = str.length()-1;i>=0;i--){
            bf.append(str.charAt(i));
        }

        System.out.println(bf);
    }
}
