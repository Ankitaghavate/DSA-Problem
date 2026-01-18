package function;
public class factorial {
    public static int fact(int n)
    {
       //int fact=1;
        // if(n<0)
        // {
        //     System.out.println("not possible");
           
        // }
        // if(n==0)
        // {
        //     return 1;
        // }
        // else
        // {
        //     int no=fact(n-1);
        //     int fn=n * fact(n-1);
        //     return fn;
        // }

        int fact=1;
        if(n==0)
        {
            return 0;
        }
        for(int i=1;i<= n;i++)
        {
             fact=fact*i;
        }
        return fact;

        //return n;
    }
    public static void main(String[] args) {
       System.out.println(fact(4)); 
    }
    
}
