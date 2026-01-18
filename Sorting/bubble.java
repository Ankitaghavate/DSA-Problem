package Sorting;

public class bubble {

    public static void bubblesort(int[] arr)
    {
        // for(int turn=0;turn<arr.length-1;turn++)
        // {
        //     for(int j=0;j<arr.length-1;j++)
        //     {
        //         if(arr[j]>arr[j+1])
        //         {
        //             int temp=arr[j];
        //             arr[j]=arr[j+1];
        //             arr[j+1]=temp;
        //         }
        //     }
        // }
        int n=arr.length-1;

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;  
                }
            }
        }
    }


    public static void BUbble_Sort(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=0;j<arr.length-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }

    public static void selection_Sort(int arr[])
    {
        for(int i=0;i<arr.length-1;i++)
        {
            int minpos=i;

            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[minpos]<arr[j])
                {
                    minpos=j;
                }
            }
            //swap
            int temp=arr[minpos];
            arr[minpos]=arr[i];
            arr[i]=temp;
        }
    }

    public static void insertion_Sort(int arr[])
    {
        for(int i=1;i<arr.length;i++)
        {
            int curr=arr[i];

            int prev=i-1;
            //finding ouT correct position to insert

            while(prev>=0 && arr[prev]>curr)
            {
                arr[prev+1]=arr[prev];
                prev--;
            }
            //insert
            arr[prev+1]=curr;
        }
    }
    
    public static void printarr(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static int searchkey(int[] arr,int key)
    {
        int start=0;
        int end=arr.length-1;
        // int mid;

        while(start<=end)
        {
            int mid=(start+end)/2;

            if(arr[mid]==key)
            {
                return mid;
            }

            if(key<arr[mid])
            {
                // start++;
                end=mid-1;
            }
            else if(key>arr[mid])
            {
               start=mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr={2,4,6,1,9,8,7};

        bubblesort(arr);
        printarr(arr);
       int res= searchkey(arr, 9);

       int[] arr1={2,4,6,1,9,8,7};

       System.out.println();
       BUbble_Sort(arr1);
       printarr(arr1);

       System.out.println("key "+res);

       int[] arr2={2,4,6,1,9,8,7};

       selection_Sort(arr2);    
       printarr(arr2);

       insertion_Sort(arr2);
       printarr(arr2);
    }
}
