package linkedlist;

public class main {
    public static void displayr(Node head){
        if (head==null) return;


        displayr(head.next);
        System.out.print(head.data+" ");
    }

    public static void displar(Node head){
        if (head==null) return;

            System.out.print(head.data+" ");
            displar(head.next);

    }

    public static void display(Node head){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static  class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;

        }
    }
    public static void main(String[] args) {
        Node a=new Node(45);
        Node b=new Node(54);
        Node c=new Node(75);
        Node d=new Node(545);
        Node e=new Node(34);
a.next=b;
b.next=c;
c.next=d;
d.next=e;
 display(a);
        System.out.println();
 displar(a);

        System.out.println();
        displayr(a);



//        System.out.println(b.next);
//        System.out.println(b);
//        System.out.println(d.next);
//        System.out.println(b.data);
//        System.out.println(a.next);
//        Node x= new Node();
//        System.out.println(x.next);
//        Node temp=a;
//        for(int i=1;i<=5;i++){
//            System.out.print(temp.data+" ");
//            temp=temp.next;


        }

    }






