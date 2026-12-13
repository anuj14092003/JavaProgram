package linkedlist;

public class implementation {

    public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static class ll{
        node head=null;
        node tail=null;
        int getat(int idx) {
            node temp = head;
            for (int i = 1; i <= idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }
        void insertat(int idx,int val){
            node t = new node(val);
            node temp=head;
            if (idx==size()){
                insertatend(val);
                return;
            } else if (idx==0) {
                insertathead(val);
                return;

            }
            for (int i=1;i<=idx-1;i++){
                temp=temp.next;

            }
            t.next=temp.next;
            temp.next=t;



        }

        void insertathead(int val){
            node temp=new node(val);
            if (head==null){
                head=temp;
                tail=temp;
            }
            else {
                temp.next=head;
                head=temp;
            }
        }
        void insertatend(int val){
            node temp=new node(val);
            if (head==null){
                head=temp;
                tail=temp;

            }
            else {
                tail.next=temp;
                tail=temp;

            }}
            void display(){
                node temp=head;
                while (temp!=null){
                    System.out.print(temp.data+" ");
                    temp=temp.next;

            }
                System.out.println();

        }
        int size(){
            node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        ll l1=new ll();
        l1.insertathead(23);
        l1.display();
        l1.insertatend(4);
        l1.display();
        l1.insertatend(5);
        l1.display();

        l1.insertathead(34);
       l1.display();
        l1.insertathead(45);
        l1.display();
        l1.insertat(2,10);
        l1.display();
        l1.insertat(0,44);
        l1.display();


        System.out.println(l1.head.data);
        System.out.println(l1.getat(3));
    }
}
