package assignment;
import java.util.*;

class KnapsackBnb {

    // Item class
    static class Item {
        int weight, value;
        Item(int w, int v) {
            weight = w;
            value = v;
        }
    }

    // Node for BnB tree
    static class Node {
        int level, profit, weight;
        double bound;
    }

    // Compare by value/weight ratio
    static class SortByRatio implements Comparator<Item> {  
        public int compare(Item a, Item b) {
            double r1 = (double)a.value / a.weight;
            double r2 = (double)b.value / b.weight;
            return Double.compare(r2, r1); // descending order
        }
    }

    // Bound calculation
    static double bound(Node u, int n, int W, Item arr[]) {
        if (u.weight >= W) return 0;
        double profit_bound = u.profit;
        int j = u.level + 1;
        int totweight = u.weight;

        while (j < n && totweight + arr[j].weight <= W) {
            totweight += arr[j].weight;
            profit_bound += arr[j].value;
            j++;
        }

        if (j < n)
            profit_bound += (W - totweight) * ((double)arr[j].value / arr[j].weight);

        return profit_bound;
    }

    // Knapsack using Branch and Bound
    static int knapsack(int W, Item arr[], int n) {
        Arrays.sort(arr, new SortByRatio());

        Queue<Node> Q = new LinkedList<>();
        Node u = new Node(), v = new Node();

        u.level = -1;
        u.profit = u.weight = 0;
        Q.offer(u);

        int maxProfit = 0;
        while (!Q.isEmpty()) {
            u = Q.poll();

            if (u.level == n - 1) continue;

            v.level = u.level + 1;

            // Take the item
            v.weight = u.weight + arr[v.level].weight;
            v.profit = u.profit + arr[v.level].value;

            if (v.weight <= W && v.profit > maxProfit)
                maxProfit = v.profit;

            v.bound = bound(v, n, W, arr);
            if (v.bound > maxProfit)
                Q.offer(new Node(){{
                    level = v.level; profit = v.profit; weight = v.weight; bound = v.bound;
                }});

            // Don’t take the item
            v.weight = u.weight;
            v.profit = u.profit;
            v.bound = bound(v, n, W, arr);
            if (v.bound > maxProfit)
                Q.offer(new Node(){{
                    level = v.level; profit = v.profit; weight = v.weight; bound = v.bound;
                }});
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int W = 12;  // Capacity
        Item arr[] = {
            new Item(5,30),
            new Item(7,28),
            new Item(4,20),
            new Item(2,24)
        };
        int n = arr.length;

        System.out.println("Maximum Profit (Branch & Bound): " + knapsack(W, arr, n));
    }
}

