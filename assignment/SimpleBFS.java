import java.util.*;

public class SimpleBFS {

    // Centralized BFS
    static void centralizedBFS(Map<Integer, List<Integer>> graph, int start) {
        System.out.println("Centralized BFS:");
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    q.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Distributed BFS (simulated parallel)
    static void distributedBFS(Map<Integer, List<Integer>> graph, int start) {
        System.out.println("\nDistributed BFS (Simulated):");
        Set<Integer> visited = new HashSet<>();
        List<Integer> current = new ArrayList<>();
        current.add(start);
        visited.add(start);

        while (!current.isEmpty()) {
            System.out.print("Level: ");
            List<Integer> next = new ArrayList<>();

            for (int node : current) {
                System.out.print(node + " ");
                for (int neighbor : graph.get(node)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        next.add(neighbor);
                    }
                }
            }
            System.out.println();
            current = next;  // move to next level
        }
    }

    public static void main(String[] args) {
        // Simple graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, Arrays.asList(1, 2));
        graph.put(1, Arrays.asList(0, 3));
        graph.put(2, Arrays.asList(0, 3));
        graph.put(3, Arrays.asList(1, 2));

        int start = 0;

        centralizedBFS(graph, start);
        distributedBFS(graph, start);
    }
}
