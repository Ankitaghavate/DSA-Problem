package divideandconcer;

class divide_concer
{
    public static void mergeSort(int arr[],int si,int end)
    {
        if(si>=end)
        {
            return;
        }
        int mid=si+(end-si)/2;
        mergeSort(arr,si,mid);
        mergeSort(arr,mid+1,end);

        merge(arr,si,mid,end);
    }

    public static void merge(int arr[],int si,int mid,int end)
    {
        int temp[]=new int[end-si+1];
        int i=si; 
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=end)
        {
            if(arr[i]<arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            else if(arr[i]>arr[j])
            {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

        while(i<=mid)
        {
            temp[k++]=arr[i++];
        }

        while(j<=end)
        {
            temp[k++]=arr[j++];
        }

        for(k=0,i=si;k<temp.length;k++,i++)
        {
            arr[i]=temp[k];
        }
    }

    public static void printarr(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void Quick_Sort(int[] arr,int si,int ei)
    {
        if(si>=ei)
        {
            return;
        }
        int pivI=partion(arr,si,ei);

        Quick_Sort(arr,si,pivI-1);
        Quick_Sort(arr,pivI+1,ei);

    }

    public static int partion(int arr[],int si,int ei)
    {
        int i=si-1; //to make place for ele smaller than pivote
        int pivI=arr[ei];

        for(int j=si;j<ei;j++)
        {
            if(arr[j]<=pivI)
            {
                i++;
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp=pivI;
        arr[ei]=arr[i];
        arr[i]= temp;
        return i;
    }

    public static int search_in_rotrated_array(int arr[],int tar,int si,int ei)
    {
        if(si>ei)
        {
            return -1;
        }

        int mid=si+(ei-si)/2;

        if(arr[mid]==tar)
        {
            return mid;
        }

        //case 1: on line l1
        if(arr[si]<=arr[mid])
        {
            //case a: left
            if(arr[si]<=tar && tar<=arr[mid])
            {
                return search_in_rotrated_array(arr,tar,si,mid-1);
            }
            else
            {
                return search_in_rotrated_array(arr,tar,mid+1,ei);
            }
        }    
        else
        {
            //case 1: on line 2
            if(arr[mid]<=tar && tar<=arr[ei])
            {
                //right
                return search_in_rotrated_array(arr,tar,mid+1,ei);
            }
            else
            {
                //left
                return search_in_rotrated_array(arr,tar,si,mid-1);
            }
        }                                                 

    }

    
    
public static void main(String arg[])
{
    int arr[]={3,2,1,7,9,4,-9};

    mergeSort(arr,0,arr.length-1);

    printarr(arr);

    System.out.println();
    int arr1[]={3,1,7,9,4,-9};
    Quick_Sort(arr1,0,arr1.length-1);
    printarr(arr1);
}
}
