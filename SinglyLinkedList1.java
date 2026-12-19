class Node2{
    int data;
    Node2 next;

    Node2(int data){
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList1 {
    private Node2 head;

    public void insertBegining(int data){
        Node2 newNode = new Node2(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertEnd(int data){
        Node2 newNode = new Node2(data);
        if(head == null){
            newNode.next = head;
            head = newNode;
        }
        Node2 cur = head;

        while(cur.next != null){
            cur = cur.next;
        }
        cur.next = newNode;
    }

    public void createNodeAtGivenPosition(int data, int n){
        Node2 newNode = new Node2(data);
        Node2 cur = head;
        int i = 1;
        while(i<n){
            cur = cur.next;
            i++;
        }
        Node2 nthPosition = cur.next;
        cur.next = newNode;
        newNode.next = nthPosition;
    }

    public void deleteBeginingNode(){
        head = head.next;
    }

    public void deleteAtEnd(){
        Node2 cur = head;

        while(cur.next.next!=null){
            cur = cur.next;
        }
         cur.next = null;
    }

    public void deleteAtPosition(int n){
        Node2 cur = head;
        int i = 1;

        while(i<n-1 && cur.next!=null){
            cur = cur.next;
            i++;
        }

        if(cur.next!=null){
            cur.next = cur.next.next;
        }
        else{
            System.out.println("Out of Index for " + n+ "th position");
        }

    }

    public void deleteAllValue(int data){

        while(head.data == data){
            head = head.next;
        }

        Node2 cur = head;

        while(cur.next!=null){
            if(cur.next.data == data){
                cur.next = cur.next.next;
            }else{
                cur = cur.next;
            }
        }
    }

    public boolean search(int data){
        Node2 cur = head;
        while(cur!=null){
            if(cur.data == data){
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    public int length(){
        Node2 cur = head;
        int i = 0;
        while(cur!=null){
            cur = cur.next;
            i++;
        }
        return i;
    }

    // 10. Print LinkedList in reverse (without mutating the list) -> O(n) time, O(n) call stack
    public void printReverse() {
        Node2 pre = null;
        Node2 cur = head;
         while(cur !=null){
             Node2 next = cur.next;
             cur.next = pre;
             pre = cur;
             cur = next;
         }
         head = pre;
    }

    public void recuriveReverse(){
        Node2 cur = head;
        printReverseHelper(cur);
        System.out.println();
    }

    private void printReverseHelper(Node2 node) {
        if (node == null) {
            return;
        }
        printReverseHelper(node.next);
        System.out.print(node.data + " ");
    }

    public void findMiddle(){
        Node2 cur = head;
        Node2 slow = head;

        while(cur.next!=null && cur.next.next!=null){
            slow = slow.next;
            cur = cur.next.next;
        }
        System.out.println(slow.data);
    }

    // Helper to print forward
    public void printList() {
        Node2 curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args){
        SinglyLinkedList1 pre = new SinglyLinkedList1();
        pre.insertBegining(20);
        pre.insertBegining(30);
        pre.insertEnd(70);
        pre.createNodeAtGivenPosition(40,2);
        pre.deleteBeginingNode();
        pre.deleteAtEnd();
        pre.insertBegining(30);
        pre.insertBegining(60);
        pre.createNodeAtGivenPosition(50,2);
        pre.deleteAtPosition(3);
        pre.deleteAtPosition(3);
        pre.deleteAtPosition(4);
        pre.insertBegining(30);
        pre.insertBegining(30);
        pre.insertBegining(90);
        pre.insertBegining(30);
        pre.deleteAllValue(30);
        System.out.println(pre.search(40));
        System.out.println(pre.length());
        pre.printReverse();
        pre.recuriveReverse();
        pre.insertBegining(20);
        pre.insertBegining(30);
        pre.insertEnd(70);
        pre.insertEnd(10);
        pre.printList();

        pre.findMiddle();
    }
}
