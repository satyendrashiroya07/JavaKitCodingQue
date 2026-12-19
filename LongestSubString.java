import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LongestSubString {
    public static void main(String[] args){

        String str = "pkwwkew";
        Set<Character> set = new LinkedHashSet<>();
        int j = 0;

        for(int i = 0; i<str.length();i++){

            char ch = str.charAt(i);
            while(set.contains(ch)){
                set.remove(str.charAt(j++));
            }
            set.add(ch);
        }
        System.out.println(set);
    }
}
