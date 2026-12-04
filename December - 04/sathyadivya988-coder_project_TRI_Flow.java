import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i = 0;
        while (i < n - 1 && arr[i] < arr[i + 1]) {
            i++;
        }
        if (i == 0) {
            System.out.println(false);
            return;
        }
        int peak = i;
        while (i < n - 1 && arr[i] > arr[i + 1]) {
            i++;
        }
        if (i == peak) {
            System.out.println(false);
            return;
        }
        int valley = i;
        while (i < n - 1 && arr[i] < arr[i + 1]) {
            i++;
        }
        if (i == valley) {
            System.out.println(false);
            return;
        }
        System.out.println(i == n - 1);
    }
}
