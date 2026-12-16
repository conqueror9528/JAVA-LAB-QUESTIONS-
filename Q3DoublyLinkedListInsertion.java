import java.util.Scanner;

public class Q3DoublyLinkedListInsertion {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Build the initial doubly linked list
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

        int x = sc.nextInt();
        int p = sc.nextInt();
        sc.close();

        // Traverse to the node at index P
        Node curr = head;
        for (int i = 0; i < p; i++) {
            curr = curr.next;
        }

        // Insert new node with value X after curr
        Node newNode = new Node(x);
        newNode.next = curr.next;
        newNode.prev = curr;

        if (curr.next != null) {
            curr.next.prev = newNode;
        } else {
            // curr was the tail, so newNode becomes the new tail
            tail = newNode;
        }
        curr.next = newNode;

        // Print from head to tail
        StringBuilder forward = new StringBuilder();
        Node temp = head;
        while (temp != null) {
            forward.append(temp.data);
            if (temp.next != null) forward.append(" ");
            temp = temp.next;
        }
        System.out.println(forward);

        // Print from tail to head
        StringBuilder backward = new StringBuilder();
        temp = tail;
        while (temp != null) {
            backward.append(temp.data);
            if (temp.prev != null) backward.append(" ");
            temp = temp.prev;
        }
        System.out.println(backward);
    }
}