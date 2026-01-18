public class bit_operation 
{
    public static int getIthBit(int n,int i)
    {
        return (n & (1<<i));
    }

    public static int setIthBit(int n,int i)
    {
        return (n | (1<<i));
    }

    public static int clearIthBit(int n,int i)
    {
        int bitMAsk=~(n)
    }

    public static void main(String[] args)
    {
        
        System.out.println(getIthBit(9,2));

        System.out.println(setIthBit(9,2));

        System.out.println(clearIthBit(9,2));
       
    }
}
