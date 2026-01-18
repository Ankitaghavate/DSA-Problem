package Stack_pkg;

import java.util.Stack;

public class max_area {
    public static int  Cal_max_area(int[] arr)
    {
        Stack<Integer> s=new Stack<>();
        int[] nextSmall_left=new int[arr.length];
        int[] nextSmall_right=new int[arr.length];

        for(int i=arr.length-1;i>=0;i--)
        {
            while(!s.isEmpty() && arr[s.peek()]>=arr[i])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextSmall_right[i]=arr.length;
            }
            else{
                nextSmall_right[i]=s.peek();
            }
            s.push(i);
        }
       
        s=new Stack<>();
        // nextSmall_left[0]=-1;
        for(int i=1;i<arr.length;i++)
        {
            while (!s.isEmpty() && arr[s.peek()]>=arr[i]) 
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextSmall_left[i]=-1;
            }
            else{
                nextSmall_left[i]=s.peek();
            }
            s.push(i);
        }
 
        int max_area=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            int area=arr[i]*(nextSmall_right[i]-nextSmall_left[i]-1);

            if(max_area<area)
            {
                max_area=area;
            }
        }
        return max_area;
    }

    public static void main(String[] args) {
        int[] height={2,1,5,6,2,3};
        int max_area=Cal_max_area(height);
        System.out.println(max_area);

    }
}
