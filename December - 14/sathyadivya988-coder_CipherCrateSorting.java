import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String word = sc.next();
            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        int groups = map.size();
        int maxSize = 0;
        for (int count : map.values()) {
            maxSize = Math.max(maxSize, count);
        }
        System.out.println(groups + " " + maxSize);
        sc.close();
    }}

