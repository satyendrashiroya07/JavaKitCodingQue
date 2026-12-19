// 1. Create a Singly LinkedList (Node structure + head reference)
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class SinglyLinkedList {

    private Node head;

    // 2. Insert node at beginning -> O(1)
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // 3. Insert node at end -> O(n)
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    // 4. Insert node at a given 0-based position -> O(n)
    public void insertAtPosition(int data, int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Position cannot be negative: " + pos);
        }
        if (pos == 0) {
            insertAtBeginning(data);
            return;
        }
        Node curr = head;
        for (int i = 0; i < pos - 1 && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null) {
            throw new IndexOutOfBoundsException("Position out of bounds: " + pos);
        }
        Node newNode = new Node(data);
        newNode.next = curr.next;
        curr.next = newNode;
    }

    // 5. Delete first node -> O(1)
    public void deleteFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
    }

    // 6. Delete last node -> O(n)
    public void deleteLast() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }
        curr.next = null;
    }

    // 7. Delete first node matching value -> O(n)
    public boolean deleteByValue(int target) {
        if (head == null) {
            return false;
        }
        if (head.data == target) {
            head = head.next;
            return true;
        }
        Node curr = head;
        while (curr.next != null && curr.next.data != target) {
            curr = curr.next;
        }
        if (curr.next == null) {
            return false;
        }
        curr.next = curr.next.next;
        return true;
    }

    // 8. Search an element (returns index if found, -1 otherwise) -> O(n)
    public int search(int target) {
        Node curr = head;
        int index = 0;
        while (curr != null) {
            if (curr.data == target) {
                return index;
            }
            curr = curr.next;
            index++;
        }
        return -1;
    }

    // 9. Find length of LinkedList -> O(n)
    public int length() {
        int count = 0;
        Node curr = head;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }

    // 10. Print LinkedList in reverse (without mutating the list) -> O(n) time, O(n) call stack
    public void printReverse() {
        printReverseHelper(head);
        System.out.println();
    }

    private void printReverseHelper(Node node) {
        if (node == null) {
            return;
        }
        printReverseHelper(node.next);
        System.out.print(node.data + " ");
    }

    // Helper to print forward
    public void printList() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtBeginning(20);
        list.insertAtBeginning(10);
        list.insertAtEnd(40);
        list.insertAtPosition(30, 2);
        list.printList(); // 10 -> 20 -> 30 -> 40 -> null

        System.out.println("Length: " + list.length()); // 4
        System.out.println("Index of 30: " + list.search(30)); // 2

        System.out.print("Reverse: ");
        list.printReverse(); // 40 30 20 10

        list.deleteFirst();
        list.deleteLast();
        list.deleteByValue(30);
        list.printList(); // 20 -> null
    }
}