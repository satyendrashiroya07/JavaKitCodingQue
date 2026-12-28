import java.util.LinkedList;
import java.util.Stack;

public class StackUsingLinkedList {

    public static void main(String[] args){
        LinkedList<Integer> stak = new LinkedList<>();
        stak.push(32);
        stak.push(43);
        System.out.println(stak);
        stak.pop();
        System.out.println(stak);
    }
}
