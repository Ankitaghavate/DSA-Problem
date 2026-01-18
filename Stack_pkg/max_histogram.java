package Stack_pkg;

public class max_histogram {

    public static int  Cal_max_hist(int[] height)
    {
        int max=Integer.MIN_VALUE;

        for(int i=0;i<height.length;i++)
        {
            if(max<height[i])
            {
                max=height[i];
            }
        }

        int area=max*1;

        return area;
    }

    public static void main(String[] args) {
        int[] height={2,1,5,6,2,3};

       int res= Cal_max_hist(height);

       System.out.println(res);

        
    }
}
