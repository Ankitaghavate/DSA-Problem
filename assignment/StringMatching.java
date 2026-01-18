// package assignment;

public class StringMatching {

    // Naive String Matching
    public static void naiveSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        System.out.println("Naive Search Matches at: ");
        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Rabin-Karp String Matching
    public static void rabinKarpSearch(String text, String pattern, int prime) {
        int n = text.length();
        int m = pattern.length();
        int d = 256; // Number of characters in input alphabet
        int h = 1;

        // The value of h = pow(d, m-1) % prime
        for (int i = 0; i < m - 1; i++)
            h = (h * d) % prime;

        int p = 0; // Hash value for pattern
        int t = 0; // Hash value for text

        // Calculate initial hash values
        for (int i = 0; i < m; i++) {
            p = (d * p + pattern.charAt(i)) % prime;
            t = (d * t + text.charAt(i)) % prime;
        }

        System.out.println("Rabin-Karp Matches at: ");
        for (int i = 0; i <= n - m; i++) {
            if (p == t) { // Check characters if hash matches
                int j;
                for (j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j))
                        break;
                }
                if (j == m)
                    System.out.print(i + " ");
            }

            // Calculate hash for next window
            if (i < n - m) {
                t = (d * (t - text.charAt(i) * h) + text.charAt(i + m)) % prime;
                if (t < 0)
                    t = t + prime;
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String text = "ABABAC";
        String pattern = "ABA";

        naiveSearch(text, pattern);
        rabinKarpSearch(text, pattern, 101); // Prime number for hashing
    }
}
