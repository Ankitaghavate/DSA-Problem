public class decTobin {
    public static int decTobinfun(int n)
    {
        int pow=0;
        int dec=0;

        while(n>0)
        {
            int rem=n%2;

            dec=dec+rem*(int)Math.pow(10, pow);
            pow++;
            n=n/2;
        }
        return dec;
    
    }
    public static void main(String[] args) {
        
     int res=   decTobinfun(11);
     System.out.println(res);
    }
}
