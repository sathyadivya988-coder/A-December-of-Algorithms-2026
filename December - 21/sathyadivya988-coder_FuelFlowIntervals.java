import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        HashMap<Long, Long> map = new HashMap<>();
        map.put(0L, 1L);
        long sum = 0;
        long count = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            count += map.getOrDefault(sum - k, 0L);
            map.put(sum, map.getOrDefault(sum, 0L) + 1);
        }
        System.out.println(count);
    }}
