// package assignment;

class KnaDP {
    // Function to solve 0/1 Knapsack using DP (Bottom-Up)
    public static int knapsack(int W, int wt[], int val[], int n) {
        int dp[][] = new int[n + 1][W + 1];

        // Build DP table
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {

                if (i == 0 || w == 0) {
                    dp[i][w] = 0;  // Base case
                }

                else if (wt[i - 1] <= w) {
                    int include = val[i - 1] + dp[i - 1][w - wt[i - 1]];
                    int exclude = dp[i - 1][w];

                    dp[i][w] = Math.max(include, exclude);
                }

                else {
                    dp[i][w] = dp[i - 1][w];  // Cannot include item
                }
            }
        }

        return dp[n][W];
    }

    public static void main(String args[]) {
        int val[] = { 60, 100, 120 };
        int wt[] = { 10, 20, 30 };
        int W = 50;  
        int n = val.length;

        System.out.println("Maximum Profit (DP): " + knapsack(W, wt, val, n));
    }
}
