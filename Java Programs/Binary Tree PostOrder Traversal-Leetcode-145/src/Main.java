import java.util.ArrayList;
import java.util.List;

class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree {
    int idx = -1;

    public Node buildTree(int[] arr) {
        idx++;
        if (idx >= arr.length || arr[idx] == -1) {
            return null;
        }

        Node newNode = new Node(arr[idx]);
        newNode.left = buildTree(arr);
        newNode.right = buildTree(arr);

        return newNode;
    }

    public List<Integer> postorderTraversal(Node root) {
        List<Integer> list = new ArrayList<>();
        addList(root, list);
        return list;
    }

    public void addList(Node root, List<Integer> list) {
        if (root == null) {
            return;
        }
        addList(root.left, list);
        addList(root.right, list);
        list.add(root.data);
    }
}

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(arr);

        System.out.println("Postorder Traversal: " + tree.postorderTraversal(root));
    }
}