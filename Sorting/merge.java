package Sorting;
public class merge {

    public static void mergeSort(int[] arr,int start,int end)
    {
        if(start>=end)
        {
            return;
        }

        int mid=start+(end-start)/2;

        mergeSort(arr, start, mid); //left part
        mergeSort(arr, mid+1, end); //right
        merge1(arr,start,mid,end);
    }

    public static void merge1(int[] arr,int start,int mid,int end)
    {
        int[] temp=new int[end-start+1];

        int i=start;
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=end)
        {
            if(arr[i]>arr[j])
            {
                temp[k]=arr[j];
                j++;
            }
            else if(arr[i]<arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            k++;
        }

        while(i<=mid)
        {
            temp[k]=arr[i];
            i++;
            k++;
        }

        while (j<=end) {
            temp[k]=arr[j];
            j++;
            k++;
        }

        for(k=0,i=start;k<temp.length;k++,i++)
        {
            arr[i]=temp[k];
        }
    }
     public static void printarr(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static int findkey(int[] arr,int key)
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

            if(arr[mid]>key)
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr={2,6,4,1,9,8};

        mergeSort(arr,0,arr.length-1);
        printarr(arr);
        int key=findkey(arr, 9);
        System.out.println(key);
    }
}
