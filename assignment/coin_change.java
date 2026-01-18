import java.util.*;

class coin_change {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Indian currency coins
        int coins[] = {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000};
        
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        Arrays.sort(coins); // sort ascending
        
        int count = 0;
        System.out.println("Coins used:");

        for (int i = coins.length - 1; i >= 0; i--) {
            while (amount >= coins[i]) {
                System.out.print(coins[i] + " ");
                amount -= coins[i];
                count++;
            }
        }

        System.out.println("\nTotal coins used: " + count);
    }
}
