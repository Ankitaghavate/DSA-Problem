package Linked_List;

public class reverse_LL {

    static class Node 
    {
        int data;
        // Node left;
        Node next;

        Node(int data)
        {
            this.data=data;
            this.next=null;
            // this.right=null;
        }

        public static Node head;

    }

    public static Node reverseLL(Node head)
    {
        Node prev=null;
        Node curr=head;
        Node next;

        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        head=prev;
        return head;
    }

    public static void printLL(Node head)
    {
        if(head==null)
        {
            System.out.println("LL is Empty");
        }
         Node temp=head;
            while(temp!=null)
            {
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
    }

    public static void main(String arg[])
    {
        Node head=new Node(9);

        reverseLL(head);

        printLL(head);
    }
}
