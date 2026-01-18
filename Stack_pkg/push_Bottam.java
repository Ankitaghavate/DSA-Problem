package Stack_pkg;

import java.util.*;
public class push_Bottam {
    public static void push_Bottam(Stack<Integer> st,int data)
    {
        if(st.isEmpty())
        {
            st.push(data);
            return;
        }

        int top=st.pop();
        push_Bottam(st, data);
        st.push(top);

    }

    public static void main(String[] args) {
        Stack<Integer> st=new Stack();

        st.push(8);
        st.push(7);
        st.push(3);

        push_Bottam(st,9);

        while (!st.isEmpty()) {
            int top=st.pop(); 
            System.out.println(top);
            
        }
    }
}
