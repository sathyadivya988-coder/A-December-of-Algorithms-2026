import java.util.*;
class Main {
    static final long MOD = 1000000007;
    static class State {
        String word;
        int pos;
        State(String word, int pos) {
            this.word = word;
            this.pos = pos;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String start = sc.next();
        String target = sc.next();
        int n = sc.nextInt();
        HashSet<String> dict = new HashSet<>();
        for (int i = 0; i < n; i++) {
            dict.add(sc.next());
        }
        if (!dict.contains(target)) {
            System.out.println("-1 0");
            return;
        }
        int len = start.length();
        HashMap<String, Integer> id = new HashMap<>();
        ArrayList<String> words = new ArrayList<>();
        words.add(start);
        id.put(start, 0);
        for (String s : dict) {
            if (!id.containsKey(s)) {
                id.put(s, words.size());
                words.add(s);
            }
        }
        int size = words.size();
        int[][] dist = new int[size][len];
        long[][] ways = new long[size][len];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Queue<State> q = new LinkedList<>();
        int startId = id.get(start);
        for (int p = 0; p < len; p++) {
            dist[startId][p] = 0;
            ways[startId][p] = 1;
            q.offer(new State(start, p));
        }
        int answer = -1;
        long total = 0;
        while (!q.isEmpty()) {
            State cur = q.poll();
            int u = id.get(cur.word);
            int d = dist[u][cur.pos];
            if (answer != -1 && d + 1 > answer) {
                continue;
            }
            for (int p = 0; p < len; p++) {
                if (p == cur.pos) {
                    continue;
                }
                char[] ch = cur.word.toCharArray();
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == ch[p]) {
                        continue;
                    }
                    ch[p] = c;
                    String next = new String(ch);
                    if (!dict.contains(next)) {
                        continue;
                    }
                    int v = id.get(next);
                    int nd = d + 1;
                    if (next.equals(target)) {
                        if (answer == -1) {
                            answer = nd;
                        }
                        if (answer == nd) {
                            total = (total + ways[u][cur.pos]) % MOD;
                        }
                        continue;
                    }
                    if (dist[v][p] == -1) {
                        dist[v][p] = nd;
                        ways[v][p] = ways[u][cur.pos];
                        q.offer(new State(next, p));
                    } else if (dist[v][p] == nd) {
                        ways[v][p] = (ways[v][p] + ways[u][cur.pos]) % MOD;
                    }
                }
            }
        }
        System.out.println(answer + " " + total);
    }}
