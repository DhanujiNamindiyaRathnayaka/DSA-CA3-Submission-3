
public class LinkedListStack {

    // Node class
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    // Constructor
    public LinkedListStack() {
        top = null;
        size = 0;
    }

    // Push - Add element to stack
    public void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;

        size++;

        System.out.println(data + " pushed to stack");
    }

    // Pop - Remove top element
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        int removedData = top.data;

        top = top.next;
        size--;

        return removedData;
    }

    // Peek - View top element
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.data;
    }

    // Check whether stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Get stack size
    public int size() {
        return size;
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;

        System.out.println("Stack elements:");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Main method
    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped: " + stack.pop());

        stack.display();

        System.out.println("Stack size: " + stack.size());

        System.out.println("Is empty: " + stack.isEmpty());
    }
}

