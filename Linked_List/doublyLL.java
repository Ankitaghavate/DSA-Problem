package Linked_List;

import java.util.List;

public class doublyLL {
    public static class ListNode
    {
        int val;
        ListNode prev;
        ListNode next;

        ListNode(int val)
        {
            this.val=val;
            this.next=null;
            this.next=null;
        }
    }
    public static ListNode head;
    public static ListNode tail;
    public static int size;

    public void addFirst(int data)
    {
        size++;
        ListNode newnode=new ListNode(data);
        if(head==null )
        {
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }
    public void printll()
    {
        ListNode temp=head;

        while(temp!=null)
        {
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public  void removeFirst()
    {
        if(head==null)
        {
            System.out.println("LL is Empty");
        }
        head=head.next;
        head.prev=null;
    }
    public ListNode removeLast()
    {
        ListNode val=tail;
        if(head==null)
        {
            System.out.println("LL is empty");
        }

        if(head==tail)
        {
            head=null;
            tail=null;
            return val;
        }
       
        tail=tail.prev;
        tail.next=null;
        return val;
    }
    public void reverseDLL()
    {
        ListNode curr=head;
        ListNode prev=null;
        ListNode next;

        // if(head==null)
        // {
        //     System.out.println("LL is empty");
        // }

        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            curr.prev=next;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public static void addFirstele(int data){

          ListNode newNode=new ListNode(data);

        if(head==null)
        {
            head=tail=newNode;
            return;
        }

        newNode.next=head;
        head.prev=newNode;
        head=newNode;   
    }

    public static void main(String[] args) {
        doublyLL l1=new doublyLL();

        l1.addFirst(2);
        l1.addFirst(3);
        l1.addFirst(9);
        l1.addFirst(6);
        l1.addFirst(60);
        l1.addFirst(65);
        l1.addFirst(68);
        l1.addFirst(4);

        addFirstele(89);

        l1.printll();

        System.out.println("After Remove");
        l1.removeFirst();
        l1.printll();

        System.out.println("After Remove last");
        l1.removeLast();
        l1.printll();

         System.out.println("reverse LL");
        l1.reverseDLL();
        l1.printll();
       
    }
}
