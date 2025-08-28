/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package balwit;

public class Balwit {
    private static class Node {
        int value;
        int next; // index of the next node

        Node(int value) {
            this.value = value;
            this.next = -1;
        }
    }

    private Node[] nodes;
    private int head;
    private int tail;
    private int freeIndex;

    public Balwit(int capacity) {
        nodes = new Node[capacity];
        head = -1;
        tail = -1;
        freeIndex = 0;
    }

    // Adds to the end
    public void add(int value) {
        if (freeIndex >= nodes.length) {
            System.out.println("List is full!");
            return;
        }

        Node newNode = new Node(value);
        nodes[freeIndex] = newNode;

        if (head == -1) {
            head = freeIndex;
            tail = freeIndex;
        } else {
            nodes[tail].next = freeIndex;
            tail = freeIndex;
        }

        freeIndex++;
    }

    // Returns value at head without removing
    public Integer peek() {
        if (head == -1) {
            return null;
        }
        return nodes[head].value;
    }

    // Removes and returns head value (like a queue)
    public Integer poll() {
        if (head == -1) {
            return null;
        }
        int value = nodes[head].value;
        head = nodes[head].next;
        if (head == -1) {
            tail = -1; // list is now empty
        }
        return value;
    }

    // Removes and returns tail value (like a stack pop)
    public Integer pop() {
        if (head == -1) {
            return null;
        }

        if (head == tail) {
            int value = nodes[tail].value;
            head = -1;
            tail = -1;
            return value;
        }

        // Find node before tail
        int current = head;
        while (nodes[current].next != tail) {
            current = nodes[current].next;
        }

        int value = nodes[tail].value;
        nodes[current].next = -1;
        tail = current;
        return value;
    }

    // Utility to print list (for debug)
    public void printList() {
        int current = head;
        while (current != -1) {
            System.out.print(nodes[current].value + " ");
            current = nodes[current].next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Balwit list = new Balwit(10);

        list.add(10);
        list.add(20);
        list.add(30);
        list.printList(); // 10 20 30

        System.out.println("Peek: " + list.peek()); // 10
        System.out.println("Poll: " + list.poll()); // 10
        list.printList(); // 20 30

        System.out.println("Pop: " + list.pop());   // 30
        list.printList(); // 20
    }
}
