package function;

public class fibo 
{
   
    public static int[] fibo1(int n)
    {
        int arr[]=new int[n];
        

        if(n==0)
        {
            return arr;
        }
        else if(n==1)
        {
            arr[0]=0;
            return arr;
        }
        else if(n==2)
        {
             arr[0]=0;
             arr[1]=1;
             return arr;

        }
        else
        {
            arr[0]=0;
        arr[1]=1;
        
        for(int i=2;i<arr.length;i++)
        {
            arr[i]=arr[i-1]+arr[i-2];
            // arr[i-1]=arr[i];
            // arr[i-2]=arr[i-1];
        }
    }
        return arr;
    }
    public static void printarr(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) 
    {
        // int[] arr={1,6,7,2,3,4,5};

        int res[]=fibo1(8);

        printarr(res);
    }
}
