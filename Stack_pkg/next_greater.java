package Stack_pkg;

import java.util.Stack;

public class next_greater {
    public static void next_greater_fun(int[] arr)
    {
        //O(n)
        
        Stack<Integer> s=new Stack<>();
        int nextGre[]=new int[arr.length];

        for(int i=arr.length-1;i>=0;i--)
        {
            while(!s.isEmpty() && arr[s.peek()]<arr[i])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextGre[i]=-1;
            }
            else
            {
                nextGre[i]=arr[s.peek()];
            }
            s.push(i);
        }
        for(int i=0;i<nextGre.length;i++)
        {
             System.out.print(nextGre[i]+" ");
        }
       
    }
    public static void main(String[] args) {
        int arr[]={9,8,2,1,5};

        next_greater_fun(arr);
    }
}
