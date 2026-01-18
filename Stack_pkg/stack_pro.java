package Stack_pkg;
import java.util.*;

public class stack_pro 
{   static class Stack
    {

        static ArrayList<Integer> ans1=new ArrayList<>();
        
        public  boolean isEmpty()
        {
            return ans1.size()==0;
        }
        
         public  void push(int data)
        {
            ans1.add(data);
        }

        public  int pop()
        {
            if(isEmpty())
            {
                return -1;
            }
            int top=ans1.get(ans1.size()-1);
            ans1.remove(top);
            return top;
        }

        public  int peek()
        {
            if(isEmpty())
            {
                return -1;
            }
            int top=ans1.get(ans1.size()-1);
            return top;
        }

    }
   

    public static void main(String[] args) {
       Stack ans=new Stack();
        ans.push(6);
        ans.push(3);
        ans.push(5);

        while(!ans.isEmpty())
        {
            System.out.println(ans.peek());
            ans.pop();

        }
        // Stack.pop();
        // ans.isEmpty();
        // ans.peek();

    }

}
