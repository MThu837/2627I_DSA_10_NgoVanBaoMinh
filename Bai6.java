package princeton.cs.algs4;

import java.util.*;
import java.io.*;

public class Bai6 {

    // Mỗi phần tử gồm giá trị và thứ tự nhập => các số bằng nhau vẫn phân biệt được
    static class Item implements Comparable<Item> {
        int value;
        int order;
        Item(int value, int order) { this.value = value; this.order = order; }

        @Override
        public int compareTo(Item o) {
            if (value != o.value) return Integer.compare(value, o.value);
            return Integer.compare(order, o.order);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        TreeSet<Item> set = new TreeSet<>();
        Item mid = null;   // phần tử ở vị trí ceil(c/2) (trung vị dưới) trong dãy đã sắp xếp
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            int x = Integer.parseInt(br.readLine().trim());
            Item cur = new Item(x, i);
            set.add(cur);

            if (i == 1) {
                mid = cur;
            } else if (cur.compareTo(mid) < 0) {
                // Chèn bên trái mid: nếu tổng số phần tử là chẵn thì mid lùi 1 bước
                if (i % 2 == 0) mid = set.lower(mid);
            } else {
                // Chèn bên phải mid: nếu tổng số phần tử là lẻ thì mid tiến 1 bước
                if (i % 2 == 1) mid = set.higher(mid);
            }

            double median;
            if (i % 2 == 1) {
                median = mid.value;
            } else {
                median = (mid.value + set.higher(mid).value) / 2.0;
            }
            sb.append(String.format(Locale.US, "%.1f", median)).append('\n');
        }
        System.out.print(sb);
    }
}