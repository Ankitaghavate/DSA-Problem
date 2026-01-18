public class chess_board
 {
    public static boolean isSafe(char[][] board,int row,int col)
    {
        //verticle up
        for(int i=row-1;i>=0;i--)
        {
            if(board[i][col]=='Q'){
                return false;
            }
        }

        //left up
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--)
        {
            if(board[i][j]=='Q')
            {
                return false;
            }
        }
        //right up
        for(int i=row-1,j=col+1; i>=0 && j<board.length;i--,j++)
        {
            if(board[i][j]=='Q')
            {
                return false;
            }
        }
        return true;
    }

    public static void nQueen(char[][] board,int row)
    {
        if(board.length==row)
        {
            printqueen(board);
            count++;
            return;
        }
        for(int i=0;i<board.length;i++)
        {
            if(isSafe(board,row,i))
            {
                board[row][i]='Q';
                nQueen(board, row+1);
                board[row][i]='X';
            }
        }
    }

    
    public static boolean Solution(char[][] board,int row)
    {
        if(board.length==row)
        {
            count++;
            return true;
        }
        for(int i=0;i<board.length;i++)
        {
            if(isSafe(board,row,i))
            {
                board[row][i]='Q';
                if(Solution(board, row+1))
                {
                    return true;
                }
                board[row][i]='X';
            }
        }
        return false;
    }
    public static void printqueen(char[][] board)
    {
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board.length;j++)
            {
                System.out.print(board[i][j]+" ");
                
            }
            System.out.println();
        }
        System.out.println("------");
    }
    public static int count=0;

    public static void main(String[] args) {
        int n=2;
        char[][] board=new char[n][n];

        nQueen(board,0);
        System.out.println("Total no of ways "+count);


        if(Solution(board, 0))
        {
            System.out.println("Soln is pOssible");
            printqueen(board);
        }
        else{
            System.out.println("Soln is not possible");
        }

    }
}
