package Stack_pkg;
import java.util.Stack;

public class Node_Stack {
    public static class Node {
        int data;
        Node next;

        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
        
    }
    public static class  Stack_class {
        public static Node head=null;

        public  boolean isEmpty()
        {
            return head==null;
        }

        public void pushData(int data)
        {
             Node newNode=new Node(data);
            if(head==null)
            {
                head=newNode;
                return;
            }
           
            newNode.next=head;
            head=newNode;
        }
        
        public int pop()
        {
            if(isEmpty())
            {
                return -1;
            }
            int top=head.data;
            head=head.next;
            return top;

        }
        public int peek()
        {
            if(isEmpty())
            {
                return -1;
            }
            int top=head.data;
            return top;
        }
    }
    public static void main(String[] args) {
            Stack_class s=new Stack_class();
            s.pushData(9);
            s.pushData(7);
            s.pushData(4);

            Stack<Integer> st=new Stack();
            st.push(9);
            st.push(7);
            st.push(4);


             while (!st.isEmpty()) {
                System.out.println("Build in Method");
                System.out.println(st.peek());
                st.pop();
             }


            while (!s.isEmpty()) {
                System.out.println(s.peek());
                s.pop();

                // System.out.println(s.peek());
                // s.pop();
             }

    }
}
