import java.util.*;
public class Main {
    static TreeMap<Integer, Integer> low = new TreeMap<>();
    static TreeMap<Integer, Integer> high = new TreeMap<>();
    static int lowSize = 0;
    static int highSize = 0;
    static void add(TreeMap<Integer, Integer> map, int x) {
        map.put(x, map.getOrDefault(x, 0) + 1);
    }
    static void remove(TreeMap<Integer, Integer> map, int x) {
        int count = map.get(x);

        if (count == 1)
            map.remove(x);
        else
            map.put(x, count - 1);
    }
    static void insert(int x) {
        if (low.isEmpty() || x <= low.lastKey()) {
            add(low, x);
            lowSize++;
        } else {
            add(high, x);
            highSize++;
        }
        balance();
    }
    static void delete(int x) {
        if (low.containsKey(x)) {
            remove(low, x);
            lowSize--;
        } else {
            remove(high, x);
            highSize--;
        }
        balance();
    }
    static void balance() {
        while (lowSize > highSize + 1) {
            int x = low.lastKey();
            remove(low, x);
            lowSize--;
            add(high, x);
            highSize++;
        }
        while (lowSize < highSize) {
            int x = high.firstKey();
            remove(high, x);
            highSize--;
            add(low, x);
            lowSize++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        low.clear();
        high.clear();
        lowSize = 0;
        highSize = 0;
        for (int i = 0; i < k; i++) {
            insert(arr[i]);
        }
        int maxMedian = low.lastKey();
        int answerIndex = 0;
        for (int i = k; i < n; i++) {
            delete(arr[i - k]);
            insert(arr[i]);
            int median = low.lastKey();
            if (median > maxMedian) {
                maxMedian = median;
                answerIndex = i - k + 1;
            }
        }
        System.out.println(maxMedian + " " + answerIndex);
        sc.close();
    }}
