package princeton.cs.algs4;

import java.util.*;
import java.io.*;

public class Bai5 {

    // ===== Cách 1: Bảng băm (HashMap) + sắp xếp để in =====
    static List<Integer> cach1(int[] A, int[] B) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int b : B) cnt.merge(b, 1, Integer::sum);   // đếm trong B
        for (int a : A) cnt.computeIfPresent(a, (k, v) -> v - 1); // trừ đi theo A

        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : cnt.entrySet())
            if (e.getValue() > 0) res.add(e.getKey());
        Collections.sort(res);                            // in theo thứ tự tăng dần
        return res;
    }

    // ===== Cách 2: Chỉ dùng sắp xếp + hai con trỏ =====
    static List<Integer> cach2(int[] A, int[] B) {
        int[] a = A.clone(), b = B.clone();
        Arrays.sort(a);
        Arrays.sort(b);

        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (j < b.length) {
            if (i < a.length && a[i] == b[j]) {           // khớp 1-1
                i++; j++;
            } else if (i < a.length && a[i] < b[j]) {     // a[i] thừa so với B
                i++;
            } else {                                      // b[j] không có cặp trong A
                int v = b[j];
                if (res.isEmpty() || res.get(res.size() - 1) != v) res.add(v);
                j++;
            }
        }
        return res;
    }

    // ===== Cách 3: Sắp xếp đếm (Counting Sort) =====
    static List<Integer> cach3(int[] A, int[] B) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int b : B) { min = Math.min(min, b); max = Math.max(max, b); }

        int[] cnt = new int[max - min + 1];               // kích thước <= 101
        for (int b : B) cnt[b - min]++;
        for (int a : A)
            if (a >= min && a <= max) cnt[a - min]--;

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < cnt.length; i++)              // duyệt theo chỉ số => tự tăng dần
            if (cnt[i] > 0) res.add(i + min);
        return res;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] A = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) A[i] = Integer.parseInt(st.nextToken());

        int m = Integer.parseInt(br.readLine().trim());
        int[] B = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) B[i] = Integer.parseInt(st.nextToken());

        // Đổi cach1 / cach2 / cach3 để thử từng cách
        List<Integer> res = cach3(A, B);

        StringBuilder sb = new StringBuilder();
        for (int v : res) sb.append(v).append(' ');
        System.out.println(sb.toString().trim());
    }
}