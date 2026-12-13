package linkedlist;

public class bsll {
    public static int length(Node head)

    {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;

        }
        return count;

    }

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;

        }
    }
    public static void main(String[] args) {
        Node a = new Node(45);
        Node b = new Node(54);
        Node c = new Node(75);
        Node d = new Node(545);
        Node e = new Node(34);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(length(a));
    }}