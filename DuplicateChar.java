import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateChar {
    public static void main(String[] args){

        String str = "satyendras";

        Set<Character> set = new HashSet<>();
        str.chars().mapToObj(c->(char)c).filter(n->!set.add(n)).forEach(n->System.out.print(n+ " "));
    }
}
