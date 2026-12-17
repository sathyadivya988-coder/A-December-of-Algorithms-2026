import java.util.*;
public class Main {
    public static int sporeSpread(int[][] grid, int m, int n) {
        Queue<int[]> q = new LinkedList<>();
        int healthy = 0;
        int minutes = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }
                else if (grid[i][j] == 1) {
                    healthy++;
                }
            }
        }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (!q.isEmpty() && healthy > 0) {
            int size = q.size();
            boolean infected = false;
            for (int k = 0; k < size; k++) {
                int[] cell = q.poll();
                int r = cell[0];
                int c = cell[1];
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < m &&
                        nc >= 0 && nc < n &&
                        grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        healthy--;
                        q.add(new int[]{nr, nc});
                        infected = true;
                    }
                }
            }
            if (infected) {
                minutes++;
            }
        }
        if (healthy > 0) {
            return -1;
        }
        return minutes;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        System.out.println(sporeSpread(grid, m, n));
    }}

