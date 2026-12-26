import java.util.*;
class Main {
    static class Cell {
        int r, c, h;
        Cell(int r, int c, int h) {
            this.r = r;
            this.c = c;
            this.h = h;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        PriorityQueue<Cell> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.h, b.h));
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0 || i == m - 1 || j == n - 1) {
                    pq.offer(new Cell(i, j, grid[i][j]));
                    visited[i][j] = true;
                }
            }
        }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        long water = 0;
        while (!pq.isEmpty()) {
            Cell cur = pq.poll();
            for (int k = 0; k < 4; k++) {
                int nr = cur.r + dr[k];
                int nc = cur.c + dc[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    water += Math.max(0, cur.h - grid[nr][nc]);
                    pq.offer(new Cell(nr, nc, Math.max(cur.h, grid[nr][nc])));
                }
            }
        }
        System.out.println(water);
    }}
