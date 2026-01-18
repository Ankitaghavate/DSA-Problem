package DP;
import java.util.*;
// import java.sql.Array;

public class TSP {
    static int N=4;
        static int[][] dist = {
        {0, 10, 15, 20},
        {10, 0, 35, 25},
        {15, 35, 0, 30},
        {20, 25, 30, 0}
    };

    static boolean visited[]=new boolean[N];
    static int[][] dp;
    static int start=0;

    public static void main(String[] args) {
        dp=new int[N][N+1];

        for(int[] row :dp)
        {
            Arrays.fill(row,-1);
        }

        visited[start]=true;
        int ans=tsp(start,1);
        System.out.println("Minimum TSP cost (no bitmask): " + ans);
    }

    public static int TSP_Problem(int[][] cost)
    {
        int N=cost.length;
        int[][] dp=new int[N][N+1];

        boolean visited[]=new boolean[N];

        Arrays.fill(-1);

        visited[0]=true;
        int ans=tsp(start,1);
       
        return helper(0,1);

    }
    public static void helper(int city,int count)
    {
        if(count==N)
        {
            return dist[city][count];
        }

        if(dp[city][count]==-1)
        {
            return dp[city][count];
        }

        int ans=Integer.MAX_VALUE;

        for(int next=0;next<N;next++)
        {
            if(!visited[next])
            {
                visited[next]=true;
                int cost=dist[city][next]+tsp(city,)
            }


        }
    }
    public static int tsp(int city,int count)
    {
        if(count==N)
        {
            return dist[city][start];
        }

        if(dp[city][count]!=-1)
        {
            return dp[city][count];
        }

        int ans=Integer.MAX_VALUE;

        for(int next=0;next<N;next++)
        {
            if(!visited[next])
            {
                visited[next]=true;
                int cost=dist[city][next]+tsp(next,count+1);
                ans=Math.min(ans,cost);
                visited[next]=false;
            }
        }
        dp[city][count]=ans;
        return ans;
    }
}
