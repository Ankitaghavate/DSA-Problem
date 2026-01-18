package assignment;
import java.util.Arrays;

public class TSPDP {
    static int N = 4;
    static int[][] dist = {
        {0, 10, 15, 20},
        {10, 0, 35, 25},
        {15, 35, 0, 30},
        {20, 25, 30, 0}
    };

    public static void main(String[] args) {
        int VISITED_ALL = (1 << N) - 1;
        int[][] memo = new int[N][1 << N];
        for (int[] row : memo)
            Arrays.fill(row, -1);

        int minCost = tsp(0, 1, memo, VISITED_ALL);
        System.out.println("Minimum TSP Cost (DP): " + minCost);
    }
    static int tsp(int pos, int mask, int[][] memo, int VISITED_ALL) {
        if (mask == VISITED_ALL) {
            return dist[pos][0]; // return to start
        }
        if (memo[pos][mask] != -1) return memo[pos][mask];

        int ans = Integer.MAX_VALUE;
        for (int city = 0; city < N; city++) {
            if ((mask & (1 << city)) == 0) {
                int newAns = dist[pos][city] + tsp(city, mask | (1 << city), memo, VISITED_ALL);
                ans = Math.min(ans, newAns);
            }
        }
        memo[pos][mask] = ans;
        return ans;
    }
}