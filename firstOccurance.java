public class firstOccurance {
    public static int firstOccurancefun(int[] arr,int i,int key)
     {
    //     if(arr[i]!=key )
    //     {
    //         return -1;
    //     }
        if(i==arr.length )
        {
            return -1;
        }
       
            if(arr[i]==key)
            {
                return i;
            }
            return firstOccurancefun(arr, i+1, key);
    
    }
    public static void main(String[] args) {
        int[] arr={10,3,4,5,6,2,9};
        int key=50;

       int result= firstOccurancefun(arr,0,key);
       System.out.println(result);
    }
    
}
