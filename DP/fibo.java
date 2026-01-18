package DP;

import java.util.Arrays;
import java.util.HashSet;

import Stack_pkg.reverse;

public class fibo 
{
    public static int fibo_no(int n,int[] f)
    {
        if(n==0 || n==1)
        {
            return n;
        }

        if(f[n]!=0)  //f[n] is already calculated
        {
            return f[n];
        }

        f[n]=fibo_no(n-1, f)+fibo_no(n-2, f);
        return f[n];
    }

    public static int fibo_tablulor(int n)
    {
        int[] f=new int[n+1];

        f[0]=0;
        f[1]=1;

        for(int i=2;i<=n;i++)
        {
            f[i]=f[i-1]+f[i-2];
        }
        int ans=f[n];
        return ans;
    }

    public static int climbing_problem(int n)
    {
        if(n==0)
        {
            return 1;
        }
        if(n<0)
        {
            return 0;
        }

        return climbing_problem(n-1)+climbing_problem(n-2);
    }

    public static int countWays(int n,int[] dp)
    {
        if(n==0)
        {
            return 1;
        }
        if(n<0)
        {
            return 0;
        }

        if(dp[n]!=-1)
        {
            return dp[n];
        }
        
        dp[n]=countWays(n-1, dp)+countWays(n-2, dp);

        return dp[n];
    }
    public static int memoization(int n,int[] count)
    {
        if(n==0)
        {
            return 1;
        }
        if(n<0)
        {
            return 0;
        }
        if(count[n]!=-1)
        {
            return count[n];
        }
        count[n]=memoization(n-1, count)+memoization(n-2, count);

        return count[n];
    }

    public static int count_tabulation(int n)
    {
       

        int[] dp=new int[n+1];
        // Arrays.fill(dp,-1);
        dp[0]=1;

        for(int i=1;i<=n;i++)
        {
            if(i==1)
            {
                dp[i]=dp[i-1];
            }
            else
            {
                dp[i]=dp[i-1]+dp[i-2];
            }
            
        }
        return dp[n];
    }
    public static int knapsack(int val[],int[] wt,int w,int n)
    {
        if(w==0 || n==0)
        {
            return 0;
        }
        if(wt[n-1]<=w)
        {
            //include
            int ans1=val[n-1]+knapsack(val, wt, w-wt[n-1], n-1);

            //exclude
            int ans2=knapsack(val, wt, w-wt[n-1], n-1);

            return Math.max(ans1,ans2);
        }
        else
        {
            //not valid
            return knapsack(val, wt, w, n-1);
        }
    }

    public static int knapsack_memo(int val[],int wt[],int w,int n,int dp[][])
    {
        if(w==0 || n==0)
        {
            return 0;
        }

        if(dp[n][w]!=-1)
        {
            return dp[n][w];
        }

        if(wt[n-1]<=w)
        {
           //incude
           int ans1=val[n-1]+knapsack_memo(val, wt, w-wt[n-1], n-1, dp);

           int ans2=knapsack_memo(val, wt, w, n-1, dp);
           dp[n][w]= Math.max(ans1, ans2);
           return dp[n][w];
        }
        else{
            dp[n][w]= knapsack_memo(val, wt, w, n-1, dp);
            return dp[n][w];
        }
    }

    public static int zoKnapSack(int val[],int wt[],int w,int n)
    {
        int dp[][]=new int[n+1][w+1];

        if(w==0 || n==0)
        {
            return 0;
        }

        for(int i=0;i<n+1;i++)
        {
            for(int j=0;j<w+1;j++)
            {
                dp[i][j]=-1;
            }
        }

        if(dp[n][w]!=-1)
        {
            return dp[n][w];
        }

        if(wt[n-1]<=w) //valid 
        {
            //include
           int ans1= val[n-1]+zoKnapSack(val, wt,w- wt[n-1], n-1);

           int ans2=zoKnapSack(val, wt, w, n-1);

           dp[n][w]=Math.max(ans1, ans2);
           return dp[n][w];
        }
        else{ //not valid
            dp[n][w]=zoKnapSack(val, wt, w, n-1);

            return dp[n][w];
        }
    }

    public static int knapsack_memo_fun(int val[],int wt[],int w,int n,int dp[][])
    {
        if(w==0 || n==0)
        {
            return 0;
        }

        if(dp[n][w]!=-1)
        {
            return dp[n][w];
        }

        if(wt[n-1]<=w)
        {
            //include
            int ans1=knapsack_memo_fun(val,wt,w-wt[n-1],n-1,dp);

            //exlude
            int ans2=knapsack_memo_fun(val,wt,w,n-1,dp);

            dp[n][w]=Math.max(ans1,ans2);

            return dp[n][w];
        }
        else 
        {
            dp[n][w]=knapsack_memo_fun(val,wt,w,n-1,dp);
            return dp[n][w];
        }

    }

    public static void print_dp(int[][] dp)
    {
        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<dp[0].length;j++)
            {
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static int knapsack_tabulation1(int[] val,int wt[],int W)
    {
        int n=val.length;
        int dp[][]=new int[n+1][W+1];

        for(int i=0;i<dp.length;i++)
        {
            dp[i][0]=0;
        }
        for(int j=0;j<dp[0].length;j++)
        {
            dp[0][j]=0;
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<W+1;j++)
            {
                int v=val[i-1];
                int w=wt[i-1];

                if(w<=j) //valid
                {
                    int incprofit=v+dp[i-1][j-w];
                    int excprofit=dp[i-1][j];

                    dp[i][j]=Math.max(incprofit,excprofit);
                }
                else
                {
                    //invalid
                    int excprofit=dp[i-1][j];
                    dp[i][j]=excprofit;
                }
            }
        }
        print_dp(dp);
        return dp[n][W];
    }


    public static int rodCutting(int length[],int price[],int totalrod)
    {
        int n=price.length;

        int dp[][]=new int[n+1][totalrod+1];

        for(int i=0;i<n+1;i++)
        {
            for(int j=0;j<totalrod+1;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<totalrod+1;j++)
            {
                //valid
                if(length[i-1]<=j)
                {
                    dp[i][j]=Math.max(price[i-1]+dp[i][j-length[i-1]],dp[i-1][j]);
                }
                else{
                    //invalid
                    dp[i][j]=dp[i][j];
                }
            }
        }
        return dp[n][totalrod];
    }

    public static int lcs(String str1,String str2,int n,int m)
    {
        // int ans1;
        // int ans2;
        if(n==0 || m==0)
        {
            return 0;
        }
        int count=0;
        if(str1.charAt(n-1)==str2.charAt(m-1))
        {    
            return lcs(str1,str2,n-1,m-1)+1;      
        }
        else
        {
            int  ans1=lcs(str1,str2,n-1,m);
            int ans2=lcs(str1,str2,n,m-1);

            return Math.max(ans1,ans2);
        }
    }

    public static int lowest_common_ancestor(String s1,String s2,int n,int m)
    {
        if(n==0 || m==0)
        {
            return 0;
        }
        if(s1.charAt(n-1) ==s2.charAt(m-1))
        {
            return lowest_common_ancestor(s1, s2, n-1, m-1)+1;
        }
        else
        {
            int ans1=lowest_common_ancestor(s1, s2, n-1, m);
            int ans2=lowest_common_ancestor(s1, s2, n, m-1);

            return Math.max(ans1,ans2);
        }
    }
    public static int lcstabulation(String s1,String s2)
    {
        
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];

        for(int i=0;i<n+1;i++)
        {
            for(int j=0;j<m+1;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<m+1;j++)
            {
                if(s1.charAt(i-1)==s2.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];

                    dp[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int lc_substring(String s1,String s2)
    {
        int n=s1.length();
        int m=s2.length();

        int[][] dp=new int[n+1][m+1];

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m+1;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }
        int ans=Integer.MIN_VALUE;

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<m+1;j++)
            {
                if(s1.charAt(i-1)==s2.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                    ans=Math.max(ans,dp[i][j]);
                }
                else{
                    dp[i][j]=0;
                }
            }
        }
        return ans;
    }

    public static int lcs1(int arr1[],int arr2[])
    {
        int n=arr1.length;
        int m=arr2.length;

        int[][] dp=new int[n+1][m+1];

        for(int i=0;i<arr1.length;i++)
        {
            for(int j=0;j<arr2.length;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<m+1;j++)
            {
                if(arr1[i-1]==arr2[j-1])
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else
                {
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];

                    dp[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int lis(int arr1[])
    {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr1.length;i++)
        {
            set.add(arr1[i]);
        }

        int arr2[]=new int[set.size()];

        int i=0;
        for(int num : set)
        {
            arr2[i]=num;
            i++;
        }

        Arrays.sort(arr2);
        return lcs1(arr1,arr2);
    }
    public static int edit_dist(String s1,String s2)
    {
        int n=s1.length();
        int m=s2.length();

        int[][] dp=new int[n+1][m+1];

        for(int i=0;i<n+1;i++)
        {
            for(int j=0;j<m+1;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<m+1;j++)
            {
                //same
                if(s1.charAt(i-1)==s2.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    //diff
                    dp[i][j]=Math.min(dp[i][j-1],Math.min(dp[i-1][j],dp[i-1][j-1]))+1;
                }
            }
        }
        return dp[n][m];
    }

    public static int m_lc_sub_sequence(String s1,String s2,int n,int m,int[][] dp)
    {
        if(n==0 || m==0)
        {
            return 0;
        }

                    if(dp[n][m]!=-1)
                    {
                        return dp[n][m];
                    }
                  
                        //same
                        if(s1.charAt(n-1)==s2.charAt(m-1))
                        {
                            return dp[n][m]=m_lc_sub_sequence(s1, s2, n-1, m-1, dp)+1;
                        }
                        else{
                            int ans1=m_lc_sub_sequence(s1, s2, n, m-1, dp);
                            int ans2=m_lc_sub_sequence(s1, s2, n-1, m, dp);
                            return dp[n][m]=Math.max(ans1,ans2);
                        }       
    }

    public static int String_Conversion(String s1,String s2)
    {
        int n=s1.length();
        int m=s2.length();

        int[][] dp=new int[n+1][m+1];

        for(int i=0;i<n+1;i++)
        {
            for(int j=0;j<m+1;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++)
        {
            for(int j=1;j<m+1;j++)
            {
                if(s1.charAt(i-1)==s2.charAt(j-1))
                {
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else
                {
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];

                    dp[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int str_con_helper(String s1,String s2)
    {
        int res=String_Conversion(s1, s2);

        int n=s1.length();
        int m=s2.length();

        int del=n-res;
        int insert=m-res;

        return del+insert;
    }

    public static void main(String[] args) {
        int n=5;
        int[] f=new int[n+1]; ///0,0000

       int res =fibo_no(n,f); //O(n)
       System.out.println(res);

       System.out.println(fibo_tablulor(5));

       int res1=climbing_problem(5);
       System.out.println(res1);

       int[] count=new int[n+1]; ///0,0000
        Arrays.fill(count, -1);

        System.out.println(countWays(5, count));

        System.out.println(memoization(n, count));

        System.out.println(count_tabulation(5));


        int[] val={15,14,10,45,30};
        int[] wt={2,5,1,3,4};
        int w=7;
        
        System.out.println(knapsack(val, wt, w, val.length));

        int dp[][]=new int[val.length+1][w+1];

        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<dp[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }
        int res2=knapsack_memo(val, wt, w, val.length, dp);
        System.out.println(res2);

         int[] val1={15,14,10,45,30};
        int[] wt1={2,5,1,3,4};
        int w1=7;

        System.out.println("Tab  "+knapsack_tabulation1(val1, wt1, w1));

        System.out.println("knap sack "+knapsack_memo_fun(val1, wt1, w1, val.length, dp));

        System.out.println("Zero one Knapsack "+zoKnapSack(val1, wt1, w1, val.length));

        int length[]={1,2,3,4,5,6,7,8};
        int price[]={1,5,8,9,10,17,17,20};
        int totalrod=8;

        int res3=rodCutting(length, price, totalrod);
        System.out.println(res3);

        String str1="abcde";
        String s2="ace";

        System.out.println(lcs(str1,s2,str1.length(),s2.length()));

        int res4=lowest_common_ancestor(str1, s2, str1.length(), s2.length());
        System.out.println("res "+res4);

        System.out.println("Tabulation lcs "+lcstabulation(str1,s2));

        String s1="ABCDE";
        String ss2="ABGCE";

        int r=lc_substring(s1, ss2);
        System.out.println(r);

        int[] arr={50,3,10,7,40,80};
        System.out.println(lis(arr));

        String es1="intention";
        String es2="execution";

        System.out.println("Edit dist "+edit_dist(es1, es2));

          int n1=s1.length();
        int m1=s2.length();

        int[][] dp1=new int[n1+1][m1+1];

        for(int i=0;i<n1+1;i++)
        {
            for(int j=0;j<m1+1;j++)
            {
                dp1[i][j]=-1;
            }
        }

        System.out.println("lcsequence "+m_lc_sub_sequence(str1, s2,n1,m1,dp));

        String sc1="pear";
        String sc2="sea";

        System.out.println(String_Conversion(es1, es2));

        System.out.println(str_con_helper(sc1, sc2));

    }
}
