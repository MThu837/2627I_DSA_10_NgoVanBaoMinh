package princeton.cs.algs4;

import java.util.*;
import java.io.*;

public class Floypath {

    static final long INF = Long.MAX_VALUE / 4;

    static int n;
    static long[][] dist;
    static int[][] next;   // next[i][j] = đỉnh kế tiếp sau i trên đường ngắn nhất i -> j (-1 nếu không có)

    static void floyd() {
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;             // cải tiến: bỏ qua sớm, đỡ xét j
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == INF) continue;
                    long nd = dist[i][k] + dist[k][j];
                    if (nd < dist[i][j]) {
                        dist[i][j] = nd;
                        next[i][j] = next[i][k];             // lưu vết: đi về phía k trước
                    }
                }
            }
        }
    }

    // Có chu trình âm nếu tồn tại dist[i][i] < 0
    static boolean hasNegativeCycle() {
        for (int i = 0; i < n; i++)
            if (dist[i][i] < 0) return true;
        return false;
    }

    // Tái tạo đường đi từ u đến v
    static List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1) return path;                   // không có đường đi
        path.add(u);
        while (u != v) {
            u = next[u][v];
            path.add(u);
        }
        return path;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        dist = new long[n][n];
        next = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
        }

        for (int e = 0; e < m; e++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken()) - 1;
            int v = Integer.parseInt(st.nextToken()) - 1;
            long w = Long.parseLong(st.nextToken());
            if (w < dist[u][v]) {                            // giữ cạnh nhẹ nhất nếu có cạnh song song
                dist[u][v] = w;
                next[u][v] = v;
            }
        }

        floyd();

        if (hasNegativeCycle()) {
            System.out.println("Do thi co chu trinh am!");
            return;
        }

        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (q-- > 0) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken()) - 1;
            int t = Integer.parseInt(st.nextToken()) - 1;

            if (dist[s][t] == INF) {
                sb.append("Khong co duong di tu ").append(s + 1).append(" den ").append(t + 1).append('\n');
                continue;
            }
            sb.append("Do dai = ").append(dist[s][t]).append(" | Duong di: ");
            List<Integer> path = getPath(s, t);
            for (int i = 0; i < path.size(); i++) {
                if (i > 0) sb.append(" -> ");
                sb.append(path.get(i) + 1);
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
