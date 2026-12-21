package com.spsoft.interview;
/* Bank of America */

public class SumOfNodesWithEvanValuedChildren {
    /*
        Given a binary Tree, find sum of nodes where both of the children of a node is even. Which means, the node has to have both
        left and right children and both of them should have even values.
     */

    public static class TreeNode {
        TreeNode left;
        TreeNode right;
        int val;
        public TreeNode(int val){
            this.val = val;
        }
    }

    int sum=0;

    public void dfs(TreeNode root){
        if(root == null){
            System.out.println("null returning...");
            return;
        }
        System.out.println("Processing Node: "+root.val);

        if(root.left != null && root.right != null && (root.left.val % 2 == 0) && (root.right.val % 2==0) ){
            System.out.println("Node: "+root.val + " has both child valued even number. values: "+ root.left.val+" and "+ root.right.val);
            sum += root.val;
            System.out.println("Updating variable sum by adding value of Node: "+ root.val+ ". current sum ="+sum);
        }
        System.out.println("<- calling dfs for left child of :"+ root.val);
        dfs(root.left);
        System.out.println("-> calling dfs for right child of :"+ root.val);
        dfs(root.right);
    }

    public static void main(String[] args) {
        SumOfNodesWithEvanValuedChildren main = new SumOfNodesWithEvanValuedChildren();

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(2);
        root.right = new TreeNode(4);

        root.right.left = new TreeNode(6);


        root.right.left.left = new TreeNode(8);
        root.right.left.right = new TreeNode(10);

        main.dfs(root);

        System.out.println(main.sum);

    }

}
