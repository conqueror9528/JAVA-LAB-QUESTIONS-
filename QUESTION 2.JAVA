import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class Main {

    // Create the initial doubly linked list
    static Node createList(Scanner sc, int n) {
        Node head = null, tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        return head;
    }

    // Insert a new node at the beginning
    static Node insertAtBeginning(Node head, int x) {
        Node newNode = new Node(x);

        if (head != null) {
            newNode.next = head;
            head.prev = newNode;
        }
        return newNode; // newNode becomes the new head
    }

    // Insert a new node at the end
    static Node insertAtEnd(Node head, int y) {
        Node newNode = new Node(y);

        if (head == null) {
            return newNode;
        }

        // Find the current tail
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        tail.next = newNode;
        newNode.prev = tail;
        return head;
    }

    // Print the list forward and backward
    static void printList(Node head) {
        if (head == null) return;

        Node tail = head;

        // Print head to tail
        for (Node curr = head; curr != null; curr = curr.next) {
            System.out.print(curr.data + " ");
            tail = curr;
        }
        System.out.println();

        // Print tail to head
        for (Node curr = tail; curr != null; curr = curr.prev) {
            System.out.print(curr.data + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = createList(sc, n);

        int x = sc.nextInt();
        int y = sc.nextInt();

        head = insertAtBeginning(head, x);
        head = insertAtEnd(head, y);

        printList(head);
    }
}