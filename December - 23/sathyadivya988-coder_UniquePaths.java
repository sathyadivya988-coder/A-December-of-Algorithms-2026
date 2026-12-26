import java.util.*;
class Main {
    static int m, n, count = 0, empty = 0;
    static int[][] grid;
    static void dfs(int r, int c, int steps) {
        if (r < 0 || c < 0 || r >= m || c >= n || grid[r][c] == -1) {
            return;
        }
        if (grid[r][c] == 2) {
            if (steps == empty + 1) {
                count++;
            }
            return;
        }
        int temp = grid[r][c];
        grid[r][c] = -1;
        dfs(r + 1, c, steps + 1);
        dfs(r - 1, c, steps + 1);
        dfs(r, c + 1, steps + 1);
        dfs(r, c - 1, steps + 1);
        grid[r][c] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        m = sc.nextInt();
        n = sc.nextInt();
        grid = new int[m][n];
        int sr = 0, scol = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
                if (grid[i][j] == 1) {
                    sr = i;
                    scol = j;
                }
                if (grid[i][j] != -1) {
                    empty++;
                }
            }
        }
        dfs(sr, scol, 1);
        System.out.println(count);
    }}
