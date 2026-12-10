import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = sc.nextInt();
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < m; i++) {
            int id = sc.nextInt();
            set.add(id);
        }
        for (int i = 0; i < n; i++) {
            if (set.contains(order[i])) {
                System.out.print(order[i] + " ");
            }}}}
        
    

