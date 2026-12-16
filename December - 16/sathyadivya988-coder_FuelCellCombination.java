import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int MOD = 1000000007;
        int[] dp = new int[t + 1];
        int[] ways = new int[t + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        ways[0] = 1;
        for (int coin : a) {
            for (int j = coin; j <= t; j++) {
                if (dp[j - coin] != Integer.MAX_VALUE) {
                    dp[j] = Math.min(dp[j], dp[j - coin] + 1);
                }
                ways[j] = (int) ((ways[j] + (long) ways[j - coin]) % MOD);
            }
        }
        if (dp[t] == Integer.MAX_VALUE) {
            System.out.println("-1 0");
        } else {
            System.out.println(dp[t] + " " + ways[t]);
        }
        sc.close();
    }}
