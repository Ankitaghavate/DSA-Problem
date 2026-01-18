package function;
public class Prime {
    public static boolean isPrimeNo(int no)
    {
        // boolean isPrime=true;
        // if(no==2)
        // {
        //     return true;
        //     // break;
        // }
        // for(int i=2;i<=no-1;i++)
        // {
        //     if(no%2==0)
        //     {
        //         isPrime=false;
        //         break;
        //     }
        // }
        // return true;

        boolean isPrime=true;
        if(no==2)
        {
            return true;
        }
        for(int i=2;i<no-1;i++)
        {
            if(no%2==0)
            {
                isPrime=false;
                break;
            }
        }
        return isPrime;
    }

    public static boolean isPrimeCheck(int n)
    {
        if(n==2)
        {
            return true;
        }
        for(int i=2;i<Math.sqrt(n);i++)
        {
            if(i%2==0)
            {
                return false;
            }
        }
        return true;
    }

    public static void primeInRange(int n)
    {
        for(int i=2;i<=n;i++)
        {
            if(isPrimeCheck(i))
            {
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
       boolean res= isPrimeNo(20);
       System.out.println(res);

       System.out.println(isPrimeCheck(20));
       primeInRange(20);
    }
}
