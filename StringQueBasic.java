import java.util.*;
import java.util.stream.Collectors;

public class StringQueBasic {
    public static void main(String[] args){

        String str = "Hello I am satyendra chaurasiya";
        StringBuilder bf = new StringBuilder();

        String[] strArray = str.split(" ");

        for(String s:strArray){
            bf.append(s);
        }

        System.out.println(bf);

        String str1 = "sattu,uttam,satyendra,vipul,sakshi,neha,sneha,rishika,sayali,prakhar";
        String ll = Arrays.stream(str1.split(",")).sorted(CharSequence::compare).collect(Collectors.joining(" "));

        System.out.println(ll);

        String str3 = "aabbcc";
        Map<Character,Long> map = str3.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
        Set<Long> set = new HashSet<>();

        for(Map.Entry<Character,Long> m : map.entrySet()){
            set.add(m.getValue());
        }

        if(set.size()==1){
            System.out.println("Good");
        }
        else{
            System.out.println("Not Good");
        }
    }
}
