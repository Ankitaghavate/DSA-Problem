package Linked_List;

public class mergeLL {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;   
            this.next = null;
        }
    }

    public static Node head;

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = findMid(head);
        Node rightHead = mid.next;
        mid.next = null;

        Node leftSorted = mergeSort(head);
        Node rightSorted = mergeSort(rightHead);

        return merge(leftSorted, rightSorted);
    }

    public static Node merge(Node left, Node right) {
        Node dummy = new Node(-1);
        Node temp = dummy;

        while (left != null && right != null) {
            if (left.data <= right.data) {
                temp.next = left;
                left = left.next;
            } else {
                temp.next = right;
                right = right.next;
            }
            temp = temp.next;
        }

        if (left != null) temp.next = left;
        if (right != null) temp.next = right;

        return dummy.next;
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Creating linked list manually
        head = new Node(10);
        head.next = new Node(7);
        head.next.next = new Node(8);
        head.next.next.next = new Node(9);

        System.out.println("Original Linked List:");
        printList(head);

        head = mergeSort(head);

        System.out.println("Sorted Linked List:");
        printList(head);
    }
}
