import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] dp = new int[n];
        long[] count = new long[n];
        long mod = 1000000007;
        int maxLength = 1;
        long totalCount = 0;
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            count[i] = 1;
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        count[i] = count[j];
                    } 
                    else if (dp[j] + 1 == dp[i]) {
                        count[i] = (count[i] + count[j]) % mod;
                    }
                }
            }
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                totalCount = count[i];
            } 
            else if (dp[i] == maxLength) {
                totalCount = (totalCount + count[i]) % mod;
            }
        }
        System.out.println(maxLength + " " + totalCount);
    }}

