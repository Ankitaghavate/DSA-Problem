public class gridway {
    public static int findway(int i,int j,int n,int m)
    {
        //last cell
        if(i==n-1 && j==m-1)
        {
            return 1;
        }

        //boundry cross cell
        else if( i==n || j==m)
        {
            return 0;
        }

        //right
        int w1=findway(i, j+1, n, m);
        int w2=findway(i+1, j, n, m);

        return w1+w2;
    }
    public static void main(String[] args) {
        int n=4,m=3 ;
        int res=findway(0,0, n, m);
        System.out.println(res);

    }
}
