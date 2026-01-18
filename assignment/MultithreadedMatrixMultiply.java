import java.util.concurrent.*;
import java.util.*;

public class MultithreadedMatrixMultiply {

    // Multiply A (n x m) and B (m x p) -> result C (n x p)
    static double[][] multiply(double[][] A, double[][] B, int threads) throws InterruptedException {
        int n = A.length;
        int m = A[0].length;
        int p = B[0].length;

        double[][] C = new double[n][p];

        ExecutorService ex = Executors.newFixedThreadPool(threads);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            final int row = i;
            futures.add(ex.submit(() -> {
                for (int j = 0; j < p; j++) {
                    double sum = 0;
                    for (int k = 0; k < m; k++) {
                        sum += A[row][k] * B[k][j];
                    }
                    C[row][j] = sum;
                }
            }));
        }

        // wait for all tasks to finish
        for (Future<?> f : futures) {
            try {
                f.get();
            } catch (ExecutionException e) {
                e.printStackTrace();
            }
        }

        ex.shutdown();
        ex.awaitTermination(1, TimeUnit.MINUTES);
        return C;
    }

    // Simple helper to create random matrix
    static double[][] randomMatrix(int r, int c, Random rnd) {
        double[][] M = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                M[i][j] = rnd.nextDouble() * 10;
        return M;
    }

    // Print matrix (small)
    static void printMatrix(double[][] M) {
        for (double[] row : M) {
            for (double v : row) System.out.printf("%.2f ", v);
            System.out.println();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int n = 4, m = 4, p = 4; // small sizes for example
        Random rnd = new Random(1);

        double[][] A = randomMatrix(n, m, rnd);
        double[][] B = randomMatrix(m, p, rnd);

        System.out.println("Matrix A:");
        printMatrix(A);
        System.out.println("Matrix B:");
        printMatrix(B);

        int threads = Runtime.getRuntime().availableProcessors(); // or set a number
        long start = System.nanoTime();
        double[][] C = multiply(A, B, threads);
        long end = System.nanoTime();

        System.out.println("Result C = A x B:");
        printMatrix(C);
        System.out.printf("Time taken (ms): %.3f\n", (end - start) / 1_000_000.0);
    }
}
