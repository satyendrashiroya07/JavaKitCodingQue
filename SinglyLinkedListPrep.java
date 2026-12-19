class Node1{
    int data;
    Node1 next;

    Node1(int data){
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedListPrep {

    private Node1 head;

    public void insert(int n){
        Node1 nextNode = new Node1(n);
        nextNode.next = head;
        head = nextNode;
    }

    public void insertEnd(int n){
        Node1 nextNode = new Node1(n);
        if(head == null){
            head = nextNode;
        }
        Node1 cur = head;

        while(cur.next!=null){
            cur = cur.next;
        }
        cur.next = nextNode;

    }

    // Helper to print forward
    public void printList() {
        Node1 curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args){

        SinglyLinkedListPrep prep = new SinglyLinkedListPrep();
        prep.insert(20);
        prep.insert(30);
        prep.insertEnd(50);
        prep.printList();
    }
}
