import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();
        long[] h = new long[n];
        long[] w = new long[n];
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            h[i] = sc.nextLong();
        }
        for (int i = 0; i < n; i++) {
            w[i] = sc.nextLong();
            prefix[i + 1] = prefix[i] + w[i];
        }
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? 0 : st.peek() + 1;
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n - 1 : st.peek() - 1;
            st.push(i);
        }
        long ans = 0;
        for (int i = 0; i < n; i++) {
            if (left[i] <= p && p <= right[i]) {
                long width = prefix[right[i] + 1] - prefix[left[i]];
                long area = h[i] * width;
                ans = Math.max(ans, area);
            }
        }
        System.out.println(ans);
    }}

