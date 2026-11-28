/**
 Binary Tree Traversal

 Time Complexity:
 - preorder()        : O(n)
 - inorder()         : O(n)
 - postorder()       : O(n)
 - level-Order()      : O(n)

 Space Complexity: O(n)
 */

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree_Traversal {

    public static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
    private Node root;


    // Preorder Traversal (Root -> Left -> Right)
    public void preorder() {
        preorder(root);
    }
    private void preorder(Node node) {

        if (node == null) return;

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // Inorder Traversal (Left -> Root -> Right)
    public void inorder() {
        inorder(root);
    }
    private void inorder(Node node) {

        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // Postorder Traversal (Left -> Right -> Root)
    public void postorder() {
        postorder(root);
    }
    private void postorder(Node node) {

        if (node == null) return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Level-Order Traversal
    public void levelOrder() {


        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

    }

    public void insert(int data) {

        Node newNode = new Node(data);
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.offer(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.offer(current.right);
            }
        }
    }

    public static void main(String[] args) {
        BinaryTree_Traversal tree = new BinaryTree_Traversal();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(60);
        tree.insert(70);

        System.out.print("Preorder: ");
        tree.preorder();

        System.out.print("\nInorder: ");
        tree.inorder();

        System.out.print("\nPostorder: ");
        tree.postorder();

        System.out.print("\nLevel Order: ");
        tree.levelOrder();
    }
}
