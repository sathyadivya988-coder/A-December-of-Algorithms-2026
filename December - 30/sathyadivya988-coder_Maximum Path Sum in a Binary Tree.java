import java.util.*;
public class Main {
    static int maxSum = Integer.MIN_VALUE;
    static class Node {
        int val;
        Node left, right;
        Node(int val) {
            this.val = val;
        }
    }
    static int findMaxPath(Node root) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(0, findMaxPath(root.left));
        int right = Math.max(0, findMaxPath(root.right));
        int currentSum = root.val + left + right;
        maxSum = Math.max(maxSum, currentSum);
        return root.val + Math.max(left, right);
    }
    static Node buildTree(int[] arr) {
        if (arr.length == 0 || arr[0] == -1) {
            return null;
        }
        Node root = new Node(arr[0]);
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length && !queue.isEmpty()) {
            Node current = queue.poll();
            if (i < arr.length) {
                if (arr[i] != -1) {
                    current.left = new Node(arr[i]);
                    queue.add(current.left);
                }
                i++;
            }
            if (i < arr.length) {
                if (arr[i] != -1) {
                    current.right = new Node(arr[i]);
                    queue.add(current.right);
                }
                i++;
            }
        }
        return root;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Node root = buildTree(arr);
        findMaxPath(root);
        System.out.println(maxSum);
        sc.close();
    }
}
