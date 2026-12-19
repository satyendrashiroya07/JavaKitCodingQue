class Node4{
    int data;
    Node4 pre;
    Node4 next;

    Node4(int data){
        this.data = data;
        this.pre = null;
        this.next = null;
    }
}

public class DoublyLinkedList {

    private Node4 head;

    public void createDoublyLinkedList(int data){
        Node4 newNode = new Node4(data);
        newNode.next = head;
        if(head!=null){
            head.pre = newNode;
        }
        newNode.pre = null;
        head = newNode;

    }

    // Helper to print forward
    public void printList() {
        Node4 curr = head;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args){

        DoublyLinkedList dl = new DoublyLinkedList();
        dl.createDoublyLinkedList(30);
        dl.createDoublyLinkedList(10);
        dl.createDoublyLinkedList(20);
        dl.createDoublyLinkedList(40);
        dl.printList();

    }
}
