public class clearIthbit 
{
    public static int clearIthbitfun(int n,int i)
    {
        int bitmask=~(1<<i);

        int result=n & bitmask;

        return result;
    }
    public static void main(String[] args)
    {
        System.out.println(clearIthbitfun(10,1));
    }
}
