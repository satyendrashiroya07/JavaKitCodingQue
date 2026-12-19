import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
// import static org.junit.Assert.assertEquals;

public class Sringgg3 {

    public static ArrayList<String> changePassword(ArrayList<String> list) {
        String temp = list.get(0);
        list.remove(0);
        list.add(list.size(), temp);
        return list;
    }

    static int firstUniqueCharacter(String str) {
//        if(str.isEmpty()){
//            return -1;
//        }
        Optional<Character> ch = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(n -> n.getValue() == 1)
                .map(Map.Entry::getKey).findFirst();

        return ch.map(str::indexOf).orElse(-1);
    }

    public static void main(String args[]) {
        ArrayList<String> inputList = new ArrayList<String> (Arrays.asList("Dilligrout", "Baubles", "Caput Draconis", "Pig Snout",
                "Wattlebird", "Banana Fritters"));

        ArrayList<String> changedOnce = new ArrayList<String> (Arrays.asList("Baubles",
                "Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters", "Dilligrout"));


        boolean b =  changedOnce.equals(changePassword(inputList));
        System.out.println(b);


        int n = firstUniqueCharacter("");
        System.out.println(n);
    }
}


