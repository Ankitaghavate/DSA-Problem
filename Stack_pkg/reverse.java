package Stack_pkg;

import java.util.Stack;

public class reverse {
    public static void reverse_str(Stack<Character> st)
    {
        StringBuilder sb=new StringBuilder("");
        if(st.isEmpty())
        {
            return;
        }

        while (!st.isEmpty()) {
            char top=st.pop();
            sb.append(top);
        }
        System.out.println(sb);
       
    }
    public static void reverse_string(String str)
    {
        int i=0;

        Stack<Character> st=new Stack<>();

        while(i<str.length())
        {
            st.push(str.charAt(i));
            i++;
            // st.pop();
        }

        StringBuilder sb=new StringBuilder("");
        if(st.isEmpty())
        {
            return;
        }

        while(!st.isEmpty())
        {
            char top=st.pop();
            sb.append(top);
        }
        System.out.println(sb);
    }

    public static void main(String[] args) 
    {
        Stack<Character> st=new Stack<>();

        st.push('a');
        st.push('n');
        st.push('k');
        st.push('i');
        st.push('t');
        st.push('a');

        // reverse_str(st);

        reverse_string("Ghavate");

        

    }
}
