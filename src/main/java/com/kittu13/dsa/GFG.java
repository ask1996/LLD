package com.kittu13.dsa;

import java.util.*;

public class GFG{
    public static List<List<Integer>> levelOrder(Node root) {
        if (root == null)
            return new ArrayList<>();
        // Create an empty queue for level order traversal
        Queue<Node> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr = q.poll();
            System.out.println(curr.data);
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }
        return res;
    }
    public static void Inorder(Node root){
        Stack<Node> st = new Stack<>();
        Node curr = root;
        while(!st.isEmpty() || curr!=null){
            while(curr!=null){
                st.push(curr);
                curr = curr.left;
            }
            curr = st.pop();
            System.out.println(curr.data);
            curr = curr.right;

        }
    }
    public static void preorder(Node root){
        Stack<Node> st = new Stack<>();
        Node curr = root;
        st.push(root);
        while(!st.isEmpty()){
            curr = st.pop();
            System.out.println(curr.data);
            if(curr.right!=null) st.push(curr.right);
            if(curr.left!=null) st.push(curr.left);
        }
    }
    static void InsertNode(Node root, int data) {
        // Create an empty queue for level order traversal
        Queue<Node> q = new LinkedList<>();

        q.add(root);
        while(!q.isEmpty()){
            Node curr = q.poll();
            if(curr.left!=null){
                q.add(curr.left);
            }else {
                Node n = new Node(data);
                curr.left = n;
                return;
            }
            if(curr.right!=null){
                q.add(curr.right);
            }else {
                Node n = new Node(data);
                curr.right = n;
                return;
            }

        }

    }
    public static int depth(Node root){
        if(root == null) return -1;
        int lh = 0;
        int rh = 0;
        if(root.left!=null) lh =  depth(root.left) + 1;
        if(root.right!=null) rh =  depth(root.right) + 1;
        return Math.max(lh, rh);

    }
    public static void printLeaves(Node root){
        if(root ==null){
            return;
        }

        if(root.left == null && root.right == null) System.out.println(root.data);

        if(root.left!=null) printLeaves(root.left);
        if(root.right!=null) printLeaves(root.right);

    }

    public static void main(String[] args) {
        //      5
        //     / \
        //   12   13
        //   /  \    \
        //  7    14   2
        // /  \   /  \  / \
        //17 23 27  3  8  11

        Node root = new Node(5);
        root.left = new Node(12);
        root.right = new Node(13);

        root.left.left = new Node(7);
        root.left.right = new Node(14);

        root.right.right = new Node(2);

        root.left.left.left = new Node(17);
        root.left.left.right = new Node(23);

        root.left.right.left = new Node(27);
        root.left.right.right = new Node(3);

        root.right.right.left = new Node(8);
        root.right.right.right = new Node(11);
        root.right.right.right.right = new Node(21);

        // Perform level order traversal and get the result
//        preorder(root);
//        InsertNode(root,87);
//        levelOrder(root);
        printLeaves(root);
//        System.out.println(depth(root));
        // Print the result in the required format
//        for (List<Integer> level : res) {
//            System.out.print("[");
//            for (int i = 0; i < level.size(); i++) {
//                System.out.print(level.get(i));
//                if (i < level.size() - 1) System.out.print(", ");
//            }
//            System.out.print("] ");
//        }
    }
}
