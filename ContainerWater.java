import java.util.ArrayList;

public class ContainerWater
 {
    public static int containerMostWater(ArrayList<Integer> list)
    {
        //O(n^2)
        int maxwater=0;
        int waterstore=0;
        for(int i=0;i<list.size();i++)
        {
            for(int j=i+1;j<list.size();j++)
            {
                int height=Math.min(list.get(i),list.get(j));
                int width=j-i;
                 waterstore=height*width;
                
            }
            if(maxwater<waterstore)
            {
                maxwater=waterstore;
            }
        }
        return maxwater;
    }

    public static int twoPointer(ArrayList<Integer> list)
    {
        int lp=0;
        int water=0;
        int rp=list.size()-1;
        int maxwater=0;

        while(lp<rp)
        {
            int height=Math.min(list.get(lp), list.get(rp));
            int width=rp-lp;
            water=height*width;
            if( lp<rp)
            {
                lp++;
            }
            else{
                rp--;
            }
            if(maxwater<water)
            {
                maxwater=water;
            }
        }
        return maxwater;
    }

    public static void main(String[] args) 
    {
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(1);
        ans.add(8);
        ans.add(6);
        ans.add(2);
        ans.add(5);
        ans.add(4);
        ans.add(8);
        ans.add(3);
        ans.add(7);

      int res=  containerMostWater(ans);

        System.out.println(res);

        int result=twoPointer(ans);
        System.out.println(result);
    }
}
