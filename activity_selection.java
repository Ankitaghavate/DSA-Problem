import java.util.*;

public class activity_selection 
{
    public static int activity_selection_fun(int[] start,int[] end)
    {
        //O(n)
       ArrayList<Integer> ans=new ArrayList<>();
       int maxact=0;

       //1st activity initialize
       maxact=1;
       ans.add(1);
       int lastend=end[0];

       for(int i=1;i<start.length;i++)
       {
            if(start[i]>=lastend)
            {
                maxact++;
                ans.add(i);
                lastend=end[i];
            }
       }
       return maxact;

    }

    public static void main(String[] args) {
        int[] start={1,3,0,5,8,5};
        int[] end={2,4,6,7,9,9};

        // int max=activity_selection_fun(start,end);
        // System.out.println(max);

        int maxact1=0;
        ArrayList<Integer> ans1=new ArrayList<>();

        //1st activity
        maxact1=1;
        ans1.add(0);
        int lastend1=end[0];
        for(int i=1;i<end.length;i++)
        {
            if(start[i]>=lastend1)
            {
                maxact1++;
                ans1.add(i);
                lastend1=end[i];
            }
        }
        System.out.println(maxact1);
        for(int i=0;i<ans1.size();i++)
        {
            System.out.print(ans1.get(i));
        }
        System.out.println();
        int[][] activities=new int[start.length][3];

        for(int i=0;i<activities.length;i++)
        {
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];
        }

        ArrayList<Integer> ans=new ArrayList<>();

        Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));

        int maxact=0;
        maxact=activities[0][0];
       int  lastend=activities[0][2];

       for(int i=0;i<start.length;i++)
       {
        if(activities[i][1]>=end[0])
        {
             maxact++;
            ans.add(activities[i][0]);
            ans.add(activities[i][2]);
        }
       }
        System.out.println(maxact);

    }

}
