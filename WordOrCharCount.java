import java.util.HashMap;
import java.util.Map;

public class WordOrCharCount {

    public static void main(String[] args){

        String str = "helle world I am satyendra chaurasiya and I have total 5 years exp in IT sector with the 3 years exp in java spring boot development";
        String str1 = "satyendrakumarchaurasiya";

        String[] words = str.split(" ");
        Map<String, Integer> wordCount = new HashMap<>();

        for(String s: words){

            wordCount.put(s,wordCount.getOrDefault(s,0)+1);
        }
        System.out.println(wordCount);

        Map<Character, Integer> charCount = new HashMap<>();
        char[] ch = str1.toCharArray();
        for(char c: ch){
            charCount.put(c, charCount.getOrDefault(c,0)+1);
        }

        System.out.println(charCount);

        Integer a = 127;
        Integer b  = 127;

        System.out.println(a==b);
        System.out.println(a.equals(b));


        Integer a1 = 128;
        Integer b1  = 128;

        System.out.println(a1==b1);
        System.out.println(a1.equals(b1));
    }
}
