import java.util.*;

public class ArrayListdemo {
   public static void swap(ArrayList<Integer> ans,int idx1,int idx2)
   {

        int temp=ans.get(idx1);
        ans.set(idx1,ans.get(idx2));
        ans.set(idx2,temp);

           for(int i=0;i<ans.size();i++)
        {
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();

   }
    public static void main(String[] args) {
        // int arr={1,5,4,3,29,1}

       ArrayList<Integer> ans=new ArrayList<>();
       ans.add(10);
       ans.add(90);
       ans.add(50);
       ans.add(6);

        System.out.println(ans);
        
        ans.remove(2);
        System.out.println(ans);
        // ans.remove(9);

        ans.set(1,70);
         System.out.println(ans);

         ans.set(0,91);
         System.out.println(ans);

        System.out.println( ans.contains(91));
        System.out.println( ans.contains(99));

        ans.add(2,67);
        System.out.println(ans);

        System.out.println(ans.size());
        System.out.println(ans.get(1));

        System.out.println();

        for(int i=0;i<ans.size();i++)
        {
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();

        for(int i=ans.size()-1;i>=  0;i--)
        {
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();

        int max=Integer.MIN_VALUE;

        for(int i=0;i<ans.size();i++)
        {
            if(max<ans.get(i))
            {//O(n)
                // max=ans.get(i); 
                max=Math.max(max,ans.get(i));
            }
        }
        System.out.println(max);

        int idx1=2;
       int idx2=1;

        for(int i=0;i<ans.size();i++)
        {
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();

        swap(ans,idx1,idx2);

        System.out.println(ans);
        Collections.sort(ans);
        System.out.print(ans);

        System.out.println();
        Collections.sort(ans,Collections.reverseOrder());
        System.out.println(ans);

    }
}
