import java.util.*;
class Main {
    static long[][] dp;
    static int[] cuts;
    static long solve(int i, int j) {
        if (i + 1 == j) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        long ans = Long.MAX_VALUE;
        long len = cuts[j] - cuts[i];
        for (int k = i + 1; k < j; k++) {
            long cost = len * len + solve(i, k) + solve(k, j);
            ans = Math.min(ans, cost);
        }
        return dp[i][j] = ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int m = sc.nextInt();
        cuts = new int[m + 2];
        cuts[0] = 0;
        cuts[m + 1] = l;
        for (int i = 1; i <= m; i++) {
            cuts[i] = sc.nextInt();
        }
        Arrays.sort(cuts);
        dp = new long[m + 2][m + 2];
        for (int i = 0; i < m + 2; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(solve(0, m + 1));
    }}
