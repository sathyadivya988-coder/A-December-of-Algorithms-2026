import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int d = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = d; j < n; j++) {
            int i = j - d;
            if (!map.containsKey(a[i])) {
                map.put(a[i], i);
            }
            int required = t - a[j];
            if (map.containsKey(required)) {
                System.out.println(map.get(required) + " " + j);
                return;
            }
        }
        System.out.println("-1 -1");
    }
}
