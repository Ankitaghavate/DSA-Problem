package try_pro;

import java.util.*;
import java.util.Scanner;

public class backtracking_class {
     public static void changeArr(int[] arr,int i,int val)
    {
        if(i==arr.length)
        {
            // printArr(arr);
            return;
        }

        arr[i]=val;
        changeArr(arr,i+1,val+1);
        arr[i]=arr[i]-2;
    }

    public static void changeArr1(int[] arr,int i,int val)
    {
        if(arr.length==i)
        {
            return;
        }

        arr[i]=val;
        changeArr(arr, i, val);
        arr[i]=arr[i]-2;
    }

    public static void printArr(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void find_subset(String str,String ans,int i)
    {
        if(i==str.length())
        {
            if(ans.length()==0)
            {
                System.out.println("null");
            }
            else
            {
                System.out.println(ans);     
            }
            return;
        }

        //rec
        //yes
        find_subset(str,ans+str.charAt(i),i+1);

        //no
        find_subset(str,ans,i+1);
    }

    public static void find_subsets_find(String str,String ans,int i)
    {
        if(i==str.length())
        {
            if(ans.length()==0)
            {
                System.out.println("null");
            }else
            {
                System.out.println(ans);
            }
            return;
        }
        find_subsets_find(str, ans+str.charAt(i), i+1);
        find_subsets_find(str, ans, i+1);
    }

    public static void find_permutation(String str,String ans)
    {
        if(str.length()==0)
        {
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++)
        {
            char curr=str.charAt(i);
            String NewStr=str.substring(0,i)+str.substring(i+1);

            find_permutation(NewStr,ans+curr);
        }
    }

    public static void find_Per(String str,String ans)
    {
        if(str.length()==0)
        {
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++)
        {
            char curr=str.charAt(i);
             String newStr=str.substring(0, i)+str.substring(i+1);
            find_Per(newStr, ans+curr);
        }
    }

    public static boolean isSafe(char board[][],int row,int col)
    {
        for(int i=row-1;i>=0;i--)
        {
            if(board[i][col]=='Q')
            {
                return false;
            }
        }
        int i,j;

        for( i=row-1 , j=col-1; i>=0 && j>=0;i--,j--)
        {
            if(board[i][j]=='Q')
            {
                return false;
            }
        }

        //right
        for( i=row-1 , j=col+1; i>=0 && j<board.length;i--,j++)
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
        if(row==board.length)
        {
            printBoard(board);
            return;
        }
        for(int j=0;j<board.length;j++)
        {
            if(isSafe(board,row,j))
            {
                board[row][j]='Q';
                nQueen(board,row+1);
                board[row][j]='.';
            }   
        }
    }

    public static void printBoard(char[][] board)
    {
        System.out.println("-----chess board------");
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board.length;j++)
            {
                System.out.print(board[i][j]+" ");

            }
            System.out.println();
        }
    }
   
    public static int totalWays(int i,int j,int n,int m)
    {
        //base case
        if(i==n-1 && j==m-1)
        {
            return 1;
        }
        else if(i==n || j==m) //boundary case
        {
            return 0;
        }
        //recursion
        int w1=totalWays(i+1,j,n,m);
        int w2=totalWays(i,j+1,n,m);

        return w1+w2;

        // return totalways;
    }

    public static boolean isSafefun(int[][] sudoko,int row,int col,int digit)
    {
        for(int i=0;i<=8;i++)
        {
            if(sudoko[i][col]==digit)
            {
                return false;
            }

        }

        for(int j=0;j<=8;j++)
        {
            if(sudoko[row][j]==digit)
            {
                return false;
            }
        }

        int sr=(row/3)*3;
        int sc=(col/3)*3;

        for(int i=sr;i<sr+3;i++)
        {
            for(int j=sc;j<sc+3;j++)
            {
                if(sudoko[i][j]==digit)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean solveSudoku(int[][] sudoko,int row,int col)
    {   
        //base case
        if(row==9 )
        {
            return true;
        }
        
        int nextRow=row,nextCol=col+1;

        if(col+1==9)
        {
            nextRow=row+1;
            nextCol=0;
        }

        if(sudoko[row][col]!=0)
        {
            return solveSudoku(sudoko,nextRow,nextCol);
        }

        //recursion
        for(int digit=1;digit<=9;digit++)
        {
            if(isSafefun(sudoko,row,col,digit))
            {
                sudoko[row][col]=digit;
                if(solveSudoku(sudoko,nextRow,nextCol))
                {
                    return true;
                }
                sudoko[row][col]=0;
            }
        }
        return false;
    }

    public static void printSudoku(int[][] sudoko)
    {
        for(int i=0;i<sudoko.length;i++)
        {
            for(int j=0;j<sudoko.length;j++)
            {
                System.out.print(sudoko[i][j]+" ");
            }
            System.out.println();   
        }
    }

     public static  ArrayList<String> ratInMaze(int[][] maze) {
        // to be implemented
        ArrayList<String> ans=new ArrayList<>();
        boolean[][] visit=new boolean[maze.length][maze.length];
        String path=" ";

         helper(maze,0,0,ans,path,visit);

         return ans;
    }

    private static void helper(int[][] maze,int row,int col,ArrayList<String> ans,String path,boolean[][] visit)
    {
        int n=maze.length;

        if(row==n-1 && col==n-1)
        {
            ans.add(path);
            return;
        }

        if(row<0 || col<0 || row>=n || col>=n || maze[row][col]==0 || visit[row][col]==true)
        {
            return ;
        }

        visit[row][col]=true;
        //up
        helper(maze,row-1,col,ans,path+"U",visit);
        helper(maze,row+1,col,ans,path+"D",visit);
        helper(maze,row,col-1,ans,path+"L",visit);
        helper(maze,row,col+1,ans,path+"R",visit);

        visit[row][col]=false; //backtrack steps
    }
}
    public static void main(String arg[])
    {
        int arr[]=new int[5];

        changeArr(arr,0,1);

        changeArr1(arr, 0, 1);

        printArr(arr);

        find_subset("abc","",0);

        find_Per("abc","");

        System.out.println("find subsets ");
        find_subsets_find("abc","",0);

        System.out.println();

        find_permutation("abc","");
        

        int n=4 ;

        char[][] board=new char[n][n];

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }

        nQueen(board,0);

        System.out.println(totalWays(0,0,3,3));

         int sudoku[][] = {
            {0, 0, 8, 0, 0, 0, 0, 0, 0},
            {4, 9, 0, 1, 5, 7, 0, 0, 2},
            {0, 0, 3, 0, 0, 4, 1, 9, 0},
            {1, 8, 5, 0, 6, 0, 0, 2, 0},
            {0, 0, 0, 2, 0, 0, 6, 0, 0},
            {9, 6, 0, 4, 0, 5, 3, 0, 0},
            {0, 3, 0, 0, 7, 2, 0, 0, 4},
            {0, 4, 9, 0, 3, 0, 0, 5, 7},
            {8, 2, 7, 0, 0, 0, 0, 1, 3}
        };

        if(solveSudoku(sudoku,0,0))
        {
            System.out.println("Solution exits ");
            printSudoku(sudoku);
        }
        else
        {
            System.out.println("Solution not exits ");
        }

         Scanner sc = new Scanner(System.in);

        // Example input
        int n1 = sc.nextInt();   // size of the maze (n x n)
        int[][] maze = new int[n1][n1];

        // Reading the maze
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n1; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        // Solution sol = new Solution();
        ArrayList<String> paths = ratInMaze(maze);

        // Printing result
        if (paths.isEmpty()) {
            System.out.println("No path found");
        } else {
            for (String path : paths) {
                System.out.print(path + " ");
            }
        }
}
