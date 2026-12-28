class ListNode1 {
    public int val;
    public ListNode1 next;
    public ListNode1(int x) {
        val = x;
        next = null;
    }
}

class LinkedListInsertion {

    ListNode1 head;
    ListNode1 tail;

    LinkedListInsertion() {
        this.head = this.tail = null;
    }

    public void insertAtBeginning(int data) {
        ListNode1 cur = head;
        ListNode1 taill = tail;

        cur.val = data;
        cur.next = tail;

    }

    public void insertAtEnd(int data) {
        ListNode1 cur = head;
        ListNode1 taill = tail;
        if(head == null){
            cur.val = data;
            cur.next = tail;
            return;
        }
        cur.val = data;
        cur.next = null;
        tail.next = cur;

    }
}