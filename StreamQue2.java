import java.util.List;

public class StreamQue2 {
    public static void main(String[] args){

        List<Integer> ll = List.of(23,12,13,14,15,16,67,78,89);

        List<String> str = ll.stream().map(n->n+"").filter(c->c.startsWith("1")).toList();
        System.out.println(str);
    }
}
