import java.util.*;
public class Main {
    static final int MOD = 1000000007;
    static int[][] dp;
    static int countRoutes(int[] locations, int current,
                           int finish, int fuel) {
        if (dp[current][fuel] != -1) {
            return dp[current][fuel];
        }
        int ways = (current == finish) ? 1 : 0;
        for (int next = 0; next < locations.length; next++) {
            if (next == current) {
                continue;
            }
            int cost = Math.abs(locations[current] - locations[next]);
            if (fuel >= cost) {
                ways = (ways + countRoutes(
                    locations, next, finish, fuel - cost
                )) % MOD;
            }
        }
        dp[current][fuel] = ways;
        return ways;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] locations = new int[n];
        for (int i = 0; i < n; i++) {
            locations[i] = sc.nextInt();
        }
        int start = sc.nextInt();
        int finish = sc.nextInt();
        int fuel = sc.nextInt();
        dp = new int[n][fuel + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(
            countRoutes(locations, start, finish, fuel)
        );
        sc.close();
    }
}
