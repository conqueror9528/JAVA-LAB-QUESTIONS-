import java.util.Scanner;
public class QUESTION8 {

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

        // Build the doubly linked list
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
        sc.close();

        // Two-pointer palindrome check from both ends
        Node left = head;
        Node right = tail;
        boolean isPalindrome = true;

        while (left != null && right != null && left != right && left.prev != right) {
            if (left.data != right.data) {
                isPalindrome = false;
                break;
            }
            left = left.next;
            right = right.prev;
        }

        System.out.println(isPalindrome ? "Yes" : "No");
    }
}
