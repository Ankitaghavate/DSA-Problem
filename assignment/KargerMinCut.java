import java.util.*;

/**
 * Simple implementation of Karger's randomized min-cut algorithm.
 * - Graph is given as list of edges (undirected).
 * - We repeat the contraction many times and keep the smallest cut found.
 */
public class KargerMinCut {

    // Perform one random contraction run and return cut size
    static int randomContraction(List<int[]> edgesInput, int vertexCount, Random rnd) {
        // Make a working copy of edges
        List<int[]> edges = new ArrayList<>();
        for (int[] e : edgesInput) edges.add(new int[]{e[0], e[1]});

        // Track active vertices using a set (labels 0..vertexCount-1)
        Set<Integer> vertices = new HashSet<>();
        for (int i = 0; i < vertexCount; i++) vertices.add(i);

        while (vertices.size() > 2) {
            // pick a random edge
            int idx = rnd.nextInt(edges.size());
            int u = edges.get(idx)[0];
            int v = edges.get(idx)[1];
            if (u == v) continue; // self-loop, pick again (rare)

            // Merge v into u: replace v with u in all edges
            for (int[] e : edges) {
                if (e[0] == v) e[0] = u;
                if (e[1] == v) e[1] = u;
            }

            // Remove self-loops
            Iterator<int[]> it = edges.iterator();
            while (it.hasNext()) {
                int[] e = it.next();
                if (e[0] == e[1]) it.remove();
            }

            // remove v from active vertices
            vertices.remove(v);
        }

        // After contractions, the remaining number of edges is the cut size
        return edges.size();
    }

    // Repeat runs to increase success probability
    static int kargerMinCut(List<int[]> edges, int vertexCount, int trials) {
        Random rnd = new Random();
        int best = Integer.MAX_VALUE;
        for (int t = 0; t < trials; t++) {
            int cut = randomContraction(edges, vertexCount, rnd);
            if (cut < best) best = cut;
        }
        return best;
    }

    // Example usage
    public static void main(String[] args) {
        // Example graph (undirected):
        // 0 -- 1
        // |  / |
        // | /  |
        // 3 -- 2
        int n = 4;
        List<int[]> edges = new ArrayList<>();
        edges.add(new int[]{0,1});
        edges.add(new int[]{0,3});
        edges.add(new int[]{1,2});
        edges.add(new int[]{1,3});
        edges.add(new int[]{2,3});

        int trials = 50; // more trials -> better chance to get true min-cut
        int minCut = kargerMinCut(edges, n, trials);
        System.out.println("Estimated min cut (Karger) = " + minCut);
    }
}
