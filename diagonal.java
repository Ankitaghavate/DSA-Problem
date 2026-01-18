public class diagonal {
    public static int diagonalSum(int matrix[][])
    {
        //burst force
        int sum=0;
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix.length;j++){
                if(i==j)
                {
                    //pd
                    sum+=matrix[i][j];
                }
                else if(i+j==matrix.length-1)
                {
                    //sd
                    sum+=matrix[i][j];
                }
            }
        }
        return sum;

        // optimal
      
    }
    public static int optimal(int matrix[][])
    {
        int sum=0;
        for(int i=0;i<matrix.length;i++)
        {
            sum+=matrix[i][i];
            if(i!=matrix.length-i-1)
            {
                sum+=matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }

    public static boolean search2D(int matrix[][],int target)
    {
        int n=matrix[0].length,m=matrix.length;
        int row=0,col=n-1;

        while(row<m-1 && col>=0)
        {
            if(target==matrix[row][col])
            {
                return true;
            }
            else if(target<matrix[row][col])
            {
                col--;
            }
            else
            {
                row++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
         int matrix[][]={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
       int sum= diagonalSum(matrix);
       System.out.println(sum);

     int res=  optimal(matrix);
     System.out.println(res);

     System.out.println(search2D(matrix,95));
    }
}
