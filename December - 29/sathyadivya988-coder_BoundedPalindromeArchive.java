import java.util.*;
public class Main {
    static final int MOD = 1000000007;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int L = sc.nextInt();
        int n = s.length();
        int[] dp = new int[n + 1];
        int[] ways = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = Math.max(0, i - L); j < i; j++) {
                boolean palindrome = true;
                int left = j;
                int right = i - 1;
                while (left < right) {
                    if (s.charAt(left) != s.charAt(right)) {
                        palindrome = false;
                        break;
                    }
                    left++;
                    right--;
                }
                if (palindrome) {
                    int newCount = dp[j] + 1;
                    if (newCount < dp[i]) {
                        dp[i] = newCount;
                        ways[i] = ways[j];
                    }
                    else if (newCount == dp[i]) {
                        ways[i] = (ways[i] + ways[j]) % MOD;
                    }
                }
            }
        }
        System.out.println(dp[n] + " " + ways[n]);
    }
}
