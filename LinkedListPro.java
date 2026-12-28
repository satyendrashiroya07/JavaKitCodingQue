import java.util.*;

class ListNode {
    public int val;
    public ListNode1 next;
    public ListNode(int x) {
        val = x;
        next = null;
    }

    @Override
    public String toString() {
        return "ListNode{" +
                "val=" + val +
                ", next=" + next +
                '}';
    }
}

public class LinkedListPro {

    public List<ListNode1> linkedListSplit(ListNode1 head) {
        ListNode1 evenHead = null, evenTail = null;
        ListNode1 oddHead = null, oddTail = null;
        int c = 0;


        while(head!=null){
            c++;
            if(head.val%2==0){
                if(evenHead==null){
                    evenHead = evenTail = head;
                }
                else{
                    evenTail.next = head;
                    evenTail = evenTail.next;
                }

            }
            else{
                if(oddHead==null){
                    oddHead = oddTail = head;
                }
                else{
                    oddTail.next = head;
                    oddTail = oddTail.next;
                }
            }
            head = head.next;
        }

        evenTail.next = null;
        oddTail.next = null;
        List<ListNode1> res = new ArrayList<>();
        res.add(evenHead);
        res.add(oddHead);
        return res;
    }


    public static void main(String[] args){

        // 1. Create the linked list: 1 -> 3 -> 2 -> 4 -> 5
        ListNode1 head = new ListNode1(1);
        head.next = new ListNode1(2);
        head.next.next = new ListNode1(3);
        head.next.next.next = new ListNode1(4);
        head.next.next.next.next = new ListNode1(5);
        head.next.next.next.next.next = new ListNode1(6);

        // 2. Create the object and pass head to the method
        LinkedListPro pro = new LinkedListPro();
        List<ListNode1> result = pro.linkedListSplit(head);
        System.out.println(result);
    }
}