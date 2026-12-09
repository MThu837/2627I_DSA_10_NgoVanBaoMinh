package princeton.cs.algs4;

import java.util.*;

public class BSTLowest {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);
        return root;
    }

    // Cách duy nhất theo gợi ý: Đệ quy
    static Node lca(Node root, int v1, int v2) {
        if (root == null) return null;
        if (v1 < root.data && v2 < root.data)
            return lca(root.left, v1, v2);
        if (v1 > root.data && v2 > root.data)
            return lca(root.right, v1, v2);
        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();          // số đỉnh
        Node root = null;
        for (int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }

        int v1 = sc.nextInt();
        int v2 = sc.nextInt();

        Node result = lca(root, v1, v2);
        System.out.println(result == null ? "null" : result.data);
    }
}
