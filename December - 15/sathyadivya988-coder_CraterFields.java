import java.util.*;
public class Main {
    static int m, n;
    static int[][] grid;
    static boolean[][] visited;
    static int dfs(int r, int c) {
        if (r < 0 || c < 0 || r >= m || c >= n)
            return 0;
        if (grid[r][c] == 0 || visited[r][c])
            return 0;
        visited[r][c] = true;
        int area = 1;
        area += dfs(r + 1, c);
        area += dfs(r - 1, c);
        area += dfs(r, c + 1);
        area += dfs(r, c - 1);
        return area;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        m = sc.nextInt();
        n = sc.nextInt();
        grid = new int[m][n];
        visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        int count = 0;
        int maxArea = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    count++;
                    int area = dfs(i, j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        System.out.println(count + " " + maxArea);
    }}
