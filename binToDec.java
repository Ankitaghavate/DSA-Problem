public class binToDec
 {
    public static void binToDecFun(int binNum)
    {
        int mynum=binNum;
        int pow=0;
        int dec=0;

        while(binNum>0)
        {
            int lastdigit=binNum%10;
            dec=dec+(lastdigit* (int)Math.pow(2, pow));

            pow++;
            binNum=binNum/10;
        }
        System.out.println("Binary no of "+mynum+"in decimal is "+dec);
    }

    public static int evenNumberBitwiseORs(int[] nums) {
        int no=0;

        for(int i=0;i<nums.length;i++)
            {
                if(nums[i]%2==0)
                {
                    no=no | nums[i];
                }
            }
        return no;
    }

    public static  long maxTotalValue(int[] nums, int k) {
        int ans=0;

        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<k;i++)
            {
                for(int j=0;j<nums.length;j++)
                    {
                        max=Math.max(nums[j],max);
                        min=Math.min(nums[j],min);
                    }
                ans +=(max-min);
            }
        return ans;
    }

    public static long maxTotalValueOptimal(int[] nums, int k) {
        long min=Long.MAX_VALUE;
        long max=Long.MIN_VALUE;

        for(int i=0;i<nums.length;i++)
            {
                if(nums.length==k)
                {
                    return (max-min);
                }

                max=Math.max(max,nums[i]);
                min=Math.min(min,nums[i]);   
            }
        return (max-min)*(long)k;      
    }

    public static void main(String[] args) {
        binToDecFun(1111);

        int[] arr={7,9,11};

        int res=evenNumberBitwiseORs(arr);

        System.out.println(res);

        int a[]={11,8};
        System.out.println(maxTotalValue(a,2));

        // int a[]={1,3,2};
        System.out.println(maxTotalValueOptimal(a,2));
        
    }
}
