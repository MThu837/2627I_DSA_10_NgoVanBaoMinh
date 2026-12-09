package princeton.cs.algs4;

import java.util.*;

public class BSTInsertion {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // Cách 1: Đệ quy
    static Node insertRecursive(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data)
            root.left = insertRecursive(root.left, value);
        else if (value > root.data)
            root.right = insertRecursive(root.right, value);
        return root;
    }

    // Cách 2: Vòng lặp
    static Node insertIterative(Node root, int value) {
        Node newNode = new Node(value);
        if (root == null) return newNode;

        Node cur = root;
        while (true) {
            if (value < cur.data) {
                if (cur.left == null) { cur.left = newNode; break; }
                cur = cur.left;
            } else if (value > cur.data) {
                if (cur.right == null) { cur.right = newNode; break; }
                cur = cur.right;
            } else {
                break; // giá trị đã tồn tại
            }
        }
        return root;
    }

    static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();          // số đỉnh ban đầu
        Node root = null;
        for (int i = 0; i < n; i++) {
            root = insertRecursive(root, sc.nextInt());
        }

        int x = sc.nextInt();          // giá trị cần chèn thêm
        root = insertIterative(root, x);

        inorder(root);
        System.out.println();
    }
}
