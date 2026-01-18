public class fiborec 
{
    public static int fibofun(int n)
    {
        if(n==0 || n==1)
        {
            return n;
        }
        int fnm1=fibofun(n-1);
        int fnm2=fibofun(n-2);
        int fn=fnm1+fnm2;
        return fn;
    }
    public static void main(String[] args)
    {
        int n=8;
        System.out.println(fibofun(n));
    }
}