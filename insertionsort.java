import java.util.Arrays;
import java.util.Collections;

public class insertionsort {
    public static void insertionsortfun(int arr[])
    {
        for(int i=1 ;i<arr.length;i++)
        {
            int curr=arr[i];
            int prev=i-1;

            while(prev>=0 && prev>=curr)
            {
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev]=curr;
        }
    }

     public static void printArr(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
         int arr[]={10,3,8,2,9};


        insertionsortfun(arr);
        printArr(arr);

        
          Integer arr1[]={10,3,8,2,9};

          Arrays.sort(arr1,0,3);
          System.out.println(arr1);


          Arrays.sort(arr1,Collections.reverseOrder());
          System.out.println(arr1);

    }
    
}
