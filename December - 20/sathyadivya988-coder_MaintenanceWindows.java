import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int count = 0;
        long total = 0;
        int start = arr[0][0];
        int end = arr[0][1];
        for (int i = 1; i < n; i++) {
            if (arr[i][0] <= end) {
                end = Math.max(end, arr[i][1]);
            } else {
                count++;
                total += (long) end - start + 1;
                start = arr[i][0];
                end = arr[i][1];
            }
        }
        count++;
        total += (long) end - start + 1;
        System.out.println(count + " " + total);
    }}
