package function;
public class binomial_fac {
    public static int factorial(int n)
    {
        int f=1;

        for(int i=1;i<=n;i++)
        {
            f=f*i;
        }
        return f;
    }
    public static int binomial_factorial(int n,int r)
    {
        // int nfac=factorial(n);
        // int rfac=factorial(r);
        // int n_r_fac=factorial(n-r);

        // int result=nfac/rfac*n_r_fac;
        // return result;

        int nfac=factorial(n);
        int rfac=factorial(r);
        int n_r_fac=factorial(n-r);

        return nfac/rfac*n_r_fac;
    }
    public static void main(String[] args) {
      int res=  binomial_factorial(5, 2);
      System.out.println(res);
    }
}
