package Greedy;
import java.util.*;

public class activity_selection 
{
    public static void activity_selection_check(int[] start,int end[])
    {
        ArrayList<Integer> ans=new ArrayList<>();

        ans.add(0);
        int max=1;
        int lastend=end[0];

        for(int i=1;i<start.length;i++)
        {
            if(start[i]>=lastend)
            {
                max++;
                ans.add(i);
                lastend=end[i];
            }
        }
        System.out.println(max);
    }


    public static void main(String[] args) 
    {
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};

        activity_selection_check(start, end);
    }
}
