package assignment;
public class TSPGreedy {
    static int N = 4; // Number of cities
    static int[][] dist = {
        {0, 10, 15, 20},
        {10, 0, 35, 25},
        {15, 35, 0, 30},
        {20, 25, 30, 0}
    };
    public static void main(String[] args) {
        boolean[] visited = new boolean[N];
        int start = 0;
        visited[start] = true;
        int tourCost = 0;
        int current = start;

        System.out.print("Greedy Path: " + start + " ");

        for (int i = 1; i < N; i++) {
            int nextCity = -1;
            int minDist = Integer.MAX_VALUE;
            for (int j = 0; j < N; j++) {
                if (!visited[j] && dist[current][j] < minDist) {
                    minDist = dist[current][j];
                    nextCity = j;
                }
            }
            visited[nextCity] = true;
            tourCost += minDist;
            current = nextCity;
            System.out.print(current + " ");
        }

        tourCost += dist[current][start]; // return to start
        System.out.println(start);
        System.out.println("Greedy Tour Cost: " + tourCost);
    }
}
