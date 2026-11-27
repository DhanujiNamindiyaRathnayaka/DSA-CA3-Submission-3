
public class CircularDoublyLinkedList {

    // Node class
    private class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = this;
            this.prev = this;
        }
    }

    private Node head;
    private int size;

    // Constructor
    public CircularDoublyLinkedList() {
        head = null;
        size = 0;
    }

    // Add element at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node tail = head.prev;

            newNode.next = head;
            newNode.prev = tail;

            tail.next = newNode;
            head.prev = newNode;

            head = newNode;
        }

        size++;
        System.out.println(data + " added at beginning");
    }

    // Add element at end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node tail = head.prev;

            newNode.next = head;
            newNode.prev = tail;

            tail.next = newNode;
            head.prev = newNode;
        }

        size++;
        System.out.println(data + " added at end");
    }

    // Remove first element
    public int removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        int removedData = head.data;

        if (size == 1) {
            head = null;
        } else {
            Node tail = head.prev;

            head = head.next;
            head.prev = tail;
            tail.next = head;
        }

        size--;
        return removedData;
    }

    // Remove last element
    public int removeLast() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        Node tail = head.prev;
        int removedData = tail.data;

        if (size == 1) {
            head = null;
        } else {
            Node newTail = tail.prev;

            newTail.next = head;
            head.prev = newTail;
        }

        size--;
        return removedData;
    }

    // Search for an element
    public boolean search(int data) {
        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == data) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // Display forward
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        System.out.print("Forward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.next;

        } while (current != head);

        System.out.println("(back to head)");
    }

    // Display backward
    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head.prev;

        System.out.print("Backward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.prev;

        } while (current != head.prev);

        System.out.println("(back to tail)");
    }

    // Check whether list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Get list size
    public int size() {
        return size;
    }

    // Main method
    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.displayForward();
        list.displayBackward();

        list.addFirst(5);
        list.displayForward();

        System.out.println("Removed first: "
                + list.removeFirst());

        System.out.println("Removed last: "
                + list.removeLast());

        list.displayForward();
        list.displayBackward();

        System.out.println("Search 20: " + list.search(20));
        System.out.println("Search 100: " + list.search(100));

        System.out.println("List size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());
    }
}

