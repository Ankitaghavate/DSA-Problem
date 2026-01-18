package Sorting;

public class linear_search
{
    public static String linear_search(String[] str,String key)
    {
        for(int i=0;i<str.length;i++)
        {
            if(str[i]==key)
            {
                return key;
            }
        }
        return "-1";
    }

   public static void printSubarray(int num[])
   {
        int ts=0;
        int sum=0;

        for(int i=0;i<num.length;i++)
        {
            
            for(int j=i;j<num.length;j++)
            {
             sum=0;    

                for(int k=i;k<j;k++)
                {
                    sum =sum+ num[k];
                    System.out.print(num[k]+" ");
                    
                }
                System.out.println("sum "+sum);
                
                // System.out.println();
            }
            
            ts++;
        }

        System.out.println("TS "+ts);
   }


   public static int kadane(int nums[])
   {
        int n=nums.length;

        int max=0;

        for(int i=0;i<n;i++)
        {
            if(nums[i]+max<0)
            {
                max=0;
            }

            if(nums[i]+max>0)
            {
                max=max+nums[i];
            }
            max=Math.max(max,nums[i]);
        }

        return max;
   }
    public static void main(String[] args) {
        String[] arr={"ank","kalyani","shivani","jayshri"};

        int arr1[] ={11,-2,-4,-9};

        String res=linear_search(arr,"anlk");

        System.out.println(res +" ");

        printSubarray(arr1);
    
        System.out.println("kadane "+kadane(arr1));
    }
}
