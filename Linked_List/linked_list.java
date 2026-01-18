package Linked_List;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Node;

public class linked_list {
    public static class  Node {
    
        int data;
        Node next;

        Node(int val)
        {
            this.data=val;
            this.next=null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;


    public  void addele(int data)
    {
        //step 1 create node
        Node newnode=new Node(data);
        if(head==null)
        {
            head=tail=newnode;
        }
        //step2 newnode-next=head
        newnode.next=head;

        //step3 newnode =head
        head=newnode;
        size++;

    }
    public void addlast(int val)
    {
        //1
        Node newnode=new Node(val);

        if(head==null)
        {
            head=tail=newnode;
        }
        //2
        tail.next=newnode;

        //3
        tail=newnode;
        size++;
    }
    public void addmid(int data,int idx)
    {
        Node newnode=new Node(data);

        if(head==null)
        {
            head=tail=newnode;
        }
        int i=0;
        Node temp=head;

        while(i<idx-1)
        {
            temp=temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
        size++;
    }


    public void printll()
    {
        if(head==null)
        {
            System.out.println("LL is empty");
            return;
        }
        Node temp=head;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println("size "+size);
    }

    public int removeFirst()
    {

        if(head==null)
        {
            return 0;
        }
        else if(size==1)
        {
            int val=head.data;
            head=tail=null;
             size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }
    public int removeLast()
    {
        if(head==null)
        {
            System.out.println("LL is empty");
        }
        else if(size==1)
        {
            int val=head.data;
            head=tail=null;
            size--;
            return val;
        }
        Node prev=head;
        for(int i=0;i<size-2;i++)
        {
            prev=prev.next;
        }
        int val=prev.next.data; //tail data
        prev.next=null;
        tail=prev;
        size--;
        return val;

    }

   
    public int searchKey(int key)
    {
        int i=0;
        Node temp=head;

        while(temp!=null)
        {
            if(temp.data==key)
            {
                return i;
            }
            i++;
            temp=temp.next;
        }
        return -1;
    }
    public int helper(Node head,int key)//O(n)tc/sc
    {
        if(head==null)
        {
            return -1;
        }
        if(head.data==key)
        {
            return 0;
        }
        int idx=helper(head.next, key);
        if(idx==-1)
        {
            return -1;
        }
        return idx+1;
    }

    
    public void reverse()
    {
        Node prev=null;
        Node curr=tail=head;
        Node next;

        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public int searchKeyrec(int key)
    {
        return helper(head,key);
    }

    public void removelast(int nth)
    {
        Node temp=head;

        int sz=0;
        while (temp!=null) {
            temp=temp.next;
            sz++;
        }
        if(sz==nth)
        {
            head=head.next; //remove first
            return;
        }
        int i=0;
       int iTofind=sz-nth;
        Node prev=head;

        while(i<iTofind)
        {
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
        return;
    }
    public Node findMid(Node head)
    {
        Node slow=head;
        Node fast=head;

        while(fast.next!=null && fast!=null)
        {
            slow=slow.next;
            fast=fast.next.next;

        }
        return slow;
    }
    public  boolean checkPalindrome(ArrayList<Integer> list)
    {
        if(head==null && head.next==null)
        {
            return true;
        }
        // find mid
        Node mid=findMid(head);

        //reverse 2nd half
        Node prev=null;
        Node curr=mid;
        Node next;

        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        //check left and right half
        Node left=head;
        Node right=prev;

        while (right!=null) {
            if(left.data!=right.data)
            {
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;
    }
    public static boolean Loop_Detectfun()
    {
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast)
            {
                return true;
            }
        }
        return false;
    }

    public static void removeCycle()
    {
        Node slow=head;
        Node fast=head;
        Node prev=null;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast)
            {
                slow=head;
                prev=fast;
                fast=fast.next;
                slow=slow.next;
                // prev=prev.next;
            
                if(slow==fast)
                {
                    prev.next=null;
                }
            }
        }
    }

    public static void zigZagll()
    {
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;
       
        //reverse LL
        Node curr=mid.next;
         mid.next=null;
        Node prev=null;
        Node next;

        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        
        Node LH=head;
        Node RH=prev;
        Node nextL;
        Node nextR;

        while(LH!=null && RH!=null)
        {
             nextL=LH.next;
            LH.next=RH;
             nextR=RH.next;
            RH.next=nextL;

            LH=nextL;
            RH=nextR;
        }
        
    }
    public static void main(String[] args) {
        linked_list l1=new linked_list();
        l1.addele(1);
        l1.addele(2);

        l1.addlast(7);
        l1.addlast(8);
        // l1.add(null);
        //  l1.addlast(null);

        
        l1.addmid(92, 2);

          l1.printll();
        l1.removeFirst();
        l1.printll();
        System.out.println("LL Size "+l1.size);

        System.out.println("REmove last");
        // l1.removeLast();
        l1.printll();

        System.out.println("Search key");
        int res=l1.searchKey(7);
        System.out.println(res);

        System.out.println("Search key using recursion");
        int result=l1.searchKeyrec(7);
        System.out.println(result);

        System.out.println("Reverse");
        l1.reverse();
        l1.printll();

        // l1.removelast(2);
        l1.printll();

        System.out.println("Zig zag LL ");
        zigZagll();
        l1.printll();



        ArrayList<Integer> l2=new ArrayList<>();

        l2.add(10);
        l2.add(20);

        l2.add(30);
        l2.add(40);
        l2.add(null);


        // boolean res1=l1.checkPalindrome(l2);
        // System.out.println(res1);

        head=new Node(1);
        Node temp=new Node(5);
        head.next=temp;
        head.next.next=new Node(5);
        head.next.next.next=temp;

        
        System.out.println("Loop detect");
      boolean res3=  Loop_Detectfun();
      System.out.println(res3);

       removeCycle();
      System.out.println("Loop detect and remove");
      boolean res4=  Loop_Detectfun();
      System.out.println(res4);

    }
}
