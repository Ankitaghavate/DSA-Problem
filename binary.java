public class binary {
    public static int binaryfun(int arr[],int key)
    {
        // int start=0;
        // int end=arr.length-1;

        // while(start<=end)
        // {
        //     int mid=(start+end)/2;

        //     if(arr[mid]==key)
        //     {
        //         return mid;
        //     }
        //     else if(mid>key)
        //     {
        //         end=mid-1;
        //     }
        //     else
        //     {
        //         start=mid+1;
        //     }
        // }
        // return -1;
        int start=0;
        int end=arr.length-1;

        while(start<=end)
        {
            int mid=start+(end-start)/2;

            if(arr[mid]==key)
            {
                return mid;
            }
            else if(mid<key)
            {
                start=mid+1;
            }
            else if(mid>key)
            {
                end=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        
         int[] arr={1,6,4,2,26,12};
       int res= binaryfun(arr,12);
       System.out.println(res);
    }
}
